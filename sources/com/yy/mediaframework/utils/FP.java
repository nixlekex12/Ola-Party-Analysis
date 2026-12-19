package com.yy.mediaframework.utils;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes9.dex */
public class FP {

    public interface BinaryFunc<R, A, B> {
        R apply(A r1, B r2);
    }

    public static abstract class Eq<A> implements BinaryFunc<Boolean, A, A> {
        public Eq() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.mediaframework.utils.FP.BinaryFunc
        public Boolean apply(A r1, A r2) {
            return Boolean.valueOf(eq(r1, r2));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.mediaframework.utils.FP.BinaryFunc
        public /* bridge */ /* synthetic */ Boolean apply(Object r1, Object r2) {
            return apply(r1, r2);
        }

        public abstract boolean eq(A r1, A r2);
    }

    public static class M {
        public M() {
        }

        public static <V> Map<Integer, V> fromList(SparseArray<V> r4) {
            TreeMap r0 = new TreeMap();
            if (FP.empty(r4) == true) goto L8;
            int r1 = 0;
        L6:
            if (r1 >= r4.size()) goto L8;
            r0.put(Integer.valueOf(r4.keyAt(r1)), r4.valueAt(r1));
            r1 = r1 + 1;
        L8:
            return r0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static <K extends Comparable<K>, V> Map<K, V> fromList(List<Pair<K, V>> r3) {
            TreeMap r0 = new TreeMap();
            if (FP.empty(r3) == true) goto L8;
            Iterator<Pair<K, V>> r4 = r3.iterator();
        L6:
            if (r4.hasNext() == false) goto L8;
            Pair<K, V> r1 = r4.next();
            r0.put(r1.first, r1.second);
        L8:
            return r0;
        }

        public static <K, V> List<Pair<K, V>> toList(Map<K, V> r3) {
            ArrayList r0 = new ArrayList();
            if (FP.empty(r3) == true) goto L8;
            Iterator<Map.Entry<K, V>> r4 = r3.entrySet().iterator();
        L6:
            if (r4.hasNext() == false) goto L8;
            Map.Entry<K, V> r1 = r4.next();
            r0.add(Pair.create(r1.getKey(), r1.getValue()));
        L8:
            return r0;
        }

        public static <V> List<V> values(SparseArray<V> r4) {
            ArrayList r0 = new ArrayList();
            int r1 = FP.size(r4);
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L5;
            r0.add(r4.valueAt(r2));
            r2 = r2 + 1;
            goto L3
        L5:
            return r0;
        }
    }

    public static abstract class Pred<A> implements UnaryFunc<Boolean, A> {
        public Pred() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.mediaframework.utils.FP.UnaryFunc
        public Boolean apply(A r1) {
            return Boolean.valueOf(pred(r1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.mediaframework.utils.FP.UnaryFunc
        public /* bridge */ /* synthetic */ Boolean apply(Object r1) {
            return apply(r1);
        }

        public abstract boolean pred(A r1);
    }

    public static class Tuple<A, B, C> {
        public A a;
        public B b;
        public C c;

        public Tuple(A r1, B r2, C r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    public interface UnaryFunc<R, A> {
        R apply(A r1);
    }

    public FP() {
    }

    public static <E> List<E> add(List<E> r0, E r1) {
        if (r0 != null) goto L4;
        r0 = new ArrayList();
    L4:
        r0.add(r1);
        return r0;
    }

    public static <T> List<T> concat(List<T> r0, List<T> r1) {
        List<T> r2 = ref(r0);
        r2.addAll(ref(r1));
        return r2;
    }

    public static int[] concat(int[] r7, int[] r8) {
        int[] r0 = new int[length(r7) + length(r8)];
        int r1 = r7.length;
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r1) goto L5;
        r0[r4] = r7[r3];
        r3 = r3 + 1;
        r4 = r4 + 1;
        goto L3
    L5:
        int r9 = r8.length;
    L6:
        if (r2 >= r9) goto L8;
        r0[r4] = r8[r2];
        r2 = r2 + 1;
        r4 = r4 + 1;
        goto L6
    L8:
        return r0;
    }

    public static <T> T[] concat(T[] r7, T[] r8) {
        T[] r0 = (T[]) new Object[length(r7) + length(r8)];
        int r1 = r7.length;
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r1) goto L5;
        r0[r4] = r7[r3];
        r3 = r3 + 1;
        r4 = r4 + 1;
        goto L3
    L5:
        int r9 = r8.length;
    L6:
        if (r2 >= r9) goto L8;
        r0[r4] = r8[r2];
        r2 = r2 + 1;
        r4 = r4 + 1;
        goto L6
    L8:
        return r0;
    }

    public static <E> LinkedList<E> cons(E r1, LinkedList<E> r2) {
        if (empty(r2) == false) goto L5;
        r2 = new LinkedList();
    L5:
        r2.addFirst(r1);
        return r2;
    }

    public static <T> void convert(T[] r2, Object[] r3) {
        int r0 = 0;
    L4:
        if (r0 >= r3.length) goto L6;
        r2[r0] = r3;
        r0 = r0 + 1;
        goto L4
    }

    public static <E> List<E> del(List<E> r1, E r2) {
        return delBy(new AnonymousClass5(), r1, r2);
    }

    public static <E> List<E> delBy(Eq<E> r3, List<E> r4, E r5) {
        int r0 = length(r4);
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L7;
        if (r3.eq(r4.get(r1), r5) == true) goto L7;
        r1 = r1 + 1;
    L7:
        if (r1 >= r0) goto L9;
        r4.remove(r1);
    L9:
        return r4;
    }

    public static <T> List<T> diff(List<T> r1, List<T> r2) {
        return diffBy(new AnonymousClass7(), r1, r2);
    }

    public static <T> List<T> diffBy(Eq<T> r1, List<T> r2, List<T> r3) {
        List<T> r4 = toList(r2);
        Iterator<T> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4 = delBy(r1, r4, r5.next());
        goto L4
    L6:
        return r4;
    }

    public static String drop(int r1, String r2) {
        if (r2 != null) goto L4;
        return "";
    L4:
        if (r1 <= length(r2)) goto L7;
        return "";
    L7:
        return r2.substring(Math.max(0, r1));
    }

    public static <E> List<E> drop(int r2, List<E> r3) {
        ArrayList r0 = new ArrayList();
        if (r3 != null) goto L5;
    L8:
        return r0;
    L5:
        if (r2 > length(r3)) goto L8;
        r0.addAll(r3.subList(Math.max(0, r2), length(r3)));
        goto L8
    }

    public static <E> List<E> dropWhile(Pred<E> r3, List<E> r4) {
        int r0 = length(r4);
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (r3.pred(r4.get(r1)) == false) goto L8;
        r1 = r1 + 1;
    L8:
        return drop(r0, r4);
    }

    public static <T> boolean elem(T r1, Collection<T> r2) {
        if (empty(r2) == false) goto L5;
    L7:
        return false;
    L5:
        if (r2.contains(r1) == false) goto L7;
        return true;
    }

    public static <T> boolean elem(T r1, T[] r2) {
        if (empty(r2) == false) goto L5;
    L7:
        return false;
    L5:
        if (Arrays.asList(r2).contains(r1) == false) goto L7;
        return true;
    }

    public static boolean empty(SparseArray<?> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.size() == 0) goto L7;
        return false;
    }

    public static boolean empty(SparseIntArray r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.size() == 0) goto L7;
        return false;
    }

    public static boolean empty(CharSequence r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length() == 0) goto L7;
        return false;
    }

    public static boolean empty(Collection<?> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }

    public static boolean empty(Map<?, ?> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }

    public static boolean empty(int[] r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length == 0) goto L7;
        return false;
    }

    public static boolean empty(long[] r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length == 0) goto L7;
        return false;
    }

    public static <T> boolean empty(T[] r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length == 0) goto L7;
        return false;
    }

    public static boolean eq(Object r1, Object r2) {
        if (r1 != null) goto L6;
        if (r2 != null) goto L6;
        return true;
    L6:
        if (r1 != null) goto L8;
    L10:
        return false;
    L8:
        if (r1.equals(r2) == false) goto L10;
        return true;
    }

    public static <E> List<E> filter(Pred<E> r3, List<E> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<E> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        E r1 = r5.next();
        if (r3.pred(r1) == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    public static <E> E find(Pred<E> r2, List<E> r3) {
        if (empty(r3) == true) goto L10;
        Iterator<E> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L15;
        E r0 = r4.next();
        if (r2.pred(r0) == false) goto L6;
        return r0;
    L15:
        return null;
    L10:
        return null;
    }

    public static <E> E find(final E r1, List<E> r2) {
        return (E) find(new AnonymousClass2(r1), r2);
    }

    public static <E> int findIndex(Pred<E> r3, List<E> r4) {
        int r0 = length(r4);
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L7;
        if (r3.pred(r4.get(r1)) == true) goto L7;
        r1 = r1 + 1;
    L7:
        if (r1 != r0) goto L12;
        return -1;
    L12:
        return r1;
    }

    public static <E> E first(Collection<E> r1) {
        if (empty(r1) == false) goto L7;
        return null;
    L7:
        return r1.iterator().next();
    }

    public static <E> E first(List<E> r1) {
        if (empty(r1) == false) goto L6;
        return null;
    L6:
        return r1.get(0);
    }

    public static <S, E> S fold(BinaryFunc<S, S, E> r1, S r2, Collection<E> r3) {
        if (empty(r3) == true) goto L8;
        Iterator<E> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        r2 = r1.apply(r2, r4.next());
    L8:
        return r2;
    }

    public static <E> E head(LinkedList<E> r1) {
        if (empty(r1) == false) goto L6;
        return null;
    L6:
        return r1.element();
    }

    public static <E> List<E> insert(Comparator<E> r0, E r1, List<E> r2) {
        int r3 = Collections.binarySearch(r2, r1, r0);
        if (r3 >= 0) goto L5;
        r3 = (-r3) - 1;
    L5:
        r2.add((-r3) - 1, r1);
        return r2;
    }

    public static boolean isPrefixOf(String r2, String r3) {
        if (empty(r2) == false) goto L6;
        return true;
    L6:
        if (empty(r3) == false) goto L8;
    L10:
        return false;
    L8:
        if (r3.startsWith(r2) == false) goto L10;
        return true;
    }

    public static <E> boolean isPrefixOf(List<E> r2, List<E> r3) {
        if (empty(r2) == false) goto L6;
        return true;
    L6:
        if (empty(r3) == false) goto L8;
    L10:
        return false;
    L8:
        if (eq(r2, take(length(r2), r3)) == false) goto L10;
        return true;
    }

    public static <E> E last(List<E> r1) {
        if (empty(r1) == false) goto L6;
        return null;
    L6:
        return r1.get(lastIndex(r1));
    }

    public static int lastIndex(List<?> r1) {
        if (empty(r1) == false) goto L6;
        return -1;
    L6:
        return r1.size() - 1;
    }

    public static int length(SparseArray<?> r0) {
        return size(r0);
    }

    public static int length(SparseIntArray r0) {
        return size(r0);
    }

    public static int length(CharSequence r0) {
        return size(r0);
    }

    public static int length(Collection<?> r0) {
        return size(r0);
    }

    public static int length(Map<?, ?> r0) {
        return size(r0);
    }

    public static int length(int[] r0) {
        return size(r0);
    }

    public static <T> int length(T[] r0) {
        return size(r0);
    }

    public static int limit(int r0, int r1, int r2) {
        return Math.min(Math.max(r1, r0), r2);
    }

    public static <E> E lookup(int r1, SparseArray<E> r2) {
        if (empty(r2) == false) goto L6;
        return null;
    L6:
        return r2.get(r1);
    }

    public static <K, V> V lookup(K r2, List<Pair<K, V>> r3) {
        if (empty(r3) == true) goto L11;
        Iterator<Pair<K, V>> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L16;
        Pair<K, V> r0 = r4.next();
        if (r2 != r0.first) goto L6;
        return (V) r0.second;
    L16:
        return null;
    L11:
        return null;
    }

    public static <A, B, C> Tuple<A, B, C> makeTuple(A r1, B r2, C r3) {
        return new Tuple(r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <A, B> List<B> map(UnaryFunc<B, A> r2, List<A> r3) {
        ArrayList r0 = new ArrayList();
        Iterator r4 = ref(r3).iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(r2.apply(r4.next()));
        goto L4
    L6:
        return r0;
    }

    public static int maximum(int... r4) {
        int r0 = r4.length;
        int r1 = Integer.MIN_VALUE;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1 = Math.max(r1, r4[r2]);
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public static <E> Pred<E> negate(final Pred<E> r1) {
        return new AnonymousClass1(r1);
    }

    public static <E> List<E> nub(List<E> r1) {
        return nubBy(new AnonymousClass4(), r1);
    }

    public static <E> List<E> nubBy(final Eq<E> r3, List<E> r4) {
        ArrayList r0 = new ArrayList();
        if (empty(r4) == true) goto L10;
        Iterator<E> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        final E r1 = r5.next();
        if (find(new AnonymousClass3(r3, r1), r0) != null) goto L6;
        r0.add(r1);
    L10:
        return r0;
    }

    public static int ord(Integer r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.intValue();
    }

    public static int ord(boolean r0) {
        return r0 ? 1 : 0;
    }

    public static String ref(String r0) {
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0;
    }

    public static <E> List<E> ref(List<E> r0) {
        if (r0 == null) goto L4;
        return r0;
    L4:
        return new ArrayList();
    }

    public static int[] ref(int[] r0) {
        if (r0 == null) goto L4;
        return r0;
    L4:
        return new int[0];
    }

    public static <E> E[] ref(E[] r0) {
        if (r0 == null) goto L4;
        return r0;
    L4:
        return (E[]) new Object[0];
    }

    public static <E> List<E> replicate(int r2, E r3) {
        ArrayList r0 = new ArrayList();
    L3:
        int r1 = r2 - 1;
        if (r2 <= 0) goto L6;
        r0.add(r3);
        r2 = r1;
        goto L3
    L6:
        return r0;
    }

    public static <E> List<E> replicate(int r2, Callable<E> r3) {
        ArrayList r0 = new ArrayList();
    L3:
        int r1 = r2 - 1;
        if (r2 <= 0) goto L9;
        r0.add(r3.call());     // Catch: Exception -> L7
        r2 = r1;
    L7:
        e = move-exception;
        YMFLog.error("FP", "replicate failed:", e);
    L9:
        return r0;
    }

    public static <E> E second(List<E> r2) {
        if (size(r2) >= 2) goto L6;
        return null;
    L6:
        return r2.get(1);
    }

    public static <T> void shift(List<T> r4, int r5, int r6) {
        T r0 = r4.get(r5);
        if (r5 >= r6) goto L5;
        int r1 = 1;
    L6:
        if (r5 == r6) goto L8;
        int r2 = r5 + r1;
        r4.set(r5, r4.get(r2));
        r5 = r2;
        goto L6
    L8:
        r4.set(r6, r0);
        return;
    L5:
        r1 = -1;
        goto L6
    }

    public static <T> void shift(T[] r4, int r5, int r6) {
        T r0 = r4[r5];
        if (r5 >= r6) goto L5;
        int r1 = 1;
    L6:
        if (r5 == r6) goto L8;
        int r2 = r5 + r1;
        r4[r5] = r4[r2];
        r5 = r2;
        goto L6
    L8:
        r4[r6] = r0;
        return;
    L5:
        r1 = -1;
        goto L6
    }

    public static int size(SparseArray<?> r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.size();
    }

    public static int size(SparseIntArray r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.size();
    }

    public static int size(CharSequence r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.length();
    }

    public static int size(Collection<?> r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.size();
    }

    public static int size(Map<?, ?> r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.size();
    }

    public static int size(int[] r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.length;
    }

    public static <T> int size(T[] r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.length;
    }

    public static <E> List<E> sort(Comparator<E> r3, List<E> r4) {
        List<E> r5 = ref(r4);
        Collections.sort(r5, r3);     // Catch: Exception -> L5
    L7:
        return r5;
    L5:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "Failed to sort %s, exception:%s", new Object[]{r5, e.toString()});
        goto L7
    }

    public static <E> Pair<List<E>, List<E>> span(Pred<E> r1, List<E> r2) {
        return Pair.create(takeWhile(r1, r2), dropWhile(r1, r2));
    }

    public static int sum(List<Integer> r2) {
        Iterator<Integer> r3 = r2.iterator();
        int r0 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 + r3.next().intValue();
        goto L4
    L6:
        return r0;
    }

    public static int sum(Integer[] r4) {
        int r0 = r4.length;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r2 = r2 + r4[r1].intValue();
        r1 = r1 + 1;
        goto L3
    L5:
        return r2;
    }

    public static long sum(Long[] r6) {
        int r0 = r6.length;
        long r1 = 0;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L5;
        r1 = r1 + r6[r3].longValue();
        r3 = r3 + 1;
        goto L3
    L5:
        return r1;
    }

    public static <T> void swap(List<T> r2, int r3, int r4) {
        T r0 = r2.get(r3);
        r2.set(r3, r2.get(r4));
        r2.set(r4, r0);
    }

    public static <T> void swap(T[] r2, int r3, int r4) {
        T r0 = r2[r3];
        r2[r3] = r2[r4];
        r2[r4] = r0;
    }

    public static <E> LinkedList<E> tail(LinkedList<E> r1) {
        if (empty(r1) == false) goto L5;
        return r1;
    L5:
        LinkedList<E> r0 = new LinkedList(r1);
        r0.remove();
        return r0;
    }

    public static String take(int r2, String r3) {
        return r3.substring(0, limit(r2, 0, length(r3)));
    }

    public static <E> List<E> take(int r3, List<E> r4) {
        ArrayList r0 = new ArrayList();
        if (empty(r4) == true) goto L7;
        if (r3 <= 0) goto L7;
        r0.addAll(r4.subList(0, Math.min(r3, length(r4))));
    L7:
        return r0;
    }

    public static <K, V> Map<K, V> take(int r4, Map<K, V> r5) {
        HashMap r0 = new HashMap();
        Iterator<K> r1 = r5.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        K r2 = r1.next();
        int r3 = r4 - 1;
        if (r4 <= 0) goto L8;
        r0.put(r2, r5.get(r2));
    L8:
        r4 = r3;
        goto L4
    L9:
        return r0;
    }

    public static <E> List<E> takeWhile(Pred<E> r3, List<E> r4) {
        int r0 = length(r4);
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (r3.pred(r4.get(r1)) == false) goto L8;
        r1 = r1 + 1;
    L8:
        return take(r1, r4);
    }

    public static int[] toArray(List<Integer> r4) {
        int r0 = length(r4);
        int[] r1 = new int[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = r4.get(r2).intValue();
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public static <E> List<Pair<Integer, E>> toList(SparseArray<E> r4) {
        ArrayList r0 = new ArrayList();
        if (empty(r4) == true) goto L8;
        int r1 = 0;
    L6:
        if (r1 >= r4.size()) goto L8;
        r0.add(Pair.create(Integer.valueOf(r4.keyAt(r1)), r4.valueAt(r1)));
        r1 = r1 + 1;
    L8:
        return r0;
    }

    public static List<Pair<Integer, Integer>> toList(SparseIntArray r4) {
        ArrayList r0 = new ArrayList();
        if (empty(r4) == true) goto L8;
        int r1 = 0;
    L6:
        if (r1 >= r4.size()) goto L8;
        r0.add(Pair.create(Integer.valueOf(r4.keyAt(r1)), Integer.valueOf(r4.valueAt(r1))));
        r1 = r1 + 1;
    L8:
        return r0;
    }

    public static <T> List<T> toList(T r0) {
        return Collections.singletonList(r0);
    }

    public static <E> List<E> toList(Collection<? extends E> r1) {
        if (empty(r1) == false) goto L6;
        return new ArrayList();
    L6:
        return new ArrayList(r1);
    }

    public static List<Integer> toList(int[] r4) {
        ArrayList r0 = new ArrayList();
        if (empty(r4) == true) goto L7;
        int r1 = r4.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L7;
        r0.add(Integer.valueOf(r4[r2]));
        r2 = r2 + 1;
    L7:
        return r0;
    }

    public static List<Long> toList(long[] r5) {
        ArrayList r0 = new ArrayList();
        if (empty(r5) == true) goto L7;
        int r1 = r5.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L7;
        r0.add(Long.valueOf(r5[r2]));
        r2 = r2 + 1;
    L7:
        return r0;
    }

    public static <T> List<T> toList(T[] r4) {
        ArrayList r0 = new ArrayList();
        if (empty(r4) == true) goto L7;
        int r1 = r4.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L7;
        r0.add(r4[r2]);
        r2 = r2 + 1;
    L7:
        return r0;
    }

    public static <T> List<T> union(List<T> r1, List<T> r2) {
        return unionBy(new AnonymousClass6(), r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> List<T> unionBy(Eq<T> r4, List<T> r5, List<T> r6) {
        List<T> r7 = ref(r6);
        if (empty(r5) == false) goto L5;
        return r7;
    L5:
        Iterator<T> r8 = r7.iterator();
    L7:
        if (r8.hasNext() == false) goto L16;
        T r0 = r8.next();
        boolean r1 = false;
        Iterator<T> r2 = r5.iterator();
    L10:
        if (r2.hasNext() == false) goto L14;
        if (r4.eq(r2.next(), r0) == false) goto L10;
        r1 = true;
    L14:
        if (r1 == true) goto L7;
        r5.add(r0);
        goto L7
    L16:
        return r5;
    }

    public static <A, B> List<Pair<A, B>> zip(List<A> r3, List<B> r4) {
        ArrayList r0 = new ArrayList();
        if (empty(r3) == false) goto L5;
    L12:
        return r0;
    L5:
        if (empty(r4) == true) goto L12;
        Iterator<A> r5 = r3.iterator();
        Iterator<B> r6 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L12;
        if (r6.hasNext() == false) goto L12;
        r0.add(Pair.create(r5.next(), r6.next()));
        goto L8
    }
}
