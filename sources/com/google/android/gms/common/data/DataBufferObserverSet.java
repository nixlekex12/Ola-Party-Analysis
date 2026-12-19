package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class DataBufferObserverSet implements DataBufferObserver, DataBufferObserver.Observable {
    private final HashSet zaa;

    public DataBufferObserverSet() {
        this.zaa = new HashSet();
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver.Observable
    public void addObserver(@NonNull DataBufferObserver r2) {
        this.zaa.add(r2);
    }

    public void clear() {
        this.zaa.clear();
    }

    public boolean hasObservers() {
        if (this.zaa.isEmpty() == true) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public void onDataChanged() {
        Iterator r0 = this.zaa.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((DataBufferObserver) r0.next()).onDataChanged();
        goto L4
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public void onDataRangeChanged(int r3, int r4) {
        Iterator r0 = this.zaa.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((DataBufferObserver) r0.next()).onDataRangeChanged(r3, r4);
        goto L4
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public void onDataRangeInserted(int r3, int r4) {
        Iterator r0 = this.zaa.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((DataBufferObserver) r0.next()).onDataRangeInserted(r3, r4);
        goto L4
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public void onDataRangeMoved(int r3, int r4, int r5) {
        Iterator r0 = this.zaa.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((DataBufferObserver) r0.next()).onDataRangeMoved(r3, r4, r5);
        goto L4
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver
    public void onDataRangeRemoved(int r3, int r4) {
        Iterator r0 = this.zaa.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((DataBufferObserver) r0.next()).onDataRangeRemoved(r3, r4);
        goto L4
    }

    @Override // com.google.android.gms.common.data.DataBufferObserver.Observable
    public void removeObserver(@NonNull DataBufferObserver r2) {
        this.zaa.remove(r2);
    }
}
