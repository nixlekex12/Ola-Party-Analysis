package com.facebook.ads.redexgen.X;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5I, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C5I {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 3);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{13, 72, 85, 89, 39, 107, 108, 123, 108, 106, 123, 108, 107, 65, -43, -31, -33, -96, -40, -45, -43, -41, -44, -31, -31, -35, -96, -45, -42, -27};
    }

    public C5I() {
    }

    private String A00() {
        Thread mainThread = Looper.getMainLooper().getThread();
        StackTraceElement[] r7 = mainThread.getStackTrace();
        int r6 = r7.length;
        int r5 = 0;
    L3:
        if (r5 >= r6) goto L9;
        StackTraceElement element = r7[r5];
        if (element.getClassName().startsWith(A01(14, 16, 111)) == true) goto L7;
        r5 = r5 + 1;
        goto L3
    L7:
        return element.toString();
    L9:
        return null;
    }

    private Map<Thread, StackTraceElement[]> A02() {
        final Thread r1 = Looper.getMainLooper().getThread();
        Map<Thread, StackTraceElement[]> stackTraces = new TreeMap(new C5H(this, r1));
        stackTraces.putAll(Thread.getAllStackTraces());
        return stackTraces;
    }

    public final String A04() {
        StringBuilder r7 = new StringBuilder();
        r7.append(A01(1, 13, 4));
        r7.append(A00());
        String r6 = A01(0, 1, 0);
        r7.append(r6);
        Iterator<Map.Entry<Thread, StackTraceElement[]>> r5 = A02().entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        Map.Entry<Thread, StackTraceElement[]> r1 = r5.next();
        r7.append(r1.getKey().getName());
        r7.append(r6);
        StackTraceElement[] r4 = r1.getValue();
        int r3 = r4.length;
        int r2 = 0;
    L6:
        if (r2 >= r3) goto L4;
        StackTraceElement r8 = r4[r2];
        r7.append('\t');
        r7.append(r8.toString());
        r7.append(r6);
        r2 = r2 + 1;
        goto L6
    L9:
        return r7.toString();
    }

    public final boolean A05() {
        if (A00() == null) goto L6;
        return true;
    L6:
        return false;
    }
}
