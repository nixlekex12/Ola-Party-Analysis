package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.io.Serializable;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1A, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1A extends BroadcastReceiver {
    public static byte[] A03;
    public static String[] A04;
    public Context A00;
    public C3200Ba A01;
    public boolean A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 97);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{25, 3, 15, 13, 78, 6, 1, 3, 5, 2, 15, 15, 11, 78, 1, 4, 19, 78, 9, 14, 20, 5, 18, 19, 20, 9, 20, 9, 1, 12, 78, 4, 9, 19, 16, 12, 1, 25, 5, 4, 19, 31, 29, 94, 22, 17, 19, 21, 18, 31, 31, 27, 94, 17, 20, 3, 94, 25, 30, 4, 21, 2, 3, 4, 25, 4, 25, 17, 28, 94, 20, 25, 3, 0, 28, 17, 9, 21, 20, 74, 18, 1, 18, 25, 3, 81, 68, 83, 71, 78, 83, 76, 98, 85, 64, 98, 77, 72, 66, 74, 83, 70, 81, 69, 76, 81, 78, 96, 87, 66, 96, 79, 74, 64, 72, 25, 45, 50, Utf8.REPLACEMENT_BYTE, 62, 52, 18, 53, 47, 62, 41, 40, 47, 50, 47, 58, 55, 30, 45, 62, 53, 47, 2, 29, 16, 17, 27, 61, 26, 0, 17, 6, 7, 0, 29, 0, 21, 24, 49, 2, 17, 26, 0, 78};
    }

    static {
        A04 = new String[]{"X1IVw5mZrPwWgp59pDL9aLZ3Fov3W2Wm", "N1AsLxATz8LfRIPBbwS0prqi9bKFNGwZ", "KvfN8PD7zJtQDsMeVTqT5dRzLvhiPQFs", "CwJ4sBopjGul5sxVyPsrv7O0APgi12j8", "riYYfsMk5nddhbnpPSj9znzkTr5bDpPf", "Be1xHvNUMQ0R9QZ", "t7JwnvsmbbV8km6q46", "oSYhwD14tF3vT8zAS1lFRiV2H2FAfEUD"};
        A01();
    }

    public C1A(C3200Ba r2, Context r3) {
        this.A02 = false;
        this.A01 = r2;
        this.A00 = r3;
    }

    public final void A02() {
        IntentFilter r4 = new IntentFilter();
        r4.addAction(A00(40, 40, 17) + this.A01.getUniqueId());
        r4.addAction(A00(137, 22, 21) + this.A01.getUniqueId());
        r4.addAction(A00(100, 16, 66) + this.A01.getUniqueId());
        C29952o.A00(this.A00).A06(this, r4);
    }

    public final void A03() {
        C29952o.A00(this.A00).A05(this);     // Catch: Exception -> L4
        return;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r11, Intent r12) {
        String r3 = r12.getAction();
        String action = A00(0, 1, 66);
        String[] r7 = r3.split(action);
        if (r7.length == 2) goto L5;
        return;
    L5:
        String r1 = r7[1];
        String action2 = this.A01.getUniqueId();
        if (r1.equals(action2) == true) goto L8;
        return;
    L8:
        String r5 = r7[0];
        String action3 = A00(1, 39, 1);
        if (r5.equals(action3) == true) goto L11;
        String r8 = r7[0];
        String[] split = A04;
        if (split[2].charAt(17) != 'T') goto L17;
        A04[7] = "czH1g8WXqBVBzZgoSLVA20jYFFcQLh15";
        String action4 = A00(116, 21, 58);
        if (r8.equals(action4) == false) goto L64;
        String action5 = A00(80, 5, 22);
        Serializable r2 = r12.getSerializableExtra(action5);
        if ((r2 instanceof C3476Mr) == false) goto L31;
        if (this.A01.getListener() == null) goto L26;
        this.A01.getListener().ABV();
        this.A01.getListener().ADi();
    L26:
        if (this.A02 == false) goto L29;
        this.A01.A0Y(1);
    L28:
        this.A01.setVisibility(0);
        this.A01.A0b(QM.A04, 1);
        return;
    L29:
        this.A01.A0Y(((C3476Mr) r2).A01());
        goto L28
    L31:
        if ((r2 instanceof C3547Pk) == false) goto L40;
        if (this.A01.getListener() == null) goto L69;
        MP r4 = this.A01.getListener();
        String[] split2 = A04;
        if (split2[4].charAt(15) != 'p') goto L37;
        A04[0] = "WizhEabCQfIhxCPZxjxQrLo8096TZ2te";
        r4.ABc();
        return;
    L37:
        throw new RuntimeException();
    L69:
        return;
    L40:
        if ((r2 instanceof P5) == false) goto L45;
        if (this.A01.getListener() == null) goto L71;
        this.A01.getListener().ABe();
        return;
    L71:
        return;
    L45:
        if ((r2 instanceof C9H) == false) goto L51;
        if (this.A01.getListener() == null) goto L49;
        this.A01.getListener().AB8();
    L49:
        this.A02 = true;
        return;
    L51:
        if ((r2 instanceof O8) == false) goto L60;
        if (this.A01.getListener() == null) goto L57;
        MP r6 = this.A01.getListener();
        String[] split3 = A04;
        String action6 = split3[5];
        if (action6.length() == 15) goto L58;
        A04[5] = "OhpiyJuLhpOH2Z5";
        r6.ACY();
        goto L57
    L58:
        A04[1] = "rjxpcIZarLCWG40Y5u8euDt94bevKfNO";
        r6.ACY();
    L57:
        this.A02 = false;
        return;
    L60:
        if ((r2 instanceof AnonymousClass98) == true) goto L62;
        return;
    L62:
        if (this.A01.getListener() == null) goto L76;
        this.A01.getListener().onPause();
        return;
    L76:
        return;
    L64:
        String r9 = r7[0];
        String action7 = A00(85, 15, 64);
        if (r9.equals(action7) == false) goto L78;
        this.A01.A0m();
        return;
    L78:
        return;
    L17:
        throw new RuntimeException();
    L11:
        if (this.A01.getListener() == null) goto L67;
        this.A01.getListener().ABP();
        this.A01.getListener().ADi();
        return;
    }
}
