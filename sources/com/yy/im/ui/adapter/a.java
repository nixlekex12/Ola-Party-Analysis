package com.yy.im.ui.adapter;

import android.util.Pair;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a extends b {
    public a(List<GameInfo> r1, int r2) {
        super(r1, r2);
        Integer r3 = Integer.valueOf(w0.i() - (w0.d(28.0f) * 4));
        this.n = new Pair(r3, r3);
    }

    @Override // com.yy.im.ui.adapter.b
    protected int A() {
        return R.layout.item_drawer_game_list_new;
    }

    @Override // com.yy.im.ui.adapter.b
    protected boolean C() {
        return true;
    }
}
