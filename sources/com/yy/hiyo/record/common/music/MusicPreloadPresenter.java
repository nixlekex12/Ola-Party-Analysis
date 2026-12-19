package com.yy.hiyo.record.common.music;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.record.common.component.RecordUIComponentPresenter;
import com.yy.hiyo.record.common.mtv.presenter.MtvMusiclPresenter;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.record.page.RecordPagePresenter;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ktv.api.search.ItemRecord;
import net.ihago.ktv.api.search.RepoGetRequest;
import net.ihago.ktv.api.search.RepoGetResponse;
import net.ihago.ktv.api.search.Song;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MusicPreloadPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final ArrayList<downloader.c> a;
    private boolean b;

    @NotNull
    private com.yy.appbase.safelivedata.a<MtvMusiclPresenter.b> c;

    @Nullable
    private MusicInfo d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<RepoGetResponse> {
        final /* synthetic */ String g;
        final /* synthetic */ MusicPreloadPresenter h;

        b(String r1, MusicPreloadPresenter r2) {
            this.g = r1;
            this.h = r2;
            super("RepoGetSongResponse");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((RepoGetResponse) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((RepoGetResponse) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            MusicPreloadPresenter.Xe(this.h, null);
            com.yy.base.logger.m.l("MusicPreloadPresenter", "RepoGetSongResponse onError=" + r3 + ", code=" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((RepoGetResponse) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((RepoGetResponse) r1, r2, r4);
        }

        public void x(@Nullable RepoGetResponse r4) {
            com.yy.base.logger.m.l("MusicPreloadPresenter", "message " + r4, new Object[0]);
            MusicPreloadPresenter.Xe(this.h, r4);
        }

        public void y(@NotNull RepoGetResponse r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            com.yy.base.logger.m.l("MusicPreloadPresenter", "RepoGetSongResponse onResponse code=" + r4 + " songId=" + this.g, new Object[0]);
            if (q(r4) == false) goto L5;
            MusicPreloadPresenter.Xe(this.h, r3);
            return;
        L5:
            MusicPreloadPresenter.Xe(this.h, null);
        }
    }

    public static final class c implements downloader.e {
        final /* synthetic */ MusicInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ MusicPreloadPresenter c;

        c(MusicInfo r1, String r2, MusicPreloadPresenter r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(@NotNull downloader.c r3) {
            Intrinsics.checkNotNullParameter(r3, "downloader");
            com.yy.base.logger.m.l("MusicPreloadPresenter", "DOWNLOAD START=======", new Object[0]);
        }

        @Override // downloader.e
        public void c(@NotNull downloader.c r2, long r3, long r5) {
            Intrinsics.checkNotNullParameter(r2, "downloader");
            MtvMusiclPresenter.b r4 = this.c.Ze().f();
            Intrinsics.e(r4);
            MtvMusiclPresenter.b r6 = r4;
            r6.g(r5);
            r6.k(r3);
            if (r3 != r5) goto L5;
            boolean r7 = true;
        L6:
            r6.j(r7);
            this.c.Ze().n(this.c.Ze().f());
            return;
        L5:
            r7 = false;
            goto L6
        }

        @Override // downloader.e
        public void d(@NotNull downloader.c r2, int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r2, "downloader");
            Intrinsics.checkNotNullParameter(r4, "errorInfo");
            this.c.af().remove(r2);
            com.yy.base.logger.m.l("MusicPreloadPresenter", "DOWNLOAD ERROR==== " + r4, new Object[0]);
            MtvMusiclPresenter.b r5 = this.c.Ze().f();
            Intrinsics.e(r5);
            MtvMusiclPresenter.b r6 = r5.a();
            r6.j(false);
            r6.h(true);
            this.c.Ze().n(r6);
            RecordUIComponentPresenter r7 = (RecordUIComponentPresenter) this.c.getPresenter(RecordUIComponentPresenter.class);
            if (r7 == null) goto L5;
            r7.Hd();
        L5:
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.record_download_music_fail), 0);
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(@NotNull downloader.c r3) {
            Intrinsics.checkNotNullParameter(r3, "downloader");
            this.a.setLocalPath(this.b);
            this.a.setGetFromOutside(true);
            this.c.af().remove(r3);
            MtvMusiclPresenter.b r4 = this.c.Ze().f();
            Intrinsics.e(r4);
            MtvMusiclPresenter.b r5 = r4.a();
            r5.j(true);
            r5.h(false);
            this.c.Ze().n(r5);
            RecordUIComponentPresenter r6 = (RecordUIComponentPresenter) this.c.getPresenter(RecordUIComponentPresenter.class);
            if (r6 == null) goto L5;
            r6.setSelectMusicEntry(this.a);
        L5:
            com.yy.base.logger.m.l("MusicPreloadPresenter", "DOWNLOAD FINISH====", new Object[0]);
        }
    }

    static {
        f = new a(null);
    }

    public MusicPreloadPresenter() {
        this.a = new ArrayList();
        this.c = new com.yy.appbase.safelivedata.a();
    }

    public static final /* synthetic */ void Xe(MusicPreloadPresenter r0, RepoGetResponse r1) {
        r0.cf(r1);
    }

    private final void bf(String r4) {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        com.yy.base.logger.m.l("MusicPreloadPresenter", "no net error", new Object[0]);
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 0);
        return;
    L6:
        RepoGetRequest r0 = new RepoGetRequest.Builder().song_id(r4).build();
        com.yy.hiyo.proto.r.o().M(r0, new b(r4, this));
    }

    private final void cf(RepoGetResponse r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("musicInfoResultProcess ");
        if (r6 != null) goto L5;
        boolean r3 = true;
    L6:
        r0.append(r3);
        com.yy.base.logger.m.l("MusicPreloadPresenter", r0.toString(), new Object[0]);
        if (r6 == null) goto L11;
        ItemRecord r7 = r6.item;
        if (r7 == null) goto L11;
        Song r8 = r7.song;
    L13:
        if (r8 != null) goto L15;
    L14:
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.record_mtv_loading_load_fail), 0);
        return;
    L15:
        MusicInfo r9 = MusicInfo.Companion.a(r8);
        if (r9.hasAudioUrl() == false) goto L14;
        r9.setGetFromOutside(true);
        df(r9);
        return;
    L11:
        r8 = null;
        goto L13
    L5:
        r3 = false;
        goto L6
    }

    public final void Ye() {
        if (this.b == false) goto L5;
        return;
    L5:
        this.b = true;
        com.yy.hiyo.record.model.a r0 = com.yy.hiyo.record.model.a.a;
        MusicInfo r1 = r0.g();
        com.yy.base.logger.m.l("MusicPreloadPresenter", "dispatchVideoPageByEntryVideoMode==== " + r1, new Object[0]);
        if (r1 != null) goto L8;
        return;
    L8:
        if (com.yy.base.utils.r.e(r1.getSongId()) == false) goto L10;
        return;
    L10:
        if (com.yy.base.utils.r.e(r1.getLocalPath()) == false) goto L15;
        String r2 = r1.getSongId();
        Intrinsics.e(r2);
        bf(r2);
        r0.h();
        return;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<MtvMusiclPresenter.b> Ze() {
        return this.c;
    }

    @NotNull
    public final ArrayList<downloader.c> af() {
        return this.a;
    }

    public final void df(@NotNull MusicInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "song");
        this.d = r5;
        String r0 = r5.getDownloadLocalUrl();
        if (w1.j0(r0) == false) goto L8;
        r5.setLocalPath(r0);
        r5.setGetFromOutside(true);
        RecordUIComponentPresenter r1 = (RecordUIComponentPresenter) getPresenter(RecordUIComponentPresenter.class);
        if (r1 == null) goto L16;
        r1.setSelectMusicEntry(r5);
        return;
    L16:
        return;
    L8:
        if (com.yy.base.utils.r.e(r5.getAudioUrl()) == true) goto L10;
        ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).hf();
        this.a.clear();
        downloader.c r2 = new downloader.c.a(r5.getAudioUrl(), r0).a();
        Intrinsics.checkNotNullExpressionValue(r2, "Builder(\n               …ath\n            ).build()");
        r2.j(new c(r5, r0, this));
        this.a.add(r2);
        r2.k();
        MtvMusiclPresenter.b r3 = new MtvMusiclPresenter.b();
        String r6 = r5.getAudioUrl();
        Intrinsics.e(r6);
        r3.i(r6);
        r3.j(false);
        r3.h(false);
        r3.g(0);
        r3.k(1000);
        this.c.n(r3);
        return;
    L10:
        if (com.yy.base.env.l.E() == false) goto L15;
        ToastUtils.q(com.yy.base.g.b, "下载地址为空", 0);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.d = null;
        this.a.clear();
        com.yy.base.logger.m.l("MusicPreloadPresenter", "=========onDestroy", new Object[0]);
    }
}
