package com.facebook.ads.redexgen.X;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC30052y<K, V> {

    /* JADX WARN: Incorrect inner types in field signature: Lcom/facebook/ads/redexgen/X/2y<TK;TV;>.EntrySet; */
    public C30012u A00;

    /* JADX WARN: Incorrect inner types in field signature: Lcom/facebook/ads/redexgen/X/2y<TK;TV;>.KeySet; */
    public C30022v A01;

    /* JADX WARN: Incorrect inner types in field signature: Lcom/facebook/ads/redexgen/X/2y<TK;TV;>.ValuesCollection; */
    public C30042x A02;

    public abstract int A04();

    public abstract int A05(Object r1);

    public abstract int A06(Object r1);

    public abstract Map<K, V> A07();

    public abstract Object A0B(int r1, int r2);

    public abstract V A0C(int r1, V r2);

    public abstract void A0D();

    public abstract void A0E(int r1);

    public abstract void A0F(K r1, V r2);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2y != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V> */
    public AbstractC30052y() {
    }

    public static <K, V> boolean A00(Map<K, V> map, Collection<?> collection) {
        Iterator<?> r1 = collection.iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        if (map.containsKey(r1.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    public static <K, V> boolean A01(Map<K, V> map, Collection<?> collection) {
        int r2 = map.size();
        Iterator<?> it2 = collection.iterator();
    L4:
        if (it2.hasNext() == false) goto L6;
        map.remove(it2.next());
        goto L4
    L6:
        int oldSize = map.size();
        if (r2 == oldSize) goto L10;
        return true;
    L10:
        return false;
    }

    public static <K, V> boolean A02(Map<K, V> map, Collection<?> collection) {
        int r2 = map.size();
        Iterator<K> it2 = map.keySet().iterator();
    L4:
        if (it2.hasNext() == false) goto L8;
        if (collection.contains(it2.next()) == true) goto L4;
        it2.remove();
        goto L4
    L8:
        int oldSize = map.size();
        if (r2 == oldSize) goto L12;
        return true;
    L12:
        return false;
    }

    public static <T> boolean A03(Set<T> r4, Object r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Set) == false) goto L17;
        Set<T> set = (Set) r5;
    L15:
        return false;
    L16:
        return false;
    L9:
        if (r4.size() != set.size()) goto L13;
        if (r4.containsAll(set) == false) goto L13;
        return true;
    L13:
        return false;
    L17:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2y != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V> */
    public final Set<Map.Entry<K, V>> A08() {
        if (this.A00 != null) goto L6;
        this.A00 = new C30012u(this);
    L6:
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2y != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V> */
    public final Set<K> A09() {
        if (this.A01 != null) goto L6;
        this.A01 = new C30022v(this);
    L6:
        return this.A01;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2y != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V> */
    public final Collection<V> A0A() {
        if (this.A02 != null) goto L6;
        this.A02 = new C30042x(this);
    L6:
        return this.A02;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2y != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V> */
    public final Object[] A0G(int r5) {
        int r3 = A04();
        Object[] r2 = new Object[r3];
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L5;
        r2[r1] = A0B(r1, r5);
        r1 = r1 + 1;
        goto L3
    L5:
        return r2;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2y != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V> */
    public final <T> T[] A0H(T[] r4, int r5) {
        int r2 = A04();
        if (r4.length >= r2) goto L5;
        r4 = (T[]) ((Object[]) Array.newInstance(r4.getClass().getComponentType(), r2));
    L5:
        int r1 = 0;
    L6:
        if (r1 >= r2) goto L9;
        T[] r6 = r4;
        r6[r1] = A0B(r1, r5);
        r1 = r1 + 1;
        goto L6
    L9:
        if (r4.length <= r2) goto L11;
        r4[r2] = null;
    L11:
        return r4;
    }
}
