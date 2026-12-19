package com.yy.hiyo.videorecord;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.ViewGroup;
import com.ycloud.api.config.AspectRatioType;
import com.ycloud.api.videorecord.VideoSurfaceView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w1;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class r0 implements com.ycloud.api.videorecord.i, com.ycloud.api.videorecord.a, com.ycloud.api.videorecord.h {

    @NotNull
    public static final a p = null;

    @NotNull
    private static final r0 q = null;

    @Nullable
    private t a;
    private boolean b;

    @Nullable
    private HandlerThread c;

    @Nullable
    private Handler d;

    @Nullable
    private j f;

    @Nullable
    private o g;
    private int h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    @NotNull
    private String k;
    private volatile boolean l;

    @NotNull
    private AtomicBoolean m;

    @NotNull
    private Handler.Callback n;

    @NotNull
    private final e o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final r0 a() {
            return r0.g();
        }
    }

    public static final class b implements t.c {
        b() {
        }

        @Override // com.yy.hiyo.videorecord.t.c
        public void a(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "path");
        }
    }

    public static final class c implements f {
        final /* synthetic */ r0 a;

        c(r0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videorecord.f
        public void a(int r3, @Nullable String r4) {
            com.yy.base.logger.m.l("VideoRecordServiceProxy", "export video onError code:" + r3 + " msg:" + r4, new Object[0]);
            r0.m(this.a, false);
            Handler r5 = r0.d(this.a);
            if (r5 == null) goto L6;
            r5.sendEmptyMessage(260);
            return;
        }

        @Override // com.yy.hiyo.videorecord.f
        public void b(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "path");
            com.yy.base.logger.m.l("VideoRecordServiceProxy", "export video onEnd videoPath:" + r0.h(this.a) + " cover:" + r0.i(this.a), new Object[0]);
            j r0 = r0.e(this.a);
            if (r0 == null) goto L6;
            r0.Wv(r5, r0.i(this.a), r0.c(this.a));
        L6:
            if (com.yy.base.g.f == false) goto L9;
            ToastUtils.q(com.yy.base.g.b, "发帖视频导出成功，准备上传", 0);
        L9:
            if (r0.j(this.a) == false) goto L15;
            r0.m(this.a, false);
            Handler r6 = r0.d(this.a);
            if (r6 == null) goto L13;
            r6.sendEmptyMessage(260);
        L13:
            r0.l(this.a, null);
            return;
        }

        @Override // com.yy.hiyo.videorecord.f
        public void onProgress(float r3) {
            com.yy.base.logger.m.l("VideoRecordServiceProxy", "export video onProgress:" + r3, new Object[0]);
        }
    }

    public static final class d implements k {
        final /* synthetic */ r0 a;

        d(r0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videorecord.k
        public void a(boolean r3) {
            com.yy.base.logger.m.l("VideoRecordServiceProxy", "record onStart:" + r3 + ' ', new Object[0]);
            j r4 = r0.e(this.a);
            if (r4 == null) goto L6;
            r4.v1();
            return;
        }

        @Override // com.yy.hiyo.videorecord.k
        public void b(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "filepath");
            Handler r0 = r0.d(this.a);
            if (r0 == null) goto L5;
            r0.removeMessages(263);
        L5:
            s0.b(false);
            com.yy.base.logger.m.l("VideoRecordServiceProxy", "record onStop:" + r4 + ' ', new Object[0]);
            j r1 = r0.e(this.a);
            if (r1 == null) goto L9;
            r1.Wv(r4, r0.i(this.a), r0.c(this.a));
            return;
        }

        @Override // com.yy.hiyo.videorecord.k
        public void c(float r4) {
            com.yy.base.logger.m.l("VideoRecordServiceProxy", "onProgress seconds:" + r4 + ' ', new Object[0]);
            int r5 = (int) r4;
            if (r0.c(this.a) == r5) goto L8;
            r0.k(this.a, r5);
            j r0 = r0.e(this.a);
            if (r0 == null) goto L9;
            r0.M1(r5);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.videorecord.k
        public void d(int r1) {
            k.a.a(this, r1);
        }
    }

    public static final class e implements com.ycloud.api.videorecord.g {
        final /* synthetic */ r0 a;

        e(r0 r1) {
            this.a = r1;
        }

        @Override // com.ycloud.api.videorecord.g
        public void onTakenFacePoint(@Nullable com.ycloud.facedetection.model.a r1) {
        }

        @Override // com.ycloud.api.videorecord.g
        public void onTakenPicture(int r5, @Nullable String r6) {
            if (r5 != 0) goto L9;
            if (r6 == null) goto L8;
            o r2 = r0.f(this.a);
            if (r2 == null) goto L8;
            r2.H1(r6);
        L8:
            com.yy.base.logger.m.l("VideoRecordServiceProxy", "onTakenPicture success code:" + r5 + " path:" + r6, new Object[0]);
            return;
        L9:
            com.yy.base.logger.m.d("VideoRecordServiceProxy", "take photo failed,error code:" + r5, new Object[0]);
        }

        @Override // com.ycloud.api.videorecord.g
        public void onTakenThumbnailPicture(int r3, @Nullable String r4) {
            com.yy.base.logger.m.l("VideoRecordServiceProxy", "onTakenPicture code:" + r3 + " msg:" + r4, new Object[0]);
        }
    }

    static {
        p = new a(null);
        q = new r0();
    }

    public r0() {
        this.i = "";
        this.j = "";
        this.k = "";
        this.m = new AtomicBoolean(false);
        this.n = new q0(this);
        this.o = new e(this);
    }

    private final String A() {
        long r0 = System.currentTimeMillis();
        StringBuilder r2 = new StringBuilder();
        r2.append(com.yy.base.utils.filestorage.b.l().u().getAbsolutePath());
        String r3 = File.separator;
        r2.append(r3);
        r2.append("bbs");
        r2.append(r3);
        r2.append("image");
        r2.append(r3);
        r2.append(r0);
        r2.append(".jpg");
        String r1 = r2.toString();
        if (new File(r1).exists() == true) goto L5;
        w1.y(r1);
    L5:
        return r1;
    }

    private final String B() {
        long r0 = System.currentTimeMillis();
        StringBuilder r2 = new StringBuilder();
        r2.append(com.yy.base.utils.filestorage.b.l().u().getAbsolutePath());
        String r3 = File.separator;
        r2.append(r3);
        r2.append("bbs");
        r2.append(r3);
        r2.append("tempvideo");
        r2.append(r3);
        r2.append(r0);
        r2.append(".mp4");
        String r1 = r2.toString();
        if (new File(r1).exists() == true) goto L5;
        w1.y(r1);
    L5:
        return r1;
    }

    private final void C() {
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "handCallStopRecord", new Object[0]);
        s0.b(false);
        j r0 = this.f;
        if (r0 == null) goto L6;
        r0.Wv("", this.k, this.h);
        return;
    }

    private final void D() {
        if (this.b == false) goto L5;
        return;
    L5:
        String r0 = z();
        this.j = r0;
        this.b = true;
        com.yy.hiyo.videorecord.bean.b r1 = new com.yy.hiyo.videorecord.bean.b(this.i, r0);
        t r2 = this.a;
        if (r2 == null) goto L8;
        q r3 = r2.BF(r1, new c(this));
    L9:
        if (r3 == null) goto L14;
        r3.a();
        j r4 = this.f;
        if (r4 == null) goto L15;
        r4.S6(this.i, this.k, this.h);
        return;
    L15:
        return;
    L14:
        return;
    L8:
        r3 = null;
        goto L9
    }

    private final void E() {
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "innerFinishRecord", new Object[0]);
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.E2();
        return;
    }

    private final void F(ViewGroup r5, int r6) {
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "innerInitRecord: surfaceView:" + r5 + " mVideoRecord:" + this.a, new Object[0]);
        if (this.a != null) goto L5;
        this.a = ((u) ServiceManagerProxy.c().U(u.class)).Ar();
    L5:
        this.l = false;
        k0 r0 = new k0();
        r0.i(576);
        r0.h(Segment.SHARE_MINIMUM);
        r0.f(r6);
        t r7 = this.a;
        if (r7 == null) goto L8;
        r7.y4(r5, r0);
    L8:
        this.l = false;
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "innerInitRecord: surfaceView finish!", new Object[0]);
    }

    private final void G() {
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "innerQuitRecord mRecordRelease:" + this.l, new Object[0]);
        if (this.l == true) goto L9;
        t r0 = this.a;
        if (r0 == null) goto L7;
        r0.Ol();
    L7:
        this.g = null;
        this.l = true;
    L9:
        if (this.b == true) goto L12;
        this.b = false;
        return;
    }

    private final void H() {
        if (s0.a() == false) goto L6;
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "needForcePauseRecord = true and return", new Object[0]);
        return;
    L6:
        this.i = B();
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "startRecord path:" + this.i, new Object[0]);
        t r3 = this.a;
        if (r3 == null) goto L10;
        t.a.a(r3, this.i, false, new d(this), 2, null);
        return;
    }

    private final void I() {
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "innerSwitchCamera", new Object[0]);
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.switchCamera();
        return;
    }

    private final void J(Object r6) {
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "innerTakePicture ===== " + r6, new Object[0]);
        t r0 = this.a;     // Catch: Throwable -> L11
        if (r0 == null) goto L16;
        String r1 = y();     // Catch: Throwable -> L11
        e r3 = this.o;     // Catch: Throwable -> L11
        if ((r6 instanceof AspectRatioType) == false) goto L8;
        AspectRatioType r7 = (AspectRatioType) r6;     // Catch: Throwable -> L11
    L9:
        r0.pb(r1, r3, r7);     // Catch: Throwable -> L11
        return;
    L8:
        r7 = null;
        goto L9
    L16:
        return;
    L11:
        th = move-exception;
        com.yy.base.logger.m.e("VideoRecordServiceProxy", th);
    }

    private static final boolean K(r0 r4, Message r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "it");
        switch(r5.what) {
            case 256: goto L13;
            case 257: goto L11;
            case 258: goto L10;
            case 259: goto L9;
            case 260: goto L8;
            case 261: goto L7;
            case 262: goto L6;
            case 263: goto L5;
            default: goto L15;
        };
    L5:
        r4.C();
        goto L15
    L6:
        r4.D();
        goto L15
    L7:
        r4.J(r5.obj);
        goto L15
    L8:
        r4.G();
        goto L15
    L9:
        r4.I();
        goto L15
    L10:
        r4.E();
        goto L15
    L11:
        r4.x();
        r4.H();
    L15:
        return false;
    L13:
        if ((r5.obj instanceof VideoSurfaceView) == false) goto L15;
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "innerInitRecord", new Object[0]);
        Object r0 = r5.obj;
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        r4.F((ViewGroup) r0, r5.arg1);
        goto L15
    }

    public static /* synthetic */ boolean b(r0 r0, Message r1) {
        return K(r0, r1);
    }

    public static final /* synthetic */ int c(r0 r0) {
        return r0.h;
    }

    public static final /* synthetic */ Handler d(r0 r0) {
        return r0.d;
    }

    public static final /* synthetic */ j e(r0 r0) {
        return r0.f;
    }

    public static final /* synthetic */ o f(r0 r0) {
        return r0.g;
    }

    public static final /* synthetic */ r0 g() {
        return q;
    }

    public static final /* synthetic */ String h(r0 r0) {
        return r0.i;
    }

    public static final /* synthetic */ String i(r0 r0) {
        return r0.k;
    }

    public static final /* synthetic */ boolean j(r0 r0) {
        return r0.b;
    }

    public static final /* synthetic */ void k(r0 r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void l(r0 r0, j r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void m(r0 r0, boolean r1) {
        r0.b = r1;
    }

    private final void x() {
        if (s0.a() == false) goto L5;
        return;
    L5:
        c1 r0 = new c1();
        r0.e(A());
        r0.f(com.yy.base.utils.w0.j(com.yy.base.g.b) / 4);
        r0.d(com.yy.base.utils.w0.g(com.yy.base.g.b) / 4);
        this.k = r0.b();
        t r1 = this.a;
        if (r1 == null) goto L9;
        r1.uI(r0, new b());
        return;
    }

    private final String y() {
        StringBuilder r0 = new StringBuilder();
        r0.append(com.yy.base.utils.filestorage.b.l().u().getAbsolutePath());
        String r1 = File.separator;
        r0.append(r1);
        r0.append("bbs");
        r0.append(r1);
        r0.append("image");
        r0.append(r1);
        r0.append("take_");
        r0.append(System.currentTimeMillis());
        r0.append(".jpg");
        String r2 = r0.toString();
        if (new File(r2).exists() == true) goto L5;
        w1.y(r2);
    L5:
        return r2;
    }

    private final String z() {
        long r0 = System.currentTimeMillis();
        StringBuilder r2 = new StringBuilder();
        r2.append(com.yy.base.utils.filestorage.b.l().u().getAbsolutePath());
        String r3 = File.separator;
        r2.append(r3);
        r2.append("bbs");
        r2.append(r3);
        r2.append("video");
        r2.append(r3);
        r2.append(r0);
        r2.append(".mp4");
        String r1 = r2.toString();
        if (new File(r1).exists() == true) goto L5;
        w1.y(r1);
    L5:
        return r1;
    }

    public final void L() {
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.JC();
        return;
    }

    public final void M() {
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.kC();
        return;
    }

    public final void N(int r2) {
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.Ld(r2);
        return;
    }

    public final boolean O(int r2) {
        t r0 = this.a;
        if (r0 == null) goto L7;
        r0.o0(r2);
        return true;
    L7:
        return true;
    }

    public final void P() {
        Handler r0 = this.d;
        if (r0 == null) goto L6;
        r0.sendEmptyMessage(262);
        return;
    }

    public final void Q(int r2, float r3) {
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.x1(r2, r3);
        return;
    }

    public final int R(@NotNull String r11, long r12, long r14, boolean r16, long r17) {
        Intrinsics.checkNotNullParameter(r11, "path");
        t r1 = this.a;
        if (r1 != null) goto L7;
        return -1;
    L7:
        return r1.H2(r11, r12, r14, r16, r17);
    }

    public final void S(@Nullable g r2) {
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.HK(r2);
        return;
    }

    public final void T(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("VideoRecordServiceProxy", "setUp error: " + e.getMessage(), new Object[0]);
        e.printStackTrace();
        return;
    L5:
        if (this.c != null) goto L8;
        this.c = new com.yy.base.taskexecutor.hook.b("VideoRecordService", "\u200bcom.yy.hiyo.videorecord.VideoRecordServiceProxy", "com.yy.hiyo.videorecord.VideoRecordServiceProxy#setUp");     // Catch: Exception -> L15
    L8:
        if (this.m.get() == true) goto L13;
        HandlerThread r0 = this.c;     // Catch: Exception -> L15
        if (r0 == null) goto L12;
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.yy.hiyo.videorecord.VideoRecordServiceProxy").start();     // Catch: Exception -> L15
    L12:
        this.m.set(true);     // Catch: Exception -> L15
    L13:
        HandlerThread r1 = this.c;     // Catch: Exception -> L15
        Intrinsics.e(r1);     // Catch: Exception -> L15
        this.d = new Handler(r1.getLooper(), this.n);     // Catch: Exception -> L15
        F(r5, r6);     // Catch: Exception -> L15
    }

    public final void U(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "recordCallback");
        this.h = 0;
        this.f = r2;
        Handler r3 = this.d;
        if (r3 == null) goto L6;
        r3.sendEmptyMessage(257);
        return;
    }

    public final void V() {
        Handler r0 = this.d;
        if (r0 == null) goto L6;
        r0.sendEmptyMessage(259);
        return;
    }

    public final void W(@Nullable o r2) {
        X(r2, AspectRatioType.ASPECT_RATIO_16_9);
    }

    public final void X(@Nullable o r2, @NotNull AspectRatioType r3) {
        Intrinsics.checkNotNullParameter(r3, "photoAs");
        this.g = r2;
        Message r4 = Message.obtain();
        r4.what = 261;
        r4.obj = r3;
        Handler r5 = this.d;
        if (r5 == null) goto L6;
        r5.sendMessage(r4);
        return;
    }

    public final void Y(int r2, @NotNull String r3, float r4) {
        Intrinsics.checkNotNullParameter(r3, "path");
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.V9(r2, r3, r4);
        return;
    }

    @Override // com.ycloud.api.videorecord.a
    public void a(int r1, int r2) {
    }

    public final void n() {
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.Oh();
        return;
    }

    public final void o(@NotNull String r2, float r3, @Nullable t.b r4) {
        Intrinsics.checkNotNullParameter(r2, "path");
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.MH(r2, r3, r4);
        return;
    }

    @Override // com.ycloud.api.videorecord.i
    public void onProgress(float r4) {
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "onProgress seconds:" + r4 + ' ', new Object[0]);
        int r5 = (int) r4;
        if (this.h == r5) goto L8;
        this.h = r5;
        j r0 = this.f;
        if (r0 == null) goto L9;
        r0.M1(r5);
        return;
    L9:
        return;
    }

    @Override // com.ycloud.api.videorecord.h
    public void onStart() {
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "preview onStart ", new Object[0]);
    }

    @Override // com.ycloud.api.videorecord.i
    public void onStart(boolean r3) {
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "record onStart:" + r3 + ' ', new Object[0]);
        j r4 = this.f;
        if (r4 == null) goto L6;
        r4.v1();
        return;
    }

    @Override // com.ycloud.api.videorecord.i
    public void onStop(boolean r3) {
        com.yy.base.logger.m.l("VideoRecordServiceProxy", "record onStop:" + r3 + ' ', new Object[0]);
    }

    public final int p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "effectPath");
        t r0 = this.a;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.Ra(r2);
    }

    public final void q() {
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.L1();
        return;
    }

    public final void r(float r2) {
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.Jl(r2);
        return;
    }

    public final void s(float r2) {
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.Cv(r2);
        return;
    }

    public final void t(boolean r2) {
        t r0 = this.a;
        if (r0 == null) goto L6;
        r0.Rs(r2);
        return;
    }

    public final void u() {
        Handler r0 = this.d;
        if (r0 == null) goto L6;
        r0.sendEmptyMessage(260);
        return;
    }

    public final void v() {
        Handler r0 = this.d;
        if (r0 == null) goto L6;
        r0.sendEmptyMessage(258);
        return;
    }

    public final void w() {
        s0.b(true);
        Handler r0 = this.d;
        if (r0 == null) goto L5;
        r0.sendEmptyMessageDelayed(263, 1000);
    L5:
        t r1 = this.a;
        if (r1 == null) goto L9;
        r1.B1();
        return;
    }
}
