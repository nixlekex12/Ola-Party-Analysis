package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class r extends com.yy.hiyo.gamelist.home.adapter.item.a<s> {
    public r() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(@NonNull ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    public s h(@NonNull ViewGroup r3, int r4) {
        if (r4 != 20022) goto L5;
        boolean r5 = true;
    L6:
        int r0 = (com.yy.hiyo.gamelist.home.ui.k.d() * 150) / 360;
        if (r5 == false) goto L9;
        View r6 = new RoomItemViewNew2(r3.getContext());
        int r7 = -2;
    L10:
        r6.setLayoutParams(new ViewGroup.LayoutParams(r0, r7));
        return new s(r6);
    L9:
        r6 = new RoomItemViewNew(r3.getContext());
        r7 = (int) ((r0 * 160) / 150.0f);
        goto L10
    L5:
        r5 = false;
        goto L6
    }
}
