package com.yy.hiyo.channel.component.music.searchmusic;

import android.os.Message;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class c extends k implements b {
    private SearchMusicWindow a;
    private int b;

    public c(m r2) {
        super(r2);
        z.i().p(com.yy.appbase.notify.a.H, this);
    }

    private void n() {
        SearchMusicWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
    L5:
        this.a = null;
    }

    private void tO(List<MusicPlaylistDBBean> r3) {
        SearchMusicWindow r0 = new SearchMusicWindow(this.mContext, r3, this);
        this.a = r0;
        if (r0.getPage() == null) goto L9;
        d r4 = this.a.getPage();
        if (this.b == 1) goto L7;
        boolean r1 = true;
    L8:
        r4.setSelectMode(r1);
        goto L9
    L7:
        r1 = false;
    L9:
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.hiyo.channel.component.music.searchmusic.b
    public void Da(MusicPlaylistDBBean r3) {
        if (r3.isFileExist() == true) goto L6;
        ToastUtils.q(this.mContext, x0.k(R.string.tips_music_unvailable), 0);
        return;
    L6:
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.cbase.d.g;
        r0.obj = r3;
        sendMessage(r0);
        sendMessage(com.yy.hiyo.channel.cbase.d.c);
        n();
    }

    @Override // com.yy.hiyo.channel.component.music.searchmusic.b
    public void Wt(List<MusicPlaylistDBBean> r3) {
        n();
        int r0 = this.b;
        if (r0 != 3) goto L7;
        Message r1 = Message.obtain();
        int r2 = com.yy.hiyo.channel.component.music.addmusic.d.c;
    L5:
        r1.what = r2;
        r1.obj = r3;
        sendMessage(r1);
        return;
    L7:
        if (r0 != 2) goto L10;
        r1 = Message.obtain();
        r2 = com.yy.hiyo.channel.cbase.d.f;
        goto L5
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != a.a) goto L8;
        this.b = r3.arg1;
        Object r4 = r3.obj;
        if ((r4 instanceof List) == false) goto L11;
        tO((List) r4);
        return;
    L11:
        return;
    L8:
        if (r0 != a.b) goto L13;
        n();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        if (r2.a != com.yy.appbase.notify.a.H) goto L6;
        n();
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        SearchMusicWindow r0 = this.a;
        if (r0 == null) goto L9;
        if (r0.getPage() == null) goto L9;
        Wt(this.a.getPage().getSourceList());
        return true;
    L9:
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.a != r2) goto L6;
        this.a = null;
        return;
    }
}
