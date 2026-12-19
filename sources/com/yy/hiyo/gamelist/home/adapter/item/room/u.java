package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class u extends com.yy.hiyo.gamelist.home.adapter.item.a<t> {
    public u() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(@NonNull ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    public t h(@NonNull ViewGroup r2, int r3) {
        if (r3 != 20043) goto L5;
        View r4 = new w(r2.getContext());
    L7:
        return new t(r4);
    L5:
        r4 = new v(r2.getContext());
        goto L7
    }
}
