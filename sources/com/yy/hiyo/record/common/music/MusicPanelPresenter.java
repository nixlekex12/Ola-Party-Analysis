package com.yy.hiyo.record.common.music;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.record.data.MusicInfo;
import common.Page;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.MusicTypeInfo;
import net.ihago.bbs.srv.mgr.PullPostingToolMusicListOfGenresReq;
import net.ihago.bbs.srv.mgr.PullPostingToolMusicListOfGenresRes;
import net.ihago.bbs.srv.mgr.PullPostingToolMusicTypeReq;
import net.ihago.bbs.srv.mgr.PullPostingToolMusicTypeRes;
import net.ihago.ktv.api.search.ItemRecord;
import net.ihago.ktv.api.search.Song;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class MusicPanelPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> {

    @NotNull
    public static final a h = null;

    @NotNull
    private com.yy.appbase.safelivedata.a<List<MusicTypeInfo>> a;

    @NotNull
    private com.yy.appbase.safelivedata.a<Boolean> b;

    @NotNull
    private final com.yy.appbase.safelivedata.a<MusicInfo> c;

    @NotNull
    private final ArrayList<downloader.c> d;
    private final boolean f;

    @NotNull
    private final HashMap<String, com.yy.appbase.safelivedata.a<b>> g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {
        private boolean a;

        @Nullable
        private List<MusicInfo> b;
        private boolean c;
        private boolean d;
        private long e;

        @NotNull
        private String f;

        public b() {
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

        @NotNull
        public final String f() {
            return this.f;
        }

        public final void g(boolean r1) {
            this.c = r1;
        }

        public final void h(boolean r1) {
            this.d = r1;
        }

        public final void i(@Nullable List<MusicInfo> r1) {
            this.b = r1;
        }

        public final void j(long r1) {
            this.e = r1;
        }

        public final void k(boolean r1) {
            this.a = r1;
        }

        public final void l(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.f = r2;
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<PullPostingToolMusicListOfGenresRes> {
        final /* synthetic */ MusicPanelPresenter g;
        final /* synthetic */ String h;
        final /* synthetic */ long i;

        c(MusicPanelPresenter r1, String r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super("PullMusicListRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PullPostingToolMusicListOfGenresRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r7, int r8) {
            super.u(r7, r8);
            boolean r9 = false;
            com.yy.base.logger.m.l("MusicPanelPresenter", "requestMusicListByTypeFirstPage onError=" + r7 + ", code=" + r8, new Object[0]);
            MusicPanelPresenter r10 = this.g;
            String r0 = this.h;
            if (this.i != 0) goto L5;
            r9 = true;
        L5:
            r10.ef(r0, null, r9);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PullPostingToolMusicListOfGenresRes) r1, r2, r4);
        }

        public void x(@NotNull PullPostingToolMusicListOfGenresRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            boolean r0 = false;
            com.yy.base.logger.m.l("MusicPanelPresenter", "requestMusicListByTypeFirstPage onResponse code=" + r8, new Object[0]);
            if (q(r8) == false) goto L8;
            MusicPanelPresenter r9 = this.g;
            String r11 = this.h;
            if (this.i != 0) goto L7;
            r0 = true;
        L7:
            r9.ef(r11, r7, r0);
            return;
        L8:
            MusicPanelPresenter r12 = this.g;
            String r13 = this.h;
            if (this.i != 0) goto L11;
            r0 = true;
        L11:
            r12.ef(r13, null, r0);
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<PullPostingToolMusicTypeRes> {
        final /* synthetic */ MusicPanelPresenter g;

        d(MusicPanelPresenter r1) {
            this.g = r1;
            super("PullMusicTypeRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PullPostingToolMusicTypeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            MusicPanelPresenter.Xe(this.g, null);
            com.yy.base.logger.m.l("MusicPanelPresenter", "requestMusicType onError=" + r3 + ", code=" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PullPostingToolMusicTypeRes) r1, r2, r4);
        }

        public void x(@NotNull PullPostingToolMusicTypeRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            com.yy.base.logger.m.l("MusicPanelPresenter", "requestMusicType onResponse code=" + r4, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L5;
            MusicPanelPresenter.Xe(this.g, r3);
            return;
        L5:
            MusicPanelPresenter.Xe(this.g, null);
        }
    }

    public static final class e implements downloader.e {
        final /* synthetic */ MusicInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ MusicPanelPresenter c;

        e(MusicInfo r1, String r2, MusicPanelPresenter r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void g() {
            h();
        }

        private static final void h() {
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.record_download_music_fail), 0);
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(@NotNull downloader.c r3) {
            Intrinsics.checkNotNullParameter(r3, "downloader");
            com.yy.base.logger.m.l("MusicPanelPresenter", "DOWNLOAD START====", new Object[0]);
        }

        @Override // downloader.e
        public void c(@NotNull downloader.c r1, long r2, long r4) {
            Intrinsics.checkNotNullParameter(r1, "downloader");
        }

        @Override // downloader.e
        public void d(@NotNull downloader.c r1, int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r1, "downloader");
            Intrinsics.checkNotNullParameter(r3, "errorInfo");
            this.c.Ze().remove(r1);
            com.yy.base.logger.m.l("MusicPanelPresenter", "DOWNLOAD ERROR==== " + r3, new Object[0]);
            this.c.cf().n(Boolean.FALSE);
            com.yy.base.taskexecutor.u.W(new u());
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(@NotNull downloader.c r3) {
            Intrinsics.checkNotNullParameter(r3, "downloader");
            this.a.setLocalPath(this.b);
            this.c.Ze().remove(r3);
            this.c.cf().n(Boolean.FALSE);
            this.c.Ye().n(this.a);
            com.yy.base.logger.m.l("MusicPanelPresenter", "DOWNLOAD FINISH====", new Object[0]);
        }
    }

    static {
        h = new a(null);
    }

    public MusicPanelPresenter() {
        this.a = new com.yy.appbase.safelivedata.a();
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = new com.yy.appbase.safelivedata.a();
        this.d = new ArrayList();
        this.f = b0.a.p();
        this.g = new HashMap();
    }

    public static final /* synthetic */ void Xe(MusicPanelPresenter r0, PullPostingToolMusicTypeRes r1) {
        r0.m795if(r1);
    }

    private final List<MusicInfo> hf(List<ItemRecord> r5) {
        ArrayList r0 = new ArrayList();
        if (r5 == null) goto L8;
        Iterator<T> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        Song r1 = ((ItemRecord) r6.next()).song;
        MusicInfo.a r2 = MusicInfo.Companion;
        Intrinsics.checkNotNullExpressionValue(r1, "song");
        r0.add(r2.a(r1));
    L8:
        return r0;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m795if(PullPostingToolMusicTypeRes r5) {
        if (r5 != null) goto L4;
        this.a.n(kotlin.collections.r.m());
        return;
    L4:
        List<MusicTypeInfo> r0 = r5.music_type_info;
        Intrinsics.checkNotNullExpressionValue(r0, "list.music_type_info");
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        MusicTypeInfo r2 = (MusicTypeInfo) r1.next();
        HashMap<String, com.yy.appbase.safelivedata.a<b>> r3 = this.g;
        String r4 = r2.type;
        Intrinsics.checkNotNullExpressionValue(r4, "it.type");
        r3.put(r4, new com.yy.appbase.safelivedata.a());
        goto L6
    L8:
        this.a.n(r5.music_type_info);
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<MusicInfo> Ye() {
        return this.c;
    }

    @NotNull
    public final ArrayList<downloader.c> Ze() {
        return this.d;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<List<MusicTypeInfo>> af() {
        return this.a;
    }

    @NotNull
    public final HashMap<String, com.yy.appbase.safelivedata.a<b>> bf() {
        return this.g;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<Boolean> cf() {
        return this.b;
    }

    public final void df() {
        List<MusicTypeInfo> r0 = this.a.f();
        if (r0 == null) goto L8;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        MusicTypeInfo r2 = (MusicTypeInfo) r1.next();
        HashMap<String, com.yy.appbase.safelivedata.a<b>> r3 = this.g;
        String r4 = r2.type;
        Intrinsics.checkNotNullExpressionValue(r4, "it.type");
        r3.put(r4, new com.yy.appbase.safelivedata.a());
        goto L6
    L10:
        return;
    }

    public final void ef(@NotNull String r9, @Nullable PullPostingToolMusicListOfGenresRes r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r9, "typeId");
        b r0 = new b();
        boolean r1 = false;
        if (r10 == null) goto L17;
        r0.k(true);
        r0.l(r9);
        r0.g(r11);
        r0.i(hf(r10.songs));
        List<MusicInfo> r12 = r0.c();
        if (r12 != null) goto L7;
    L10:
        boolean r13 = true;
    L11:
        if (r13 == false) goto L13;
        r0.h(false);
    L19:
        if (this.g.containsKey(r9) == true) goto L21;
        this.g.put(r9, new com.yy.appbase.safelivedata.a());
    L21:
        com.yy.appbase.safelivedata.a<b> r14 = this.g.get(r9);
        if (r14 == null) goto L25;
        r14.n(r0);
        return;
    L25:
        return;
    L13:
        Long r15 = r10.page.offset;
        Intrinsics.checkNotNullExpressionValue(r15, "message.page.offset");
        long r4 = r15.longValue();
        Long r16 = r10.page.total;
        Intrinsics.checkNotNullExpressionValue(r16, "message.page.total");
        if (r4 >= r16.longValue()) goto L16;
        r1 = true;
    L16:
        r0.h(r1);
        Long r17 = r10.page.offset;
        Intrinsics.checkNotNullExpressionValue(r17, "message.page.offset");
        r0.j(r17.longValue());
        goto L19
    L7:
        if (r12.isEmpty() == true) goto L10;
        r13 = false;
        goto L11
    L17:
        r0.k(false);
        r0.l(r9);
        r0.g(r11);
        goto L19
    }

    public final void ff(@NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "typeId");
        PullPostingToolMusicListOfGenresReq r0 = new PullPostingToolMusicListOfGenresReq.Builder().music_type(r5).page(new Page.Builder().offset(Long.valueOf(r6)).limit(10L).snap(0L).build()).build();
        com.yy.hiyo.proto.r.o().H(r0, new c(this, r5, r6));
    }

    public final void gf() {
        PullPostingToolMusicTypeReq r0 = new PullPostingToolMusicTypeReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new d(this));
    }

    public final void jf(@NotNull MusicInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "song");
        String r0 = r4.getDownloadLocalUrl();
        if (w1.j0(r0) == false) goto L6;
        r4.setLocalPath(r0);
        this.b.n(Boolean.FALSE);
        this.c.q(r4);
        return;
    L6:
        if (com.yy.base.utils.r.e(r4.getAudioUrl()) == true) goto L8;
        this.b.n(Boolean.TRUE);
        downloader.c r1 = new downloader.c.a(r4.getAudioUrl(), r0).a();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder(song.audioUrl,\n …    songSavePath).build()");
        r1.j(new e(r4, r0, this));
        this.d.add(r1);
        r1.k();
        return;
    L8:
        if (com.yy.base.env.l.E() == false) goto L13;
        ToastUtils.q(com.yy.base.g.b, "下载地址为空", 0);
        return;
    }

    public final void kf(@NotNull MusicInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "musicInfo");
        r2.setGetFromOutside(true);
        this.c.n(r2);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
    }
}
