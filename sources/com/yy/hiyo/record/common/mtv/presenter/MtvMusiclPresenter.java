package com.yy.hiyo.record.common.mtv.presenter;

import android.media.MediaMetadataRetriever;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.record.page.RecordPagePresenter;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.bbs.srv.mgr.PullPostingToolMTVMusicListReq;
import net.ihago.bbs.srv.mgr.PullPostingToolMTVMusicListRes;
import net.ihago.ktv.api.search.ItemRecord;
import net.ihago.ktv.api.search.RepoGetRequest;
import net.ihago.ktv.api.search.RepoGetResponse;
import net.ihago.ktv.api.search.Song;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class MtvMusiclPresenter extends BasePresenter<h> {

    @NotNull
    public static final a j = null;

    @NotNull
    private com.yy.appbase.safelivedata.a<c> a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<MusicInfo> b;

    @NotNull
    private final com.yy.appbase.safelivedata.a<String> c;

    @NotNull
    private com.yy.appbase.safelivedata.a<List<b>> d;

    @NotNull
    private final ArrayList<downloader.c> f;

    @Nullable
    private MusicInfo g;

    @Nullable
    private com.yy.hiyo.record.common.mtv.musiclib.data.a h;

    @NotNull
    private final j i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @NotNull
        private String a;
        private long b;
        private long c;
        private boolean d;
        private boolean e;

        public b() {
            this.a = "";
            this.b = -1;
        }

        @NotNull
        public final b a() {
            b r0 = new b();
            r0.d = this.d;
            r0.e = this.e;
            r0.c = this.c;
            r0.b = this.b;
            r0.a = this.a;
            return r0;
        }

        public final long b() {
            return this.c;
        }

        public final boolean c() {
            return this.e;
        }

        @NotNull
        public final String d() {
            return this.a;
        }

        public final boolean e() {
            return this.d;
        }

        public final long f() {
            return this.b;
        }

        public final void g(long r1) {
            this.c = r1;
        }

        public final void h(boolean r1) {
            this.e = r1;
        }

        public final void i(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }

        public final void j(boolean r1) {
            this.d = r1;
        }

        public final void k(long r1) {
            this.b = r1;
        }
    }

    public static final class c {
        private boolean a;

        @Nullable
        private List<MusicInfo> b;
        private boolean c;
        private boolean d;
        private long e;

        @NotNull
        private String f;

        public c() {
            this.a = true;
            this.d = true;
            this.f = "";
        }

        public final boolean a() {
            return this.c;
        }

        public final boolean b() {
            return this.d;
        }

        @Nullable
        public final List<MusicInfo> c() {
            return this.b;
        }

        public final long d() {
            return this.e;
        }

        public final boolean e() {
            return this.a;
        }

        public final void f(boolean r1) {
            this.c = r1;
        }

        public final void g(boolean r1) {
            this.d = r1;
        }

        public final void h(@Nullable List<MusicInfo> r1) {
            this.b = r1;
        }

        public final void i(long r1) {
            this.e = r1;
        }

        public final void j(boolean r1) {
            this.a = r1;
        }

        public final void k(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.f = r2;
        }
    }

    public static final class d extends k<PullPostingToolMTVMusicListRes> {
        final /* synthetic */ String g;
        final /* synthetic */ MtvMusiclPresenter h;
        final /* synthetic */ long i;

        d(String r1, MtvMusiclPresenter r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super("PullMtvMusicListRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PullPostingToolMTVMusicListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r7, int r8) {
            super.u(r7, r8);
            boolean r9 = false;
            m.l("MtvMusiclPresenter", "PullMtvMusicListRes onError=" + r7 + ", code=" + r8, new Object[0]);
            MtvMusiclPresenter r10 = this.h;
            String r0 = this.g;
            if (this.i != 0) goto L5;
            r9 = true;
        L5:
            r10.uf(r0, null, r9);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PullPostingToolMTVMusicListRes) r1, r2, r4);
        }

        public void x(@NotNull PullPostingToolMTVMusicListRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            boolean r0 = false;
            m.l("MtvMusiclPresenter", "PullMtvMusicListRes onResponse code=" + r8 + " type=" + this.g, new Object[0]);
            if (q(r8) == false) goto L8;
            MtvMusiclPresenter r9 = this.h;
            String r11 = this.g;
            if (this.i != 0) goto L7;
            r0 = true;
        L7:
            r9.uf(r11, r7, r0);
            return;
        L8:
            MtvMusiclPresenter r12 = this.h;
            String r13 = this.g;
            if (this.i != 0) goto L11;
            r0 = true;
        L11:
            r12.uf(r13, null, r0);
        }
    }

    public static final class e extends k<RepoGetResponse> {
        final /* synthetic */ String g;
        final /* synthetic */ MtvMusiclPresenter h;

        e(String r1, MtvMusiclPresenter r2) {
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
            MtvMusiclPresenter.cf(this.h, null);
            m.l("MtvMusiclPresenter", "RepoGetSongResponse onError=" + r3 + ", code=" + r4, new Object[0]);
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
            m.l("MtvMusiclPresenter", "message " + r4, new Object[0]);
            MtvMusiclPresenter.cf(this.h, r4);
        }

        public void y(@NotNull RepoGetResponse r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            m.l("MtvMusiclPresenter", "RepoGetSongResponse onResponse code=" + r4 + " songId=" + this.g, new Object[0]);
            if (q(r4) == false) goto L5;
            MtvMusiclPresenter.cf(this.h, r3);
            return;
        L5:
            MtvMusiclPresenter.cf(this.h, null);
        }
    }

    static {
        j = new a(null);
    }

    public MtvMusiclPresenter() {
        this.a = new com.yy.appbase.safelivedata.a();
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = new com.yy.appbase.safelivedata.a();
        this.d = new com.yy.appbase.safelivedata.a();
        this.f = new ArrayList();
        this.d.q(new ArrayList());
        com.yy.hiyo.record.common.mtv.musiclib.data.c r0 = new com.yy.hiyo.record.common.mtv.musiclib.data.c();
        r0.y();
        this.h = r0;
        this.i = kotlin.k.b(new MtvMusiclPresenter$mDownloadCallBack$2(this));
    }

    public static /* synthetic */ void Xe(String r0, MusicInfo r1, MtvMusiclPresenter r2) {
        gf(r0, r1, r2);
    }

    public static /* synthetic */ void Ye() {
        ef();
    }

    public static /* synthetic */ void Ze(String r0, String r1, MusicInfo r2, MtvMusiclPresenter r3) {
        hf(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void af(MtvMusiclPresenter r0, String r1) {
        r0.df(r1);
    }

    public static final /* synthetic */ void bf(MtvMusiclPresenter r0, MusicInfo r1) {
        r0.ff(r1);
    }

    public static final /* synthetic */ void cf(MtvMusiclPresenter r0, RepoGetResponse r1) {
        r0.tf(r1);
    }

    private final void df(String r6) {
        List<b> r7 = this.d.f();
        Intrinsics.e(r7);
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        b r0 = (b) r8.next();
        r0.j(false);
        r0.h(true);
        goto L4
    L6:
        com.yy.appbase.safelivedata.a<List<b>> r9 = this.d;
        r9.n(r9.f());
        m.l("MtvMusiclPresenter", "DOWNERROR", new Object[0]);
        m794if();
        u.W(new com.yy.hiyo.record.common.mtv.presenter.a());
        com.yy.hiyo.videorecord.utils.a.a.c(j0.k(new Pair[]{o.a("function_id", "MTV_song_loading_end"), o.a("loading_status", "0")}));
    }

    private static final void ef() {
        ToastUtils.q(g.b, x0.k(R.string.record_mtv_loading_load_fail), 0);
    }

    private final void ff(final MusicInfo r4) {
        final String r0 = r4.getDownloadLocalUrl();
        final String r1 = r4.getDownloadLocalLyricUrl();
        if (r.e(r4.getLyricUrl()) == false) goto L5;
        u.q(new com.yy.hiyo.record.common.mtv.presenter.b(r0, r4, this));
        return;
    L5:
        u.q(new com.yy.hiyo.record.common.mtv.presenter.c(r0, r1, r4, this));
    }

    private static final void gf(String r3, MusicInfo r4, MtvMusiclPresenter r5) {
        Intrinsics.checkNotNullParameter(r3, "$songSavePath");
        Intrinsics.checkNotNullParameter(r4, "$song");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (w1.j0(r3) == false) goto L14;
        r4.setLocalPath(r3);
        r4.setLocalLyric("");
        List<b> r6 = r5.d.f();
        Intrinsics.e(r6);
        Iterator<T> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        b r0 = (b) r7.next();
        r0.j(true);
        r0.h(false);
        goto L6
    L8:
        com.yy.appbase.safelivedata.a<List<b>> r8 = r5.d;
        r8.n(r8.f());
        r5.b.n(r4);
        com.yy.hiyo.record.common.mtv.musiclib.data.a r9 = r5.h;
        if (r9 == null) goto L11;
        r9.a(r4.getSongId());
    L11:
        com.yy.hiyo.videorecord.utils.a.a.c(j0.k(new Pair[]{o.a("function_id", "MTV_song_loading_end"), o.a("loading_status", "1")}));
        return;
    }

    private static final void hf(String r2, String r3, MusicInfo r4, MtvMusiclPresenter r5) {
        Intrinsics.checkNotNullParameter(r2, "$songSavePath");
        Intrinsics.checkNotNullParameter(r3, "$lyriSavePath");
        Intrinsics.checkNotNullParameter(r4, "$song");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (w1.j0(r2) == true) goto L5;
        return;
    L5:
        if (w1.j0(r3) == false) goto L17;
        r4.setLocalPath(r2);
        r4.setLocalLyric(r3);
        List<b> r6 = r5.d.f();
        Intrinsics.e(r6);
        Iterator<T> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        b r8 = (b) r7.next();
        r8.j(true);
        r8.h(false);
        goto L8
    L10:
        com.yy.appbase.safelivedata.a<List<b>> r9 = r5.d;
        r9.n(r9.f());
        r5.sf(r4);
        r5.b.n(r4);
        com.yy.hiyo.record.common.mtv.musiclib.data.a r10 = r5.h;
        if (r10 == null) goto L13;
        r10.a(r4.getSongId());
    L13:
        com.yy.hiyo.videorecord.utils.a.a.c(j0.k(new Pair[]{o.a("function_id", "MTV_song_loading_end"), o.a("loading_status", "1")}));
        return;
    }

    private final void sf(MusicInfo r10) {
        long r1 = System.currentTimeMillis();
        MediaMetadataRetriever r3 = new MediaMetadataRetriever();
        r3.setDataSource(r10.getLocalPath());     // Catch: Throwable -> L5 Exception -> L7
        String r5 = r3.extractMetadata(9);     // Catch: Throwable -> L5 Exception -> L7
        m.l("MtvMusiclPresenter", "calcMusicDuring During=" + r5 + " Spend " + (System.currentTimeMillis() - r1), new Object[0]);     // Catch: Throwable -> L5 Exception -> L7
        Intrinsics.e(r5);     // Catch: Throwable -> L5 Exception -> L7
        r10.setDurationInSec(Long.parseLong(r5) / ((long) 1000));     // Catch: Throwable -> L5 Exception -> L7
    L9:
        r3.release();
        return;
    L7:
        e = move-exception;
        m.d("MtvMusiclPresenter", "initMusicUI error=" + e, new Object[0]);     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        r3.release();
        throw th;
    }

    private final void tf(RepoGetResponse r6) {
        StringBuilder r1 = new StringBuilder();
        r1.append("musicResultProcess ");
        if (r6 != null) goto L5;
        boolean r3 = true;
    L6:
        r1.append(r3);
        m.l("MtvMusiclPresenter", r1.toString(), new Object[0]);
        if (r6 == null) goto L11;
        ItemRecord r7 = r6.item;
        if (r7 == null) goto L11;
        Song r8 = r7.song;
    L13:
        if (r8 != null) goto L15;
    L14:
        ToastUtils.q(g.b, x0.k(R.string.record_mtv_loading_load_fail), 0);
        ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).lf();
        return;
    L15:
        MusicInfo r9 = MusicInfo.Companion.a(r8);
        if (r9.hasAudioUrl() == false) goto L14;
        xf(r9);
        return;
    L11:
        r8 = null;
        goto L13
    L5:
        r3 = false;
        goto L6
    }

    private final List<MusicInfo> wf(List<ItemRecord> r5) {
        ArrayList r0 = new ArrayList();
        StringBuilder r1 = new StringBuilder();
        r1.append("size== ");
        if (r5 == null) goto L5;
        Integer r2 = Integer.valueOf(r5.size());
    L6:
        r1.append(r2);
        m.b("MtvMusiclPresenter", r1.toString(), new Object[0]);
        if (r5 == null) goto L12;
        Iterator<T> r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L12;
        Song r3 = ((ItemRecord) r6.next()).song;
        MusicInfo.a r4 = MusicInfo.Companion;
        Intrinsics.checkNotNullExpressionValue(r3, "song");
        r0.add(r4.a(r3));
    L12:
        return r0;
    L5:
        r2 = null;
        goto L6
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m794if() {
        if (this.f.size() <= 0) goto L16;
        Iterator<T> r0 = this.f.iterator();     // Catch: Exception -> L10
    L6:
        if (r0.hasNext() == false) goto L8;
        ((downloader.c) r0.next()).a();     // Catch: Exception -> L10
        goto L6
    L8:
        this.f.clear();     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<MusicInfo> jf() {
        return this.b;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<String> kf() {
        return this.c;
    }

    @NotNull
    public final downloader.e lf() {
        return (downloader.e) this.i.getValue();
    }

    @NotNull
    public final ArrayList<downloader.c> mf() {
        return this.f;
    }

    @Nullable
    public final com.yy.hiyo.record.common.mtv.musiclib.data.a nf() {
        return this.h;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.g = null;
        com.yy.hiyo.record.common.mtv.musiclib.data.a r1 = this.h;
        if (r1 == null) goto L5;
        r1.onDestroy();
    L5:
        this.h = null;
    }

    @Nullable
    public final MusicInfo pf() {
        return this.g;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<c> qf() {
        return this.a;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<List<b>> rf() {
        return this.d;
    }

    public final void uf(@NotNull String r8, @Nullable PullPostingToolMTVMusicListRes r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r8, "typeId");
        c r0 = new c();
        boolean r1 = false;
        if (r9 == null) goto L17;
        r0.j(true);
        r0.k(r8);
        r0.f(r10);
        r0.h(wf(r9.songs));
        List<MusicInfo> r11 = r0.c();
        if (r11 != null) goto L7;
    L10:
        boolean r12 = true;
    L11:
        if (r12 == false) goto L13;
        r0.g(false);
    L18:
        this.a.n(r0);
        return;
    L13:
        Long r13 = r9.page.offset;
        Intrinsics.checkNotNullExpressionValue(r13, "message.page.offset");
        long r3 = r13.longValue();
        Long r14 = r9.page.total;
        Intrinsics.checkNotNullExpressionValue(r14, "message.page.total");
        if (r3 >= r14.longValue()) goto L16;
        r1 = true;
    L16:
        r0.g(r1);
        Long r15 = r9.page.offset;
        Intrinsics.checkNotNullExpressionValue(r15, "message.page.offset");
        r0.i(r15.longValue());
        goto L18
    L7:
        if (r11.isEmpty() == true) goto L10;
        r12 = false;
        goto L11
    L17:
        r0.j(false);
        r0.k(r8);
        r0.f(r10);
        goto L18
    }

    public final void vf(@NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "typeId");
        PullPostingToolMTVMusicListReq r0 = new PullPostingToolMTVMusicListReq.Builder().music_type(r5).page(new Page.Builder().offset(Long.valueOf(r6)).limit(10L).snap(0L).build()).build();
        com.yy.hiyo.proto.r.o().H(r0, new d(r5, this, r6));
    }

    public final void xf(@NotNull MusicInfo r12) {
        Intrinsics.checkNotNullParameter(r12, "song");
        String r1 = r12.getDownloadLocalUrl();
        String r2 = r12.getDownloadLocalLyricUrl();
        boolean r3 = !r.e(r12.getLyricUrl());
        if (w1.j0(r1) == false) goto L19;
        if (r3 == false) goto L6;
        boolean r5 = w1.j0(r2);
    L7:
        if (r5 == false) goto L19;
        r12.setLocalPath(r1);
        if (r3 == true) goto L12;
        r2 = "";
    L12:
        r12.setLocalLyric(r2);
        ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).m798if();
        sf(r12);
        this.c.n(r12.getSongName());
        this.b.n(r12);
        com.yy.hiyo.record.common.mtv.musiclib.data.a r0 = this.h;
        if (r0 == null) goto L15;
        r0.c(r12, true);
    L15:
        com.yy.hiyo.record.common.mtv.musiclib.data.a r4 = this.h;
        if (r4 == null) goto L33;
        r4.a(r12.getSongId());
        return;
    L33:
        return;
    L6:
        r5 = true;
    L19:
        if (r.e(r12.getAudioUrl()) == false) goto L24;
        this.f.clear();
        ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).lf();
        if (l.E() == false) goto L32;
        ToastUtils.q(g.b, "下载地址为空", 0);
        return;
    L32:
        return;
    L24:
        com.yy.hiyo.record.common.mtv.musiclib.data.a r6 = this.h;
        if (r6 == null) goto L27;
        r6.c(r12, true);
    L27:
        ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).kf();
        this.c.n(r12.getSongName());
        List<b> r7 = this.d.f();
        Intrinsics.e(r7);
        r7.clear();
        this.g = r12;
        this.f.clear();
        com.yy.hiyo.videorecord.utils.a.a.f("MTV_song_loading_begin");
        downloader.c r8 = new downloader.c.a(r12.getAudioUrl(), r1).a();
        Intrinsics.checkNotNullExpressionValue(r8, "Builder(\n               …ath\n            ).build()");
        r8.j(lf());
        this.f.add(r8);
        List<b> r9 = this.d.f();
        Intrinsics.e(r9);
        b r10 = new b();
        String r11 = r12.getAudioUrl();
        Intrinsics.e(r11);
        r10.i(r11);
        r10.j(false);
        r10.h(false);
        r10.g(0);
        r10.k(1000);
        r9.add(r10);
        r8.k();
        if (r3 == false) goto L30;
        downloader.c r13 = new downloader.c.a(r12.getLyricUrl(), r2).a();
        Intrinsics.checkNotNullExpressionValue(r13, "Builder(\n               …                ).build()");
        r13.j(lf());
        List<b> r14 = this.d.f();
        Intrinsics.e(r14);
        b r15 = new b();
        String r16 = r12.getLyricUrl();
        Intrinsics.e(r16);
        r15.i(r16);
        r15.j(false);
        r15.h(false);
        r15.g(0);
        r15.k(1000);
        r14.add(r15);
        this.f.add(r13);
        r13.k();
    L30:
        com.yy.appbase.safelivedata.a<List<b>> r17 = this.d;
        r17.n(r17.f());
    }

    public final void yf(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "songId");
        RepoGetRequest r0 = new RepoGetRequest.Builder().song_id(r4).build();
        com.yy.hiyo.proto.r.o().M(r0, new e(r4, this));
    }

    public final void zf(@NotNull MusicInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "musicInfo");
        ((RecordPagePresenter) getMvpContext().getPresenter(RecordPagePresenter.class)).m798if();
        sf(r3);
        this.c.n(r3.getSongName());
        this.b.n(r3);
    }
}
