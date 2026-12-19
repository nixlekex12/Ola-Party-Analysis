package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ad, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3177Ad implements Runnable {
    public static String[] A04;
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C3182Ai A02;
    public final /* synthetic */ String A03;

    static {
        A04 = new String[]{"FXI4YPweIufH3Pt2An4AzMiMJMICZW4T", "uwvDtUMtk5NfKP9ISDY7iI5dkoZYElca", "3X9Yz5oufkrzgSJKyyhGKrZukSdK4yin", "Yyt42t4P0aykOIe72Ke5sVEmhn6MxEuH", "iz4LAshm3lVaCmxiMFM9N835TW", "enfPo4zUqzsZuoLany8d1dcV5BB2cq5H", "laUDRm8UQKJHJcnNtldnOXq4xoZsd", "Oq3t3KRhK9K1doVwJCKt6wwkK0YNCaoI"};
    }

    public RunnableC3177Ad(C3182Ai r1, String r2, long r3, long r5) {
        this.A02 = r1;
        this.A03 = r2;
        this.A01 = r3;
        this.A00 = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        C3182Ai.A00(this.A02).AAo(this.A03, this.A01, this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
        String[] r2 = A04;
        String r1 = r2[4];
        String r0 = r2[5];
        if (r1.length() == r0.length()) goto L14;
        A04[2] = "joW0YYt26OTJgtzaB2B3ZwKbOgOTkTMY";
        return;
    L14:
        throw new RuntimeException();
    }
}
