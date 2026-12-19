package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3852aa implements C2K {
    public static byte[] A06;
    public final AnonymousClass21 A00;
    public final AnonymousClass29 A01;
    public final C3780Yn A02;
    public final Handler A03;
    public final String A04;
    public final C2D A05;

    static {
        A02();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 36);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A06 = new byte[]{-65, -46, -53, -63, -55, -62, -36, -62, -43, -47, -49, -66, -48, -36, -56, -62, -42, -46, -41, -35, -24, -50, -37, -37, -40, -37, -24, -52, -40, -51, -50, -24, -44, -50, -30, -83, -82, -84, -71, -101, -98, -71, -93, -98, -71, -91, -97, -77, -24, -23, -25, -12, -38, -25, -25, -28, -25, -12, -30, -38, -24, -24, -42, -36, -38, -12, -32, -38, -18};
    }

    public abstract void A08();

    public abstract void A09();

    public AbstractC3852aa(C3780Yn r5, String r6, C2E r7) {
        this.A02 = r5;
        this.A04 = r6;
        DynamicLoaderFactory.makeLoader(r5).getInitApi().onAdLoadInvoked(r5);
        C3855ad r3 = new C3855ad(r5, this);
        this.A00 = r3;
        AnonymousClass29 r2 = new AnonymousClass29(r5, this);
        this.A01 = r2;
        this.A03 = new Handler(Looper.getMainLooper());
        this.A05 = r7.A4g(r3, this, r2);
    }

    public final AnonymousClass21 A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A04;
    }

    public final void A05() {
        if (this.A01.A01 == false) goto L6;
        this.A02.A0E().AEp();
        A06();
        return;
    L6:
        this.A02.A0E().AEh();
        this.A01.A02 = true;
        this.A01.A0E(AbstractC3371Ik.A01.get());
    }

    public final void A06() {
        this.A02.A0E().AEu();
        if (this.A01.A0F(this.A05.A7J(), this.A05.A4e(this.A04)) == true) goto L6;
        A09();
        this.A02.A0E().AEn();
        return;
    }

    public final void A07() {
        if (C3369Ih.A0p(this.A02) == true) goto L5;
        return;
    L5:
        ExecutorC3441Li.A00(new C3853ab(this));
    }

    public final void A0A(int r3) {
        this.A01.A0D(this.A02, r3);
    }

    public final void A0B(int r5, AdErrorType r6, String r7) {
        Bundle r3 = new Bundle();
        String r1 = A01(48, 21, 113);
        if (r7 == null) goto L7;
        r3.putString(r1, r7);
    L5:
        r3.putInt(A01(17, 18, 101), r6.getErrorCode());
        ACJ(r5, this.A04, r3);
        return;
    L7:
        r3.putString(r1, r6.getDefaultErrorMessage());
        goto L5
    }

    public final void A0C(Message r2) {
        this.A05.A8W(r2);
    }

    @Override // com.facebook.ads.redexgen.X.C2K
    public final void ACJ(int r6, String r7, Bundle r8) {
        Message r4 = Message.obtain(null, r6);
        r4.getData().putString(A01(35, 13, 54), r7);
        if (r8 == null) goto L5;
        r4.getData().putBundle(A01(0, 17, 89), r8);
    L5:
        Runnable callbackApiRunnable = new C3854ac(this, r4);
        this.A03.post(callbackApiRunnable);
    }
}
