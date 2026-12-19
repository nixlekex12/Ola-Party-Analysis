package com.huawei.hms.common.data;

import com.huawei.hms.common.internal.Preconditions;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class DBInnerIter<O> implements Iterator<O> {
    protected final DataBuffer<O> dataBuffer;
    protected int index;

    public DBInnerIter(DataBuffer<O> r2) {
        this.index = -1;
        Preconditions.checkNotNull(r2, "dataBuffer cannot be null");
        this.dataBuffer = r2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if ((this.index + 1) >= this.dataBuffer.getCount()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Iterator
    public O next() {
        if (hasNext() == false) goto L5;
        DataBuffer<O> r0 = this.dataBuffer;
        int r1 = this.index + 1;
        this.index = r1;
        return r0.get(r1);
    L5:
        return null;
    }
}
