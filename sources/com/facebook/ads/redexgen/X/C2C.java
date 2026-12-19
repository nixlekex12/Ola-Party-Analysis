package com.facebook.ads.redexgen.X;

import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2C extends Handler {
    public static byte[] A07;
    public static String[] A08;
    public Messenger A00;
    public boolean A01;
    public final ServiceConnection A02;
    public final Handler A03;
    public final Messenger A04;
    public final C3779Ym A05;
    public final KT A06;

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 17);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A07 = new byte[]{-121, -102, -104, -102, -98, -85, -102, -103, 85, -99, -106, -93, -103, -88, -99, -106, -96, -102, 85, -101, -106, -98, -95, -102, -103, 97, 85, -104, -92, -103, -102, 111, 85};
        if (A08[7].length() != 32) goto L5;
        A08[2] = "iPGKfbxDLhp";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A08 = new String[]{"7XGwSkVk3T00tnH9cVPKelrEGcawiCjw", "CQOuonMXQSYezZedNwAjlRkGSLi3aOjj", "mesEj11OvP9", "VZOpRMX1bgsh5uSD6zrhQF9CMqqU", "qOEuTvvHdf1ojQl77Cm2nWjluxHjpHjj", "MJ8oyn1cMPaioU5SW8VDhXvuoMQhG6hY", "cRCjMWliQ8bJ7V8UELoizUhtI", "6BrNpk2twP0gV2txjXjpJVsF16rKzLtO"};
        A06();
    }

    public C2C(C3779Ym r3) {
        super(Looper.getMainLooper());
        this.A03 = new Handler(Looper.getMainLooper());
        this.A02 = new C2B(this);
        this.A05 = r3;
        this.A04 = new Messenger(this);
        this.A06 = new C3836aK(this);
    }

    public static /* synthetic */ Handler A00(C2C r0) {
        return r0.A03;
    }

    public static /* synthetic */ Messenger A01(C2C r0) {
        return r0.A00;
    }

    public static /* synthetic */ Messenger A02(C2C r0, Messenger r1) {
        r0.A00 = r1;
        return r1;
    }

    public static /* synthetic */ C3779Ym A03(C2C r0) {
        return r0.A05;
    }

    public static /* synthetic */ KT A04(C2C r0) {
        return r0.A06;
    }

    private void A07(Messenger r3) throws RemoteException {
        Message r1 = Message.obtain(null, 1);
        r1.replyTo = this.A04;
        r1.setData(C2L.A00(this.A05));
        r3.send(r1);
    }

    public static /* synthetic */ void A08(C2C r0, Messenger r1) throws RemoteException {
        r0.A07(r1);
    }

    public final void A09() {
        if (this.A01 == false) goto L6;
        this.A01 = false;
        this.A05.unbindService(this.A02);
        this.A00 = null;
        return;
    }

    public final void A0A(boolean r5) {
        boolean r0 = C2A.A04(this.A05, r5, this.A02);
        this.A01 = r0;
        if (r0 == false) goto L6;
        this.A03.postDelayed(this.A06, AbstractC3371Ik.A01(this.A05));
        return;
    L6:
        AbstractC31258b.A04(this.A05);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r8) {
        if (KL.A02(this) == false) goto L29;
        return;
    L29:
    L26:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (r8.what != 2) goto L10;
        C2A.A02(this.A05, r8);     // Catch: Throwable -> L26
        return;
    L10:
        if (r8.what == 20) goto L22;
        if (r8.what == 40) goto L22;
        int r6 = r8.what;     // Catch: Throwable -> L26
        String[] r2 = A08;
        if (r2[3].length() == r2[6].length()) goto L20;
        String[] r3 = A08;
        r3[0] = "5lsY8x9xkiXLhEKEYZZQTOwXL0bMYXCm";
        r3[4] = "auOM5sEdxjbOnZ2p0JjStgKAzUZMZJar";
        if (r6 == 30) goto L22;
        return;
    L20:
        throw new RuntimeException();
    L22:
        if (r8.what != 20) goto L24;
        AbstractC3371Ik.A06(this.A05);     // Catch: Throwable -> L26
    L24:
        String r0 = A05(0, 33, 36) + r8.what;     // Catch: Throwable -> L26
        AbstractC31258b.A04(this.A05);     // Catch: Throwable -> L26
    }
}
