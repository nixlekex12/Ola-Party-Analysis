package com.yy.base.utils;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class r {

    public static abstract class a<A> implements b<Boolean, A> {
        public a() {
        }

        public Boolean a(A r1) {
            return Boolean.valueOf(b(r1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.base.utils.r.b
        public /* bridge */ /* synthetic */ Boolean apply(Object r1) {
            return a(r1);
        }

        public abstract boolean b(A r1);
    }

    public interface b<R, A> {
        R apply(A r1);
    }

    public static boolean a(@Nullable Object... r5) {
        if (r5 != null) goto L5;
        return true;
    L5:
        int r1 = r5.length;
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L11;
        if (r5[r3] == null) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return true;
    L11:
        return false;
    }

    public static <R, E> List<E> b(List<E> r5, b<R, E> r6) {
        ArrayList r0 = new ArrayList(r5.size());
        HashSet r1 = new HashSet();
        int r2 = r5.size() - 1;
    L3:
        if (r2 < 0) goto L8;
        E r3 = r5.get(r2);
        if (r1.add(r6.apply(r3)) == false) goto L7;
        r0.add(0, r3);
    L7:
        r2 = r2 - 1;
        goto L3
    L8:
        return r0;
    }

    public static String c(List r2) {
        if (f(r2) == false) goto L6;
        return "";
    L6:
        StringBuilder r0 = new StringBuilder();
        Iterator r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L11;
        r0.append(r3.next());
        goto L8
    L11:
        return r0.toString();
    }

    public static boolean d(SparseArray<?> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.size() == 0) goto L7;
        return false;
    }

    public static boolean e(CharSequence r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length() == 0) goto L7;
        return false;
    }

    public static boolean f(Collection<?> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }

    public static boolean g(Map<?, ?> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }

    public static boolean h(int[] r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length == 0) goto L7;
        return false;
    }

    public static boolean i(long[] r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length == 0) goto L7;
        return false;
    }

    public static <T> boolean j(T[] r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length == 0) goto L7;
        return false;
    }

    public static boolean k(Object r0, Object r1) {
        if (r0 != null) goto L6;
        if (r1 != null) goto L6;
        return true;
    L6:
        if (r0 != null) goto L10;
        return false;
    L10:
        return r0.equals(r1);
    }

    public static <E> List<E> l(a<E> r3, List<E> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<E> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        E r1 = r5.next();
        if (r3.b(r1) == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    public static <E> E m(a<E> r2, List<E> r3) {
        if (f(r3) == true) goto L10;
        Iterator<E> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L15;
        E r0 = r4.next();
        if (r2.b(r0) == false) goto L6;
        return r0;
    L15:
        return null;
    L10:
        return null;
    }

    public static <E> E n(List<E> r1) {
        if (f(r1) == false) goto L6;
        return null;
    L6:
        return r1.get(0);
    }

    public static boolean o(Object... r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        int r1 = r4.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L11;
        if (r4[r2] == null) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    public static int p(@Nullable Long r1) {
        return q(r1, 0);
    }

    public static int q(@Nullable Long r0, int r1) {
        if (r0 != null) goto L5;
        return r1;
    L5:
        return r0.intValue();
    }

    public static int r(SparseArray<?> r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.size();
    }

    public static int s(CharSequence r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.length();
    }

    public static int t(Collection<?> r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.size();
    }

    public static int u(Map<?, ?> r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.size();
    }

    public static <T> int v(T[] r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.length;
    }

    public static <T> List<T> w(List<T> r1, int r2, int r3) {
        if (r2 > r3) goto L4;
        if (r2 >= 0) goto L10;
        r2 = 0;
        int r4 = Math.min(r1.size(), r3);
    L8:
        return r1.subList(r2, r4);
    L10:
        if (r2 >= r1.size()) goto L17;
        if (r3 < r1.size()) goto L14;
        r4 = r1.size();
        goto L8
    L14:
        return r1.subList(r2, r3);
    L17:
        return Collections.emptyList();
    L4:
        return Collections.emptyList();
    }

    public static List<Integer> x(int[] r4) {
        ArrayList r0 = new ArrayList();
        if (h(r4) == true) goto L7;
        int r1 = r4.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L7;
        r0.add(Integer.valueOf(r4[r2]));
        r2 = r2 + 1;
    L7:
        return r0;
    }

    public static <T> List<T> y(T... r4) {
        ArrayList r0 = new ArrayList();
        if (j(r4) == true) goto L7;
        int r1 = r4.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L7;
        r0.add(r4[r2]);
        r2 = r2 + 1;
    L7:
        return r0;
    }
}
