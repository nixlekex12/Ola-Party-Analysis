package com.google.android.gms.common.data;

import android.database.CharArrayBuffer;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class DataBufferRef {

    @NonNull
    @KeepForSdk
    protected final DataHolder mDataHolder;

    @KeepForSdk
    protected int mDataRow;
    private int zaa;

    @KeepForSdk
    public DataBufferRef(@NonNull DataHolder r1, int r2) {
        this.mDataHolder = (DataHolder) Preconditions.checkNotNull(r1);
        zaa(r2);
    }

    @KeepForSdk
    protected void copyToBuffer(@NonNull String r4, @NonNull CharArrayBuffer r5) {
        this.mDataHolder.zac(r4, this.mDataRow, this.zaa, r5);
    }

    @KeepForSdk
    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof DataBufferRef) == false) goto L12;
        DataBufferRef r5 = (DataBufferRef) r4;
        if (Objects.equal(Integer.valueOf(r5.mDataRow), Integer.valueOf(this.mDataRow)) == false) goto L12;
        if (Objects.equal(Integer.valueOf(r5.zaa), Integer.valueOf(this.zaa)) == false) goto L12;
        if (r5.mDataHolder != this.mDataHolder) goto L12;
        return true;
    L12:
        return false;
    }

    @KeepForSdk
    protected boolean getBoolean(@NonNull String r4) {
        return this.mDataHolder.getBoolean(r4, this.mDataRow, this.zaa);
    }

    @NonNull
    @KeepForSdk
    protected byte[] getByteArray(@NonNull String r4) {
        return this.mDataHolder.getByteArray(r4, this.mDataRow, this.zaa);
    }

    @KeepForSdk
    protected int getDataRow() {
        return this.mDataRow;
    }

    @KeepForSdk
    protected double getDouble(@NonNull String r4) {
        return this.mDataHolder.zaa(r4, this.mDataRow, this.zaa);
    }

    @KeepForSdk
    protected float getFloat(@NonNull String r4) {
        return this.mDataHolder.zab(r4, this.mDataRow, this.zaa);
    }

    @KeepForSdk
    protected int getInteger(@NonNull String r4) {
        return this.mDataHolder.getInteger(r4, this.mDataRow, this.zaa);
    }

    @KeepForSdk
    protected long getLong(@NonNull String r4) {
        return this.mDataHolder.getLong(r4, this.mDataRow, this.zaa);
    }

    @NonNull
    @KeepForSdk
    protected String getString(@NonNull String r4) {
        return this.mDataHolder.getString(r4, this.mDataRow, this.zaa);
    }

    @KeepForSdk
    public boolean hasColumn(@NonNull String r2) {
        return this.mDataHolder.hasColumn(r2);
    }

    @KeepForSdk
    protected boolean hasNull(@NonNull String r4) {
        return this.mDataHolder.hasNull(r4, this.mDataRow, this.zaa);
    }

    @KeepForSdk
    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.mDataRow), Integer.valueOf(this.zaa), this.mDataHolder});
    }

    @KeepForSdk
    public boolean isDataValid() {
        if (this.mDataHolder.isClosed() == true) goto L6;
        return true;
    L6:
        return false;
    }

    @Nullable
    @KeepForSdk
    protected Uri parseUri(@NonNull String r4) {
        String r5 = this.mDataHolder.getString(r4, this.mDataRow, this.zaa);
        if (r5 != null) goto L7;
        return null;
    L7:
        return Uri.parse(r5);
    }

    protected final void zaa(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        Preconditions.checkState(r0);
        this.mDataRow = r3;
        this.zaa = this.mDataHolder.getWindowIndex(r3);
        return;
    L5:
        if (r3 >= this.mDataHolder.getCount()) goto L7;
        r0 = true;
        goto L7
    }
}
