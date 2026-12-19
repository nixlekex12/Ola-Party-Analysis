package com.yy.hiyo.gamelist.home.adapter.item.more;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.x2c.X2CUtils;

/* JADX INFO: loaded from: classes8.dex */
public class h extends com.yy.hiyo.gamelist.home.adapter.item.a<i> {
    public h() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(@NonNull ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    public i h(@NonNull ViewGroup r3, int r4) {
        return new i(X2CUtils.inflate(r3.getContext(), R.layout.home_page_more_item, r3, false));
    }
}
