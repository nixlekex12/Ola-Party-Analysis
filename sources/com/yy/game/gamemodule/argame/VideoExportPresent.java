package com.yy.game.gamemodule.argame;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.w1;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.videorecord.bean.EffectConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoExportPresent {
    private final int a;

    @NotNull
    private final a b;

    @NotNull
    private final String c;

    @Nullable
    private com.yy.hiyo.videorecord.q d;

    @NotNull
    private final androidx.lifecycle.t<Integer> e;

    @NotNull
    private final androidx.lifecycle.t<Integer> f;

    @NotNull
    private final androidx.lifecycle.t<Integer> g;

    @NotNull
    private final androidx.lifecycle.t<String> h;
    private boolean i;

    @NotNull
    private final androidx.lifecycle.r<Integer> j;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface ExportStateDef {
    }

    public interface a {
        @Nullable
        androidx.lifecycle.n a();
    }

    public static final class b implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ VideoExportPresent a;
        final /* synthetic */ EffectConfig b;

        public static final class a implements com.yy.hiyo.sticker.b {
            final /* synthetic */ VideoExportPresent a;
            final /* synthetic */ String b;
            final /* synthetic */ EffectConfig c;

            /* JADX INFO: renamed from: com.yy.game.gamemodule.argame.VideoExportPresent$b$a$a, reason: collision with other inner class name */
            public static final class C0871a implements com.yy.hiyo.videorecord.t.b {
                final /* synthetic */ VideoExportPresent a;

                C0871a(VideoExportPresent r1) {
                    this.a = r1;
                }

                @Override // com.yy.hiyo.videorecord.t.b
                public void a(int r2) {
                    this.a.u().n(1);
                }

                @Override // com.yy.hiyo.videorecord.t.b
                public void onSuccess(int r2) {
                    this.a.u().n(0);
                }
            }

            a(VideoExportPresent r1, String r2, EffectConfig r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.hiyo.sticker.b
            public void a() {
                this.a.u().n(1);
                com.yy.base.logger.m.d(this.a.v(), "getPathByZip fail filePath" + this.b, new Object[0]);
            }

            @Override // com.yy.hiyo.sticker.b
            public void success(@Nullable String r4) {
                if (r4 != null) goto L6;
            L4:
                this.a.u().n(1);
                return;
            L6:
                if (w1.j0(r4) == false) goto L4;
                this.c.m(r4);
                UserInfoKS r5 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
                Intrinsics.checkNotNullExpressionValue(r5, "getService(\n            …nfo(AccountUtil.getUid())");
                this.c.q(String.valueOf(r5.vid));
                com.yy.hiyo.videorecord.q r6 = VideoExportPresent.f(this.a);
                if (r6 == null) goto L12;
                r6.b(this.c, new C0871a(this.a));
                return;
            }
        }

        b(VideoExportPresent r1, EffectConfig r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "filePath");
            com.yy.base.logger.m.l(this.a.v(), "onSucceed,[filePath:" + r5 + "] ", new Object[0]);
            ((com.yy.hiyo.sticker.a) ServiceManagerProxy.getService(com.yy.hiyo.sticker.a.class)).sb(r5, new a(this.a, r5, this.b));
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            this.a.u().n(1);
            com.yy.base.logger.m.l(this.a.v(), "download ar_slogan onFailed,[msg:" + r4 + "] ", new Object[0]);
        }
    }

    public static final class c implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ VideoExportPresent a;
        final /* synthetic */ String b;

        public static final class a implements com.yy.hiyo.videorecord.t.b {
            final /* synthetic */ VideoExportPresent a;

            a(VideoExportPresent r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.videorecord.t.b
            public void a(int r2) {
                this.a.p().n(1);
            }

            @Override // com.yy.hiyo.videorecord.t.b
            public void onSuccess(int r2) {
                this.a.p().n(0);
                VideoExportPresent r3 = this.a;
                VideoExportPresent.d(r3, r3.q());
            }
        }

        c(VideoExportPresent r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "filePath");
            com.yy.hiyo.videorecord.q r0 = VideoExportPresent.f(this.a);
            if (r0 == null) goto L6;
            r0.c(this.b, r5, new a(this.a));
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d(this.a.v(), "getResFilePath ar_bg_yellow fail msg" + r4, new Object[0]);
            this.a.p().n(1);
        }
    }

    public static final class d implements com.yy.hiyo.videorecord.f {
        final /* synthetic */ VideoExportPresent a;

        d(VideoExportPresent r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videorecord.f
        public void a(int r1, @Nullable String r2) {
            VideoExportPresent.g(this.a, false);
            this.a.s().n(-1);
        }

        @Override // com.yy.hiyo.videorecord.f
        public void b(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "path");
            com.yy.base.logger.m.l(this.a.v(), "path " + r5, new Object[0]);
            VideoExportPresent.g(this.a, false);
            this.a.s().n(0);
            this.a.r().n(r5);
        }

        @Override // com.yy.hiyo.videorecord.f
        public void onProgress(float r1) {
        }
    }

    public VideoExportPresent(int r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r2;
        this.b = r3;
        this.c = "VideoExportPresent";
        this.e = new androidx.lifecycle.t();
        this.f = new androidx.lifecycle.t();
        this.g = new androidx.lifecycle.t();
        this.h = new androidx.lifecycle.t();
        this.j = new androidx.lifecycle.r();
    }

    public static /* synthetic */ void a(Function1 r0, Object r1) {
        n(r0, r1);
    }

    public static /* synthetic */ void b(Function1 r0, Object r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void c(VideoExportPresent r0, Integer r1) {
        o(r0, r1);
    }

    public static final /* synthetic */ void d(VideoExportPresent r0, int r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ void e(VideoExportPresent r0) {
        r0.i();
    }

    public static final /* synthetic */ com.yy.hiyo.videorecord.q f(VideoExportPresent r0) {
        return r0.d;
    }

    public static final /* synthetic */ void g(VideoExportPresent r0, boolean r1) {
        r0.i = r1;
    }

    private final void h(int r4) {
        EffectConfig r0 = new EffectConfig();
        r0.n(2);
        DyResLoader.a.c(t(r4), new b(this, r0));
    }

    private final void i() {
        Integer r0 = this.e.f();
        if (r0 != null) goto L6;
    L13:
        Integer r1 = this.e.f();
        if (r1 != null) goto L17;
    L18:
        Integer r2 = this.f.f();
        if (r2 != null) goto L22;
        return;
    L22:
        if (r2.intValue() != 1) goto L25;
    L23:
        this.j.n(-1);
        return;
    L25:
        return;
    L17:
        if (r1.intValue() == 1) goto L23;
    L6:
        if (r0.intValue() != 0) goto L13;
        Integer r3 = this.f.f();
        if (r3 == null) goto L13;
        if (r3.intValue() != 0) goto L13;
        this.j.n(1);
        goto L13
    }

    private final void j(String r4) {
        com.yy.base.logger.m.l(this.c, "combineVideo path=" + r4, new Object[0]);
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.game.framework.f.a;
        Intrinsics.checkNotNullExpressionValue(r1, "ar_bg_yellow");
        r0.c(r1, new c(this, r4));
    }

    private static final void m(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void n(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void o(VideoExportPresent r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L11;
        if (r3.intValue() != 1) goto L11;
        com.yy.hiyo.videorecord.q r4 = r2.d;
        if (r4 == null) goto L17;
        r4.a();
        return;
    L17:
        return;
    L11:
        if (r3 != null) goto L14;
        return;
    L14:
        if (r3.intValue() != (-1)) goto L19;
        r2.i = false;
        return;
    }

    private final com.yy.hiyo.dyres.inner.d t(int r2) {
        if (r2 != 1) goto L5;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.game.a.e;
        String r0 = "{\n            DR.ar_slogan_dou\n        }";
    L6:
        Intrinsics.checkNotNullExpressionValue(r3, r0);
        return r3;
    L5:
        r3 = com.yy.game.a.d;
        r0 = "{\n            DR.ar_slogan\n        }";
        goto L6
    }

    public final void k() {
        com.yy.hiyo.videorecord.q r0 = this.d;
        if (r0 == null) goto L6;
        r0.destroy();
        this.d = null;
        return;
    }

    public final synchronized void l(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "origin");     // Catch: Throwable -> L20
        Intrinsics.checkNotNullParameter(r5, "comPath");     // Catch: Throwable -> L20
        Intrinsics.checkNotNullParameter(r6, "target");     // Catch: Throwable -> L20
        Intrinsics.checkNotNullParameter(r7, "bgMusic");     // Catch: Throwable -> L20
        if (this.i == false) goto L8;
        com.yy.base.logger.m.d(this.c, "exportVideoWithCombine, isExport" + this.i, new Object[0]);     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L8:
        com.yy.hiyo.videorecord.t r0 = ((com.yy.hiyo.videorecord.u) ServiceManagerProxy.c().U(com.yy.hiyo.videorecord.u.class)).Ar();     // Catch: Throwable -> L20
        com.yy.hiyo.videorecord.bean.b r2 = new com.yy.hiyo.videorecord.bean.b(r4, r6);     // Catch: Throwable -> L20
        r2.f(r7);     // Catch: Throwable -> L20
        this.d = r0.BF(r2, new d(this));     // Catch: Throwable -> L20
        if (r5.length() <= 0) goto L11;
        boolean r8 = true;
    L12:
        if (r8 == false) goto L14;
        j(r5);     // Catch: Throwable -> L20
    L15:
        this.i = true;     // Catch: Throwable -> L20
        androidx.lifecycle.r<Integer> r9 = this.j;     // Catch: Throwable -> L20
        androidx.lifecycle.t<Integer> r10 = this.e;     // Catch: Throwable -> L20
        final Function1<Integer, Unit> r11 = new VideoExportPresent$exportVideoWithCombine$2(this);     // Catch: Throwable -> L20
        r9.r(r10, new r(r11));     // Catch: Throwable -> L20
        androidx.lifecycle.r<Integer> r12 = this.j;     // Catch: Throwable -> L20
        androidx.lifecycle.t<Integer> r13 = this.f;     // Catch: Throwable -> L20
        final Function1<Integer, Unit> r14 = new VideoExportPresent$exportVideoWithCombine$3(this);     // Catch: Throwable -> L20
        r12.r(r13, new s(r14));     // Catch: Throwable -> L20
        androidx.lifecycle.n r15 = this.b.a();     // Catch: Throwable -> L20
        if (r15 == null) goto L18;
        this.j.j(r15, new t(this));     // Catch: Throwable -> L20
    L18:
        monitor-exit(this);
        return;
    L14:
        this.e.n(0);     // Catch: Throwable -> L20
        h(this.a);     // Catch: Throwable -> L20
        goto L15
    L11:
        r8 = false;
    L20:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final androidx.lifecycle.t<Integer> p() {
        return this.e;
    }

    public final int q() {
        return this.a;
    }

    @NotNull
    public final androidx.lifecycle.t<String> r() {
        return this.h;
    }

    @NotNull
    public final androidx.lifecycle.r<Integer> s() {
        return this.j;
    }

    @NotNull
    public final androidx.lifecycle.t<Integer> u() {
        return this.f;
    }

    @NotNull
    public final String v() {
        return this.c;
    }
}
