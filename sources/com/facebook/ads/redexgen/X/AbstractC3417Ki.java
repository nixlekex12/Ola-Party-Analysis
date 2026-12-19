package com.facebook.ads.redexgen.X;

import android.app.Activity;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3417Ki {
    public static byte[] A00;
    public static String[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Activity A01() throws ClassNotFoundException, NoSuchMethodException, NoSuchFieldException, InvocationTargetException, IllegalAccessException {
        Class<?> r5 = Class.forName(A02(8, 26, 42));
        String r0 = A02(34, 21, 81);
        Object r4 = r5.getMethod(r0, new Class[0]).invoke(null, new Object[0]);
        String[] r2 = A01;
        String r1 = r2[5];
        String r3 = r2[0];
        if (r1.charAt(1) == r3.charAt(1)) goto L16;
        A01[3] = "txwguCj";
        Field r6 = r5.getDeclaredField(A02(55, 11, 68));
        r6.setAccessible(true);
        Map r7 = (Map) r6.get(r4);
        if (r7 != null) goto L7;
        return null;
    L7:
        Iterator r8 = r7.values().iterator();
    L9:
        if (r8.hasNext() == false) goto L14;
        Object r9 = r8.next();
        Class<?> r10 = r9.getClass();
        Field r11 = r10.getDeclaredField(A02(66, 6, 124));
        r11.setAccessible(true);
        if (r11.getBoolean(r9) == true) goto L9;
        Field r12 = r10.getDeclaredField(A02(0, 8, 94));
        r12.setAccessible(true);
        return (Activity) r12.get(r9);
    L14:
        return null;
    L16:
        throw new RuntimeException();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 27);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{-38, -36, -19, -30, -17, -30, -19, -14, -90, -77, -87, -73, -76, -82, -87, 115, -90, -75, -75, 115, -122, -88, -71, -82, -69, -82, -71, -66, -103, -83, -73, -86, -90, -87, -49, -31, -34, -34, -47, -38, -32, -83, -49, -32, -43, -30, -43, -32, -27, -64, -44, -34, -47, -51, -48, -52, -96, -62, -45, -56, -43, -56, -45, -56, -60, -46, 7, -8, 12, 10, -4, -5};
    }

    static {
        A01 = new String[]{"xZfMamQuDxA6bTypucZ197RYNE4mvlcN", "WM0zVtm2JGvaa9vSTXp0h2YRnQYxQrEK", "zqBzoL42qzu0Qf2lHCAA6YBTmmWkuand", "YX", "FDV889hBrMc5nJiB7wS69W2fLt8zA89o", "6y0uOKezMm2TBG2XREAais4zy5M1tLxd", "BNfVr0yjl5IIjo2JSDZlUi53002WU8UZ", "l8KF2ZVrYmK9QbzsZWlXvJRb7XPAUhEH"};
        A03();
    }

    public static Activity A00() {
        return A01();
    L4:
        return null;
    }
}
