package com.facebook.ads.redexgen.X;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5L, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C5L<T> implements InvocationHandler {
    public static byte[] A02;
    public static String[] A03;
    public ClassLoader A00;
    public T A01;

    public static String A02(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A03[2].length() != 16) goto L6;
        String[] r2 = A03;
        r2[6] = "7LVLxstLm7VGVuwpoPddR";
        r2[5] = "O4Ajby3FQpCfAUdim7NmB";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 40);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A03() {
        A02 = new byte[]{-20, -5, -12};
    }

    static {
        A03 = new String[]{"HJBbstbFgkhP2Es2YC6tj0WPrL", "4IOUVAMDExjQBHSpAfoXSYCtPyIaCI88", "z5PEOWpVsYBM96D6", "SPmK69spxohqfCa0SsQ", "2TZuMIK", "01EkjjI8QhZqdiHuXsMGI", "efeA7FnPjHODjVcAjRmk7", "pSZyNCg"};
        A03();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.5L != com.facebook.ads.internal.apiimp.AdApiProxy$ProxyInvocationHandler<T> */
    public C5L(T impl, ClassLoader r2) {
        this.A01 = impl;
        this.A00 = r2;
    }

    public static Object A00(final ClassLoader r5, Method r6) {
        Class<?> r3 = r6.getReturnType();
        Object result = Void.TYPE;
        if (r3.equals(result) == false) goto L7;
        return null;
    L7:
        if (r3.isPrimitive() == false) goto L10;
        Object result2 = Array.newInstance(r6.getReturnType(), 1);
        return Array.get(result2, 0);
    L10:
        if (r3.equals(String.class) == false) goto L13;
        return A02(0, 0, 23);
    L13:
        if (r3.isInterface() == true) goto L18;
        return null;
    L18:
        return Proxy.newProxyInstance(r5, new Class[]{r3}, new C5K(r5));
    }

    public static /* synthetic */ Object A01(ClassLoader r0, Method r1) {
        return A00(r0, r1);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.5L != com.facebook.ads.internal.apiimp.AdApiProxy$ProxyInvocationHandler<T> */
    public final T A04() {
        return this.A01;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.5L != com.facebook.ads.internal.apiimp.AdApiProxy$ProxyInvocationHandler<T> */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object r8, Method r9, Object[] r10) {
        return r9.invoke(this.A01, r10);
    L3:
        t = move-exception;
        if ((t instanceof InvocationTargetException) == false) goto L8;
        Throwable r1 = ((InvocationTargetException) t).getTargetException();
        if ((r1 instanceof AnonymousClass22) == false) goto L8;
        throw new IllegalStateException(r1.getMessage());
    L8:
        Object r6 = A00(this.A00, r9);
        C3779Ym r0 = AbstractC31077e.A00();
        if (r0 == null) goto L17;
        AnonymousClass89 r5 = r0.A07();
        int r4 = C8A.A0O;
        C8B r3 = new C8B(t);
        r5.A9a(A02(0, 3, 99), r4, r3);
        return r6;
    L17:
        return r6;
    }
}
