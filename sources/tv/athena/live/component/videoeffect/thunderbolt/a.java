package tv.athena.live.component.videoeffect.thunderbolt;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.thunder.livesdk.ThunderEngine;
import java.util.HashMap;
import tv.athena.live.component.videoeffect.thunderbolt.beauty.m;
import tv.athena.live.component.videoeffect.thunderbolt.beauty.o;
import tv.athena.live.component.videoeffect.thunderbolt.beauty.p;

/* JADX INFO: loaded from: classes12.dex */
public class a {
    private m a;
    private tv.athena.live.component.videoeffect.render.a b;
    private float c;
    private final Handler d;
    private tv.athena.live.component.videoeffect.render.b e;
    private tv.athena.live.component.videoeffect.thunderbolt.face.a f;

    /* JADX INFO: renamed from: tv.athena.live.component.videoeffect.thunderbolt.a$a, reason: collision with other inner class name */
    class C2871a implements o {
        final /* synthetic */ a a;

        C2871a(a r1) {
            this.a = r1;
        }

        @Override // tv.athena.live.component.videoeffect.thunderbolt.beauty.o
        public void a() {
            tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", " === mGpuBeauty finishInit() === ");
            if (a.a(this.a) != null) goto L5;
            return;
        L5:
            if (a.b(this.a) == null) goto L9;
            a r0 = this.a;
            r0.d(a.a(r0));
            a r1 = this.a;
            r1.i(a.c(r1));
            return;
        }

        @Override // tv.athena.live.component.videoeffect.thunderbolt.beauty.o
        public void destroy() {
        }
    }

    public a(@NonNull tv.athena.live.component.videoeffect.render.b r3) {
        this.d = new Handler(Looper.getMainLooper());
        this.e = r3;
    }

    static /* synthetic */ tv.athena.live.component.videoeffect.render.a a(a r0) {
        return r0.b;
    }

    static /* synthetic */ m b(a r0) {
        return r0.a;
    }

    static /* synthetic */ float c(a r0) {
        return r0.c;
    }

    public void d(tv.athena.live.component.videoeffect.render.a r4) {
        monitor-enter(this);
        m r0 = this.a;     // Catch: Throwable -> L39
        if (r0 != null) goto L9;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "GpuBeauty null");     // Catch: Throwable -> L39
        this.b = r4;     // Catch: Throwable -> L39
        monitor-exit(this);     // Catch: Throwable -> L39
        return;
    L9:
        if (r4 != null) goto L13;
        r0.U(null);     // Catch: Throwable -> L39
        this.a.O("");     // Catch: Throwable -> L39
        this.a.F(0.0f);     // Catch: Throwable -> L39
        this.a.H(null);     // Catch: Throwable -> L39
        this.a.J(null);     // Catch: Throwable -> L39
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "consume null param");     // Catch: Throwable -> L39
        monitor-exit(this);     // Catch: Throwable -> L39
        return;
    L13:
        this.b = null;     // Catch: Throwable -> L39
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "consume->" + r4);     // Catch: Throwable -> L39
        if ("invalid".equals(r4.a) == true) goto L16;
        this.a.U(r4.a);     // Catch: Throwable -> L39
    L16:
        "invalid".equals(r4.e);     // Catch: Throwable -> L39
        if ("invalid".equals(r4.b) == true) goto L19;
        this.a.O(r4.b);     // Catch: Throwable -> L39
    L19:
        float r1 = r4.g;     // Catch: Throwable -> L39
        if (r1 == (-1.0f)) goto L22;
        this.a.X(r1);     // Catch: Throwable -> L39
    L22:
        float r2 = r4.c;     // Catch: Throwable -> L39
        if (r2 == (-1.0f)) goto L25;
        this.a.Q(r2);     // Catch: Throwable -> L39
    L25:
        float r3 = r4.f;     // Catch: Throwable -> L39
        if (r3 == (-1.0f)) goto L28;
        this.a.F(r3);     // Catch: Throwable -> L39
    L28:
        float r5 = r4.g;     // Catch: Throwable -> L39
        if (r5 == (-1.0f)) goto L31;
        this.a.X(r5);     // Catch: Throwable -> L39
    L31:
        HashMap<Integer, Float> r6 = r4.i;     // Catch: Throwable -> L39
        if (r6 == null) goto L34;
        this.a.J(r6);     // Catch: Throwable -> L39
    L37:
        monitor-exit(this);     // Catch: Throwable -> L39
        return;
    L34:
        HashMap<Integer, Float> r7 = r4.h;     // Catch: Throwable -> L39
        if (r7 == null) goto L37;
        this.a.H(r7);     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        throw th;
    }

    public void e() {
        m();
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "*** FaceBeautyConsumer.destroy() ***");
    }

    public void f(String r2, tv.athena.live.component.videoeffect.a r3) {
        monitor-enter(this);
        m r0 = this.a;     // Catch: Throwable -> L16
        if (r0 != null) goto L8;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "playARGiftEffect gpuBeauty mGpuBeauty = null");     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L8:
        tv.athena.live.component.videoeffect.thunderbolt.beauty.a r1 = r0.r();     // Catch: Throwable -> L16
        if (r1 != null) goto L13;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "playARGiftEffect arGiftRender = null");     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L13:
        r1.f(r2, r3);     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public void g(tv.athena.live.component.videoeffect.thunderbolt.face.a r2) {
        this.f = r2;
        monitor-enter(this);
        m r0 = this.a;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.G(r2);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void h(float[] r2, float[] r3) {
        monitor-enter(this);
        m r0 = this.a;     // Catch: Throwable -> L16
        if (r0 != null) goto L8;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "setFacePoints gpuBeauty mGpuBeauty = null");     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L8:
        tv.athena.live.component.videoeffect.thunderbolt.beauty.a r1 = r0.r();     // Catch: Throwable -> L16
        if (r1 != null) goto L13;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "setFacePoints arGiftRender = null");     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L13:
        r1.g(r2, r3);     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public void i(float r3) {
        monitor-enter(this);
        m r0 = this.a;     // Catch: Throwable -> L11
        if (r0 != null) goto L8;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "setFilterBeauty6Param gpuBeauty mGpuBeauty = null");     // Catch: Throwable -> L11
        this.c = r3;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L8:
        r0.L(r3);     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void j(boolean r2) {
        monitor-enter(this);
        m r0 = this.a;     // Catch: Throwable -> L16
        if (r0 != null) goto L8;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "setNeedDefaultFace gpuBeauty mGpuBeauty = null");     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L8:
        tv.athena.live.component.videoeffect.thunderbolt.beauty.a r1 = r0.r();     // Catch: Throwable -> L16
        if (r1 != null) goto L13;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "setNeedDefaultFace arGiftRender = null");     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L13:
        r1.i(r2);     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public void k(p r2) {
        monitor-enter(this);
        m r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.N(r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void l() {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "*** FaceBeautyConsumer.start() ***");
        this.a = new m();
        monitor-enter(this);
        m r0 = this.a;     // Catch: Throwable -> L15
        if (r0 != null) goto L9;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "start()--------mGpuBeauty == null");     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return;
    L9:
        r0.M(this.e.j());     // Catch: Throwable -> L15
        this.a.T(this.e.k());     // Catch: Throwable -> L15
        this.a.G(this.f);     // Catch: Throwable -> L15
        ThunderEngine r1 = tv.athena.live.basesdk.thunderblotwrapper.e.h.e();     // Catch: Throwable -> L15
        if (r1 == null) goto L12;
        r1.registerVideoCaptureTextureObserver(this.a);     // Catch: Throwable -> L15
    L12:
        this.a.S(new C2871a(this));     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public void m() {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("FaceBeautyConsumer", "*** FaceBeautyConsumer.stop() ***");
        ThunderEngine r0 = tv.athena.live.basesdk.thunderblotwrapper.e.h.e();
        if (r0 == null) goto L5;
        r0.registerVideoCaptureTextureObserver(null);
    L5:
        monitor-enter(this);
        this.a = null;     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        this.b = null;
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
