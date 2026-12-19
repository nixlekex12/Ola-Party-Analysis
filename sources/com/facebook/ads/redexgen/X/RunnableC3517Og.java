package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Og, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3517Og implements Runnable {
    public static String[] A01;
    public final /* synthetic */ TT A00;

    static {
        A01 = new String[]{"ZvDtHAz5m48M18w3xVBvW9UUvAxUfTco", "Su9zcdtZ9ImnInrf0ILgVeApSeGsgvZI", "xXqvKIRF0PBjEGaR7TZ18ROMB", "m2Hewa3Z6gbURtNYV3SWt7DVdluwrYvz", "mWXUFmbAmKViJClAM9LXlAC", "0Y7AahKvzPLarINwhoocY8ezozCmsz", "5fBoxvqmYpNfoXwOAmWasRGE3QCsQXLn", "O4RwXCXfxOQMJWQD0Tqe5fA"};
    }

    public RunnableC3517Og(TT r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L17;
        return;
    L17:
    L10:
        th = move-exception;
        String[] r2 = A01;
        String r1 = r2[0];
        String r3 = r2[6];
        if (r1.charAt(31) == r3.charAt(31)) goto L16;
        String[] r4 = A01;
        r4[7] = "0ZDTnX20ALQ1qRFYGfQrfbk";
        r4[4] = "BYw49wL2ISjP5kGNoOWH1Xi";
        KL.A00(th, this);
        return;
    L16:
        throw new RuntimeException();
    L7:
        if (TT.A0j(this.A00) == false) goto L19;
        TT.A0Y(this.A00);     // Catch: Throwable -> L10
        return;
    }
}
