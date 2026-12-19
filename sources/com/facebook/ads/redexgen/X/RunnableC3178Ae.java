package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3178Ae implements Runnable {
    public static String[] A02;
    public final /* synthetic */ Format A00;
    public final /* synthetic */ C3182Ai A01;

    static {
        A02 = new String[]{"gEStiipcoHuaINFMFSefmMs8iJ8", "n9ayDC2Q9LbczQUv6kNBUjfOQvpJ6m9Y", "YRdlhIvruMxBWPz1UYepqvzW8cflIkUe", "0jpFqemlukRtoq3k6JiQw6WgjYe", "0H8DdqCHvDwgvE7HdU", "qVWhNgbEjrOLZUtMFaOJ", "CHIZeJLHO", "Dnn7Swfx8SjzrQdnEympdOYUelCKsqZE"};
    }

    public RunnableC3178Ae(C3182Ai r1, Format r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        C3182Ai.A00(this.A01).AAr(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        String[] r2 = A02;
        String r1 = r2[0];
        String r0 = r2[3];
        if (r1.length() != r0.length()) goto L12;
        String[] r3 = A02;
        r3[0] = "vpLxvPT6UZiwGBmRNL53LnwHHIr";
        r3[3] = "jkYPOZ0t4IBxfDdfPMKN8YOHnot";
        KL.A00(th, this);
        return;
    L12:
        throw new RuntimeException();
    }
}
