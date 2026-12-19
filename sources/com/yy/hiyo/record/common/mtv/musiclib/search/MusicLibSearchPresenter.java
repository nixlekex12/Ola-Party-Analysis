package com.yy.hiyo.record.common.mtv.musiclib.search;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.record.data.MusicInfo;
import java.util.ArrayList;
import java.util.List;
import net.ihago.ktv.api.search.SearchType;

/* JADX INFO: loaded from: classes9.dex */
public class MusicLibSearchPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements com.yy.hiyo.record.common.mtv.musiclib.search.model.b, com.yy.hiyo.record.common.mtv.musiclib.search.model.d.b {
    private Context a;
    private com.yy.hiyo.record.common.mtv.musiclib.search.model.c b;
    private boolean c;
    private com.yy.hiyo.record.common.mtv.musiclib.search.model.d d;
    private boolean f;
    private boolean g;
    private com.yy.hiyo.record.common.mtv.musiclib.data.a h;
    List<downloader.c> i;

    class a implements com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<com.yy.hiyo.record.common.mtv.musiclib.data.c.h> {
        final /* synthetic */ boolean a;
        final /* synthetic */ MusicLibSearchPresenter b;

        a(MusicLibSearchPresenter r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull com.yy.hiyo.record.common.mtv.musiclib.data.c.h r5) {
            MusicLibSearchPresenter.Xe(this.b, r5.a);
            MusicLibSearchPresenter.Ye(this.b, r5.c);
            if (MusicLibSearchPresenter.Ze(this.b) == null) goto L6;
            MusicLibSearchPresenter.Ze(this.b).I(r5.b, this.a, r5.c);
        L6:
            if (MusicLibSearchPresenter.Ze(this.b) != null) goto L8;
            return;
        L8:
            if (this.a == false) goto L15;
            MusicLibSearchPresenter.Ze(this.b).hideLoading();
            if (r.f(r5.b) == false) goto L12;
            MusicLibSearchPresenter.Ze(this.b).q0();
            return;
        L12:
            MusicLibSearchPresenter.Ze(this.b).hideNoData();
            return;
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public void onError(int r1, String r2) {
            if (com.yy.base.utils.network.g.N(MusicLibSearchPresenter.af(this.b)) == true) goto L5;
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        L5:
            MusicLibSearchPresenter.Ze(this.b).hideLoading();
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull com.yy.hiyo.record.common.mtv.musiclib.data.c.h r1) {
            a(r1);
        }
    }

    class b implements com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<List<MusicInfo>> {
        final /* synthetic */ MusicLibSearchPresenter a;

        b(MusicLibSearchPresenter r1) {
            this.a = r1;
        }

        public void a(List<MusicInfo> r2) {
            if (MusicLibSearchPresenter.Ze(this.a) == null) goto L6;
            MusicLibSearchPresenter.Ze(this.a).F0(r2);
            return;
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public void onError(int r2, String r3) {
            m.l("MusicLibSearchPresenter", "ktvAssociateSearch error: %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public /* bridge */ /* synthetic */ void onSuccess(List<MusicInfo> r1) {
            a(r1);
        }
    }

    class c implements downloader.e {
        final /* synthetic */ MusicInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ MusicLibSearchPresenter c;

        c(MusicLibSearchPresenter r1, MusicInfo r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void g() {
            h();
        }

        private static /* synthetic */ void h() {
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.record_download_music_fail), 0);
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(downloader.c r3) {
            m.l("MusicLibSearchPresenter", "begin to loadmusic", new Object[0]);
        }

        @Override // downloader.e
        public void c(downloader.c r1, long r2, long r4) {
        }

        @Override // downloader.e
        public void d(downloader.c r1, int r2, String r3) {
            this.c.i.remove(r1);
            m.l("MusicLibSearchPresenter", "DOWNLOAD ERROR==== errorInfo=" + r3, new Object[0]);
            MusicLibSearchPresenter.Ze(this.c).V9();
            u.W(new com.yy.hiyo.record.common.mtv.musiclib.search.b());
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(downloader.c r3) {
            this.a.setLocalPath(this.b);
            this.c.i.remove(r3);
            MusicLibSearchPresenter.Ze(this.c).V9();
            MusicLibSearchPresenter.Ze(this.c).y6(this.a);
            m.l("MusicLibSearchPresenter", "DOWNLOAD FINISH====", new Object[0]);
        }
    }

    public MusicLibSearchPresenter(Context r2, com.yy.hiyo.record.common.mtv.musiclib.search.model.c r3, com.yy.hiyo.record.common.mtv.musiclib.data.a r4) {
        this.i = new ArrayList();
        this.b = r3;
        this.a = r2;
        com.yy.hiyo.record.common.mtv.musiclib.search.model.d r5 = new com.yy.hiyo.record.common.mtv.musiclib.search.model.d(Looper.getMainLooper());
        this.d = r5;
        r5.c(this);
        this.h = r4;
    }

    static /* synthetic */ boolean Xe(MusicLibSearchPresenter r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ boolean Ye(MusicLibSearchPresenter r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.search.model.c Ze(MusicLibSearchPresenter r0) {
        return r0.b;
    }

    static /* synthetic */ Context af(MusicLibSearchPresenter r0) {
        return r0.a;
    }

    private void bf() {
        List<String> r0 = this.h.getSearchHistory();
        com.yy.hiyo.record.common.mtv.musiclib.search.model.c r1 = this.b;
        if (r1 == null) goto L6;
        r1.L0(r0);
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.b
    public boolean F() {
        return this.c;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.d.b
    public void M(String r1) {
        cf(r1);
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.b
    public void R7(MusicInfo r4) {
        String r0 = r4.getDownloadLocalUrl();
        if (w1.j0(r0) == false) goto L6;
        r4.setLocalPath(r0);
        this.b.V9();
        this.b.y6(r4);
        return;
    L6:
        if (r.e(r4.getAudioUrl()) == true) goto L8;
        this.b.n1();
        downloader.c r1 = new downloader.c.a(r4.getAudioUrl(), r0).a();
        r1.j(new c(this, r4, r0));
        this.i.add(r1);
        r1.k();
        return;
    L8:
        if (com.yy.base.g.f == false) goto L13;
        ToastUtils.q(com.yy.base.g.b, "下载地址为空", 0);
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.b
    public void a0(String r2) {
        com.yy.hiyo.record.common.mtv.musiclib.search.model.d r0 = this.d;
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    public void cf(String r4) {
        m.l("MusicLibSearchPresenter", "ktvAssociateSearch keyword: %s", new Object[]{r4});
        this.h.f(r4, "", new b(this));
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.b
    public void clearSearchHistory() {
        this.h.clearSearchHistory();
        bf();
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.b
    public void n() {
        this.h.clearSearchResult();
        v.r().a(com.yy.appbase.a.M);
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.b
    public void r0(String r4, boolean r5, SearchType r6) {
        m.l("MusicLibSearchPresenter", "searchSongs keyword: %s", new Object[]{r4});
        this.h.e(r5, r4, r6, new a(this, r5));
    }

    @Override // com.yy.appbase.basecontract.a
    public void start() {
        bf();
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.b
    public void stop() {
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.b
    public boolean u0() {
        return this.f;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.b
    public void z1(boolean r1) {
        this.f = r1;
    }
}
