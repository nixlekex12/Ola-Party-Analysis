package com.yy.hiyo.gamelist.home.adapter.item.tag;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.hiyo.gamelist.home.adapter.item.a<c> {
    public a() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(@NonNull ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    public c h(@NonNull ViewGroup r3, int r4) {
        return new c(LayoutInflater.from(r3.getContext()).inflate(R.layout.layout_tag_item, r3, false));
    }
}
