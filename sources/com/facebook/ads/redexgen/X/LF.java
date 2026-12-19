package com.facebook.ads.redexgen.X;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class LF implements InvocationHandler {
    public static byte[] A03;
    public final /* synthetic */ int A00;
    public final /* synthetic */ C31087f A01;
    public final /* synthetic */ LinkedBlockingQueue A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 63);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{16, 14, 23, 14, 27, 18, 12, 21, 19, 34, 1, 30, 26, 23, 34, -4, 15, 27, 19, 29, 27, 42, 10, 47, 38, 27, -75, -77, -62, -92, -81, -70, -61, -77, 40, 39, -4, 33, 30, 28, 36, 44, 46, 38, 44, 11, 30, 26, 29, 50};
    }

    public LF(int r1, LinkedBlockingQueue r2, C31087f r3) {
        this.A00 = r1;
        this.A02 = r2;
        this.A01 = r3;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object r10, Method r11, Object[] r12) throws Throwable {
    L19:
        t = move-exception;
        AnonymousClass89 r5 = this.A01.A07();
        int r4 = C8A.A1G;
        C8B r3 = new C8B(t);
        r5.A9a(A00(0, 7, 106), r4, r3);
    L21:
        return null;
    L4:
        if (r11.getName().equals(A00(34, 16, 122)) == false) goto L21;
        if (r12.length != 1) goto L21;
        if ((r12[0] instanceof List) == false) goto L21;
        Iterator r8 = ((List) r12[0]).iterator();     // Catch: Throwable -> L19
    L11:
        if (r8.hasNext() == false) goto L18;
        Object c = r8.next();     // Catch: Throwable -> L19
        String r7 = (String) c.getClass().getMethod(A00(7, 12, 111), new Class[0]).invoke(c, new Object[0]);     // Catch: Throwable -> L19
        int r1 = ((Integer) c.getClass().getMethod(A00(19, 7, 119), new Class[0]).invoke(c, new Object[0])).intValue();     // Catch: Throwable -> L19
        if (r7 != null) goto L11;
        if (r1 != this.A00) goto L11;
        byte[] value = (byte[]) c.getClass().getMethod(A00(26, 8, 15), new Class[0]).invoke(c, new Object[0]);     // Catch: Throwable -> L19
        this.A02.put(value);     // Catch: Throwable -> L19
        return null;
    L18:
        this.A02.put(null);     // Catch: Throwable -> L19
        goto L21
    }
}
