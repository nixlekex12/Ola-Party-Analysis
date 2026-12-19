package com.yy.hiyo.ktvtool.upload.scan;

import android.content.Context;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.component.music.addmusic.mvp.AddMusicPresenter;
import com.yy.hiyo.channel.component.music.addmusic.utils.ScanMusicManager;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class b extends k {
    private KTVScanLocalMusicWindow a;
    private boolean b;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.tO(this.a) != null) goto L5;
            return;
        L5:
            if (b.uO(this.a) == false) goto L9;
            ToastUtils.q(b.wO(this.a), x0.k(R.string.short_tips_wait_proceeding_files), 0);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.upload.scan.b$b, reason: collision with other inner class name */
    class C2012b implements AddMusicPresenter.e {
        final /* synthetic */ b a;

        C2012b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.music.addmusic.mvp.AddMusicPresenter.e
        public void a() {
            b.vO(this.a, false);
            List<MusicPlaylistDBBean> r0 = ScanMusicManager.INSTANCE.getMusicData(b.xO(this.a));
            b.yO(this.a, r0);
        }
    }

    public b(m r1) {
        super(r1);
    }

    private void AO(List<MusicPlaylistDBBean> r2) {
        KTVScanLocalMusicWindow r0 = this.a;
        if (r0 == null) goto L10;
        r0.hideLoading();
        if (r.f(r2) == false) goto L7;
        this.a.showNoData();
    L8:
        this.a.wc(r2);
        return;
    L7:
        this.a.hideNoData();
        goto L8
    }

    static /* synthetic */ KTVScanLocalMusicWindow tO(b r0) {
        return r0.a;
    }

    static /* synthetic */ boolean uO(b r0) {
        return r0.b;
    }

    static /* synthetic */ boolean vO(b r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ Context wO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context xO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ void yO(b r0, List r1) {
        r0.AO(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        super.handleMessage(r4);
        if (r4.what != com.yy.framework.core.d.OPEN_KTV_SCAN_LOCAL_MUSIC_WINDOW) goto L9;
        KTVScanLocalMusicWindow r5 = this.a;
        if (r5 == null) goto L7;
        this.mWindowMgr.p(false, r5);
    L7:
        KTVScanLocalMusicWindow r6 = new KTVScanLocalMusicWindow(this.mContext, this);
        this.a = r6;
        this.mWindowMgr.r(r6, true);
        zO(false);
        return;
    }

    public void n() {
        KTVScanLocalMusicWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
    L5:
        this.a = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.a != r2) goto L6;
        this.a = null;
        return;
    }

    public void zO(boolean r3) {
        KTVScanLocalMusicWindow r0 = this.a;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        if (r3 == false) goto L7;
        this.b = true;
        u.X(new a(this), 8000);
        ScanMusicManager.INSTANCE.updateMedia(this.mContext, new C2012b(this));
        return;
    L7:
        AO(ScanMusicManager.INSTANCE.getMusicData(this.mContext));
    }
}
