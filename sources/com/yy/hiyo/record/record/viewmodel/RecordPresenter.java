package com.yy.hiyo.record.record.viewmodel;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.record.common.music.b0;
import com.yy.hiyo.videorecord.g;
import com.yy.hiyo.videorecord.j;
import com.yy.hiyo.videorecord.o;
import com.yy.hiyo.videorecord.r0;
import com.yy.hiyo.videorecord.t;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RecordPresenter extends BasePresenter<h> implements com.yy.hiyo.record.record.viewmodel.b, j, o, g {

    @NotNull
    public static final a n = null;

    @Nullable
    private com.yy.hiyo.record.record.viewmodel.a a;
    private int b;
    private int c;
    private int d;
    private int f;
    private int g;

    @NotNull
    private String h;
    private float i;

    @NotNull
    private String j;
    private int k;
    private int l;
    private boolean m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements t.b {
        final /* synthetic */ RecordPresenter a;

        b(RecordPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videorecord.t.b
        public void a(int r1) {
        }

        @Override // com.yy.hiyo.videorecord.t.b
        public void onSuccess(int r3) {
            RecordPresenter.ef(this.a, r3);
            m.l("RecordPresenter", "addFilter " + RecordPresenter.bf(this.a) + ' ', new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ RecordPresenter b;

        public c(String r1, RecordPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.ycloud.api.common.a r0 = new com.ycloud.api.common.a(com.yy.base.g.b);
            r0.c(this.a);
            com.ycloud.gpuimagefilter.filter.m r1 = r0.a();
            RecordPresenter r2 = this.b;
            Intrinsics.checkNotNullExpressionValue(r1, "filterSession");
            RecordPresenter.Ye(r2, r1);
            RecordPresenter.Ze(this.b, r1);
            RecordPresenter.Xe(this.b, r1);
            RecordPresenter.af(this.b, r1);
            r0.d(new d(this.a, r0, this.b));
            r0.e();
            m.l("RecordPresenter", "Start Process Image " + this.a, new Object[0]);
        }
    }

    @SourceDebugExtension
    static final class d implements com.ycloud.api.process.c {
        final /* synthetic */ String a;
        final /* synthetic */ com.ycloud.api.common.a b;
        final /* synthetic */ RecordPresenter c;

        static final class a implements Runnable {
            final /* synthetic */ RecordPresenter a;
            final /* synthetic */ Ref$ObjectRef<String> b;

            a(RecordPresenter r1, Ref$ObjectRef<String> r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.hiyo.record.record.viewmodel.a r0 = RecordPresenter.df(this.a);
                if (r0 == null) goto L6;
                int r1 = RecordPresenter.cf(this.a);
                String r2 = this.b.element;
                Intrinsics.checkNotNullExpressionValue(r2, "imagePath");
                r0.i2(r1, r2);
                return;
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ com.ycloud.api.common.a a;
            final /* synthetic */ String b;

            public b(com.ycloud.api.common.a r1, String r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.d(null);
                this.a.b();
                m.l("RecordPresenter", "release Process Image ", new Object[0]);
                w1.C(new File(this.b));     // Catch: Exception -> L5
                return;
            L5:
                m.w("RecordPresenter", "delete src File fail", new Object[0]);
            }
        }

        d(String r1, com.ycloud.api.common.a r2, RecordPresenter r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
        @Override // com.ycloud.api.process.c
        public final void a(Bitmap r7, String r8, int r9) {
            Ref$ObjectRef r10 = new Ref$ObjectRef();
            ?? r0 = new File(new File(this.a).getParentFile(), "take_" + System.currentTimeMillis() + "_process.jpg").getAbsolutePath();
            r10.element = r0;
            w1.B0(r7, r0);     // Catch: Throwable -> L5 Exception -> L7
        L4:
            r7.recycle();
            u.T(new b(this.b, this.a), 0, com.yy.weight.extensions.a.C2724a.b.a());
            m.l("RecordPresenter", "Process Image Finish " + ((String) r10.element), new Object[0]);
            u.W(new a(this.c, r10));
            return;
        L7:
            e = move-exception;
            m.c("RecordPresenter", "saveBitmapToJPG Error", e, new Object[0]);     // Catch: Throwable -> L5
            r10.element = this.a;     // Catch: Throwable -> L5
        L5:
            th = move-exception;
            r7.recycle();
            throw th;
        }
    }

    static {
        n = new a(null);
    }

    public RecordPresenter() {
        this.b = 1;
        this.c = -1;
        this.d = -1;
        this.f = -1;
        this.g = -1;
        this.h = "";
        this.i = 1.0f;
        this.j = "";
    }

    public static final /* synthetic */ void Xe(RecordPresenter r0, com.ycloud.gpuimagefilter.filter.m r1) {
        r0.ff(r1);
    }

    public static final /* synthetic */ void Ye(RecordPresenter r0, com.ycloud.gpuimagefilter.filter.m r1) {
        r0.gf(r1);
    }

    public static final /* synthetic */ void Ze(RecordPresenter r0, com.ycloud.gpuimagefilter.filter.m r1) {
        r0.hf(r1);
    }

    public static final /* synthetic */ void af(RecordPresenter r0, com.ycloud.gpuimagefilter.filter.m r1) {
        r0.jf(r1);
    }

    public static final /* synthetic */ int bf(RecordPresenter r0) {
        return r0.f;
    }

    public static final /* synthetic */ int cf(RecordPresenter r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.hiyo.record.record.viewmodel.a df(RecordPresenter r0) {
        return r0.a;
    }

    public static final /* synthetic */ void ef(RecordPresenter r0, int r1) {
        r0.f = r1;
    }

    private final void ff(com.ycloud.gpuimagefilter.filter.m r5) {
        int r0 = r5.a(5, "-1");
        HashMap r1 = new HashMap();
        r1.put(32, Float.valueOf(0.5f));
        r5.d(r0, r1);
    }

    private final void gf(com.ycloud.gpuimagefilter.filter.m r9) {
        if (this.f >= 0) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.h) == true) goto L9;
        int r0 = r9.a(10, "-1");
        HashMap r1 = new HashMap();
        Map<Integer, Object> r2 = new HashMap();
        r1.put("0:Intensity", Float.valueOf(this.i));
        r2.put(1, new String[]{this.h, null});
        r2.put(32, Float.valueOf(1.0f));
        r2.put(64, Boolean.FALSE);
        r2.put(2, r1);
        m.l("RecordPresenter", "mFilterId=%d, mFilterMap=%s", new Object[]{Integer.valueOf(r0), r2});
        r9.d(r0, r2);
        return;
    }

    private final void hf(com.ycloud.gpuimagefilter.filter.m r5) {
        if (this.c >= 0) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.j) == true) goto L9;
        int r0 = r5.a(8, "-1");
        HashMap r1 = new HashMap();
        r1.put(1, this.j);
        r5.d(r0, r1);
        return;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m799if(String r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new c(r5, this), 0, r0.a());
    }

    private final void jf(com.ycloud.gpuimagefilter.filter.m r5) {
        int r0 = r5.a(6, "-1");
        HashMap r1 = new HashMap();
        r1.put(32, Float.valueOf(0.3f));
        r5.d(r0, r1);
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void B1() {
        int r0 = this.k;
        if (r0 != 1) goto L6;
        this.k = 3;
        this.m = true;
        r0.p.a().w();
        m.l("RecordPresenter", "forcePauseRecord call forcepauseRecorde", new Object[0]);
        return;
    L6:
        if (r0 != 4) goto L13;
        this.k = 2;
        this.m = false;
        com.yy.hiyo.record.record.viewmodel.a r1 = this.a;
        if (r1 == null) goto L10;
        r1.kb();
    L10:
        m.l("RecordPresenter", "forcePauseRecord dircalbback", new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void B9() {
        this.l = 0;
        this.k = 4;
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void Bb(float r5) {
        if (r5 <= 1.0f) goto L5;
        r5 = r5 / 100.0f;
    L5:
        r0 r0 = r0.p.a();
        m.l("RecordPresenter", "changeBeatutyIntensity " + r5, new Object[0]);
        r0.r(r5);
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void C1(@NotNull String r3, float r4) {
        Intrinsics.checkNotNullParameter(r3, "path");
        if (this.f >= 0) goto L5;
        return;
    L5:
        this.h = r3;
        this.i = r4;
        r0.p.a().Y(this.f, r3, r4);
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public int D0() {
        return this.k;
    }

    @Override // com.yy.hiyo.videorecord.o
    public void H1(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "path");
        m799if(r2);
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public int H2(@NotNull String r12, long r13, long r15, boolean r17, long r18) {
        Intrinsics.checkNotNullParameter(r12, "path");
        int r1 = r0.p.a().R(r12, r13, r15, r17, r18);
        if (r1 < 0) goto L5;
        this.g = r1;
    L5:
        m.l("RecordPresenter", "setBackgroundMusic== " + this.g, new Object[0]);
        return r1;
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void H7(boolean r4) {
        m.l("RecordPresenter", "setAudioEnable== " + r4, new Object[0]);
        r0.p.a().t(r4);
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void I2(int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "path");
        r0 r0 = r0.p.a();
        int r1 = this.c;
        if (r1 < 0) goto L7;
        r0.O(r1);
        this.c = -1;
        this.d = -1;
        com.yy.hiyo.record.record.viewmodel.a r2 = this.a;
        if (r2 == null) goto L7;
        r2.G5(1);
    L7:
        int r3 = r0.p(r5);
        if (r3 < 0) goto L11;
        this.j = r5;
        this.c = r3;
        this.d = r4;
        m.l("RecordPresenter", "addMaskEffect " + this.c + ' ', new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void K2() {
        com.ycloud.datamanager.b.q().v();
        com.ycloud.datamanager.a.n().s();
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void L1() {
        m.l("RecordPresenter", "addThinFace", new Object[0]);
        r0.p.a().q();
    }

    @Override // com.yy.hiyo.videorecord.j
    public void M1(int r2) {
        this.k = 1;
        com.yy.hiyo.record.record.viewmodel.a r0 = this.a;
        if (r0 == null) goto L5;
        r0.M1(r2);
    L5:
        this.l = r2;
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void N1(@NotNull String r3, float r4) {
        Intrinsics.checkNotNullParameter(r3, "path");
        Z();
        this.h = r3;
        this.i = r4;
        r0.p.a().o(r3, r4, new b(this));
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void N5(float r5) {
        if (r5 <= 1.0f) goto L5;
        r5 = r5 / 100.0f;
    L5:
        r0 r0 = r0.p.a();
        m.l("RecordPresenter", "changeThinFaceIntensity " + r5, new Object[0]);
        r0.s(r5);
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void P3() {
        m.l("RecordPresenter", "addBeatuty", new Object[0]);
        r0.p.a().n();
    }

    @Override // com.yy.hiyo.videorecord.j
    public void S6(@NotNull String r1, @NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "tempFilePath");
        Intrinsics.checkNotNullParameter(r2, "coverPath");
    }

    @Override // com.yy.hiyo.videorecord.j
    public void Wv(@NotNull String r3, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "filepath");
        Intrinsics.checkNotNullParameter(r4, "coverPath");
        if (this.k != 3) goto L5;
    L10:
        com.yy.hiyo.record.record.viewmodel.a r6 = this.a;
        if (r6 == null) goto L13;
        r6.kb();
    L13:
        this.k = 2;
        this.m = false;
        return;
    L5:
        if (this.m == true) goto L10;
        com.yy.hiyo.record.record.viewmodel.a r0 = this.a;
        if (r0 == null) goto L13;
        r0.H3(this.d, r3, r4, r5);
        goto L13
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void Z() {
        if (this.f < 0) goto L6;
        r0.p.a().O(this.f);
        this.f = -1;
        m.l("RecordPresenter", "removeFilter", new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public int fb() {
        return this.l;
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void ie() {
        if (this.c < 0) goto L8;
        r0.p.a().O(this.c);
        this.c = -1;
        this.d = -1;
        m.l("RecordPresenter", "removeMaskEffect ", new Object[0]);
        com.yy.hiyo.record.record.viewmodel.a r0 = this.a;
        if (r0 == null) goto L9;
        r0.G5(1);
        return;
    L9:
        return;
    }

    public void kf() {
        r0 r0 = r0.p.a();
        r0.u();
        r0.S(null);
        m.l("RecordPresenter", "exitRecord", new Object[0]);
    }

    public void lf(@NotNull ViewGroup r3, @Nullable com.yy.hiyo.record.record.viewmodel.a r4) {
        Intrinsics.checkNotNullParameter(r3, "gView");
        r0 r0 = r0.p.a();
        r0.T(r3, 1);
        this.b = 1;
        this.a = r4;
        this.k = 0;
        r0.S(this);
        this.l = 0;
        m.l("RecordPresenter", "initVideoRecord", new Object[0]);
    }

    @Override // com.yy.hiyo.videorecord.g
    public void m0(int r2) {
        com.yy.hiyo.record.record.viewmodel.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.G5(r2);
        return;
    }

    public void mf() {
        m.l("RecordPresenter", "removeBackAudio", new Object[0]);
        if (this.g < 0) goto L6;
        r0.p.a().N(this.g);
        this.g = -1;
        return;
    }

    public void nf() {
        r0 r0 = r0.p.a();
        m.l("RecordPresenter", "takePhotoPick ", new Object[0]);
        r0.W(this);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        kf();
        b0.a.C();
        com.ycloud.api.common.g.i(false);
        r0.p.a().u();
        this.a = null;
    }

    public void onPause() {
        this.k = 3;
        r0.p.a().L();
    }

    public void onResume() {
        r0.p.a().M();
    }

    public void startRecord() {
        m.l("RecordPresenter", "startRecord ", new Object[0]);
        this.k = 1;
        this.l = 0;
        r0.p.a().U(this);
        this.l = 0;
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void stopRecord() {
        m.l("RecordPresenter", "stopRecord ", new Object[0]);
        this.k = 2;
        r0.p.a().v();
    }

    public void switchCamera() {
        r0.p.a().V();
    }

    @Override // com.yy.hiyo.videorecord.j
    public void v1() {
        this.k = 1;
        com.yy.hiyo.record.record.viewmodel.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.v1();
        return;
    }

    @Override // com.yy.hiyo.record.record.viewmodel.b
    public void x1(int r3, float r4) {
        r0.p.a().Q(r3, r4);
        m.l("RecordPresenter", "setAudioPlayVolume== " + this.g + "  " + r3 + ' ' + r4, new Object[0]);
    }
}
