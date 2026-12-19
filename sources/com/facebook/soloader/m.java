package com.facebook.soloader;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class m {
    private static final int a = 3;
    private static final int b = 3;
    private static final int c = 0;
    private static volatile boolean d;

    @Nullable
    private static byte[] e;
    private static List<Integer> f;
    private static Map<Integer, List<Integer>> g;
    private static volatile boolean h;
    private static final ReentrantReadWriteLock i = null;

    static {
        c = 3 + 3;
        i = new ReentrantReadWriteLock();
    }

    @Nullable
    private static String[] a(String r2) {
        if (d == false) goto L7;
        return h(r2);
    L7:
        if (h == false) goto L15;
        ReentrantReadWriteLock r0 = i;
        r0.readLock().lock();
        String[] r3 = h(r2);     // Catch: Throwable -> L12
        r0.readLock().unlock();
        return r3;
    L12:
        th = move-exception;
        i.readLock().unlock();
        throw th;
    L15:
        return null;
    }

    public static String[] b(String r0, f r1) throws IOException {
        String[] r2 = a(r0);
        if (r2 == null) goto L6;
        return r2;
    L6:
        return MinElf.a(r1);
    }

    @Nullable
    private static String[] c(int r6, int r7) {
        ArrayList r0 = new ArrayList();
        int r8 = (r6 + r7) - c;
        int r1 = 0;
        boolean r2 = false;
    L3:
        byte[] r3 = e;
        if (r8 >= r3.length) goto L22;
        byte r4 = r3[r8];
        if (r4 == 10) goto L22;
        if (r4 != 32) goto L15;
        if (r2 == false) goto L20;
        String r5 = d(r1);
        if (r5 == null) goto L12;
        r0.add(r5);
        r1 = 0;
        r2 = false;
        goto L20
    L12:
        return null;
    L20:
        r8 = r8 + 1;
        goto L3
    L15:
        if (r4 < 48) goto L21;
        if (r4 > 57) goto L21;
        r1 = (r1 * 10) + (r4 - 48);
        r2 = true;
    L21:
        return null;
    L22:
        if (r2 == false) goto L28;
        String r9 = d(r1);
        if (r9 != null) goto L26;
        return null;
    L26:
        r0.add(r9);
    L28:
        if (r0.size() != 0) goto L31;
        return null;
    L31:
        return (String[]) r0.toArray(new String[r0.size()]);
    }

    @Nullable
    private static String d(int r7) {
        if (r7 < f.size()) goto L6;
        return null;
    L6:
        int r8 = f.get(r7).intValue();
        int r0 = r8;
    L7:
        byte[] r1 = e;
        if (r0 >= r1.length) goto L12;
        if (r1[r0] <= 32) goto L12;
        r0 = r0 + 1;
    L12:
        int r2 = (r0 - r8) + c;
        char[] r3 = new char[r2];
        int r4 = 0;
        r3[0] = 'l';
        r3[1] = 'i';
        r3[2] = 'b';
    L14:
        if (r4 >= (r2 - c)) goto L16;
        r3[a + r4] = (char) e[r8 + r4];
        r4 = r4 + 1;
        goto L14
    L16:
        r3[r2 - 3] = '.';
        r3[r2 - 2] = 's';
        r3[r2 - 1] = 'o';
        return new String(r3);
    }

    private static int e(String r4) {
        int r0 = f(r4);
        List<Integer> r1 = g.get(Integer.valueOf(r0));
        if (r1 != null) goto L5;
        return -1;
    L5:
        Iterator<Integer> r2 = r1.iterator();
    L7:
        if (r2.hasNext() == false) goto L11;
        int r3 = r2.next().intValue();
        if (g(r4, r3) == false) goto L7;
        return r3;
    L11:
        return -1;
    }

    private static int f(String r4) {
        int r0 = a;
        int r1 = 5381;
    L4:
        if (r0 >= (r4.length() - b)) goto L6;
        int r2 = (r1 << 5) + r1;
        r1 = r4.codePointAt(r0) + r2;
        r0 = r0 + 1;
        goto L4
    L6:
        return r1;
    }

    private static boolean g(String r4, int r5) {
        int r0 = a;
    L3:
        int r1 = r4.length();
        int r2 = b;
        if (r0 >= (r1 - r2)) goto L12;
        if (r5 >= e.length) goto L12;
        if ((r4.codePointAt(r0) & 255) != e[r5]) goto L12;
        r0 = r0 + 1;
        r5 = r5 + 1;
    L12:
        if (r0 != (r4.length() - r2)) goto L14;
        return true;
    L14:
        return false;
    }

    @Nullable
    static String[] h(String r3) {
        if (d == true) goto L6;
        return null;
    L6:
        if (r3.length() > c) goto L8;
        return null;
    L8:
        int r0 = e(r3);
        if (r0 != (-1)) goto L12;
        return null;
    L12:
        return c(r0, r3.length());
    }
}
