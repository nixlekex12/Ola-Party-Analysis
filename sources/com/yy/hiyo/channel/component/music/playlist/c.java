package com.yy.hiyo.channel.component.music.playlist;

import android.os.Message;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.o;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.component.music.MusicHelper;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class c extends k implements com.yy.hiyo.channel.component.music.playlist.a {
    private PlaylistWindow a;

    class a implements h0 {
        final /* synthetic */ List a;
        final /* synthetic */ c b;

        a(c r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            c.tO(this.b).a();
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            c.uO(this.b).a();
            com.yy.base.featurelog.d.b("FTChannelBgm", "删除音乐 size：%s", new Object[]{Integer.valueOf(this.a.size())});
            j r0 = ((o) this.b.getServiceManager().U(o.class)).Pk(MusicPlaylistDBBean.class);
            if (r0 == null) goto L21;
            r0.A(this.a);
            if (MusicHelper.f() == null) goto L12;
            Iterator r1 = this.a.iterator();
        L8:
            if (r1.hasNext() == false) goto L12;
            if (((MusicPlaylistDBBean) r1.next()).getMusicPath().equals(MusicHelper.f().getMusicPath()) == false) goto L8;
            this.b.sendMessage(com.yy.framework.core.d.STOP_VOICE_ROOM_MUSIC);
        L12:
            MusicHelper.h();
            if (c.vO(this.b) != null) goto L15;
            return;
        L15:
            if (c.vO(this.b).getPage() == null) goto L23;
            c.vO(this.b).getPage().Bc();
            return;
        L23:
            return;
        }
    }

    public c(m r2) {
        super(r2);
        z.i().p(com.yy.appbase.notify.a.H, this);
    }

    private void n() {
        PlaylistWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    static /* synthetic */ h tO(c r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ h uO(c r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ PlaylistWindow vO(c r0) {
        return r0.a;
    }

    private void wO(boolean r4) {
        PlaylistWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        PlaylistWindow r1 = new PlaylistWindow(this.mContext, this);
        this.a = r1;
        this.mWindowMgr.r(r1, r4);
    }

    @Override // com.yy.hiyo.channel.component.music.playlist.a
    public void AJ(List<MusicPlaylistDBBean> r9) {
        f0 r7 = new f0(x0.k(R.string.tips_delete_music_dialog), x0.k(R.string.dialog_ok), x0.k(R.string.str_button_cancel), true, false, new a(this, r9));
        this.mDialogLinkManager.x(r7);
    }

    @Override // com.yy.hiyo.channel.component.music.playlist.a
    public void P0() {
        sendMessage(com.yy.hiyo.channel.component.music.addmusic.d.a);
    }

    @Override // com.yy.hiyo.channel.component.music.playlist.a
    public void be(MusicPlaylistDBBean r2) {
        PlaylistWindow r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getPage() == null) goto L9;
        this.a.getPage().uc(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.music.playlist.a
    public void clickBack() {
        n();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        super.handleMessage(r4);
        int r0 = r4.what;
        if (r0 != com.yy.hiyo.channel.cbase.d.b) goto L6;
        wO(true);
        return;
    L6:
        if (r0 != com.yy.hiyo.channel.cbase.d.c) goto L9;
        n();
        return;
    L9:
        if (r0 != com.yy.hiyo.channel.cbase.d.d) goto L19;
        wO(false);
        if (MusicHelper.c() == 0) goto L13;
        return;
    L13:
        if (MusicHelper.g() <= 0) goto L38;
        Message r1 = Message.obtain();
        r1.what = com.yy.hiyo.channel.cbase.d.g;
        List<MusicPlaylistDBBean> r2 = MusicHelper.e();
        if (r.f(r2) == true) goto L17;
        r1.obj = r2.get(0);
    L17:
        sendMessage(r1);
        return;
    L38:
        return;
    L19:
        if (r0 != com.yy.hiyo.channel.cbase.d.e) goto L26;
        PlaylistWindow r5 = this.a;
        if (r5 != null) goto L23;
        return;
    L23:
        if (r5.getPage() == null) goto L41;
        this.a.getPage().F4();
        return;
    L41:
        return;
    L26:
        if (r0 != com.yy.hiyo.channel.cbase.d.f) goto L43;
        Object r6 = r4.obj;
        if ((r6 instanceof List) == false) goto L44;
        MusicHelper.l((List) r6);
        PlaylistWindow r7 = this.a;
        if (r7 != null) goto L32;
        return;
    L32:
        if (r7.getPage() == null) goto L46;
        this.a.getPage().xc();
        return;
    L46:
        return;
    L44:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        if (r2.a != com.yy.appbase.notify.a.H) goto L6;
        n();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (r2 != this.a) goto L6;
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.channel.component.music.playlist.a
    public void t5(boolean r4) {
        com.yy.base.featurelog.d.b("FTChannelBgm", "点击音乐搜索界面", new Object[0]);
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.component.music.searchmusic.a.a;
        r0.obj = MusicHelper.e();
        if (r4 == false) goto L5;
        int r5 = 2;
    L6:
        r0.arg1 = r5;
        sendMessage(r0);
        return;
    L5:
        r5 = 1;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.music.playlist.a
    public void zc(MusicPlaylistDBBean r5) {
        com.yy.base.featurelog.d.b("FTChannelBgm", "列表点击播放音乐：%s", new Object[]{r5.getMusicName()});
        if (r5.isFileExist() == true) goto L6;
        ToastUtils.q(this.mContext, x0.k(R.string.tips_music_unvailable), 0);
        return;
    L6:
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.cbase.d.g;
        r0.obj = r5;
        sendMessage(r0);
        n();
    }
}
