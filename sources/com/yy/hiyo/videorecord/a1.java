package com.yy.hiyo.videorecord;

import android.view.SurfaceView;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ycloud.api.config.AspectRatioType;
import com.ycloud.api.config.ResolutionType;
import com.ycloud.api.config.TakePictureConfig;
import com.ycloud.api.config.TakePictureParam;
import com.ycloud.api.videorecord.CameraDataUtils;
import com.ycloud.api.videorecord.NewVideoRecord;
import com.ycloud.api.videorecord.VideoSurfaceView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.videorecord.bean.EffectConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a1 implements t {

    @NotNull
    private final String a;
    private final com.yy.base.taskexecutor.j b;

    @Nullable
    private NewVideoRecord c;
    private boolean d;
    private boolean f;

    @Nullable
    private k g;

    @Nullable
    private g h;

    @NotNull
    private volatile String i;
    private float j;
    private volatile boolean k;

    @Nullable
    private com.ycloud.api.videorecord.g l;

    @Nullable
    private WeakReference<SurfaceView> m;

    @NotNull
    private final c n;

    @NotNull
    private final com.ycloud.api.videorecord.h o;

    @NotNull
    private final b p;

    @NotNull
    private final com.ycloud.api.videorecord.a q;

    @NotNull
    private final a r;

    @NotNull
    private final com.ycloud.facedetection.b s;

    public static final class a implements com.ycloud.toolbox.camera.core.j {
        a() {
        }

        @Override // com.ycloud.toolbox.camera.core.j
        public void onCameraOpenFail(@Nullable CameraDataUtils.CameraFacing r1, @Nullable String r2) {
        }

        @Override // com.ycloud.toolbox.camera.core.j
        public void onCameraOpenSuccess(@Nullable CameraDataUtils.CameraFacing r1) {
        }

        @Override // com.ycloud.toolbox.camera.core.j
        public void onCameraPreviewParameter(@Nullable CameraDataUtils.CameraFacing r1, @Nullable com.ycloud.toolbox.camera.core.g r2) {
        }

        @Override // com.ycloud.toolbox.camera.core.j
        public void onCameraRelease(@Nullable CameraDataUtils.CameraFacing r1) {
        }
    }

    public static final class b implements com.ycloud.api.videorecord.i {
        final /* synthetic */ a1 a;

        b(a1 r1) {
            this.a = r1;
        }

        @Override // com.ycloud.api.videorecord.i
        public void onProgress(float r2) {
            k r0 = a1.l(this.a);
            if (r0 == null) goto L6;
            r0.c(r2);
            return;
        }

        @Override // com.ycloud.api.videorecord.i
        public void onStart(boolean r2) {
            k r0 = a1.l(this.a);
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }

        @Override // com.ycloud.api.videorecord.i
        public void onStop(boolean r4) {
            com.yy.base.logger.m.l(a1.q(this.a), "record onStop recordPath" + a1.p(this.a), new Object[0]);
            this.a.E(false);
            if (p1.G(a1.p(this.a)) == false) goto L9;
            k r5 = a1.l(this.a);
            if (r5 == null) goto L7;
            r5.b(a1.p(this.a));
        L7:
            a1.s(this.a, "");
            return;
        }
    }

    public static final class c implements com.ycloud.api.videorecord.g {
        final /* synthetic */ a1 a;

        c(a1 r1) {
            this.a = r1;
        }

        @Override // com.ycloud.api.videorecord.g
        public void onTakenFacePoint(@Nullable com.ycloud.facedetection.model.a r4) {
            com.yy.base.logger.m.l(a1.q(this.a), "DataDetectionPointInfo pointInfo=" + r4, new Object[0]);
        }

        @Override // com.ycloud.api.videorecord.g
        public void onTakenPicture(int r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "path");
            com.yy.base.logger.m.l(a1.q(this.a), "onTakenPicture result=" + r4 + ",path=" + r5, new Object[0]);
            com.ycloud.api.videorecord.g r0 = a1.n(this.a);
            if (r0 == null) goto L6;
            r0.onTakenPicture(r4, r5);
            return;
        }

        @Override // com.ycloud.api.videorecord.g
        public void onTakenThumbnailPicture(int r4, @Nullable String r5) {
            com.yy.base.logger.m.l(a1.q(this.a), "onTakenThumbnailPicture result=" + r4 + ",path=" + r5, new Object[0]);
        }
    }

    public a1() {
        this.a = "VideoRecordService";
        this.b = com.yy.base.taskexecutor.u.k();
        this.i = "";
        this.n = new c(this);
        this.o = new v0(this);
        this.p = new b(this);
        this.q = new w0();
        this.r = new a();
        this.s = new x0(this);
    }

    private static final void A(int r0, int r1) {
    }

    private static final void C(a1 r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        g r3 = r1.h;
        if (r3 == null) goto L6;
        r3.m0(r2);
        return;
    }

    private static final void D(a1 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l(r2.a, "preView OnStart", new Object[0]);
    }

    private static final void H(a1 r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$recordPath");
        r1.y(r2);
    }

    private static final void J(a1 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        NewVideoRecord r2 = r1.c;
        if (r2 == null) goto L6;
        r2.R();
        return;
    }

    private static final void K(a1 r2, t.c r3, int r4, String r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l(r2.a, "takeSnapshot code=" + r4 + ",path=" + r5, new Object[0]);
        if (r3 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r5, "path");
        r3.a(r4, r5);
        return;
    }

    private final int N(int r6, EffectConfig r7) {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L5;
        com.ycloud.gpuimagefilter.filter.l0 r1 = r0.k();
    L6:
        if (r1 != null) goto L9;
        return -1;
    L9:
        HashMap r2 = new HashMap();
        r2.put(1, r7.e());
        if (r7.f() != 1) goto L14;
        Map<Integer, Object> r8 = com.yy.hiyo.videorecord.b.a.a(r7);
    L12:
        r2.putAll(r8);
    L16:
        r1.H(r6, r2);
        return r6;
    L14:
        if (r7.f() != 3) goto L16;
        r8 = com.yy.hiyo.videorecord.b.a.c(r7);
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void b(a1 r0, int r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void c(a1 r0) {
        u(r0);
    }

    public static /* synthetic */ void d(a1 r0) {
        D(r0);
    }

    public static /* synthetic */ void e(a1 r0) {
        J(r0);
    }

    public static /* synthetic */ void f(a1 r0, t.c r1, int r2, String r3) {
        K(r0, r1, r2, r3);
    }

    public static /* synthetic */ void h(int r0, int r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void i(a1 r0, String r1) {
        H(r0, r1);
    }

    public static final /* synthetic */ k l(a1 r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.ycloud.api.videorecord.g n(a1 r0) {
        return r0.l;
    }

    public static final /* synthetic */ String p(a1 r0) {
        return r0.i;
    }

    public static final /* synthetic */ String q(a1 r0) {
        return r0.a;
    }

    public static final /* synthetic */ void s(a1 r0, String r1) {
        r0.i = r1;
    }

    private final int t(int r3) {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L5;
        com.ycloud.gpuimagefilter.filter.l0 r1 = r0.k();
    L6:
        if (r1 != null) goto L10;
        return -1;
    L10:
        return r1.b(com.yy.hiyo.videorecord.b.a.b(r3), "-1");
    L5:
        r1 = null;
        goto L6
    }

    private static final void u(a1 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.d == true) goto L8;
        NewVideoRecord r0 = r3.c;
        if (r0 == null) goto L7;
        r0.A(false);
        r0.K(null);
        r0.v(null);
        r0.x(null);
        r0.J(null);
        r0.B(null);
        r3.Ng();
        r3.B8();
        r0.q();
        r0.s();
        r3.c = null;
    L7:
        r3.d = true;
    L8:
        r3.f = false;
    }

    private final void v(ViewGroup r6, k0 r7) {
        com.yy.base.logger.m.l(this.a, "innerInitRecord: parent:" + r6 + " mVideoRecord:" + this.c, new Object[0]);
        if (this.c != null) goto L12;
        com.ycloud.api.common.g.i(false);
        VideoSurfaceView r0 = new VideoSurfaceView(r6.getContext());
        this.m = new WeakReference(r0);
        r6.addView(r0, new ViewGroup.LayoutParams(-1, -1));
        NewVideoRecord r8 = new NewVideoRecord(r0.getContext(), r0, ResolutionType.R576X1024);
        this.c = r8;
        r8.s();
        if (r7.d() == false) goto L9;
        NewVideoRecord r9 = this.c;
        if (r9 == null) goto L12;
        r9.A(true);
        goto L12
    L9:
        NewVideoRecord r10 = this.c;
        if (r10 == null) goto L12;
        r10.A(false);
    L12:
        NewVideoRecord r11 = this.c;
        if (r11 == null) goto L15;
        r11.K(this.p);
        r11.v(this.q);
        r11.x(this.r);
        r11.B(this.s);
    L15:
        this.d = false;
        if (r7.a() != 1) goto L18;
        CameraDataUtils.CameraFacing r12 = CameraDataUtils.CameraFacing.FacingFront;
    L30:
        NewVideoRecord r1 = this.c;     // Catch: Exception -> L26
        if (r1 == null) goto L23;
        r1.M(r7.c(), r7.b());     // Catch: Exception -> L26
        r1.y(r12);     // Catch: Exception -> L26
        r1.O(this.o);     // Catch: Exception -> L26
    L23:
        if (r7.e() == false) goto L28;
        x();     // Catch: Exception -> L26
    L28:
        com.yy.base.logger.m.l(this.a, "innerInitRecord: surfaceView finish!", new Object[0]);
        return;
    L26:
        e = move-exception;
        String r13 = this.a;
        StringBuilder r2 = new StringBuilder();
        r2.append("startRecord exception:");
        e.printStackTrace();
        r2.append(Unit.a);
        com.yy.base.logger.m.d(r13, r2.toString(), new Object[0]);
        goto L28
    L18:
        r12 = CameraDataUtils.CameraFacing.FacingBack;
        goto L30
    }

    private final void x() {
        com.yy.base.logger.m.l(this.a, "innerTakePicture mTakePictureInit:" + this.f, new Object[0]);
        if (this.f == true) goto L9;
        com.ycloud.api.common.g.i(true);
        TakePictureConfig r1 = new TakePictureConfig();
        r1.g = false;
        r1.a = this.n;
        NewVideoRecord r2 = this.c;
        if (r2 == null) goto L7;
        r2.L(r1);
    L7:
        this.f = true;
        return;
    }

    private final void y(String r4) {
        com.yy.base.logger.m.l(this.a, "innerStartRecord path:" + r4, new Object[0]);
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L6;
        this.i = r4;
        r0.G(r4);
        r0.P();
        return;
    }

    private final void z(String r5, AspectRatioType r6) {
        com.yy.base.logger.m.l(this.a, "innerTakePicture", new Object[0]);
        com.ycloud.api.common.g.i(true);
        TakePictureParam r0 = new TakePictureParam();
        r0.a = 80;
        r0.b = r5;
        if (r6 != null) goto L5;
        r6 = AspectRatioType.ASPECT_RATIO_16_9;
    L5:
        r0.g = r6;
        this.d = false;     // Catch: Throwable -> L10
        NewVideoRecord r7 = this.c;     // Catch: Throwable -> L10
        if (r7 == null) goto L15;
        r7.U(r0);     // Catch: Throwable -> L10
        return;
    L15:
        return;
    L10:
        th = move-exception;
        com.yy.base.logger.m.e(this.a, th);
    }

    @Override // com.yy.hiyo.videorecord.t
    public void B1() {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L6;
        r0.p();
        return;
    }

    @Override // com.yy.hiyo.videorecord.t
    public void B8() {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L5;
        com.ycloud.gpuimagefilter.filter.l0 r1 = r0.k();
    L6:
        if (r1 == null) goto L9;
        r1.D();
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.t
    @NotNull
    public q BF(@NotNull com.yy.hiyo.videorecord.bean.b r2, @Nullable f r3) {
        Intrinsics.checkNotNullParameter(r2, "config");
        return new com.yy.hiyo.videorecord.video.export.d(r2, r3);
    }

    @Override // com.yy.hiyo.videorecord.t
    public void Cv(float r2) {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L5;
        com.ycloud.gpuimagefilter.filter.l0 r1 = r0.k();
    L6:
        this.j = r2;
        if (r1 == null) goto L10;
        r1.k(r2);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void E(boolean r1) {
        this.k = r1;
    }

    @Override // com.yy.hiyo.videorecord.t
    public void E2() {
        com.yy.base.logger.m.l(this.a, "finishRecord", new Object[0]);
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L6;
        r0.Q();
        return;
    }

    @Override // com.yy.hiyo.videorecord.t
    @Nullable
    public SurfaceView Fw() {
        WeakReference<SurfaceView> r0 = this.m;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    @Override // com.yy.hiyo.videorecord.t
    public int H2(@NotNull String r11, long r12, long r14, boolean r16, long r17) {
        Intrinsics.checkNotNullParameter(r11, "path");
        NewVideoRecord r1 = this.c;
        if (r1 != null) goto L7;
        return -1;
    L7:
        return r1.w(r11, r12, r14, r16, r17);
    }

    @Override // com.yy.hiyo.videorecord.t
    public float H4() {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L5;
        com.ycloud.gpuimagefilter.filter.l0 r1 = r0.k();
    L6:
        if (r1 != null) goto L10;
        return 0.0f;
    L10:
        return r1.t();
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.t
    public void HK(@Nullable g r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.videorecord.t
    public void JC() {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    @Override // com.yy.hiyo.videorecord.t
    public void Jl(float r2) {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L5;
        com.ycloud.gpuimagefilter.filter.l0 r1 = r0.k();
    L6:
        if (r1 == null) goto L9;
        r1.h(r2);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.t
    public void L1() {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L5;
        com.ycloud.gpuimagefilter.filter.l0 r1 = r0.k();
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.q() == true) goto L12;
        r1.d();
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.t
    public void Ld(int r2) {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L6;
        r0.r(r2);
        return;
    }

    @Override // com.yy.hiyo.videorecord.t
    public void MH(@NotNull String r3, float r4, @Nullable t.b r5) {
        Intrinsics.checkNotNullParameter(r3, "path");
        EffectConfig r0 = new EffectConfig();
        r0.n(3);
        r0.p(3);
        r0.o(r4);
        r0.m(r3);
        Sl(r0, r5);
    }

    @Override // com.yy.hiyo.videorecord.t
    public void Ng() {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L5;
        com.ycloud.gpuimagefilter.filter.l0 r1 = r0.k();
    L6:
        if (r1 == null) goto L9;
        r1.A();
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.t
    public void Oh() {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L5;
        com.ycloud.gpuimagefilter.filter.l0 r1 = r0.k();
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.o() == true) goto L12;
        r1.a();
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.t
    public void Ol() {
        com.yy.base.logger.m.l(this.a, "innerQuitRecord mRecordRelease:" + this.d, new Object[0]);
        this.b.execute(new t0(this), 0);
    }

    @Override // com.yy.hiyo.videorecord.t
    public float Pz() {
        return this.j;
    }

    @Override // com.yy.hiyo.videorecord.t
    public int Ra(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "effectPath");
        NewVideoRecord r0 = this.c;
        Integer r1 = null;
        if (r0 == null) goto L5;
        com.ycloud.gpuimagefilter.filter.l0 r2 = r0.k();
    L6:
        if (r2 == null) goto L8;
        r1 = Integer.valueOf(r2.b(8, "-1"));
    L8:
        HashMap r3 = new HashMap();
        r3.put(1, r5);
        if (r1 == null) goto L11;
        r1.intValue();
        r2.H(r1.intValue(), r3);
    L11:
        if (r1 != null) goto L15;
        return -1;
    L15:
        return r1.intValue();
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.t
    public void Rs(boolean r2) {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L6;
        r0.A(r2);
        return;
    }

    @Override // com.yy.hiyo.videorecord.t
    public void Sl(@NotNull EffectConfig r2, @Nullable t.b r3) {
        Intrinsics.checkNotNullParameter(r2, "config");
        int r0 = t(r2.h());
        if (r0 >= 0) goto L6;
        if (r3 == null) goto L10;
        r3.a(r0);
        return;
    L10:
        return;
    L6:
        N(r0, r2);
        if (r3 == null) goto L12;
        r3.onSuccess(r0);
        return;
    }

    @Override // com.yy.hiyo.videorecord.t
    public void V9(int r3, @NotNull String r4, float r5) {
        Intrinsics.checkNotNullParameter(r4, "path");
        EffectConfig r0 = new EffectConfig();
        r0.n(3);
        r0.p(3);
        r0.o(r5);
        r0.m(r4);
        N(r3, r0);
    }

    @Override // com.yy.hiyo.videorecord.t
    public void kC() {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    @Override // com.yy.hiyo.videorecord.t
    public void o0(int r2) {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L5;
        com.ycloud.gpuimagefilter.filter.l0 r1 = r0.k();
    L6:
        if (r1 == null) goto L9;
        r1.B(r2);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.t
    public void onPause() {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    @Override // com.yy.hiyo.videorecord.t
    public void onResume() {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    @Override // com.yy.hiyo.videorecord.t
    public void pb(@NotNull String r3, @Nullable Object r4, @Nullable Object r5) {
        Intrinsics.checkNotNullParameter(r3, "path");
        AspectRatioType r1 = null;
        if ((r4 instanceof com.ycloud.api.videorecord.g) == false) goto L5;
        com.ycloud.api.videorecord.g r6 = (com.ycloud.api.videorecord.g) r4;
    L6:
        this.l = r6;
        if ((r5 instanceof AspectRatioType) == false) goto L9;
        r1 = (AspectRatioType) r5;
    L9:
        x();
        z(r3, r1);
        return;
    L5:
        r6 = null;
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.t
    public void qG(@NotNull String r2, @Nullable t.b r3) {
        Intrinsics.checkNotNullParameter(r2, "path");
        MH(r2, 0.7f, r3);
    }

    @Override // com.yy.hiyo.videorecord.t
    public void qn(int r1) {
        o0(r1);
    }

    @Override // com.yy.hiyo.videorecord.t
    public void switchCamera() {
        com.yy.base.logger.m.l(this.a, "switchCamera", new Object[0]);
        this.b.execute(new u0(this), 0);
    }

    @Override // com.yy.hiyo.videorecord.t
    public void uI(@NotNull c1 r10, @Nullable final t.c r11) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.PARAM);
        if (this.c != null) goto L6;
        if (r11 == null) goto L6;
        r11.a(-1, "");
    L6:
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L9;
        r0.J(new z0(this, r11));
    L9:
        NewVideoRecord r12 = this.c;
        if (r12 == null) goto L12;
        r12.t(AspectRatioType.ASPECT_RATIO_16_9, 0, 0);
    L12:
        NewVideoRecord r2 = this.c;
        if (r2 == null) goto L16;
        r2.V(r10.b(), r10.c(), r10.a(), 0, 100, false);
        return;
    }

    @Override // com.yy.hiyo.videorecord.t
    public void x1(int r2, float r3) {
        NewVideoRecord r0 = this.c;
        if (r0 == null) goto L6;
        r0.u(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.videorecord.t
    public void xN(@NotNull final String r3, boolean r4, @Nullable k r5) {
        Intrinsics.checkNotNullParameter(r3, "recordPath");
        if (this.k == false) goto L7;
        if (r5 == null) goto L9;
        r5.d(1001);
        return;
    L9:
        return;
    L7:
        ((u) ServiceManagerProxy.c().U(u.class)).Zo(false);
        this.g = r5;
        com.ycloud.api.common.g.i(false);
        this.d = false;
        this.b.execute(new y0(this, r3), 0);
    }

    @Override // com.yy.hiyo.videorecord.t
    public void y4(@NotNull ViewGroup r2, @NotNull k0 r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "config");
        v(r2, r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }
}
