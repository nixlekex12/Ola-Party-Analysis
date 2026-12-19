package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EH implements Y6 {
    public static byte[] A0O;
    public static String[] A0P;
    public float A00;
    public int A01;
    public int A02;
    public Surface A03;
    public SurfaceHolder A04;
    public TextureView A05;
    public Format A06;
    public Format A07;
    public AT A08;
    public BC A09;
    public BC A0A;
    public InterfaceC3278Eq A0B;
    public List<C3299Fn> A0C;
    public boolean A0D;
    public final Handler A0E;
    public final Y6 A0F;
    public final Y4 A0G;
    public final Y2 A0H;
    public final CopyOnWriteArraySet<InterfaceC3183Aj> A0I;
    public final CopyOnWriteArraySet<DZ> A0J;
    public final CopyOnWriteArraySet<InterfaceC3303Fr> A0K;
    public final CopyOnWriteArraySet<InterfaceC3365Id> A0L;
    public final CopyOnWriteArraySet<IU> A0M;
    public final Y5[] A0N;

    public static String A07(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0O, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 43);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0F() {
        A0O = new byte[]{126, -108, -104, -101, -105, -112, 112, -93, -102, 123, -105, -116, -92, -112, -99, -101, -67, -70, -82, -87, -85, -83, -100, -83, -64, -68, -67, -70, -83, -108, -79, -69, -68, -83, -74, -83, -70, 104, -87, -76, -70, -83, -87, -84, -63, 104, -67, -74, -69, -83, -68, 104, -73, -70, 104, -70, -83, -72, -76, -87, -85, -83, -84, 118, -65, -62, -62, -86, -57, -47, -46, -61, -52, -61, -48};
    }

    static {
        A0P = new String[]{"lFtWnCG46R5C0jFE4zUJTczpshBUtUUT", "lFOjdTcG38zZaGgojgc5eL5kqXnhZEZM", "wiGcXWoorOPZSjIllCfsaL8Ty45qvpEz", "HHU7rub9nESY9ymWNpU", "JQeT3oVWTWkCraIQT5Bxb1arMPILFYIY", "gEu", "Qio0MMI", "OwWxnbSWAOR1YegRtIWYLQC56lcDaoDA"};
        A0F();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public EH(AC r7, AbstractC3320Gj r8, InterfaceC31659r r9, InterfaceC3202Bc<FrameworkMediaCrypto> r10) {
        this(r7, r8, r9, r10, new AI());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public EH(AC r8, AbstractC3320Gj r9, InterfaceC31659r r10, InterfaceC3202Bc<FrameworkMediaCrypto> r11, AI r12) {
        this(r8, r9, r10, r11, r12, InterfaceC3339Hd.A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public EH(AC r13, AbstractC3320Gj r14, InterfaceC31659r r15, InterfaceC3202Bc<FrameworkMediaCrypto> r16, AI r17, InterfaceC3339Hd r18) {
        Y4 r7 = new Y4(this, null);
        this.A0G = r7;
        this.A0M = new CopyOnWriteArraySet();
        this.A0K = new CopyOnWriteArraySet();
        this.A0J = new CopyOnWriteArraySet();
        CopyOnWriteArraySet<InterfaceC3365Id> r3 = new CopyOnWriteArraySet();
        this.A0L = r3;
        CopyOnWriteArraySet<InterfaceC3183Aj> r2 = new CopyOnWriteArraySet();
        this.A0I = r2;
        if (Looper.myLooper() == null) goto L9;
        Looper r0 = Looper.myLooper();
    L5:
        Handler r6 = new Handler(r0);
        this.A0E = r6;
        Y5[] r1 = r13.A4l(r6, r7, r7, r7, r7, r16);
        this.A0N = r1;
        this.A00 = 1.0f;
        this.A01 = 0;
        this.A08 = AT.A04;
        this.A02 = 1;
        this.A0C = Collections.emptyList();
        EJ r4 = A02(r1, r14, r15, r18);
        this.A0F = r4;
        Y2 r5 = r17.A00(r4, r18);
        this.A0H = r5;
        A3Q(r5);
        r3.add(r5);
        r2.add(r5);
        A0I(r5);
        if (0 != 0) goto L8;
        return;
    L8:
        throw new NullPointerException(A07(64, 11, 51));
    L9:
        r0 = Looper.getMainLooper();
        goto L5
    }

    public static /* synthetic */ int A00(EH r0, int r1) {
        r0.A01 = r1;
        return r1;
    }

    public static /* synthetic */ Surface A01(EH r0) {
        return r0.A03;
    }

    private final EJ A02(Y5[] r2, AbstractC3320Gj r3, InterfaceC31659r r4, InterfaceC3339Hd r5) {
        return new EJ(r2, r3, r4, r5);
    }

    public static /* synthetic */ Format A03(EH r0, Format r1) {
        r0.A07 = r1;
        return r1;
    }

    public static /* synthetic */ Format A04(EH r0, Format r1) {
        r0.A06 = r1;
        return r1;
    }

    public static /* synthetic */ BC A05(EH r0, BC r1) {
        r0.A0A = r1;
        return r1;
    }

    public static /* synthetic */ BC A06(EH r0, BC r1) {
        r0.A09 = r1;
        return r1;
    }

    public static /* synthetic */ List A08(EH r0, List r1) {
        r0.A0C = r1;
        return r1;
    }

    public static /* synthetic */ CopyOnWriteArraySet A09(EH r0) {
        return r0.A0K;
    }

    public static /* synthetic */ CopyOnWriteArraySet A0A(EH r0) {
        return r0.A0J;
    }

    public static /* synthetic */ CopyOnWriteArraySet A0B(EH r0) {
        return r0.A0L;
    }

    public static /* synthetic */ CopyOnWriteArraySet A0C(EH r0) {
        return r0.A0M;
    }

    public static /* synthetic */ CopyOnWriteArraySet A0D(EH r0) {
        return r0.A0I;
    }

    private void A0E() {
        TextureView r0 = this.A05;
        if (r0 != null) goto L5;
    L8:
        SurfaceHolder r4 = this.A04;
        String[] r2 = A0P;
        String r1 = r2[6];
        String r3 = r2[5];
        if (r1.length() == r3.length()) goto L18;
        String[] r5 = A0P;
        r5[1] = "ra3xydJ7kWhmMtg1TaM66w1JFa1gUTH7";
        r5[7] = "B2AnWPBfK4McGvg4VvevfKURx5PgHrL6";
        if (r4 == null) goto L19;
        Y4 r6 = this.A0G;
        if (A0P[3].length() == 30) goto L18;
        A0P[2] = "TkNVmSJ94eiWQtufXtm52Md27gR86DeI";
        r4.removeCallback(r6);
        this.A04 = null;
        return;
    L19:
        return;
    L18:
        throw new RuntimeException();
    L5:
        if (r0.getSurfaceTextureListener() == this.A0G) goto L16;
        Log.w(A07(0, 15, 0), A07(15, 49, 29));
    L7:
        this.A05 = null;
        goto L8
    L16:
        this.A05.setSurfaceTextureListener(null);
        goto L7
    }

    private void A0G(Surface r8, boolean r9) {
        ArrayList r5 = new ArrayList();
        Y5[] r6 = this.A0N;
        int r4 = r6.length;
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L8;
        Y5 r2 = r6[r3];
        if (r2.A8C() != 2) goto L7;
        r5.add(this.A0F.A4f(r2).A06(1).A07(r8).A05());
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        Surface r0 = this.A03;
        if (r0 == null) goto L19;
        if (r0 == r8) goto L19;
        Iterator r1 = r5.iterator();     // Catch: InterruptedException -> L15
    L13:
        if (r1.hasNext() == false) goto L17;
        ((A8) r1.next()).A0C();     // Catch: InterruptedException -> L15
    L17:
        if (this.A0D == false) goto L19;
        this.A03.release();
    L15:
        Thread.currentThread().interrupt();
    L19:
        this.A03 = r8;
        this.A0D = r9;
    }

    public static /* synthetic */ void A0H(EH r0, Surface r1, boolean r2) {
        r0.A0G(r1, r2);
    }

    private final void A0I(DZ r2) {
        this.A0J.add(r2);
    }

    public final int A0J() {
        return this.A01;
    }

    public final Format A0K() {
        return this.A06;
    }

    public final Format A0L() {
        return this.A07;
    }

    public final void A0M() {
        AGa(false);
    }

    public final void A0N(float r7) {
        this.A00 = r7;
        Y5[] r5 = this.A0N;
        int r4 = r5.length;
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L8;
        Y5 r2 = r5[r3];
        if (r2.A8C() != 1) goto L7;
        this.A0F.A4f(r2).A06(2).A07(Float.valueOf(r7)).A05();
    L7:
        r3 = r3 + 1;
        goto L3
    }

    public final void A0O(Surface r2) {
        A0E();
        A0G(r2, false);
    }

    public final void A0P(InterfaceC3278Eq r2) {
        AE5(r2, true, true);
    }

    public final void A0Q(IU r2) {
        this.A0M.add(r2);
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final void A3Q(A0 r2) {
        this.A0F.A3Q(r2);
    }

    @Override // com.facebook.ads.redexgen.X.Y6
    public final A8 A4f(A7 r2) {
        return this.A0F.A4f(r2);
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final int A6B() {
        return this.A0F.A6B();
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final long A6C() {
        return this.A0F.A6C();
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final long A6Y() {
        return this.A0F.A6Y();
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final int A6a() {
        return this.A0F.A6a();
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final int A6b() {
        return this.A0F.A6b();
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final long A6d() {
        return this.A0F.A6d();
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final AH A6f() {
        return this.A0F.A6f();
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final int A6g() {
        return this.A0F.A6g();
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final long A6q() {
        return this.A0F.A6q();
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final boolean A7g() {
        return this.A0F.A7g();
    }

    @Override // com.facebook.ads.redexgen.X.Y6
    public final void AE5(InterfaceC3278Eq r5, boolean r6, boolean r7) {
        InterfaceC3278Eq r1 = this.A0B;
        if (r1 == r5) goto L11;
        if (r1 == null) goto L8;
        r1.AF7(this.A0H);
        String[] r2 = A0P;
        String r3 = r2[4];
        String r4 = r2[0];
        if (r3.charAt(10) == r4.charAt(10)) goto L16;
        String[] r8 = A0P;
        r8[1] = "neQjHr0c3Z22xWgcFsXV6yKpgIjCxRiM";
        r8[7] = "AZ8qNXqb66h1W9gn2ceQeQQ6zfm9Ofoh";
        this.A0H.A09();
        goto L8
    L16:
        throw new RuntimeException();
    L8:
        Handler r9 = this.A0E;
        if (A0P[3].length() == 30) goto L14;
        A0P[2] = "hi3Z2rNIRXiwDW9NFTlP7K1BOJYRm9rY";
        r5.A3O(r9, this.A0H);
        this.A0B = r5;
        goto L11
    L14:
        throw new RuntimeException();
    L11:
        this.A0F.AE5(r5, r6, r7);
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final void AEV() {
        this.A0F.AEV();
        A0E();
        Surface r1 = this.A03;
        if (r1 != null) goto L5;
    L8:
        InterfaceC3278Eq r3 = this.A0B;
        String[] r2 = A0P;
        String r4 = r2[6];
        String r0 = r2[5];
        if (r4.length() == r0.length()) goto L16;
        String[] r5 = A0P;
        r5[1] = "3XPFavn3G5vCuxghg4tFItjGBt49wsdt";
        r5[7] = "vQrNoD9lPBn1b9gsSKOopZ1BvxRWCtpJ";
        if (r3 == null) goto L13;
        r3.AF7(this.A0H);
    L13:
        this.A0C = Collections.emptyList();
        return;
    L16:
        throw new RuntimeException();
    L5:
        if (this.A0D == false) goto L7;
        r1.release();
    L7:
        this.A03 = null;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final void AFj(long r2) {
        this.A0H.A08();
        this.A0F.AFj(r2);
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final void AFk() {
        this.A0H.A08();
        this.A0F.AFk();
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final void AG9(boolean r2) {
        this.A0F.AG9(r2);
    }

    @Override // com.facebook.ads.redexgen.X.A5
    public final void AGa(boolean r3) {
        this.A0F.AGa(r3);
        InterfaceC3278Eq r1 = this.A0B;
        if (r1 == null) goto L5;
        r1.AF7(this.A0H);
        this.A0B = null;
        this.A0H.A09();
    L5:
        this.A0C = Collections.emptyList();
    }
}
