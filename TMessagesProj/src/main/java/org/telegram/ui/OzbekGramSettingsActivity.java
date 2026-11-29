package org.telegram.ui;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.GhostMode;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

/**
 * OzbekGram sozlamalari: ilovaning barcha qo'shimcha funksiyalari shu sahifada.
 *
 * Yangi funksiya qo'shish:
 *  1) yangi ID yozing;
 *  2) fillItems() ga qator qo'shing;
 *  3) onClick() da uni qayta ishlang.
 */
public class OzbekGramSettingsActivity extends UniversalFragment {

    private static final int ID_GHOST_MODE = 1;

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        return view;
    }

    @Override
    protected CharSequence getTitle() {
        return "OzbekGram sozlamalari";
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asHeader("Maxfiylik"));
        items.add(UItem.asCheck(ID_GHOST_MODE, "Ghost rejim").setChecked(GhostMode.isEnabled()));
        items.add(UItem.asShadow("Yoqilsa, shaxsiy chat, guruh va kanallarda \"o'qildi\" hisoboti yuborilmaydi. "
                + "Diqqat: Telegram API shartlari bu funksiyani taqiqlaydi."));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == ID_GHOST_MODE) {
            boolean enabled = !GhostMode.isEnabled();
            GhostMode.setEnabled(enabled);
            item.checked = enabled;
            if (view instanceof TextCheckCell) {
                ((TextCheckCell) view).setChecked(enabled);
            }
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}
