package com.facebook.ads.redexgen.X;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2t, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30002t<T> implements Iterator<T> {
    public int A00;
    public int A01;
    public boolean A02;
    public final int A03;
    public final /* synthetic */ AbstractC30052y A04;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2t != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$ArrayIterator<T> */
    public C30002t(AbstractC30052y r2, int r3) {
        this.A04 = r2;
        this.A02 = false;
        this.A03 = r3;
        this.A01 = r2.A04();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2t != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$ArrayIterator<T> */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.A00 >= this.A01) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2t != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$ArrayIterator<T> */
    @Override // java.util.Iterator
    public final T next() {
        if (hasNext() == false) goto L7;
        T r2 = (T) this.A04.A0B(this.A00, this.A03);
        this.A00++;
        this.A02 = true;
        return r2;
    L7:
        throw new NoSuchElementException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2t != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$ArrayIterator<T> */
    @Override // java.util.Iterator
    public final void remove() {
        if (this.A02 == false) goto L7;
        int r1 = this.A00 - 1;
        this.A00 = r1;
        this.A01--;
        this.A02 = false;
        this.A04.A0E(r1);
        return;
    L7:
        throw new IllegalStateException();
    }
}
