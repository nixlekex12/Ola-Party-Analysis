package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3229Cg {
    public static String[] A0J;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public CP A07;
    public C3228Cf A08;
    public C3361Hz A09;
    public boolean A0A;
    public boolean A0B;
    public int[] A0C;
    public int[] A0D;
    public int[] A0E;
    public long[] A0F;
    public long[] A0G;
    public boolean[] A0H;
    public boolean[] A0I;

    static {
        A0J = new String[]{"Hx", "VutN6lGbTtI", "", "qYQ0MvWUv8Y", "S03PbS7CBB7Qa9LNqne809kWTfsCcOYT", "wkl2QKty73uWRgng3ylrY2sBCsabW7qE", "iu4lxNjBwDGgTbBIaWVT9T7j7cQi6zNN", "a5Fde8I7YqGVonU3ugZgHcMmcsmCDOtB"};
    }

    public C3229Cg() {
    }

    public final long A00(int r5) {
        return this.A0F[r5] + ((long) this.A0C[r5]);
    }

    public final void A01() {
        this.A02 = 0;
        this.A06 = 0;
        this.A0A = false;
        this.A0B = false;
        this.A08 = null;
    }

    public final void A02(int r2) {
        C3361Hz r0 = this.A09;
        if (r0 != null) goto L5;
    L6:
        this.A09 = new C3361Hz(r2);
    L7:
        this.A01 = r2;
        this.A0A = true;
        this.A0B = true;
        return;
    L5:
        if (r0.A07() >= r2) goto L7;
        goto L6
    }

    public final void A03(int r5, int r6) {
        this.A02 = r5;
        this.A00 = r6;
        int[] r0 = this.A0E;
        if (r0 != null) goto L5;
    L6:
        long[] r3 = new long[r5];
        if (A0J[2].length() != 0) goto L9;
        String[] r2 = A0J;
        r2[4] = "ZgUWYZPBUUH4f5IflhoFXt9Z2beMZ7L4";
        r2[5] = "VeOPEMocQkhcG8xqDUtsqj4H6GWeaBG3";
        this.A0G = r3;
        this.A0E = new int[r5];
    L11:
        int[] r1 = this.A0D;
        if (r1 != null) goto L14;
    L15:
        int r4 = (r6 * 125) / 100;
        this.A0D = new int[r4];
        if (A0J[0].length() != 2) goto L9;
        A0J[1] = "QhoZMJVE40X";
        this.A0C = new int[r4];
        this.A0F = new long[r4];
        this.A0I = new boolean[r4];
        this.A0H = new boolean[r4];
        return;
    L14:
        if (r1.length < r6) goto L15;
        return;
    L9:
        throw new RuntimeException();
    L5:
        if (r0.length >= r5) goto L11;
        goto L6
    }

    public final void A04(InterfaceC3219Bt r4) throws IOException, InterruptedException {
        r4.readFully(this.A09.A00, 0, this.A01);
        this.A09.A0Y(0);
        this.A0B = false;
    }

    public final void A05(C3361Hz r4) {
        r4.A0c(this.A09.A00, 0, this.A01);
        this.A09.A0Y(0);
        this.A0B = false;
    }
}
