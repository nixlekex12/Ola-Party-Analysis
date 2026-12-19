package com.yy.hiyo.gamelist.home.adapter.item.ad;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.x2c.X2CUtils;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.hiyo.gamelist.home.adapter.item.a<b> {
    private b a;

    public a() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(@NonNull ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    public b h(@NonNull ViewGroup r3, int r4) {
        b r5 = new b(X2CUtils.inflate(r3.getContext(), R.layout.layout_new_home_ad_card, r3, false));
        this.a = r5;
        return r5;
    }
}
