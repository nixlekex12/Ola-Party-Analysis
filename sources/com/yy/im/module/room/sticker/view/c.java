package com.yy.im.module.room.sticker.view;

import androidx.recyclerview.widget.RecyclerView;
import com.yy.im.module.room.sticker.g;

/* JADX INFO: loaded from: classes9.dex */
public class c extends RecyclerView.a0 {
    private d b;

    public c(d r1) {
        super(r1);
        this.b = r1;
    }

    public void s(g r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.b.setStickerInfo(r2);
        this.itemView.setTag(r2);
    }
}
