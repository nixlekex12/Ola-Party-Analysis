package com.facebook.ads.redexgen.X;

import android.os.Handler;
import com.facebook.ads.AdSize;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3858ag implements K3 {
    public static byte[] A0E;
    public static String[] A0F;
    public InterfaceC29791y A00;
    public C8S A01;
    public String A02;
    public boolean A03;
    public final int A04;
    public final Handler A05;
    public final AdSize A06;
    public final C29490u A07;
    public final C3780Yn A08;
    public final J2 A09;
    public final EnumC3390Jg A0A;
    public final K4 A0B;
    public final Runnable A0C;
    public final String A0D;

    public static String A03(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0E, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A0F[2].length() != 10) goto L6;
        A0F[1] = "uoxYJqIRleds8fPMMv";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] - r6) - 87);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A05() {
        byte[] r3 = {64, 65, -14, 66, 62, 51, 53, 55, Utf8.REPLACEMENT_BYTE, 55, 64, 70, -14, 59, 64, -14, 68, 55, 69, 66, 65, 64, 69, 55};
        if (A0F[0].length() != 2) goto L5;
        A0F[1] = "dKV76OJFyRmVPWeRzZ";
        A0E = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0F = new String[]{"Um", "5O6Pi5UhekEiJBNtL2", "ByBiFstlzS", "VNZICTTmM6bBZ", "I3ykA2cHAONkN", "xnUs6VMzToWHuFoC", "Qkjm3fg24P6DD7pmZ7L4neN1zLjqdukp", "LFB8Dcv49A6aPeUL"};
        A05();
        AbstractC3449Lq.A02();
    }

    public C3858ag(C3780Yn r2, String r3, EnumC3390Jg r4, AdSize r5, int r6) {
        this.A08 = r2;
        this.A0D = r3;
        this.A0A = r4;
        this.A06 = r5;
        this.A04 = r6;
        K4 r0 = new K4(r2);
        this.A0B = r0;
        r0.A0P(this);
        this.A07 = new C29490u();
        this.A03 = true;
        this.A05 = new Handler();
        this.A0C = new FH(this);
        this.A09 = r2.A09();
        DynamicLoaderFactory.makeLoader(r2).getInitApi().onAdLoadInvoked(r2);
    }

    public static /* synthetic */ Handler A00(C3858ag r0) {
        return r0.A05;
    }

    public static /* synthetic */ C3780Yn A01(C3858ag r0) {
        return r0.A08;
    }

    public static /* synthetic */ Runnable A02(C3858ag r0) {
        return r0.A0C;
    }

    private List<C3898bK> A04() {
        C8S r2 = this.A01;
        C8Q r5 = r2.A04();
        ArrayList r1 = new ArrayList(r2.A02());
    L3:
        if (r5 == null) goto L10;
        InterfaceC29440p r4 = this.A07.A00(this.A08, AdPlacementType.NATIVE);
        if (r4 == null) goto L9;
        if (r4.A7e() != AdPlacementType.NATIVE) goto L9;
        C29761v r8 = new C29761v(r5.A04(), r2.A05(), this.A0D, r2.A05().A0C());
        C3898bK nativeAdapter = (C3898bK) r4;
        nativeAdapter.A0L(this.A08, new FI(this, r1, nativeAdapter), this.A09, r8, V2.A0K());
    L9:
        r5 = r2.A04();
        goto L3
    L10:
        return r1;
    }

    public final void A06() {
        this.A03 = false;
        this.A05.removeCallbacks(this.A0C);
    }

    public final void A07() {
        LQ r5 = null;
        C3395Jl r8 = new C3395Jl(this.A08, null, null, null);     // Catch: C3387Jc -> L8
        C3780Yn r3 = this.A08;
        String r4 = this.A0D;
        AdSize r0 = this.A06;
        if (r0 == null) goto L6;
        r5 = new LQ(r0.getWidth(), this.A06.getHeight());
    L6:
        K1 r2 = new K1(r3, r4, r5, this.A0A, this.A04, r8, LW.A01(C3369Ih.A0J(this.A08)), this.A02, null, new C3851aZ());
        this.A0B.A0O(r2);
        return;
    L8:
        e = move-exception;
        ABR(C3386Jb.A02(e));
    }

    public final void A08(InterfaceC29791y r1) {
        this.A00 = r1;
    }

    public final void A09(String r1) {
        this.A02 = r1;
    }

    public final boolean A0A() {
        C8S r0 = this.A01;
        if (r0 != null) goto L5;
    L6:
        return true;
    L5:
        if (r0.A0C() == true) goto L6;
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.K3
    public final void ABR(C3386Jb r5) {
        if (this.A03 == false) goto L5;
        this.A05.postDelayed(this.A0C, 1800000);
    L5:
        InterfaceC29791y r3 = this.A00;
        if (A0F[2].length() != 10) goto L8;
        A0F[2] = "yGn7NPCZVX";
        if (r3 == null) goto L13;
        r3.ABR(r5);
        return;
    L13:
        return;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.K3
    public final void ADG(C3682Up r8) {
        C8S r6 = r8.A00();
        if (r6 == null) goto L19;
        if (this.A03 == false) goto L10;
        long r2 = r6.A05().A0A();
        if (r2 != 0) goto L9;
        r2 = 1800000;
    L9:
        this.A05.postDelayed(this.A0C, r2);
    L10:
        this.A01 = r6;
        List<C3898bK> r1 = A04();
        if (this.A00 != null) goto L13;
        return;
    L13:
        if (r1.isEmpty() == false) goto L16;
        this.A00.ABR(C3386Jb.A01(AdErrorType.NO_FILL, A03(0, 0, 68)));
        return;
    L16:
        this.A00.ACP(r1);
        return;
    L19:
        throw new IllegalStateException(A03(0, 24, 123));
    }
}
