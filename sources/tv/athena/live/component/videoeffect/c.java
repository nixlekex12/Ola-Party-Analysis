package tv.athena.live.component.videoeffect;

import android.content.Context;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.orangefilter.OrangeFilter;
import com.venus.Venus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.component.videoeffect.thunderbolt.beauty.p;
import tv.athena.live.component.videoeffect.thunderbolt.e;
import tv.athena.live.vsprotocol.ATHFaceDetectionResult;

/* JADX INFO: loaded from: classes12.dex */
public class c {
    private tv.athena.live.component.videoeffect.thunderbolt.a a;
    private e b;
    private t c;
    private boolean d;
    private final tv.athena.live.basesdk.thunderblotwrapper.a e;
    private final p f;

    class a implements OrangeFilter.OF_LogListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.orangefilter.OrangeFilter.OF_LogListener
        public void logCallBackFunc(String r2) {
            tv.athena.live.component.videoeffect.thunderbolt.util.a.c("OF_SDK", r2);
        }

        @Override // com.orangefilter.OrangeFilter.OF_LogListener
        public void logCallBackFunc2(String r2, int r3) {
            tv.athena.live.component.videoeffect.thunderbolt.util.a.c("OF_SDK", r2 + " i = " + r3);
        }
    }

    class b extends tv.athena.live.basesdk.thunderblotwrapper.a {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // tv.athena.live.basesdk.thunderblotwrapper.a
        public void e() {
            tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectManager", "********** Preview.onStart() **********");
            c.b(this.a);
        }

        @Override // tv.athena.live.basesdk.thunderblotwrapper.a
        public void f() {
            tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectManager", "********** Preview.onStop() **********");
            c.c(this.a);
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.component.videoeffect.c$c, reason: collision with other inner class name */
    class C2869c implements p {
        final /* synthetic */ c a;

        C2869c(c r1) {
            this.a = r1;
        }

        @Override // tv.athena.live.component.videoeffect.thunderbolt.beauty.p
        public void a(String r1, int r2, int r3) {
        }

        @Override // tv.athena.live.component.videoeffect.thunderbolt.beauty.p
        public void b(int r2) {
            if (1 != r2) goto L7;
            t r3 = c.d(this.a);
            Boolean r0 = Boolean.TRUE;
        L5:
            r3.n(r0);
            return;
        L7:
            if (2 != r2) goto L10;
            r3 = c.d(this.a);
            r0 = Boolean.FALSE;
            goto L5
        }
    }

    public c(Context r4, tv.athena.live.component.videoeffect.render.b r5) {
        this.c = new t();
        b r0 = new b(this);
        this.e = r0;
        this.f = new C2869c(this);
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectManager", "new VideoEffectManager()");
        if (r5.l() == false) goto L5;
        this.b = new e(r4, r5);
    L5:
        this.a = new tv.athena.live.component.videoeffect.thunderbolt.a(r5);
        tv.athena.live.basesdk.thunderblotwrapper.e r6 = tv.athena.live.basesdk.thunderblotwrapper.e.h;
        tv.athena.live.basesdk.thunderblotwrapper.b r7 = r6.c();
        if (r7 == null) goto L10;
        r7.g(r0);
        if (r6.d() == false) goto L10;
        r0.e();
    L10:
        OrangeFilter.setLogCallback(new a(this));
        Venus.setLogLevel(4);
        Venus.setLogCallback(new tv.athena.live.component.videoeffect.b());
    }

    public static /* synthetic */ void a(String r0) {
        g(r0);
    }

    static /* synthetic */ void b(c r0) {
        r0.j();
    }

    static /* synthetic */ void c(c r0) {
        r0.o();
    }

    static /* synthetic */ t d(c r0) {
        return r0.c;
    }

    private static /* synthetic */ void g(String r1) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VENUS_SDK", r1);
    }

    private void j() {
        if (this.d == true) goto L14;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectManager", "=== register ===");
        this.d = true;
        e r0 = this.b;
        if (r0 == null) goto L7;
        r0.n();
    L7:
        tv.athena.live.component.videoeffect.thunderbolt.a r1 = this.a;
        if (r1 == null) goto L16;
        e r2 = this.b;
        if (r2 == null) goto L12;
        tv.athena.live.component.videoeffect.thunderbolt.face.a r3 = r2.f();
    L13:
        r1.g(r3);
        this.a.k(this.f);
        this.a.l();
        return;
    L12:
        r3 = null;
        goto L13
    L16:
        return;
    L14:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("VideoEffectManager", "Error ****** Lost unRegister *******");
        o();
        j();
    }

    private void o() {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("VideoEffectManager", "=== unRegister ===");
        this.d = false;
        e r0 = this.b;
        if (r0 == null) goto L5;
        r0.o();
    L5:
        tv.athena.live.component.videoeffect.thunderbolt.a r1 = this.a;
        if (r1 == null) goto L9;
        r1.m();
        return;
    }

    public void e(tv.athena.live.component.videoeffect.render.a r3) {
        tv.athena.live.component.videoeffect.thunderbolt.a r0 = this.a;
        if (r0 == null) goto L5;
        r0.d(r3);
        return;
    L5:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("VideoEffectManager", "Ignore consumeFaceEffect: " + r3);
    }

    public void f() {
        tv.athena.live.component.videoeffect.thunderbolt.a r0 = this.a;
        if (r0 == null) goto L5;
        r0.g(null);
        this.a.k(null);
        this.a.e();
        this.a = null;
    L5:
        e r1 = this.b;
        if (r1 == null) goto L8;
        r1.e();
        this.b = null;
    L8:
        tv.athena.live.basesdk.thunderblotwrapper.e.h.c().i(this.e);
        this.d = false;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("VideoEffectManager", "===== destroy() =======");
    }

    public void h(u<ATHFaceDetectionResult> r2) {
        e r0 = this.b;
        if (r0 == null) goto L6;
        r0.l(r2);
        return;
    }

    public void i(@NotNull String r2, @Nullable tv.athena.live.component.videoeffect.a r3) {
        tv.athena.live.component.videoeffect.thunderbolt.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.f(r2, r3);
        return;
    }

    public void k(u<ATHFaceDetectionResult> r2) {
        e r0 = this.b;
        if (r0 == null) goto L6;
        r0.m(r2);
        return;
    }

    public void l(@NotNull float[] r2, @NotNull float[] r3) {
        tv.athena.live.component.videoeffect.thunderbolt.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.h(r2, r3);
        return;
    }

    public void m(float r3) {
        tv.athena.live.component.videoeffect.thunderbolt.a r0 = this.a;
        if (r0 == null) goto L5;
        r0.i(r3);
        return;
    L5:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("VideoEffectManager", "Ignore setFilterBeauty6Param: " + r3);
    }

    public void n(boolean r2) {
        tv.athena.live.component.videoeffect.thunderbolt.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.j(r2);
        return;
    }
}
