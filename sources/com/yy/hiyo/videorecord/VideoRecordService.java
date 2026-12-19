package com.yy.hiyo.videorecord;

import android.content.Context;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class VideoRecordService implements u {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final b d = null;

    @NotNull
    private static final c f = null;
    private final long a;
    private volatile boolean b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.ycloud.toolbox.log.a {
        public b() {
        }

        @Override // com.ycloud.toolbox.log.a
        public void debug(@Nullable String r1, @Nullable String r2) {
        }

        @Override // com.ycloud.toolbox.log.a
        public void error(@Nullable String r2, @Nullable String r3) {
            com.yy.base.logger.m.d(r2, r3, new Object[0]);
        }

        @Override // com.ycloud.toolbox.log.a
        public void info(@Nullable String r2, @Nullable String r3) {
            com.yy.base.logger.m.l(r2, r3, new Object[0]);
        }

        @Override // com.ycloud.toolbox.log.a
        public void warn(@Nullable String r2, @Nullable String r3) {
            com.yy.base.logger.m.w(r2, r3, new Object[0]);
        }
    }

    public static final class c implements com.ycloud.toolbox.log.a {
        public c() {
        }

        @Override // com.ycloud.toolbox.log.a
        public void debug(@Nullable String r1, @Nullable String r2) {
        }

        @Override // com.ycloud.toolbox.log.a
        public void error(@Nullable String r2, @Nullable String r3) {
            com.yy.base.logger.m.d(r2, r3, new Object[0]);
        }

        @Override // com.ycloud.toolbox.log.a
        public void info(@Nullable String r2, @Nullable String r3) {
            com.yy.base.logger.m.l(r2, r3, new Object[0]);
        }

        @Override // com.ycloud.toolbox.log.a
        public void warn(@Nullable String r2, @Nullable String r3) {
            com.yy.base.logger.m.w(r2, r3, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class d<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public d(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.hiyo.videoeffect.venus.a.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    static {
        c = new a(null);
        d = new b();
        f = new c();
    }

    public VideoRecordService() {
        this.a = 10000;
        com.ycloud.toolbox.log.c.r(d);
        com.yy.base.taskexecutor.u.r(new p0(this), 10000);
    }

    public static /* synthetic */ void b(VideoRecordService r0) {
        c(r0);
    }

    private static final void c(VideoRecordService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.fC(null);
    }

    @Override // com.yy.hiyo.videorecord.u
    @NotNull
    public t Ar() {
        return new a1();
    }

    @Override // com.yy.hiyo.videorecord.u
    public float HN() {
        return 100.0f;
    }

    @Override // com.yy.hiyo.videorecord.u
    public double Ln(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "path");
        com.ycloud.api.process.d r4 = com.ycloud.api.process.e.a(r3, false);
        if (r4 != null) goto L7;
        return 0.0d;
    L7:
        return r4.e;
    }

    @Override // com.yy.hiyo.videorecord.u
    public int M3(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "path");
        boolean r0 = false;
        com.ycloud.api.process.d r9 = com.ycloud.api.process.e.a(r8, false);
        if (r9 != null) goto L5;
        return 0;
    L5:
        double r1 = r9.n;
        if (r1 != 90.0d) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == true) goto L17;
        if (r1 != 270.0d) goto L13;
        r0 = true;
    L13:
        if (r0 == true) goto L17;
        return r9.k;
    L17:
        return r9.j;
    L8:
        r3 = false;
        goto L9
    }

    @Override // com.yy.hiyo.videorecord.u
    @NotNull
    public n Sm(@NotNull t r2, @NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r2, "iVideoRecord");
        Intrinsics.checkNotNullParameter(r3, "context");
        return new com.yy.hiyo.videorecord.view.n(r3, r2);
    }

    @Override // com.yy.hiyo.videorecord.u
    public void Zo(boolean r1) {
        if (r1 == false) goto L4;
        com.ycloud.api.common.g.b();
        return;
    L4:
        com.ycloud.api.common.g.a();
    }

    @Override // com.yy.hiyo.videorecord.u
    public float bd() {
        return 100.0f;
    }

    public final boolean d() {
        return this.b;
    }

    public final void e(boolean r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.videorecord.u
    public void fC(@Nullable final com.yy.appbase.callback.b<Boolean> r5) {
        if (this.b == false) goto L7;
        if (r5 == null) goto L9;
        r5.O1(Boolean.TRUE, new Object[]{null});
        return;
    L9:
        return;
    L7:
        ServiceManagerProxy.b(new d(new VideoRecordService$checkVenusInit$1(this, r5)));
    }

    @Override // com.yy.hiyo.videorecord.u
    public int mu(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "path");
        boolean r0 = false;
        com.ycloud.api.process.d r9 = com.ycloud.api.process.e.a(r8, false);
        if (r9 != null) goto L5;
        return 0;
    L5:
        double r1 = r9.n;
        if (r1 != 90.0d) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == true) goto L17;
        if (r1 != 270.0d) goto L13;
        r0 = true;
    L13:
        if (r0 == true) goto L17;
        return r9.j;
    L17:
        return r9.k;
    L8:
        r3 = false;
        goto L9
    }

    @Override // com.yy.hiyo.videorecord.u
    public void o4() {
        com.yy.hiyo.record.common.music.b0.a.n();
    }

    @Override // com.yy.hiyo.videorecord.u
    @NotNull
    public l oK() {
        return new com.yy.hiyo.videorecord.screenrecord.a();
    }

    @Override // com.yy.hiyo.videorecord.u
    @NotNull
    public com.yy.hiyo.videorecord.bean.c sv(@Nullable String r4) {
        com.ycloud.api.process.d r5 = com.ycloud.api.process.e.a(r4, false);
        com.yy.hiyo.videorecord.bean.c r0 = new com.yy.hiyo.videorecord.bean.c();
        if (r5 == null) goto L5;
        r0.a = r5.a;
        r0.b = r5.b;
        r0.c = r5.c;
        r0.d = r5.d;
        r0.e = r5.e;
        r0.f = r5.f;
        r0.g = r5.g;
        r0.h = r5.h;
        r0.i = r5.i;
        r0.j = r5.j;
        r0.k = r5.k;
        r0.l = r5.l;
        r0.m = r5.m;
        r0.n = r5.n;
        r0.o = r5.o;
        r0.p = r5.p;
        r0.q = r5.q;
        r0.r = r5.r;
        r0.s = r5.s;
        r0.t = r5.t;
    L5:
        return r0;
    }
}
