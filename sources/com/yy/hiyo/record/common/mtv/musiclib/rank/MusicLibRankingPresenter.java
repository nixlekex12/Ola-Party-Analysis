package com.yy.hiyo.record.common.mtv.musiclib.rank;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Constraints;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.mvp.base.BasePresenter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class MusicLibRankingPresenter extends BasePresenter implements a {
    private Context a;
    private ViewGroup b;
    private g c;
    private com.yy.hiyo.record.common.mtv.musiclib.data.a d;

    public MusicLibRankingPresenter(Context r1, com.yy.hiyo.record.common.mtv.musiclib.data.a r2) {
        this.a = r1;
        this.d = r2;
    }

    private void Xe(View r3) {
        StatusBarManager.INSTANCE.addTopPadding((Activity) this.a, r3);
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.panel.a
    public void G8(@NotNull ViewGroup r3, @NotNull com.yy.hiyo.record.common.mtv.musiclib.a r4, @NotNull com.yy.hiyo.record.common.mtv.musiclib.panel.c r5) {
        this.b = r3;
        g r6 = new g(this.a, this.d);
        this.c = r6;
        r6.setPresenter(this);
        this.c.setPanelUICallBack(r5);
        this.c.setOnSelectSongListener(r4);
        Constraints.LayoutParams r7 = new Constraints.LayoutParams(-1, -1);
        this.b.addView(this.c, r7);
        Xe(this.c);
    }
}
