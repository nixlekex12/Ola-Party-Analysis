package com.yy.hiyo.videoeffect;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.config.fd;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class t implements com.yy.hiyo.videoeffect.venus.a {

    @NotNull
    public static final a g = null;

    @NotNull
    private static final t h = null;

    @NotNull
    private final com.yy.hiyo.dyres.inner.d[] a;
    private String[] b;

    @NotNull
    private AtomicInteger c;

    @NotNull
    private AtomicInteger d;
    private String[] f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final t a() {
            return t.f();
        }
    }

    public static final class b implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ t a;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> b;

        b(t r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "filePath");
            com.yy.base.logger.m.l("VenusService", "onSucceed,[filePath:" + r4 + "] ", new Object[0]);
            t.h(this.a).getAndAdd(1);
            if (t.h(this.a).get() != t.l(this.a).length) goto L6;
            this.b.O1(Boolean.TRUE, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("VenusService", "downLoadVenusFile onFailed,[msg:" + r5 + "] size:" + t.h(this.a).get(), new Object[0]);
            this.b.W8(-1, r5, new Object[0]);
        }
    }

    public static final class c implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ t a;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> b;

        c(t r1, com.yy.appbase.callback.b<Boolean> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "filePath");
            com.yy.base.logger.m.l("VenusService", "downLoadLipSyncFile onSucceed,[filePath:" + r4 + "] ", new Object[0]);
            t.i(this.a).getAndAdd(1);
            if (t.i(this.a).get() != fd.b.d().size()) goto L6;
            this.b.O1(Boolean.TRUE, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("VenusService", "downLoadLipSyncFile onFailed,[msg:" + r5 + "] size:" + t.i(this.a).get(), new Object[0]);
            this.b.W8(-1, r5, new Object[0]);
        }
    }

    static {
        g = new a(null);
        h = new t();
    }

    public t() {
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.videoeffect.a.a;
        Intrinsics.checkNotNullExpressionValue(r1, "model0");
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.videoeffect.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "model1");
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.videoeffect.a.c;
        Intrinsics.checkNotNullExpressionValue(r3, "model2");
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.videoeffect.a.d;
        Intrinsics.checkNotNullExpressionValue(r4, "model3");
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.videoeffect.a.e;
        Intrinsics.checkNotNullExpressionValue(r5, "model4");
        com.yy.hiyo.dyres.inner.d r6 = com.yy.hiyo.videoeffect.a.f;
        Intrinsics.checkNotNullExpressionValue(r6, "model5");
        com.yy.hiyo.dyres.inner.d r7 = com.yy.hiyo.videoeffect.a.g;
        Intrinsics.checkNotNullExpressionValue(r7, "model6");
        this.a = new com.yy.hiyo.dyres.inner.d[]{r1, r2, r3, r4, r5, r6, r7};
        this.c = new AtomicInteger(0);
        this.d = new AtomicInteger(0);
    }

    public static /* synthetic */ void b(t r0, com.yy.appbase.callback.b r1) {
        n(r0, r1);
    }

    public static /* synthetic */ void c(t r0, com.yy.appbase.callback.b r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void d(t r0, com.yy.appbase.callback.b r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void e(t r0, com.yy.appbase.callback.b r1) {
        p(r0, r1);
    }

    public static final /* synthetic */ t f() {
        return h;
    }

    public static final /* synthetic */ AtomicInteger h(t r0) {
        return r0.c;
    }

    public static final /* synthetic */ AtomicInteger i(t r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.hiyo.dyres.inner.d[] l(t r0) {
        return r0.a;
    }

    private static final void n(final t r10, final com.yy.appbase.callback.b r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$callback");
        r10.u();
        com.yy.base.logger.m.l("VenusService", "checkFileValid", new Object[0]);
        r10.c.getAndSet(0);
        com.yy.hiyo.dyres.inner.d[] r1 = r10.a;
        int r3 = r1.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        com.yy.hiyo.dyres.inner.d r5 = r1[r4];
        DyResLoader r6 = DyResLoader.a;
        com.yy.base.logger.m.l("VenusService", "downLoadVenusFile mModel:" + r6.d(r5), new Object[0]);
        r6.c(r5, new b(r10, r11));
        r4 = r4 + 1;
        goto L3
    L5:
        com.yy.base.taskexecutor.u.W(new s(r10, r11));
    }

    private static final void p(t r4, com.yy.appbase.callback.b r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$callback");
        com.yy.base.logger.m.l("VenusService", "checkFileValid check:" + r4.c.get(), new Object[0]);
        if (r4.c.get() != r4.a.length) goto L6;
        r5.O1(Boolean.TRUE, new Object[0]);
        return;
    }

    private static final void q(final t r8, final com.yy.appbase.callback.b r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$callback");
        r8.t();
        com.yy.base.logger.m.l("VenusService", "checkLipSyncFileValid", new Object[0]);
        r8.d.getAndSet(0);
        Iterator<com.yy.hiyo.dyres.inner.d> r1 = fd.b.d().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        com.yy.hiyo.dyres.inner.d r3 = r1.next();
        DyResLoader r4 = DyResLoader.a;
        com.yy.base.logger.m.l("VenusService", "downLoadLipSyncFile mModel:" + r4.d(r3), new Object[0]);
        r4.c(r3, new c(r8, r9));
        goto L4
    L6:
        com.yy.base.taskexecutor.u.W(new r(r8, r9));
    }

    private static final void s(t r4, com.yy.appbase.callback.b r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$callback");
        com.yy.base.logger.m.l("VenusService", "checkFileValid check:" + r4.d.get(), new Object[0]);
        if (r4.d.get() != fd.b.d().size()) goto L6;
        r5.O1(Boolean.TRUE, new Object[0]);
        return;
    }

    private final void t() {
        if (this.f != null) goto L22;
        List<com.yy.hiyo.dyres.inner.d> r0 = fd.b.d();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        Object r3 = r2.next();
        if ((!Intrinsics.c(((com.yy.hiyo.dyres.inner.d) r3).d(), "config.json")) == false) goto L6;
        r1.add(r3);
        goto L6
    L10:
        ArrayList r4 = new ArrayList(kotlin.collections.r.w(r1, 10));
        Iterator r5 = r1.iterator();
    L12:
        if (r5.hasNext() == false) goto L14;
        r4.add(DyResLoader.a.d((com.yy.hiyo.dyres.inner.d) r5.next()));
        goto L12
    L14:
        this.f = (String[]) r4.toArray(new String[0]);
        return;
    }

    private final void u() {
        if (this.b != null) goto L10;
        com.yy.hiyo.dyres.inner.d[] r0 = this.a;
        ArrayList r1 = new ArrayList(r0.length);
        int r2 = r0.length;
        int r4 = 0;
    L5:
        if (r4 >= r2) goto L7;
        com.yy.hiyo.dyres.inner.d r5 = r0[r4];
        r1.add(DyResLoader.a.d(r5));
        r4 = r4 + 1;
        goto L5
    L7:
        this.b = (String[]) r1.toArray(new String[0]);
        return;
    }

    @Override // com.yy.hiyo.videoeffect.venus.a
    @NotNull
    public String[] Bu() {
        if (this.f != null) goto L5;
        com.yy.base.logger.m.d("VenusService", "check use before init", new Object[0]);
    L5:
        t();
        String[] r0 = this.f;
        if (r0 != null) goto L9;
        Intrinsics.x("mLipSyncModelPath");
        return null;
    L9:
        return r0;
    }

    @Override // com.yy.hiyo.videoeffect.venus.a
    @NotNull
    public String[] G4() {
        if (this.b != null) goto L5;
        com.yy.base.logger.m.d("VenusService", "check use before init", new Object[0]);
    L5:
        u();
        String[] r0 = this.b;
        if (r0 != null) goto L9;
        Intrinsics.x("mModelPath");
        return null;
    L9:
        return r0;
    }

    @Override // com.yy.hiyo.videoeffect.venus.a
    @NotNull
    public String TH() {
        com.yy.hiyo.dyres.inner.d r0 = fd.b.c();
        if (r0 != null) goto L5;
        return "";
    L5:
        return DyResLoader.a.d(r0);
    }

    @Override // com.yy.hiyo.videoeffect.venus.a
    public void fq(@NotNull final com.yy.appbase.callback.b<Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        com.yy.base.taskexecutor.u.q(new p(this, r2));
    }

    @Override // com.yy.hiyo.videoeffect.venus.a
    public void jK(@NotNull final com.yy.appbase.callback.b<Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        com.yy.base.taskexecutor.u.q(new q(this, r2));
    }
}
