package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

import org.telegram.tgnet.TLObject;

/**
 * OzbekGram ghost rejimi.
 * Yoqilgan bo'lsa, "xabar o'qildi" hisobotlari serverga yuborilmaydi,
 * shuning uchun yuboruvchi xabarini o'qiganingizni ko'rmaydi.
 */
public class GhostMode {

    private static final String PREFS = "ozbekgram";
    private static final String KEY_ENABLED = "ghost_mode_enabled";

    private static volatile Boolean cachedEnabled = null;

    public static boolean isEnabled() {
        Boolean value = cachedEnabled;
        if (value != null) {
            return value;
        }
        try {
            SharedPreferences preferences = ApplicationLoader.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            value = preferences.getBoolean(KEY_ENABLED, false);
            cachedEnabled = value;
            return value;
        } catch (Throwable e) {
            return false;
        }
    }

    public static void setEnabled(boolean enabled) {
        cachedEnabled = enabled;
        try {
            SharedPreferences preferences = ApplicationLoader.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            preferences.edit().putBoolean(KEY_ENABLED, enabled).apply();
        } catch (Throwable ignore) {
        }
    }

    /**
     * Serverga "o'qildi" deb yuboriladigan so'rovlarni to'xtatadi.
     * Sinf nomi bo'yicha tekshiriladi, shuning uchun TL sinflariga bog'liq emas.
     */
    public static boolean shouldBlockRequest(TLObject object) {
        if (object == null || !isEnabled()) {
            return false;
        }
        try {
            String name = object.getClass().getSimpleName();
            return name.contains("readHistory") || name.contains("readMessageContents");
        } catch (Throwable e) {
            return false;
        }
    }
}
