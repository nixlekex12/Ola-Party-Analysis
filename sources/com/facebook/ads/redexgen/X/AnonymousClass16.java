package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.16, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass16 extends BroadcastReceiver {
    public static byte[] A04;
    public static String[] A05;
    public C3898bK A00;
    public AnonymousClass15 A01;
    public C3780Yn A02;
    public String A03;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 117);
        if (A05[2].length() == 6) goto L9;
        A05[0] = "4fUr3b1za9qXspivNdeNxVAX4LvFC7L9";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A04 = new byte[]{44, 47, 35, 33, 98, 42, 45, 47, 41, 46, 35, 35, 39, 98, 45, 40, Utf8.REPLACEMENT_BYTE, 98, 34, 45, 56, 37, 58, 41, 98, 45, 40, 19, 47, 32, 37, 47, 39};
    }

    static {
        A05 = new String[]{"Hx5cs3o1n94x4iz2ieiv19n0bC39jDLV", "DczTM9XTB6zYKPM5uSa4O9VpG4npCHE6", "H95xGrYXW6aetWm7g", "DnZlrnjHaFMDCSG8YghSBbb82bFkGLaI", "spAywSNSIB5utsB5KWAsjXDmt4Lk2xn0", "0OBhOGB87zrMsrOdMhmUEXBS8goXVv2S", "SvisU6DjgFnHMttCPMEeYze71kn4Qsz3", "Woiy3WnaDIJnBAS02u3srwOYvyvCf2jO"};
        A01();
    }

    public AnonymousClass16(C3780Yn r1, String r2, C3898bK r3, AnonymousClass15 r4) {
        this.A02 = r1;
        this.A03 = r2;
        this.A01 = r4;
        this.A00 = r3;
    }

    public final void A02() {
        IntentFilter r4 = new IntentFilter();
        r4.addAction(A00(1, 32, 57) + A00(0, 1, 99) + this.A03);
        C29952o.A00(this.A02).A06(this, r4);
    }

    public final void A03() {
        C29952o.A00(this.A02).A05(this);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r5, Intent r6) {
        String r3 = r6.getAction();
        if (r3 != null) goto L5;
        return;
    L5:
        String intentAction = A00(0, 1, 99);
        String[] r2 = r3.split(intentAction);
        if (r2.length >= 1) goto L8;
        return;
    L8:
        String r4 = r2[0];
        if (r4 != null) goto L11;
        return;
    L11:
        String intentAction2 = A00(1, 32, 57);
        if (intentAction2.equals(r4) == false) goto L15;
        this.A01.ACM(this.A00);
        return;
    }
}
