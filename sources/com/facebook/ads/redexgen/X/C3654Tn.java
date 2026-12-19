package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3654Tn implements L8 {
    public static byte[] A0B;
    public static String[] A0C;
    public int A00;
    public int A01;
    public int A02;
    public MB A03;
    public String A04;
    public String A05;
    public ViewOnClickListenerC3652Tl A06;
    public Integer A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0B, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 44);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {-69, -45, -59, -61, -45, -67, -18, 2, 1, -4, -16, -7, -10, -16, -8};
        if (A0C[5].length() == 17) goto L7;
        String[] r2 = A0C;
        r2[7] = "4rqaLE5ZbqFcULNB9c87AdfXRmFVNOuy";
        r2[0] = "UmGixQziu9kcJVx2wygXDh2bknYXJmsp";
        A0B = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0C = new String[]{"yjxjfYdrUuNcQdEaAwocONv5EWPutnE0", "dRlwVer0DvGhJUYrc6Uo0NmXUudA179W", "0RnVmJRwwZudZEhL6bHsgo2zllxyZ4rb", "m0b7Xk04EuyV6HvP3aQ0qivYD5xsobzk", "0t24jhYDd0ZYm7OB5Pi8K72QIL3VEz", "lOzGJRW4wb6yqjR22F", "IF7HB2KmjMtnMILVYc8NomcIB26UEqSU", "4w4SFr7wcyEc7Fy4rwfiYpUJCop0r4V7"};
        A01();
    }

    public C3654Tn(int r2, int r3, int r4, String r5, String r6, MB r7, ViewOnClickListenerC3652Tl r8) {
        this.A0A = false;
        this.A09 = false;
        this.A08 = false;
        this.A07 = null;
        this.A01 = r2;
        this.A00 = r3;
        this.A02 = r4;
        this.A05 = r5;
        this.A04 = r6;
        this.A03 = r7;
        this.A06 = r8;
    }

    private synchronized void A02() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.A08 == false) goto L6;
        A04();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public static /* synthetic */ void A03(C3654Tn r0) {
        r0.A02();
    }

    public final synchronized void A04() {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.A09 == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.A09 = true;     // Catch: Throwable -> L20
        if (this.A01 != 1) goto L18;
        MB r0 = this.A03;     // Catch: Throwable -> L20
        if (r0 == null) goto L18;
        r0.setProgressImage(null);     // Catch: Throwable -> L20
        this.A03.setProgressClickListener(null);     // Catch: Throwable -> L20
        this.A03.setToolbarActionMessage(A00(0, 0, 115));     // Catch: Throwable -> L20
        this.A03.A04();     // Catch: Throwable -> L20
        Integer r1 = this.A07;     // Catch: Throwable -> L20
        if (r1 == null) goto L16;
        this.A03.setToolbarActionMode(r1.intValue());     // Catch: Throwable -> L20
    L16:
        if (this.A06.getColorInfo() == null) goto L18;
        this.A03.A06(this.A06.getColorInfo(), false);     // Catch: Throwable -> L20
    L18:
        monitor-exit(this);
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final synchronized void ABA() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A09 == true) goto L6;
        this.A06.A09(A00(6, 9, 97));     // Catch: Throwable -> L9
    L6:
        A04();     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final synchronized void ACm(float r7) {
        monitor-enter(this);
    L34:
        th = move-exception;
        throw th;
    L4:
        if (this.A09 == true) goto L32;
        MB r1 = this.A03;     // Catch: Throwable -> L34
        if (r1 == null) goto L32;
        if (this.A01 == 1) goto L11;
    L30:
        monitor-exit(this);
        return;
    L11:
        if (this.A0A == true) goto L18;
        this.A07 = Integer.valueOf(r1.getToolbarActionMode());     // Catch: Throwable -> L34
        this.A03.setProgressClickListener(new ViewOnClickListenerC3500Np(this));     // Catch: Throwable -> L34
        this.A03.A05();     // Catch: Throwable -> L34
        this.A03.setToolbarListener(new C3655To(this));     // Catch: Throwable -> L34
        this.A0A = true;     // Catch: Throwable -> L34
        Integer r0 = this.A07;     // Catch: Throwable -> L34
        if (r0 != null) goto L15;
    L16:
        this.A03.setToolbarActionMode(5);     // Catch: Throwable -> L34
        goto L18
    L15:
        if (r0.intValue() == 4) goto L16;
        this.A03.setToolbarActionMode(6);     // Catch: Throwable -> L34
    L18:
        if (r7 <= this.A02) goto L20;
        this.A03.setToolbarActionMessage(this.A05);     // Catch: Throwable -> L34
        goto L30
    L20:
        if (this.A08 == true) goto L26;
        this.A08 = true;     // Catch: Throwable -> L34
        Integer r2 = this.A07;     // Catch: Throwable -> L34
        if (r2 != null) goto L24;
    L25:
        this.A03.setToolbarActionMode(7);     // Catch: Throwable -> L34
        goto L26
    L24:
        if (r2.intValue() == 4) goto L25;
        this.A03.setProgressImage(EnumC3455Lw.A0F);     // Catch: Throwable -> L34
        this.A03.setToolbarActionMode(6);     // Catch: Throwable -> L34
    L26:
        this.A03.setToolbarActionMessage(this.A04.replace(A00(0, 6, 52), String.valueOf((int) Math.ceil(r7))));     // Catch: Throwable -> L34
    L32:
        monitor-exit(this);
    }
}
