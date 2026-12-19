package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KY {
    public static String[] A01;
    public static final ThreadLocal<KY> A02 = null;
    public final KH A00;

    static {
        A01 = new String[]{"vWOWhJ9TqiA1ty478f", "MWb8A3Nd6tPLcAimCp0hVAmYX6QHiaZm", "Xd3YBUkiMhOleC4V056rVyOXhinwtSii", "tT8mJINbcEXXPPmKiWyTepfA0JHaFg93", "WoudJsrKOqRuVhNYSdRTZjqc00A0B3WY", "YTheXaZSxrm1KPF5Yd", "huHeChgRkwF7QVPgKoMeW6tLhEc13T9K", "ASVM8zHOtJrSOKsDwpZwweqDqvgS8KFW"};
        A02 = new ThreadLocal();
    }

    public KY() {
        this.A00 = new KH();
    }

    public static KH A00() {
        return A02().A00;
    }

    public static KH A01(KX r2) {
        KH currentStackTraces = new KH(A00());
        currentStackTraces.add(r2);
        return currentStackTraces;
    }

    public static KY A02() {
        ThreadLocal<KY> r4 = A02;
        KY r3 = r4.get();
        String[] r2 = A01;
        String r1 = r2[6];
        String r5 = r2[2];
        if (r1.charAt(1) == r5.charAt(1)) goto L9;
        String[] r6 = A01;
        r6[7] = "JnfSkSuIf6osqUQGv4Nkh0Vi2QZsQFPV";
        r6[4] = "e9u3CRl6fKpCeCDR9nRPR0cml03xK1Bs";
        if (r3 != null) goto L10;
        KY r7 = new KY();
        r4.set(r7);
        return r7;
    L10:
        return r3;
    L9:
        throw new RuntimeException();
    }

    public static void A03(KT r1) {
        KH r2 = r1.A05();
        if (r2 == null) goto L6;
        KH createRunnableAsyncStackTrace = A02().A00;
        createRunnableAsyncStackTrace.addAll(r2);
        return;
    }

    public static void A04(KT r1) {
        KH r2 = r1.A05();
        if (r2 == null) goto L6;
        KH createRunnableAsyncStackTrace = A02().A00;
        createRunnableAsyncStackTrace.removeAll(r2);
        return;
    }
}
