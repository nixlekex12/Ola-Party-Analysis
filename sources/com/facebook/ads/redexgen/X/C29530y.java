package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29530y extends BroadcastReceiver {
    public static byte[] A04;
    public InterfaceC29520x A00;
    public C3901bN A01;
    public C3780Yn A02;
    public String A03;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 99);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A04 = new byte[]{103, 80, 92, 94, 29, 85, 82, 80, 86, 81, 92, 92, 88, 29, 82, 87, 64, 29, 81, 82, 93, 93, 86, 65, 29, 80, 95, 90, 80, 88, 86, 87};
    }

    public C29530y(C3780Yn r1, String r2, C3901bN r3, InterfaceC29520x r4) {
        this.A02 = r1;
        this.A03 = r2;
        this.A00 = r4;
        this.A01 = r3;
    }

    public final void A02() {
        IntentFilter r4 = new IntentFilter();
        r4.addAction(A00(1, 31, 80) + A00(0, 1, 62) + this.A03);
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
        String intentAction = A00(0, 1, 62);
        String[] parts = r3.split(intentAction);
        String r4 = parts[0];
        if (r4 != null) goto L8;
        return;
    L8:
        String intentAction2 = A00(1, 31, 80);
        if (intentAction2.equals(r4) == false) goto L12;
        this.A00.AAx(this.A01);
        return;
    }
}
