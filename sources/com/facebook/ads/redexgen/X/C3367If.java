package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Messenger;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.If, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3367If {
    public static byte[] A06;
    public Messenger A00;
    public boolean A01;
    public final ServiceConnection A02;
    public final C3780Yn A03;
    public final String A04;
    public final String A05;

    static {
        A06();
    }

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 98);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A06 = new byte[]{-35, -50, -33, -50, -38, -20, -50, -37, -20, -30, -30, -42, -47, -18, -33, -16, -33, -21, -3, -18, -16, -19, -14, -19, -31, -19, -22, -3, -12, -29, -16, -15, -25, -19, -20, 6, -9, 8, -9, 3, 21, 8, -5, 7, 11, -5, 9, 10, 21, -1, -6, -67, -50, -48, -40, -50, -44, -46, -100, -48, -36, -38, -35, -36, -37, -46, -37, -31, -115, -37, -36, -31, -115, -45, -36, -30, -37, -47, -115, -36, -33, -115, -38, -42, -32, -32, -42, -37, -44, -115, -35, -46, -33, -38, -42, -32, -32, -42, -36, -37, -32, -12, 22, 19, 7, 9, 23, 23, 13, 18, 11, -60, 22, 9, 21, 25, 9, 23, 24, -33, -21, -23, -86, -30, -35, -33, -31, -34, -21, -21, -25, -86, -35, -15, -32, -27, -31, -22, -33, -31, -22, -31, -16, -13, -21, -18, -25, -86, -67, -15, -32, -27, -31, -22, -33, -31, -54, -31, -16, -13, -21, -18, -25, -49, -31, -18, -14, -27, -33, -31, 66, 78, 76, 13, 69, 64, 66, 68, 65, 78, 78, 74, 13, 74, 64, 83, 64, 77, 64, 21, 28, 15, 11, 34, 13, 24, 21, 16, 13, 32, 21, 27, 26};
    }

    public C3367If(C3780Yn r2, String r3, String r4) {
        this.A01 = false;
        this.A02 = new ServiceConnectionC3366Ie(this);
        this.A03 = r2;
        this.A05 = r3;
        this.A04 = r4;
    }

    private Bundle A00() {
        Bundle r3 = new Bundle();
        r3.putInt(A05(13, 22, 60), 1);
        r3.putString(A05(0, 13, 43), this.A04);
        r3.putString(A05(35, 16, 84), this.A05);
        return r3;
    }

    public static /* synthetic */ Bundle A01(C3367If r0) {
        return r0.A00();
    }

    public static /* synthetic */ Messenger A02(C3367If r0) {
        return r0.A00;
    }

    public static /* synthetic */ Messenger A03(C3367If r0, Messenger r1) {
        r0.A00 = r1;
        return r1;
    }

    public static /* synthetic */ C3780Yn A04(C3367If r0) {
        return r0.A03;
    }

    private void A07(int r5, C8B r6) {
        this.A03.A07().A9a(A05(189, 14, 74), r5, r6);
    }

    private void A08(int r5, C8B r6) {
        r6.A05(1);
        this.A03.A07().A9b(A05(189, 14, 74), r5, r6);
    }

    public static /* synthetic */ void A09(C3367If r0, int r1, C8B r2) {
        r0.A08(r1, r2);
    }

    public static /* synthetic */ void A0A(C3367If r0, int r1, C8B r2) {
        r0.A07(r1, r2);
    }

    public static /* synthetic */ boolean A0B(C3367If r0, boolean r1) {
        r0.A01 = r1;
        return r1;
    }

    public final void A0C() {
        A08(C8A.A1t, new C8B(A05(101, 18, 66), this.A05));
        Intent r4 = new Intent();
        r4.setClassName(A05(170, 19, 125), A05(119, 51, 26));
    L6:
        e = move-exception;
        A07(C8A.A1o, new C8B(e));
        return;
    L4:
        if (this.A03.bindService(r4, this.A02, 1) == true) goto L11;
        A08(C8A.A1p, new C8B(A05(51, 50, 11)));     // Catch: Exception -> L6
        this.A03.unbindService(this.A02);     // Catch: Exception -> L6
        return;
    }
}
