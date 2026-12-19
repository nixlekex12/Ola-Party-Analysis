package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HA implements Runnable {
    public static String[] A01;
    public final H9 A00;

    static {
        A01 = new String[]{"BmKinCb0ORgH5YT6QEPNEdPG5BIrV919", "RrpZp1EIRgeOUq", "Ca1SPfl0dz9KAt", "zhmlwbNwPznx", "7jJUrwGry4mih92LDU6O3PWbUCa6TtH4", "sKESQRPWVDqFwHnN3GkmIQDR7e7o03aB", "zO7umpSxplFyuffK9okpPTJ", "H4akUxKhPo45mOW6T86EyDo0HkYEEM5g"};
    }

    public HA(H9 r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        this.A00.AC6();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        String[] r2 = A01;
        String r1 = r2[7];
        String r3 = r2[0];
        if (r1.charAt(15) != r3.charAt(15)) goto L12;
        String[] r4 = A01;
        r4[5] = "GDxGCrC4dpg2r7Xv0BfDxqnxSKrgagP1";
        r4[4] = "VpgUhJfq71uWqUUos9O7NvvplilxX9fX";
        KL.A00(th, this);
        return;
    L12:
        throw new RuntimeException();
    }
}
