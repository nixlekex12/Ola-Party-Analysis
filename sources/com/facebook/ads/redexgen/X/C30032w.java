package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2w, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30032w<K, V> implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {
    public static byte[] A04;
    public static String[] A05;
    public int A00;
    public int A01;
    public boolean A02;
    public final /* synthetic */ AbstractC30052y A03;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 108);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A04 = new byte[]{28, -40, -20, -19, -9, -92, -25, -13, -14, -8, -27, -19, -14, -23, -10, -92, -24, -13, -23, -9, -92, -14, -13, -8, -92, -9, -7, -12, -12, -13, -10, -8, -92, -10, -23, -8, -27, -19, -14, -19, -14, -21, -92, -47, -27, -12, -78, -55, -14, -8, -10, -3, -92, -13, -26, -18, -23, -25, -8, -9};
    }

    static {
        A05 = new String[]{"XqZAhum", "ZDgQMvtBgNrA71zPtdKPERKXDyY", "", "fQnh1QnAdjSL19mcL6hVXdKAmOMxUcoe", "Jl6IPYfhih6t3CzPawLUV", "5ptyQxfboOWL43Tud8kOlHSoYTCJZrHB", "GBGqVCnWWQQidVcjkSktabcuIfs5iNWm", "2xozQVjtj3EM4viJRxfTyERGPuYGzhPM"};
        A02();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2w != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$MapIterator */
    public C30032w(AbstractC30052y r2) {
        this.A03 = r2;
        this.A02 = false;
        this.A00 = r2.A04() - 1;
        this.A01 = -1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2w != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$MapIterator */
    private final Map.Entry<K, V> A00() {
        if (hasNext() == false) goto L7;
        this.A01++;
        this.A02 = true;
        return this;
    L7:
        throw new NoSuchElementException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2w != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$MapIterator */
    @Override // java.util.Map.Entry
    public final boolean equals(Object r6) {
        if (this.A02 == false) goto L14;
        if ((r6 instanceof Map.Entry) == true) goto L7;
        return false;
    L7:
        Map.Entry r7 = (Map.Entry) r6;
        if (AbstractC29982r.A04(r7.getKey(), this.A03.A0B(this.A01, 0)) == true) goto L10;
        return false;
    L10:
        if (AbstractC29982r.A04(r7.getValue(), this.A03.A0B(this.A01, 1)) == false) goto L16;
        return true;
    L16:
        return false;
    L14:
        throw new IllegalStateException(A01(1, 59, 24));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2w != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$MapIterator */
    @Override // java.util.Map.Entry
    public final K getKey() {
        if (this.A02 == false) goto L7;
        return (K) this.A03.A0B(this.A01, 0);
    L7:
        throw new IllegalStateException(A01(1, 59, 24));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2w != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$MapIterator */
    @Override // java.util.Map.Entry
    public final V getValue() {
        if (this.A02 == false) goto L7;
        return (V) this.A03.A0B(this.A01, 1);
    L7:
        throw new IllegalStateException(A01(1, 59, 24));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2w != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$MapIterator */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.A01 >= this.A00) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2w != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$MapIterator */
    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (this.A02 == false) goto L17;
        int r3 = 0;
        Object r4 = this.A03.A0B(this.A01, 0);
        Object value = this.A03.A0B(this.A01, 1);
        if (r4 != null) goto L13;
        int r0 = 0;
    L7:
        if (value != null) goto L12;
    L8:
        int r5 = r3 ^ r0;
        if (A05[4].length() != 21) goto L11;
        String[] r2 = A05;
        r2[3] = "cWQoJWn94PUAudj4depS9TLvBWA1Kd9i";
        r2[6] = "6piqOMntm5J7SpM7GaPxMNyHyjGIVV8O";
        return r5;
    L11:
        throw new RuntimeException();
    L12:
        r3 = value.hashCode();
        goto L8
    L13:
        r0 = r4.hashCode();
        goto L7
    L17:
        throw new IllegalStateException(A01(1, 59, 24));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2w != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$MapIterator */
    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return A00();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2w != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$MapIterator */
    @Override // java.util.Iterator
    public final void remove() {
        if (this.A02 == false) goto L7;
        this.A03.A0E(this.A01);
        this.A01--;
        this.A00--;
        this.A02 = false;
        return;
    L7:
        throw new IllegalStateException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2w != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$MapIterator */
    @Override // java.util.Map.Entry
    public final V setValue(V r4) {
        if (this.A02 == false) goto L7;
        return (V) this.A03.A0C(this.A01, r4);
    L7:
        throw new IllegalStateException(A01(1, 59, 24));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2w != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$MapIterator */
    public final String toString() {
        return getKey() + A01(0, 1, 115) + getValue();
    }
}
