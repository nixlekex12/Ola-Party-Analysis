package com.huawei.hms.common.data;

import android.database.CharArrayBuffer;
import android.net.Uri;
import com.huawei.hms.common.internal.Objects;
import com.huawei.hms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class DataBufferRef {
    protected final DataHolder mDataHolder;
    protected int mDataRow;
    private int windowIndex;

    public DataBufferRef(DataHolder r2, int r3) {
        Preconditions.checkNotNull(r2, "dataHolder cannot be null");
        this.mDataHolder = r2;
        getWindowIndex(r3);
    }

    protected void copyToBuffer(String r4, CharArrayBuffer r5) {
        this.mDataHolder.copyToBuffer(r4, this.mDataRow, this.windowIndex, r5);
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof DataBufferRef) == false) goto L12;
        DataBufferRef r5 = (DataBufferRef) r4;
        if (r5.mDataRow == this.mDataRow) goto L7;
        return false;
    L7:
        if (r5.windowIndex == this.windowIndex) goto L9;
        return false;
    L9:
        if (r5.mDataHolder != this.mDataHolder) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    protected boolean getBoolean(String r5) {
        Object r6 = this.mDataHolder.getValue(r5, this.mDataRow, this.windowIndex, DataHolder.TYPE_BOOLEAN);
        if (r6 != null) goto L5;
        return false;
    L5:
        return ((Boolean) r6).booleanValue();
    }

    protected byte[] getByteArray(String r5) {
        Object r6 = this.mDataHolder.getValue(r5, this.mDataRow, this.windowIndex, DataHolder.TYPE_BYTE_ARRAY);
        if (r6 != null) goto L5;
        return null;
    L5:
        return (byte[]) r6;
    }

    protected int getDataRow() {
        return this.mDataRow;
    }

    protected double getDouble(String r5) {
        Object r6 = this.mDataHolder.getValue(r5, this.mDataRow, this.windowIndex, DataHolder.TYPE_DOUBLE);
        if (r6 != null) goto L5;
        return -1.0d;
    L5:
        return ((Double) r6).doubleValue();
    }

    protected float getFloat(String r5) {
        Object r6 = this.mDataHolder.getValue(r5, this.mDataRow, this.windowIndex, DataHolder.TYPE_FLOAT);
        if (r6 != null) goto L5;
        return -1.0f;
    L5:
        return ((Float) r6).floatValue();
    }

    protected int getInteger(String r5) {
        Object r6 = this.mDataHolder.getValue(r5, this.mDataRow, this.windowIndex, DataHolder.TYPE_INT);
        if (r6 != null) goto L5;
        return -1;
    L5:
        return ((Integer) r6).intValue();
    }

    protected long getLong(String r5) {
        Object r6 = this.mDataHolder.getValue(r5, this.mDataRow, this.windowIndex, DataHolder.TYPE_LONG);
        if (r6 != null) goto L5;
        return -1;
    L5:
        return ((Long) r6).longValue();
    }

    protected String getString(String r5) {
        Object r6 = this.mDataHolder.getValue(r5, this.mDataRow, this.windowIndex, DataHolder.TYPE_STRING);
        if (r6 != null) goto L5;
        return "";
    L5:
        return (String) r6;
    }

    protected final void getWindowIndex(int r3) {
        if (r3 >= 0) goto L4;
    L6:
        boolean r0 = false;
    L7:
        Preconditions.checkArgument(r0, "rowNum is out of index");
        this.mDataRow = r3;
        this.windowIndex = this.mDataHolder.getWindowIndex(r3);
        return;
    L4:
        if (r3 >= this.mDataHolder.getCount()) goto L6;
        r0 = true;
        goto L7
    }

    public boolean hasColumn(String r2) {
        return this.mDataHolder.hasColumn(r2);
    }

    protected boolean hasNull(String r4) {
        return this.mDataHolder.hasNull(r4, this.mDataRow, this.windowIndex);
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.mDataRow), Integer.valueOf(this.windowIndex), this.mDataHolder});
    }

    public boolean isDataValid() {
        return !this.mDataHolder.isClosed();
    }

    protected Uri parseUri(String r5) {
        String r6 = (String) this.mDataHolder.getValue(r5, this.mDataRow, this.windowIndex, DataHolder.TYPE_STRING);
        if (r6 != null) goto L7;
        return null;
    L7:
        return Uri.parse(r6);
    }
}
