package com.yy.hiyo.channel.component.music.addmusic.mvp;

import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.component.music.addmusic.f;
import com.yy.hiyo.channel.component.music.addmusic.utils.ScanMusicManager;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AddMusicPresenter extends BasePresenter implements com.yy.hiyo.channel.component.music.addmusic.mvp.a {
    private f a;
    private com.yy.hiyo.channel.component.music.addmusic.c b;
    private boolean c;
    private boolean d;
    private t<List<MusicPlaylistDBBean>> f;
    private h g;

    class a implements Runnable {
        final /* synthetic */ AddMusicPresenter a;

        a(AddMusicPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AddMusicPresenter.Xe(this.a) != null) goto L5;
            return;
        L5:
            if (AddMusicPresenter.Ye(this.a) == false) goto L9;
            ToastUtils.q(this.a.getMvpContext().getContext(), x0.k(R.string.short_tips_wait_proceeding_files), 0);
            return;
        }
    }

    class b implements e {
        final /* synthetic */ AddMusicPresenter a;

        b(AddMusicPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.music.addmusic.mvp.AddMusicPresenter.e
        public void a() {
            AddMusicPresenter.Ze(this.a, false);
            if (AddMusicPresenter.af(this.a) == true) goto L6;
            AddMusicPresenter.bf(this.a);
            return;
        }
    }

    class c implements h0 {
        final /* synthetic */ AddMusicPresenter a;

        c(AddMusicPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            AddMusicPresenter.cf(this.a).a();
            if (AddMusicPresenter.df(this.a) == null) goto L6;
            AddMusicPresenter.df(this.a).exit();
            return;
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
            AddMusicPresenter.cf(this.a).a();
            if (AddMusicPresenter.df(this.a) == null) goto L6;
            AddMusicPresenter.df(this.a).s2(AddMusicPresenter.Xe(this.a).getSelectedMusicList());
            return;
        }
    }

    class d implements j.l<MusicPlaylistDBBean> {
        final /* synthetic */ List a;
        final /* synthetic */ AddMusicPresenter b;

        d(AddMusicPresenter r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList<MusicPlaylistDBBean> r3) {
            if (this.a == null) goto L20;
            if (r3 == null) goto L21;
            Iterator<MusicPlaylistDBBean> r4 = r3.iterator();
        L7:
            if (r4.hasNext() == false) goto L11;
            MusicPlaylistDBBean r0 = r4.next();
            if (this.a.contains(r0) == false) goto L7;
            this.a.remove(r0);
            goto L7
        L11:
            m.l("AddMusicPresenter", "scanMusicFiles after localList=%d", new Object[]{Integer.valueOf(this.a.size())});
            if (AddMusicPresenter.ef(this.b) == null) goto L22;
            AddMusicPresenter.ef(this.b).q(this.a);
            return;
        L22:
            return;
        L21:
            return;
        }
    }

    public interface e {
        void a();
    }

    public AddMusicPresenter() {
    }

    static /* synthetic */ com.yy.hiyo.channel.component.music.addmusic.c Xe(AddMusicPresenter r0) {
        return r0.b;
    }

    static /* synthetic */ boolean Ye(AddMusicPresenter r0) {
        return r0.c;
    }

    static /* synthetic */ boolean Ze(AddMusicPresenter r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ boolean af(AddMusicPresenter r0) {
        return r0.d;
    }

    static /* synthetic */ void bf(AddMusicPresenter r0) {
        r0.hf();
    }

    static /* synthetic */ h cf(AddMusicPresenter r0) {
        return r0.getDialogLinkManager();
    }

    static /* synthetic */ f df(AddMusicPresenter r0) {
        return r0.a;
    }

    static /* synthetic */ t ef(AddMusicPresenter r0) {
        return r0.f;
    }

    private h getDialogLinkManager() {
        if (this.g != null) goto L6;
        this.g = new h(getMvpContext().getContext());
    L6:
        return this.g;
    }

    private void hf() {
        List<MusicPlaylistDBBean> r0 = ScanMusicManager.INSTANCE.getMusicData(getMvpContext().getContext());
        m.l("AddMusicPresenter", "scanMusicFiles localList=%d", new Object[]{Integer.valueOf(r0.size())});
        j r1 = ((o) ServiceManagerProxy.d().U(o.class)).Pk(MusicPlaylistDBBean.class);
        if (r1 == null) goto L6;
        r1.F(new d(this, r0));
        return;
    }

    @Override // com.yy.hiyo.channel.component.music.addmusic.mvp.a
    public LiveData<List<MusicPlaylistDBBean>> N3(boolean r3) {
        if (this.f != null) goto L5;
        this.f = new t();
    L5:
        if (r3 == false) goto L7;
        this.c = true;
        u.X(new a(this), 8000);
        ScanMusicManager.INSTANCE.updateMedia(getMvpContext().getContext(), new b(this));
    L9:
        return this.f;
    L7:
        hf();
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.music.addmusic.mvp.a
    public void O() {
        f0 r7 = new f0(x0.k(R.string.tips_add_music_dialog), x0.k(R.string.dialog_ok), x0.k(R.string.str_button_cancel), true, false, new c(this));
        getDialogLinkManager().x(r7);
    }

    @Override // com.yy.hiyo.channel.component.music.addmusic.mvp.a
    public void exit() {
        this.c = false;
        this.d = true;
        f r0 = this.a;
        if (r0 == null) goto L5;
        r0.exit();
    L5:
        ScanMusicManager.INSTANCE.stopScan();
    }

    public void ff() {
        if (this.b.getSelectCount() <= 0) goto L5;
        O();
        return;
    L5:
        exit();
    }

    public void gf() {
        this.f = null;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public void m757if(f r1) {
        this.a = r1;
    }

    public void jf(View r1) {
        this.b = (com.yy.hiyo.channel.component.music.addmusic.c) r1;
    }

    @Override // com.yy.hiyo.channel.component.music.addmusic.mvp.a
    public void k0(List<MusicPlaylistDBBean> r2) {
        f r0 = this.a;
        if (r0 == null) goto L6;
        r0.k0(r2);
        return;
    }

    public void kf(List<MusicPlaylistDBBean> r2) {
        if (this.f == null) goto L7;
        if (r2 == null) goto L8;
        ArrayList r0 = new ArrayList(r2);
        this.f.q(r0);
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.channel.component.music.addmusic.mvp.a
    public void s2(List<MusicPlaylistDBBean> r2) {
        f r0 = this.a;
        if (r0 == null) goto L6;
        r0.s2(r2);
        return;
    }
}
