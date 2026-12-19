package com.yy.hiyo.channel.component.music.addmusic;

import android.os.Message;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.o;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.component.music.MusicHelper;
import com.yy.hiyo.channel.component.music.addmusic.mvp.AddMusicPresenter;
import com.yy.hiyo.mvp.base.r;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class b extends r implements f {
    private AddMusicWindow b;
    private AddMusicPresenter c;

    public b(m r2) {
        super(r2);
        AddMusicPresenter r3 = (AddMusicPresenter) vO().getPresenter(AddMusicPresenter.class);
        this.c = r3;
        r3.m757if(this);
        z.i().p(com.yy.appbase.notify.a.H, this);
    }

    private void yO() {
        AddMusicWindow r0 = xO();
        this.b = r0;
        this.mWindowMgr.r(r0, true);
    }

    @Override // com.yy.hiyo.channel.component.music.addmusic.f
    public com.yy.hiyo.channel.component.music.addmusic.mvp.a Zz() {
        if (this.c != null) goto L6;
        AddMusicPresenter r0 = (AddMusicPresenter) vO().getPresenter(AddMusicPresenter.class);
        this.c = r0;
        r0.m757if(this);
    L6:
        return this.c;
    }

    @Override // com.yy.hiyo.channel.component.music.addmusic.f
    public void exit() {
        AddMusicWindow r0 = this.b;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
        this.b = null;
    L5:
        AddMusicPresenter r1 = this.c;
        if (r1 == null) goto L9;
        r1.gf();
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != d.a) goto L6;
        yO();
        return;
    L6:
        if (r0 != d.c) goto L13;
        Object r4 = r3.obj;
        if ((r4 instanceof List) == false) goto L17;
        List<MusicPlaylistDBBean> r5 = (List) r4;
        AddMusicPresenter r1 = this.c;
        if (r1 == null) goto L18;
        r1.kf(r5);
        return;
    L18:
        return;
    L17:
        return;
    L13:
        if (r0 != d.b) goto L20;
        exit();
        return;
    }

    @Override // com.yy.hiyo.channel.component.music.addmusic.f
    public void k0(List<MusicPlaylistDBBean> r3) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.component.music.searchmusic.a.a;
        r0.obj = r3;
        r0.arg1 = 3;
        sendMessage(r0);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        if (r2.a != com.yy.appbase.notify.a.H) goto L6;
        exit();
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        AddMusicPresenter r0 = this.c;
        if (r0 == null) goto L7;
        r0.ff();
        return true;
    L7:
        return true;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        this.c = null;
        if (r3 != this.b) goto L6;
        this.b = null;
        return;
    }

    @Override // com.yy.hiyo.channel.component.music.addmusic.f
    public void s2(List<MusicPlaylistDBBean> r10) {
        long r0 = System.currentTimeMillis();
        int r3 = 0;
    L4:
        if (r3 >= r10.size()) goto L6;
        r10.get(r3).setAddTimestamp((((long) r10.size()) + r0) - ((long) r3));
        r3 = r3 + 1;
        goto L4
    L6:
        j r1 = ((o) getServiceManager().U(o.class)).Pk(MusicPlaylistDBBean.class);
        if (r1 == null) goto L9;
        r1.V(r10, true);
        MusicHelper.h();
    L9:
        ToastUtils.k(getContext(), R.string.tips_succeed, 0);
        exit();
        sendMessage(com.yy.hiyo.channel.cbase.d.d);
    }

    public AddMusicWindow xO() {
        AddMusicWindow r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        AddMusicWindow r1 = new AddMusicWindow(vO(), this);
        this.b = r1;
        return r1;
    }
}
