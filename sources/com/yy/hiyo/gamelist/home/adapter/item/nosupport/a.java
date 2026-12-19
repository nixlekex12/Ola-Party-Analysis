package com.yy.hiyo.gamelist.home.adapter.item.nosupport;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.hiyo.gamelist.home.adapter.item.a<b> {
    public a() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(@NonNull ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    public b h(@NonNull ViewGroup r2, int r3) {
        return new b(new YYView(r2.getContext()));
    }
}
