package com.yy.hiyo.ktvtool.list.musiclibrary.history;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.framework.extension.d;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.ktvtool.model.songList.KTVMusicListProvider;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class KTVHistoryPresenter extends BasePresenter implements com.yy.hiyo.ktvtool.list.musiclibrary.history.a, com.yy.hiyo.ktvtool.list.musiclibrary.a {
    private Context a;
    private ViewGroup b;
    private c c;
    private com.yy.hiyo.ktvtool.base.common.b d;
    private com.yy.hiyo.ktvtool.list.musiclibrary.b f;
    private final com.yy.base.event.kvo.helper.a g;

    class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ KTVHistoryPresenter b;

        a(KTVHistoryPresenter r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KTVHistoryPresenter.Xe(this.b) == null) goto L6;
            KTVHistoryPresenter.Xe(this.b).y3(this.a);
            return;
        }
    }

    public KTVHistoryPresenter(Context r2, com.yy.hiyo.ktvtool.base.common.b r3, ViewGroup r4) {
        this.g = new com.yy.base.event.kvo.helper.a(this);
        this.a = r2;
        this.b = r4;
        this.d = r3;
    }

    static /* synthetic */ c Xe(KTVHistoryPresenter r0) {
        return r0.c;
    }

    public void Ye(com.yy.hiyo.ktvtool.list.musiclibrary.b r1) {
        this.f = r1;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.g.a();
    }

    @KvoMethodAnnotation(name = "historyDataChanged", sourceClass = KTVMusicListProvider.class)
    public void onHistoryChanged(com.yy.base.event.kvo.b r2) {
        List<KTVMusicInfo> r3 = ((KTVMusicListProvider) r2.t()).getMusicHistoryList();
        if (u.O() == false) goto L7;
        c r0 = this.c;
        if (r0 == null) goto L9;
        r0.y3(r3);
        return;
    L9:
        return;
    L7:
        u.W(new a(this, r3));
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.a
    public void rb() {
        ViewGroup r0 = this.b;
        if (r0 == null) goto L7;
        c r1 = this.c;
        if (r1 == null) goto L7;
        r0.removeView(r1);
        this.c = null;
    L7:
        this.g.a();
    }

    public void showView() {
        c r0 = this.c;
        if (r0 != null) goto L5;
        c r1 = new c(this.a);
        this.c = r1;
        r1.setPresenter(this);
        this.c.setOnSelectSongListener(this.f);
        this.c.setOnHideListener(new b(this));
    L6:
        this.b.addView(this.c);
        this.g.d((KTVMusicListProvider) this.d.b().d());
        return;
    L5:
        d.a(r0);
        this.g.a();
        goto L6
    }
}
