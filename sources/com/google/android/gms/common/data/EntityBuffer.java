package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class EntityBuffer<T> extends AbstractDataBuffer<T> {
    private boolean zaa;
    private ArrayList zab;

    @KeepForSdk
    protected EntityBuffer(@NonNull DataHolder r1) {
        super(r1);
    }

    private final void zab() {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.zaa == true) goto L18;
        int r0 = ((DataHolder) Preconditions.checkNotNull(this.mDataHolder)).getCount();     // Catch: Throwable -> L20
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L20
        this.zab = r1;     // Catch: Throwable -> L20
        if (r0 <= 0) goto L17;
        r1.add(0);     // Catch: Throwable -> L20
        String r2 = getPrimaryDataMarkerColumn();     // Catch: Throwable -> L20
        String r3 = this.mDataHolder.getString(r2, 0, this.mDataHolder.getWindowIndex(0));     // Catch: Throwable -> L20
        int r4 = 1;
    L8:
        if (r4 >= r0) goto L17;
        int r5 = this.mDataHolder.getWindowIndex(r4);     // Catch: Throwable -> L20
        String r6 = this.mDataHolder.getString(r2, r4, r5);     // Catch: Throwable -> L20
        if (r6 == null) goto L16;
        if (r6.equals(r3) == true) goto L14;
        this.zab.add(Integer.valueOf(r4));     // Catch: Throwable -> L20
        r3 = r6;
    L14:
        r4 = r4 + 1;     // Catch: Throwable -> L20
        goto L8
    L16:
        throw new NullPointerException("Missing value for markerColumn: " + r2 + ", at row: " + r4 + ", for window: " + r5);     // Catch: Throwable -> L20
    L17:
        this.zaa = true;     // Catch: Throwable -> L20
    L18:
        monitor-exit(this);     // Catch: Throwable -> L20
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public final T get(int r7) {
        zab();
        int r0 = zaa(r7);
        int r1 = 0;
        if (r7 < 0) goto L21;
        if (r7 == this.zab.size()) goto L21;
        if (r7 != (this.zab.size() - 1)) goto L10;
        int r3 = ((DataHolder) Preconditions.checkNotNull(this.mDataHolder)).getCount();
    L11:
        int r4 = r3 - ((Integer) this.zab.get(r7)).intValue();
        if (r4 != 1) goto L19;
        int r8 = zaa(r7);
        int r5 = ((DataHolder) Preconditions.checkNotNull(this.mDataHolder)).getWindowIndex(r8);
        String r6 = getChildDataMarkerColumn();
        if (r6 != null) goto L16;
    L18:
        r1 = 1;
        goto L21
    L16:
        if (this.mDataHolder.getString(r6, r8, r5) != null) goto L18;
    L19:
        r1 = r4;
        goto L21
    L10:
        r3 = ((Integer) this.zab.get(r7 + 1)).intValue();
    L21:
        return getEntry(r0, r1);
    }

    @Nullable
    @KeepForSdk
    protected String getChildDataMarkerColumn() {
        return null;
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @KeepForSdk
    public int getCount() {
        zab();
        return this.zab.size();
    }

    @NonNull
    @KeepForSdk
    protected abstract T getEntry(int r1, int r2);

    @NonNull
    @KeepForSdk
    protected abstract String getPrimaryDataMarkerColumn();

    final int zaa(int r4) {
        if (r4 < 0) goto L8;
        if (r4 >= this.zab.size()) goto L8;
        return ((Integer) this.zab.get(r4)).intValue();
    L8:
        throw new IllegalArgumentException("Position " + r4 + " is out of bounds for this buffer");
    }
}
