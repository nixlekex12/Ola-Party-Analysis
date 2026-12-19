package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import com.bumptech.glide.request.target.k;
import com.bumptech.glide.util.l;
import com.bumptech.glide.util.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class h<TranscodeType> extends com.bumptech.glide.request.a<h<TranscodeType>> {
    protected static final com.bumptech.glide.request.i P = null;
    private final Context B;
    private final i C;
    private final Class<TranscodeType> D;
    private final c E;
    private final e F;

    @NonNull
    private j<?, ? super TranscodeType> G;

    @Nullable
    private Object H;

    @Nullable
    private List<com.bumptech.glide.request.h<TranscodeType>> I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    private h<TranscodeType> f834J;

    @Nullable
    private h<TranscodeType> K;

    @Nullable
    private Float L;
    private boolean M;
    private boolean N;
    private boolean O;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[Priority.values().length];
            b = r0;
            r0[Priority.LOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L20
        L34:
            b[Priority.NORMAL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L21
        L44:
            b[Priority.HIGH.ordinal()] = 3;     // Catch: NoSuchFieldError -> L22
        L54:
            b[Priority.IMMEDIATE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L23
        L10:
            int[] r4 = new int[ImageView.ScaleType.values().length];
            a = r4;
            r4[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L24
        L36:
            a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L25
        L42:
            a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L26
        L48:
            a[ImageView.ScaleType.FIT_START.ordinal()] = 4;     // Catch: NoSuchFieldError -> L27
        L32:
            a[ImageView.ScaleType.FIT_END.ordinal()] = 5;     // Catch: NoSuchFieldError -> L28
        L40:
            a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;     // Catch: NoSuchFieldError -> L29
        L52:
            a[ImageView.ScaleType.CENTER.ordinal()] = 7;     // Catch: NoSuchFieldError -> L30
        L38:
            a[ImageView.ScaleType.MATRIX.ordinal()] = 8;     // Catch: NoSuchFieldError -> L31
            return;
        }
    }

    static {
        P = new com.bumptech.glide.request.i().h(com.bumptech.glide.load.engine.h.c).c0(Priority.LOW).k0(true);
    }

    @SuppressLint({"CheckResult"})
    protected h(@NonNull c r2, i r3, Class<TranscodeType> r4, Context r5) {
        this.M = true;
        this.E = r2;
        this.C = r3;
        this.D = r4;
        this.B = r5;
        this.G = r3.s(r4);
        this.F = r2.j();
        y0(r3.q());
        s0(r3.r());
    }

    private <Y extends k<TranscodeType>> Y B0(@NonNull Y r2, @Nullable com.bumptech.glide.request.h<TranscodeType> r3, com.bumptech.glide.request.a<?> r4, Executor r5) {
        l.d(r2);
        if (this.N == false) goto L15;
        com.bumptech.glide.request.e r6 = t0(r2, r3, r4, r5);
        com.bumptech.glide.request.e r7 = r2.a();
        if (r6.h(r7) == true) goto L7;
    L12:
        this.C.o(r2);
        r2.h(r6);
        this.C.E(r2, r6);
        return r2;
    L7:
        if (E0(r4, r7) == true) goto L12;
        if (((com.bumptech.glide.request.e) l.d(r7)).isRunning() == true) goto L11;
        r7.e();
    L11:
        return r2;
    L15:
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    private boolean E0(com.bumptech.glide.request.a<?> r1, com.bumptech.glide.request.e r2) {
        if (r1.I() == false) goto L5;
    L7:
        return false;
    L5:
        if (r2.b() == false) goto L7;
        return true;
    }

    @NonNull
    private h<TranscodeType> L0(@Nullable Object r2) {
        if (G() == true) goto L5;
        this.H = r2;
        this.N = true;
        return g0();
    L5:
        return w0().L0(r2);
    }

    private com.bumptech.glide.request.e M0(Object r18, k<TranscodeType> r19, com.bumptech.glide.request.h<TranscodeType> r20, com.bumptech.glide.request.a<?> r21, RequestCoordinator r22, j<?, ? super TranscodeType> r23, Priority r24, int r25, int r26, Executor r27) {
        Context r1 = this.B;
        e r2 = this.F;
        return SingleRequest.y(r1, r2, r18, this.H, this.D, r21, r25, r26, r24, r19, r20, this.I, r22, r2.f(), r23.c(), r27);
    }

    private com.bumptech.glide.request.e t0(k<TranscodeType> r12, @Nullable com.bumptech.glide.request.h<TranscodeType> r13, com.bumptech.glide.request.a<?> r14, Executor r15) {
        return u0(new Object(), r12, r13, null, this.G, r14.y(), r14.v(), r14.u(), r14, r15);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.bumptech.glide.request.e u0(Object r24, k<TranscodeType> r25, @Nullable com.bumptech.glide.request.h<TranscodeType> r26, @Nullable RequestCoordinator r27, j<?, ? super TranscodeType> r28, Priority r29, int r30, int r31, com.bumptech.glide.request.a<?> r32, Executor r33) {
        if (this.K == null) goto L5;
        RequestCoordinator r4 = new com.bumptech.glide.request.b(r24, r27);
        RequestCoordinator r15 = r4;
    L6:
        com.bumptech.glide.request.e r0 = v0(r24, r25, r26, r4, r28, r29, r30, r31, r32, r33);
        if (r15 != null) goto L9;
        return r0;
    L9:
        int r1 = this.K.v();
        int r2 = this.K.u();
        if (m.y(r30, r31) == true) goto L12;
    L14:
        h<TranscodeType> r12 = this.K;
        com.bumptech.glide.request.b r3 = r15;
        r3.o(r0, r12.u0(r24, r25, r26, r3, r12.G, r12.y(), r1, r2, this.K, r33));
        return r3;
    L12:
        if (this.K.R() == true) goto L14;
        r1 = r32.v();
        r2 = r32.u();
        goto L14
    L5:
        r15 = null;
        r4 = r27;
        goto L6
    }

    private com.bumptech.glide.request.e v0(Object r19, k<TranscodeType> r20, com.bumptech.glide.request.h<TranscodeType> r21, @Nullable RequestCoordinator r22, j<?, ? super TranscodeType> r23, Priority r24, int r25, int r26, com.bumptech.glide.request.a<?> r27, Executor r28) {
        h<TranscodeType> r0 = this.f834J;
        if (r0 == null) goto L24;
        if (this.O == true) goto L22;
        j<?, ? super TranscodeType> r1 = r0.G;
        if (r0.M == false) goto L9;
        j<?, ? super TranscodeType> r14 = r23;
    L11:
        if (r0.J() == false) goto L13;
        Priority r2 = this.f834J.y();
    L14:
        Priority r15 = r2;
        int r3 = this.f834J.v();
        int r4 = this.f834J.u();
        if (m.y(r25, r26) == true) goto L17;
    L19:
        com.bumptech.glide.request.k r10 = new com.bumptech.glide.request.k(r19, r22);
        com.bumptech.glide.request.e r11 = M0(r19, r20, r21, r27, r10, r23, r24, r25, r26, r28);
        this.O = true;
        h<TranscodeType> r9 = this.f834J;
        j<?, ? super TranscodeType> r5 = r14;
        com.bumptech.glide.request.e r6 = r9.u0(r19, r20, r21, r10, r5, r15, r3, r4, r9, r28);
        this.O = false;
        r10.n(r11, r6);
        return r10;
    L17:
        if (this.f834J.R() == true) goto L19;
        r3 = r27.v();
        r4 = r27.u();
        goto L19
    L13:
        r2 = x0(r24);
        goto L14
    L9:
        r14 = r1;
        goto L11
    L22:
        throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
    L24:
        if (this.L == null) goto L28;
        com.bumptech.glide.request.k r16 = new com.bumptech.glide.request.k(r19, r22);
        r16.n(M0(r19, r20, r21, r27, r16, r23, r24, r25, r26, r28), M0(r19, r20, r21, r27.f().j0(this.L.floatValue()), r16, r23, x0(r24), r25, r26, r28));
        return r16;
    L28:
        return M0(r19, r20, r21, r27, r22, r23, r24, r25, r26, r28);
    }

    @NonNull
    private Priority x0(@NonNull Priority r3) {
        int r4 = a.b[r3.ordinal()];
        if (r4 == 1) goto L18;
        if (r4 == 2) goto L16;
        if (r4 == 3) goto L14;
        if (r4 == 4) goto L14;
        throw new IllegalArgumentException("unknown priority: " + y());
    L14:
        return Priority.IMMEDIATE;
    L16:
        return Priority.HIGH;
    L18:
        return Priority.NORMAL;
    }

    @SuppressLint({"CheckResult"})
    private void y0(List<com.bumptech.glide.request.h<Object>> r2) {
        Iterator<com.bumptech.glide.request.h<Object>> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0((com.bumptech.glide.request.h) r3.next());
        goto L4
    }

    @NonNull
    public <Y extends k<TranscodeType>> Y A0(@NonNull Y r3) {
        return (Y) C0(r3, null, com.bumptech.glide.util.e.b());
    }

    @NonNull
    <Y extends k<TranscodeType>> Y C0(@NonNull Y r1, @Nullable com.bumptech.glide.request.h<TranscodeType> r2, Executor r3) {
        return (Y) B0(r1, r2, this, r3);
    }

    @NonNull
    public com.bumptech.glide.request.target.l<ImageView, TranscodeType> D0(@NonNull ImageView r4) {
        m.b();
        l.d(r4);
        if (Q() == false) goto L5;
        com.bumptech.glide.request.a r0 = this;
    L16:
        return (com.bumptech.glide.request.target.l) B0(this.F.a(r4, this.D), null, r0, com.bumptech.glide.util.e.b());
    L5:
        if (O() == true) goto L7;
        r0 = this;
        goto L16
    L7:
        if (r4.getScaleType() != null) goto L9;
        r0 = this;
        goto L16
    L9:
        switch(a.a[r4.getScaleType().ordinal()]) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L11;
            case 5: goto L11;
            case 6: goto L12;
            default: goto L19;
        };
    L11:
        r0 = f().V();
        goto L16
    L12:
        r0 = f().U();
        goto L16
    L13:
        r0 = f().T();
        goto L16
    L19:
        r0 = this;
        goto L16
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> F0(@Nullable com.bumptech.glide.request.h<TranscodeType> r2) {
        if (G() == true) goto L5;
        this.I = null;
        return r0(r2);
    L5:
        return w0().F0(r2);
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> G0(@Nullable Uri r1) {
        return L0(r1);
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> H0(@Nullable @DrawableRes @RawRes Integer r2) {
        return L0(r2).s0(com.bumptech.glide.request.i.t0(com.bumptech.glide.signature.a.c(this.B)));
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> I0(@Nullable Object r1) {
        return L0(r1);
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> J0(@Nullable String r1) {
        return L0(r1);
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> K0(@Nullable byte[] r2) {
        h<TranscodeType> r3 = L0(r2);
        if (r3.H() == true) goto L6;
        r3 = r3.s0(com.bumptech.glide.request.i.s0(com.bumptech.glide.load.engine.h.b));
    L6:
        if (r3.N() == false) goto L8;
        return r3;
    L8:
        return r3.s0(com.bumptech.glide.request.i.u0(true));
    }

    @NonNull
    public k<TranscodeType> N0() {
        return O0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    public k<TranscodeType> O0(int r2, int r3) {
        return A0(com.bumptech.glide.request.target.h.f(this.C, r2, r3));
    }

    @NonNull
    public com.bumptech.glide.request.d<TranscodeType> P0() {
        return Q0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    public com.bumptech.glide.request.d<TranscodeType> Q0(int r2, int r3) {
        com.bumptech.glide.request.f r0 = new com.bumptech.glide.request.f(r2, r3);
        return (com.bumptech.glide.request.d) C0(r0, r0, com.bumptech.glide.util.e.a());
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> R0(@Nullable h<TranscodeType> r2) {
        if (G() == true) goto L5;
        this.f834J = r2;
        return g0();
    L5:
        return w0().R0(r2);
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> S0(@NonNull j<?, ? super TranscodeType> r2) {
        if (G() == true) goto L5;
        this.G = (j) l.d(r2);
        this.M = false;
        return g0();
    L5:
        return w0().S0(r2);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a b(@NonNull com.bumptech.glide.request.a r1) {
        return s0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @CheckResult
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return w0();
    }

    @Override // com.bumptech.glide.request.a
    public boolean equals(Object r4) {
        if ((r4 instanceof h) == false) goto L26;
        h r5 = (h) r4;
        if (super.equals(r5) == true) goto L7;
        return false;
    L7:
        if (Objects.equals(this.D, r5.D) == true) goto L9;
        return false;
    L9:
        if (this.G.equals(r5.G) == true) goto L11;
        return false;
    L11:
        if (Objects.equals(this.H, r5.H) == true) goto L13;
        return false;
    L13:
        if (Objects.equals(this.I, r5.I) == true) goto L15;
        return false;
    L15:
        if (Objects.equals(this.f834J, r5.f834J) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.K, r5.K) == true) goto L19;
        return false;
    L19:
        if (Objects.equals(this.L, r5.L) == true) goto L21;
        return false;
    L21:
        if (this.M == r5.M) goto L23;
        return false;
    L23:
        if (this.N != r5.N) goto L36;
        return true;
    L36:
        return false;
    L26:
        return false;
    }

    @Override // com.bumptech.glide.request.a
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a f() {
        return w0();
    }

    @Override // com.bumptech.glide.request.a
    public int hashCode() {
        int r0 = super.hashCode();
        int r1 = m.s(this.D, r0);
        int r2 = m.s(this.G, r1);
        int r3 = m.s(this.H, r2);
        int r4 = m.s(this.I, r3);
        int r5 = m.s(this.f834J, r4);
        int r6 = m.s(this.K, r5);
        int r7 = m.s(this.L, r6);
        int r8 = m.t(this.M, r7);
        return m.t(this.N, r8);
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> r0(@Nullable com.bumptech.glide.request.h<TranscodeType> r2) {
        if (G() == true) goto L5;
        if (r2 == null) goto L12;
        if (this.I != null) goto L10;
        this.I = new ArrayList();
    L10:
        this.I.add(r2);
    L12:
        return g0();
    L5:
        return w0().r0(r2);
    }

    @NonNull
    @CheckResult
    public h<TranscodeType> s0(@NonNull com.bumptech.glide.request.a<?> r1) {
        l.d(r1);
        return (h) super.b(r1);
    }

    @CheckResult
    public h<TranscodeType> w0() {
        h<TranscodeType> r0 = (h) super.f();
        r0.G = r0.G.b();
        if (r0.I == null) goto L5;
        r0.I = new ArrayList(r0.I);
    L5:
        h<TranscodeType> r1 = r0.f834J;
        if (r1 == null) goto L8;
        r0.f834J = r1.w0();
    L8:
        h<TranscodeType> r2 = r0.K;
        if (r2 == null) goto L11;
        r0.K = r2.w0();
    L11:
        return r0;
    }

    @Deprecated
    public com.bumptech.glide.request.d<TranscodeType> z0(int r1, int r2) {
        return Q0(r1, r2);
    }
}
