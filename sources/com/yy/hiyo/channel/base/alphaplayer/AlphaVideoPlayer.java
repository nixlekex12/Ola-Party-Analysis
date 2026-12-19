package com.yy.hiyo.channel.base.alphaplayer;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.resource.file.LoadStatus;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.dres.ResDownloadUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.b1;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.framework.core.ui.x;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.video.base.player.PlayState;
import com.yy.hiyo.video.base.player.VideoPlayerParam;
import com.yy.hiyo.video.base.player.g;
import com.yy.hiyo.videorecord.s;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class AlphaVideoPlayer implements com.yy.hiyo.video.base.player.b {

    @NotNull
    public static final a i = null;
    private static volatile int j;

    @Nullable
    private final String a;

    @Nullable
    private com.yy.hiyo.video.base.player.b b;
    private boolean c;
    private boolean d;
    private boolean e;
    private int f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_ALPHA_VIDEO_CONFIG);
            if ((r0 instanceof b1) == false) goto L5;
            b1 r1 = (b1) r0;
        L6:
            if (r1 != null) goto L10;
            return true;
        L10:
            return r1.isEnable();
        L5:
            r1 = null;
            goto L6
        }

        @JvmStatic
        public final void b() {
            d1.t("key_alpha_video_count");
            AlphaVideoPlayer.s(0);
        }
    }

    @SourceDebugExtension
    public final class b implements com.yy.hiyo.video.base.player.a {

        @NotNull
        private final com.yy.hiyo.video.base.player.a a;

        @NotNull
        private final String b;
        final /* synthetic */ AlphaVideoPlayer c;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ AlphaVideoPlayer a;
            final /* synthetic */ b b;

            public a(AlphaVideoPlayer r1, b r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AlphaVideoPlayer.h(this.a, this.b.k());     // Catch: Exception -> L4
                return;
            L4:
                e = move-exception;
                m.c("AlphaVideoPlayer", "onPlayComplete", e, new Object[0]);
            }
        }

        public b(@NotNull AlphaVideoPlayer r2, @NotNull com.yy.hiyo.video.base.player.a r3, String r4) {
            Intrinsics.checkNotNullParameter(r3, "listener");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
            this.c = r2;
            this.a = r3;
            this.b = r4;
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void a(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, long r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.a.a(r2, r3, r4);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void b(@NotNull com.yy.hiyo.video.base.player.b r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.a.b(r2, r3);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void c(@NotNull com.yy.hiyo.video.base.player.b r5) {
            Intrinsics.checkNotNullParameter(r5, "player");
            this.a.c(r5);
            if (h.P(this.b, "http", false, 2, null) == false) goto L14;
            AlphaVideoPlayer r6 = this.c;
            if (u.O() == false) goto L12;
            u.S(new a(r6, this));
            return;
        L12:
            AlphaVideoPlayer.h(r6, k());     // Catch: Exception -> L9
            return;
        L9:
            e = move-exception;
            m.c("AlphaVideoPlayer", "onPlayComplete", e, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void d(@NotNull com.yy.hiyo.video.base.player.b r2) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.a.d(r2);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void e(@NotNull com.yy.hiyo.video.base.player.b r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.a.e(r2, r3);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void f(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.a.f(r2, r3, r4);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void g(@NotNull com.yy.hiyo.video.base.player.b r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.a.g(r2, r3);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void h(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.a.h(r2, r3, r4, r5);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void i(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.a.i(r2, r3, r4);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void j(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.a.j(r2, r3, r4);
        }

        @NotNull
        public final String k() {
            return this.b;
        }
    }

    private final class c implements com.yy.hiyo.video.base.player.a {

        @NotNull
        private final String a;

        @NotNull
        private final com.yy.hiyo.video.base.player.a b;
        final /* synthetic */ AlphaVideoPlayer c;

        public c(@NotNull AlphaVideoPlayer r2, @NotNull String r3, com.yy.hiyo.video.base.player.a r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r4, "listener");
            this.c = r2;
            this.a = r3;
            this.b = r4;
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void a(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, long r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.b.a(r2, r3, r4);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void b(@NotNull com.yy.hiyo.video.base.player.b r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.b.b(r2, r3);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void c(@NotNull com.yy.hiyo.video.base.player.b r2) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.b.c(r2);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void d(@NotNull com.yy.hiyo.video.base.player.b r2) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.b.d(r2);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void e(@NotNull com.yy.hiyo.video.base.player.b r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.b.e(r2, r3);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void f(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.b.f(r2, r3, r4);
            AlphaVideoPlayer.o(this.c, this.a);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void g(@NotNull com.yy.hiyo.video.base.player.b r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.b.g(r2, r3);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void h(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.b.h(r2, r3, r4, r5);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void i(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.b.i(r2, r3, r4);
        }

        @Override // com.yy.hiyo.video.base.player.a
        public void j(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.b.j(r2, r3, r4);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ AlphaVideoPlayer a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ boolean c;
        final /* synthetic */ com.yy.hiyo.video.base.player.a d;
        final /* synthetic */ String f;
        final /* synthetic */ long g;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ AlphaVideoPlayer a;
            final /* synthetic */ String b;
            final /* synthetic */ long c;
            final /* synthetic */ int d;
            final /* synthetic */ String f;

            public a(AlphaVideoPlayer r1, String r2, long r3, int r5, String r6) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r5;
                this.f = r6;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AlphaVideoPlayer.p(this.a, this.b, System.currentTimeMillis() - this.c, this.d, this.f);
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ AlphaVideoPlayer b;
            final /* synthetic */ String c;
            final /* synthetic */ long d;

            public b(String r1, AlphaVideoPlayer r2, String r3, long r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                long r6 = w1.R(new File(this.a));
                AlphaVideoPlayer.q(this.b, this.c, System.currentTimeMillis() - this.d, r6);
            }
        }

        @SourceDebugExtension
        public static final class c implements Runnable {
            final /* synthetic */ AlphaVideoPlayer a;
            final /* synthetic */ String b;
            final /* synthetic */ long c;

            public c(AlphaVideoPlayer r1, String r2, long r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AlphaVideoPlayer.p(this.a, this.b, System.currentTimeMillis() - this.c, -1, "success but path is empty");
            }
        }

        d(AlphaVideoPlayer r1, ViewGroup r2, boolean r3, com.yy.hiyo.video.base.player.a r4, String r5, long r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r11, @Nullable String r12, @NotNull Object... r13) {
            Intrinsics.checkNotNullParameter(r13, "ext");
            m.d("AlphaVideoPlayer", "fetchFile onFail errCode: %d, msg: %s", new Object[]{Integer.valueOf(r11), r12});
            AlphaVideoPlayer r0 = this.a;
            com.yy.hiyo.video.base.player.a r1 = this.d;
            if (r1 != null) goto L5;
            r1 = new g();
        L5:
            AlphaVideoPlayer.n(this.a, this.b, this.f, VideoPlayerParam.c.a.c(), this.c, new b(r0, r1, this.f));
            AlphaVideoPlayer r2 = this.a;
            String r3 = this.f;
            long r5 = this.g;
            if (u.O() == false) goto L8;
            u.S(new a(r2, r3, r5, r11, r12));
            return;
        L8:
            AlphaVideoPlayer.p(r2, r3, System.currentTimeMillis() - r5, r11, r12);
        }

        public void a(@Nullable String r14, @NotNull Object... r15) {
            Intrinsics.checkNotNullParameter(r15, "ext");
            if (CommonExtensionsKt.k(r14) == false) goto L8;
            AlphaVideoPlayer r0 = this.a;
            ViewGroup r1 = this.b;
            Intrinsics.e(r14);
            AlphaVideoPlayer.n(r0, r1, r14, VideoPlayerParam.c.a.a(), this.c, this.d);
            AlphaVideoPlayer r16 = this.a;
            String r2 = this.f;
            long r10 = this.g;
            if (u.O() == false) goto L7;
            u.S(new b(r14, r16, r2, r10));
            return;
        L7:
            long r3 = w1.R(new File(r14));
            AlphaVideoPlayer.q(r16, r2, System.currentTimeMillis() - r10, r3);
            return;
        L8:
            m.d("AlphaVideoPlayer", "fetchFile onSuccess but data is empty", new Object[0]);
            AlphaVideoPlayer r17 = this.a;
            com.yy.hiyo.video.base.player.a r18 = this.d;
            if (r18 != null) goto L11;
            r18 = new g();
        L11:
            b r6 = new b(r17, r18, this.f);
            AlphaVideoPlayer.n(this.a, this.b, this.f, VideoPlayerParam.c.a.c(), this.c, r6);
            AlphaVideoPlayer r7 = this.a;
            String r8 = this.f;
            long r19 = this.g;
            if (u.O() == false) goto L14;
            u.S(new c(r7, r8, r19));
            return;
        L14:
            AlphaVideoPlayer.p(r7, r8, System.currentTimeMillis() - r19, -1, "success but path is empty");
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ AlphaVideoPlayer a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ String c;
        final /* synthetic */ boolean d;
        final /* synthetic */ com.yy.hiyo.video.base.player.a f;

        public e(AlphaVideoPlayer r1, ViewGroup r2, String r3, boolean r4, com.yy.hiyo.video.base.player.a r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AlphaVideoPlayer.m(this.a, this.b, this.c, this.d, this.f);
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ String a;

        public f(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (com.yy.base.utils.g.e() == false) goto L5;
            m.l("AlphaVideoPlayer", "removeBadFileCache file isExit: " + new File(this.a).exists() + ", path: " + this.a, new Object[0]);
        L5:
            m.l("AlphaVideoPlayer", "removeBadFileCache delete file result: " + w1.C(new File(this.a)), new Object[0]);
        }
    }

    static {
        i = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AlphaVideoPlayer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public AlphaVideoPlayer(@Nullable String r1) {
        this.a = r1;
        this.e = true;
        this.f = com.yy.hiyo.video.base.player.f.b.a.a();
        this.g = k.b(AlphaVideoPlayer$defaultCacheDir$2.INSTANCE);
        this.h = k.b(new AlphaVideoPlayer$download$2(this));
    }

    public /* synthetic */ AlphaVideoPlayer(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        this(r1);
    }

    private final void B(final Context r8, final Function1<? super Integer, Unit> r9) {
        int r2 = d1.l("key_alpha_video_sample_filter", -1);
        boolean r4 = false;
        m.l("AlphaVideoPlayer", "getSampleFilter history value = " + r2, new Object[0]);
        if (r2 == (-1)) goto L6;
        r9.invoke(Integer.valueOf(r2));
        return;
    L6:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_ALPHA_VIDEO_CONFIG);
        final List<b1.c> r3 = null;
        if ((r1 instanceof b1) == false) goto L9;
        b1 r5 = (b1) r1;
    L10:
        if (r5 == null) goto L12;
        r3 = r5.a();
    L12:
        if (r3 != null) goto L14;
    L15:
        r4 = true;
    L16:
        if (r4 == false) goto L19;
        VideoPlayerParam.b.a r10 = VideoPlayerParam.b.a;
        d1.w("key_alpha_video_sample_filter", r10.c());
        r9.invoke(Integer.valueOf(r10.c()));
        return;
    L19:
        com.yy.weight.extensions.k.w(this, new AlphaVideoPlayer$getSamplerFilter$1(this, r8, r3, r9));
        return;
    L14:
        if (r3.isEmpty() == false) goto L16;
    L9:
        r5 = null;
        goto L10
    }

    private final void C(Context r4, final List<b1.c> r5, final Function1<? super Integer, Unit> r6) {
        final Ref$IntRef r0 = new Ref$IntRef();
        r0.element = VideoPlayerParam.b.a.c();
        x.a.b(r4, new AlphaVideoPlayer$getSamplerFilterFromConfig$1(r5, r6, r0));
    }

    @JvmStatic
    public static final boolean F() {
        return i.a();
    }

    private final void H(ViewGroup r10, String r11, boolean r12, com.yy.hiyo.video.base.player.a r13) {
        String r3 = z().y(r11);
        if (CommonExtensionsKt.k(r3) == false) goto L5;
        long r7 = System.currentTimeMillis();
        Intrinsics.e(r3);
        I(r10, r3, VideoPlayerParam.c.a.a(), r12, r13);
        com.yy.appbase.resource.file.f.b("video", System.currentTimeMillis() - r7, LoadStatus.HAVE_CACHE, null, 8, null);
        return;
    L5:
        v(r10, r11, r12, r13);
    }

    private final void I(final ViewGroup r11, final String r12, int r13, final boolean r14, final com.yy.hiyo.video.base.player.a r15) {
        if (com.yy.base.utils.g.e() == true) goto L5;
    L7:
        final VideoPlayerParam r4 = new VideoPlayerParam(r12, r13);
        Context r16 = r11.getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "container.context");
        B(r16, new AlphaVideoPlayer$playVideo$1(r4, this, r14, r11, r12, r15));
        return;
    L5:
        if (h.P(r12, "http", false, 2, null) == true) goto L7;
        m.l("AlphaVideoPlayer", "playVideo file isExit: " + new File(r12).exists() + ", path: " + r12, new Object[0]);
        goto L7
    }

    private final void J(String r5) {
        if (h.P(r5, "http", false, 2, null) == true) goto L12;
        m.d("AlphaVideoPlayer", "removeBadFileCache maybe file bad delete cache file " + r5, new Object[0]);
        if (u.O() == false) goto L8;
        u.S(new f(r5));
        return;
    L8:
        if (com.yy.base.utils.g.e() == false) goto L10;
        m.l("AlphaVideoPlayer", "removeBadFileCache file isExit: " + new File(r5).exists() + ", path: " + r5, new Object[0]);
    L10:
        m.l("AlphaVideoPlayer", "removeBadFileCache delete file result: " + w1.C(new File(r5)), new Object[0]);
        return;
    }

    private final void K(String r4, long r5, int r7, String r8) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "alpha_video");
        r0.h("sfield", "fail");
        r0.h("sfieldtwo", r4);
        r0.h("sfieldthree", String.valueOf(r5));
        r0.f("ifieldfive", r7);
        r0.h("sfieldfive", r8);
        i.M(r0);
    }

    private final void L(String r4, long r5, long r7) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "alpha_video");
        r0.h("sfield", "success");
        r0.h("sfieldtwo", r4);
        r0.h("sfieldthree", String.valueOf(r5));
        r0.h("sfieldfour", com.yy.hiyo.channel.base.alphaplayer.b.a(r7));
        i.M(r0);
        com.yy.appbase.resource.file.f.a("video", r5, LoadStatus.NO_CACHE, j0.j(new Pair[]{o.a(RemoteMessageConst.Notification.URL, r4), o.a("fileSize", com.yy.hiyo.channel.base.alphaplayer.b.a(r7))}));
    }

    @JvmStatic
    public static final void M() {
        i.b();
    }

    public static /* synthetic */ boolean g(String r0, File r1, String r2) {
        return u(r0, r1, r2);
    }

    public static final /* synthetic */ void h(AlphaVideoPlayer r0, String r1) {
        r0.t(r1);
    }

    public static final /* synthetic */ String i(AlphaVideoPlayer r0) {
        return r0.w();
    }

    public static final /* synthetic */ com.yy.hiyo.video.base.player.b j(AlphaVideoPlayer r0) {
        return r0.b;
    }

    public static final /* synthetic */ int k() {
        return j;
    }

    public static final /* synthetic */ void l(AlphaVideoPlayer r0, Context r1, List r2, Function1 r3) {
        r0.C(r1, r2, r3);
    }

    public static final /* synthetic */ void m(AlphaVideoPlayer r0, ViewGroup r1, String r2, boolean r3, com.yy.hiyo.video.base.player.a r4) {
        r0.H(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void n(AlphaVideoPlayer r0, ViewGroup r1, String r2, int r3, boolean r4, com.yy.hiyo.video.base.player.a r5) {
        r0.I(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void o(AlphaVideoPlayer r0, String r1) {
        r0.J(r1);
    }

    public static final /* synthetic */ void p(AlphaVideoPlayer r0, String r1, long r2, int r4, String r5) {
        r0.K(r1, r2, r4, r5);
    }

    public static final /* synthetic */ void q(AlphaVideoPlayer r0, String r1, long r2, long r4) {
        r0.L(r1, r2, r4);
    }

    public static final /* synthetic */ void r(AlphaVideoPlayer r0, com.yy.hiyo.video.base.player.b r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void s(int r0) {
        j = r0;
    }

    private final void t(String r8) {
        String r0 = ((s) ServiceManagerProxy.getService(s.class)).I9();
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L10:
        if (r3 == false) goto L13;
        m.d("AlphaVideoPlayer", "copyCacheFile videoDir is null or empty", new Object[0]);
        return;
    L13:
        final String r4 = n0.g(r8);
        File r5 = new File(r0);
        File[] r6 = null;
        if (r5.isDirectory() == true) goto L17;
        r5 = null;
    L17:
        if (r5 == null) goto L19;
        r6 = r5.listFiles(new com.yy.hiyo.channel.base.alphaplayer.a(r4));
    L19:
        if (r6 == null) goto L24;
        File r1 = r6[0];
        if (r1 == null) goto L25;
        w1.s(r1, w1.z(w() + File.separator + r4, false));
        m.l("AlphaVideoPlayer", "copyCacheFile success url: %s", new Object[]{r8});
        return;
    L25:
        return;
    L24:
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r3 = false;
        goto L10
    }

    private static final boolean u(String r0, File r1, String r2) {
        return p1.n(r2, r0);
    }

    private final void v(ViewGroup r11, String r12, boolean r13, com.yy.hiyo.video.base.player.a r14) {
        long r6 = System.currentTimeMillis();
        z().v(r12, new d(this, r11, r13, r14, r12, r6));
    }

    private final String w() {
        if (TextUtils.isEmpty(this.a) == true) goto L5;
        String r0 = this.a;
        Intrinsics.e(r0);
        return r0;
    L5:
        String r1 = x();
        Intrinsics.checkNotNullExpressionValue(r1, "{\n            defaultCacheDir\n        }");
        return r1;
    }

    private final String x() {
        return (String) this.g.getValue();
    }

    private final ResDownloadUtils z() {
        return (ResDownloadUtils) this.h.getValue();
    }

    public final boolean A() {
        return this.c;
    }

    public final boolean D() {
        return this.e;
    }

    public final boolean E() {
        return this.d;
    }

    public final void G(@NotNull ViewGroup r8, @NotNull String r9, boolean r10, @Nullable com.yy.hiyo.video.base.player.a r11) {
        Intrinsics.checkNotNullParameter(r8, "container");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.URL);
        if (u.O() == false) goto L5;
        u.S(new e(this, r8, r9, r10, r11));
        return;
    L5:
        m(this, r8, r9, r10, r11);
    }

    public final void N(int r1) {
        this.f = r1;
    }

    public final void O(boolean r1) {
        this.c = r1;
    }

    public final void P(boolean r1) {
        this.d = r1;
    }

    public final void Q(boolean r1) {
        this.e = r1;
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void a() {
        com.yy.hiyo.video.base.player.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void b() {
        com.yy.hiyo.video.base.player.b r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getState() != PlayState.PLAYING) goto L9;
        m.l("AlphaVideoPlayer", "pausePlay", new Object[0]);
        r0.b();
        return;
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void c() {
        com.yy.hiyo.video.base.player.b r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getState() != PlayState.PAUSE) goto L9;
        m.l("AlphaVideoPlayer", "restartPlay", new Object[0]);
        r0.c();
        return;
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void d(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        com.yy.hiyo.video.base.player.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.d(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void destroy() {
        com.yy.hiyo.video.base.player.b r0 = this.b;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        j--;
        d1.w("key_alpha_video_count", j);
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void e(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.video.base.player.f r3, @Nullable com.yy.hiyo.video.base.player.a r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r3, "option");
        com.yy.hiyo.video.base.player.b r0 = this.b;
        if (r0 == null) goto L5;
        r0.e(r2, r3, r4);
    L5:
        j++;
        d1.w("key_alpha_video_count", j);
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void f(int r2) {
        com.yy.hiyo.video.base.player.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    @Override // com.yy.hiyo.video.base.player.b
    @NotNull
    public PlayState getState() {
        com.yy.hiyo.video.base.player.b r0 = this.b;
        if (r0 == null) goto L7;
        PlayState r1 = r0.getState();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return PlayState.NONE;
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void seekTo(long r2) {
        com.yy.hiyo.video.base.player.b r0 = this.b;
        if (r0 == null) goto L6;
        r0.seekTo(r2);
        return;
    }

    public final int y() {
        return this.f;
    }
}
