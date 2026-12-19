package com.yy.hiyo.ktvtool.upload;

import android.os.Message;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.framework.core.d;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;

/* JADX INFO: loaded from: classes8.dex */
public class a extends k {
    private KTVUploadMusicWindow a;

    public a(m r1) {
        super(r1);
    }

    private void i9() {
        KTVUploadMusicWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        KTVUploadMusicWindow r1 = new KTVUploadMusicWindow(this.mContext, this);
        this.a = r1;
        this.mWindowMgr.r(r1, true);
        com.yy.hiyo.ktvtool.report.a.a0();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != d.OPEN_UPLOAD_SONG_WINDOW) goto L6;
        i9();
        return;
    L6:
        if (r0 != d.KTV_SEL_UPLOAD_SONG) goto L14;
        Object r4 = r3.obj;
        if ((r4 instanceof MusicPlaylistDBBean) == false) goto L15;
        KTVUploadMusicWindow r1 = this.a;
        if (r1 == null) goto L16;
        r1.Jc((MusicPlaylistDBBean) r4);
        return;
    L16:
        return;
    L15:
        return;
    }

    public void n() {
        KTVUploadMusicWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
    L5:
        this.a = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        KTVUploadMusicWindow r0 = this.a;
        if (r0 == null) goto L5;
        r0.i1();
        this.a = null;
    L5:
        super.onWindowDetach(r2);
    }
}
