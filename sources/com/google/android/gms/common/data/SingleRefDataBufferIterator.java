package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class SingleRefDataBufferIterator<T> extends DataBufferIterator<T> {
    private Object zac;

    public SingleRefDataBufferIterator(@NonNull DataBuffer r1) {
        super(r1);
    }

    @Override // com.google.android.gms.common.data.DataBufferIterator, java.util.Iterator
    @NonNull
    public final Object next() {
        if (hasNext() == false) goto L15;
        int r0 = this.zab + 1;
        this.zab = r0;
        if (r0 != 0) goto L11;
        Object r1 = Preconditions.checkNotNull(this.zaa.get(0));
        this.zac = r1;
        if ((r1 instanceof DataBufferRef) == true) goto L13;
        throw new IllegalStateException("DataBuffer reference of type " + String.valueOf(r1.getClass()) + " is not movable");
    L13:
        return this.zac;
    L11:
        ((DataBufferRef) Preconditions.checkNotNull(this.zac)).zaa(this.zab);
        goto L13
    L15:
        throw new NoSuchElementException("Cannot advance the iterator beyond " + this.zab);
    }
}
