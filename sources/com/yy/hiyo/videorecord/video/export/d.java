package com.yy.hiyo.videorecord.video.export;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ycloud.api.process.f;
import com.ycloud.mediaprocess.k;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.videorecord.bean.EffectConfig;
import com.yy.hiyo.videorecord.q;
import com.yy.hiyo.videorecord.t;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements q {

    @NotNull
    private final com.yy.hiyo.videorecord.bean.b a;

    @NotNull
    private final String b;

    @Nullable
    private volatile f c;
    private boolean d;
    private final j e;

    public final class a implements com.ycloud.api.process.b {

        @NotNull
        private final String a;

        @Nullable
        private com.yy.hiyo.videorecord.f b;
        final /* synthetic */ d c;

        public a(@NotNull d r2, @Nullable String r3, com.yy.hiyo.videorecord.f r4) {
            Intrinsics.checkNotNullParameter(r3, "exportPath");
            this.c = r2;
            this.a = r3;
            this.b = r4;
        }

        @Override // com.ycloud.api.process.b
        public void a() {
            m.l(this.c.m(), "saveVideo onEnd", new Object[0]);
            f r0 = this.c.l();
            if (r0 == null) goto L5;
            r0.e();
        L5:
            com.yy.hiyo.videorecord.f r1 = this.b;
            if (r1 == null) goto L8;
            r1.b(this.a);
        L8:
            this.c.n();
        }

        @Override // com.ycloud.api.process.b
        public void b(int r4, @Nullable String r5) {
            m.l(this.c.m(), "saveVideo onExtraInfo:p0=" + r4 + ",p1=" + r5, new Object[0]);
        }

        @Override // com.ycloud.api.process.b
        public void onError(int r4, @Nullable String r5) {
            m.l(this.c.m(), "saveVideo onError:p0=" + r4 + ",p1=" + r5, new Object[0]);
            com.yy.hiyo.videorecord.f r0 = this.b;
            if (r0 == null) goto L5;
            r0.a(r4, r5);
        L5:
            this.c.n();
        }

        @Override // com.ycloud.api.process.b
        public void onProgress(float r2) {
            com.yy.hiyo.videorecord.f r0 = this.b;
            if (r0 == null) goto L6;
            r0.onProgress(r2);
            return;
        }
    }

    public static final class b implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ d a;
        final /* synthetic */ t.b b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        public static final class a implements com.yy.hiyo.sticker.b {
            final /* synthetic */ t.b a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ d d;

            /* JADX INFO: renamed from: com.yy.hiyo.videorecord.video.export.d$b$a$a, reason: collision with other inner class name */
            public static final class C2435a implements t.b {
                final /* synthetic */ t.b a;

                C2435a(t.b r1) {
                    this.a = r1;
                }

                @Override // com.yy.hiyo.videorecord.t.b
                public void a(int r2) {
                    t.b r0 = this.a;
                    if (r0 == null) goto L6;
                    r0.a(r2);
                    return;
                }

                @Override // com.yy.hiyo.videorecord.t.b
                public void onSuccess(int r2) {
                    t.b r0 = this.a;
                    if (r0 == null) goto L6;
                    r0.onSuccess(r2);
                    return;
                }
            }

            a(t.b r1, String r2, String r3, d r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.yy.hiyo.sticker.b
            public void a() {
                t.b r0 = this.a;
                if (r0 == null) goto L6;
                r0.a(1);
                return;
            }

            @Override // com.yy.hiyo.sticker.b
            public void success(@Nullable String r7) {
                if (r7 == null) goto L5;
                String r0 = this.b;
                String r1 = this.c;
                d r2 = this.d;
                t.b r3 = this.a;
                EffectConfig r4 = new EffectConfig();
                r4.n(1);
                r4.p(2);
                r4.m(r7);
                r4.k(r0);
                r4.j(r1);
                r2.b(r4, new C2435a(r3));
                return;
            }
        }

        b(d r1, t.b r2, String r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r7) {
            Intrinsics.checkNotNullParameter(r7, "filePath");
            com.yy.hiyo.sticker.a r0 = (com.yy.hiyo.sticker.a) ServiceManagerProxy.c().U(com.yy.hiyo.sticker.a.class);
            m.l(this.a.m(), "onSucceed,[filePath:" + r7 + "] ", new Object[0]);
            r0.sb(r7, new a(this.b, this.c, this.d, this.a));
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            m.l(this.a.m(), "downLoadVenusFile onFailed,[msg:" + r4 + "] ", new Object[0]);
            t.b r5 = this.b;
            if (r5 == null) goto L6;
            r5.a(1);
            return;
        }
    }

    public d(@NotNull com.yy.hiyo.videorecord.bean.b r2, @Nullable com.yy.hiyo.videorecord.f r3) {
        Intrinsics.checkNotNullParameter(r2, "config");
        this.a = r2;
        this.b = "VideoExpoVideoExport";
        this.e = u.k();
        i(r2.c(), r2.d(), r3);
    }

    public static /* synthetic */ void d(d r0, EffectConfig r1, t.b r2) {
        g(r0, r1, r2);
    }

    public static /* synthetic */ void e(d r0) {
        j(r0);
    }

    public static /* synthetic */ void f(d r0) {
        k(r0);
    }

    private static final void g(d r3, EffectConfig r4, t.b r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$config");
        m.l(r3.b, "addEffect config=" + r4, new Object[0]);
        r3.h(r4, r5);
    }

    private final void h(EffectConfig r7, t.b r8) {
        if (this.d == false) goto L7;
        if (r8 == null) goto L30;
        r8.a(1);
        return;
    L30:
        return;
    L7:
        f r0 = this.c;
        if (r0 != null) goto L11;
        if (r8 == null) goto L31;
        r8.a(1);
        return;
    L31:
        return;
    L11:
        com.ycloud.gpuimagefilter.filter.f r1 = r0.d();
        if (r1 == null) goto L14;
        Integer r2 = Integer.valueOf(r1.a(com.yy.hiyo.videorecord.b.a.b(r7.h()), "-1"));
    L15:
        if (r2 == null) goto L24;
        r2.intValue();
        LinkedHashMap r3 = new LinkedHashMap();
        r3.put(1, r7.e());
        if (r7.f() != 1) goto L21;
        Map<Integer, Object> r9 = com.yy.hiyo.videorecord.b.a.a(r7);
    L19:
        r3.putAll(r9);
    L23:
        r1.d(r2.intValue(), r3);
        goto L24
    L21:
        if (r7.f() != 2) goto L23;
        r9 = com.yy.hiyo.videorecord.b.a.d(r7);
    L24:
        if (r8 == null) goto L33;
        if (r2 == null) goto L27;
        int r10 = r2.intValue();
    L28:
        r8.onSuccess(r10);
        return;
    L27:
        r10 = -1;
        goto L28
    L33:
        return;
    L14:
        r2 = null;
        goto L15
    }

    private final void i(String r8, String r9, com.yy.hiyo.videorecord.f r10) {
        k r4 = new k(g.b);
        if (this.a.a().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        r4.j(this.a.a());
        r4.k(this.a.b());
        r4.d = this.a.e();
    L8:
        f r6 = new f(g.b, r8, r9, r4, true);
        r6.f(22.0f);
        r6.g(1.0f);
        r6.i(new a(this, r9, r10));
        this.c = r6;
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static final void j(d r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        f r0 = r1.c;
        if (r0 == null) goto L6;
        r0.a();
        r0.e();
        r1.c = null;
        return;
    }

    private static final void k(d r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        f r2 = r1.c;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    @Override // com.yy.hiyo.videorecord.q
    public void a() {
        this.e.execute(new com.yy.hiyo.videorecord.video.export.a(this), 0);
    }

    @Override // com.yy.hiyo.videorecord.q
    public void b(@NotNull final EffectConfig r3, @Nullable final t.b r4) {
        Intrinsics.checkNotNullParameter(r3, "config");
        this.e.execute(new c(this, r3, r4), 0);
    }

    @Override // com.yy.hiyo.videorecord.q
    public void c(@NotNull String r4, @NotNull String r5, @Nullable t.b r6) {
        Intrinsics.checkNotNullParameter(r4, "comPath");
        Intrinsics.checkNotNullParameter(r5, "backgroundPath");
        m.l(this.b, "combineVideo path=" + r4, new Object[0]);
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.videorecord.a.a;
        Intrinsics.checkNotNullExpressionValue(r1, "combine2");
        r0.c(r1, new b(this, r6, r4, r5));
    }

    @Override // com.yy.hiyo.videorecord.q
    public void destroy() {
        this.e.execute(new com.yy.hiyo.videorecord.video.export.b(this), 0);
    }

    @Nullable
    public final f l() {
        return this.c;
    }

    @NotNull
    public final String m() {
        return this.b;
    }

    public final void n() {
        this.d = false;
    }
}
