package com.yy.hiyo.ktvtool.list.musiclibrary.ranking;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.hiyo.mvp.base.BasePresenter;

/* JADX INFO: loaded from: classes8.dex */
public class KTVRankingPresenter extends BasePresenter implements d, com.yy.hiyo.ktvtool.list.musiclibrary.a {
    private Context a;
    private ViewGroup b;
    private g c;
    private com.yy.hiyo.ktvtool.base.common.b d;
    private com.yy.hiyo.ktvtool.list.musiclibrary.b f;

    public KTVRankingPresenter(Context r1, com.yy.hiyo.ktvtool.base.common.b r2, ViewGroup r3) {
        this.a = r1;
        this.b = r3;
        this.d = r2;
    }

    public void Xe(com.yy.hiyo.ktvtool.list.musiclibrary.b r1) {
        this.f = r1;
    }

    public void Ye(boolean r4) {
        g r0 = new g(this.a, this.d);
        this.c = r0;
        r0.setPresenter(this);
        this.c.setOnSelectSongListener(this.f);
        this.b.addView(this.c);
        this.c.B3(r4);
        com.yy.hiyo.ktvtool.report.a.J();
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.a
    public void rb() {
        ViewGroup r0 = this.b;
        if (r0 == null) goto L8;
        g r1 = this.c;
        if (r1 == null) goto L9;
        r0.removeView(r1);
        this.c = null;
        return;
    L9:
        return;
    }
}
