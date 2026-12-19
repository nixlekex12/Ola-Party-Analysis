package com.huawei.hms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.common.internal.safeparcel.SafeParcelWriter;
import com.huawei.hms.common.sqlite.HMSCursorWrapper;
import com.huawei.hms.support.log.HMSLog;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    private static final Builder BUILDER = null;
    public static final Parcelable.Creator<DataHolder> CREATOR = null;
    private static final String TAG = "DataHolder";
    public static final String TYPE_BOOLEAN = "type_boolean";
    public static final String TYPE_BYTE_ARRAY = "type_byte_array";
    public static final String TYPE_DOUBLE = "type_double";
    public static final String TYPE_FLOAT = "type_float";
    public static final String TYPE_INT = "type_int";
    public static final String TYPE_LONG = "type_long";
    public static final String TYPE_STRING = "type_string";
    private String[] columns;
    private Bundle columnsBundle;
    private CursorWindow[] cursorWindows;
    private int dataCount;
    private boolean isInstance;
    private boolean mClosed;
    private Bundle metadata;
    private int[] perCursorCounts;
    private int statusCode;
    private int version;

    /* JADX INFO: renamed from: com.huawei.hms.common.data.DataHolder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private String[] builderColumns;
        private final ArrayList<HashMap<String, Object>> dataCollectionList;
        private final String type;
        private final HashMap<Object, Integer> typeAndDataCollectionCountMapping;

        private Builder(String[] r2, String r3) {
            Preconditions.checkNotNull(r2, "builderColumnsP cannot be null");
            this.builderColumns = r2;
            this.dataCollectionList = new ArrayList();
            this.type = r3;
            this.typeAndDataCollectionCountMapping = new HashMap();
        }

        /* synthetic */ Builder(String[] r1, String r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        Builder(String[] r1, String r2, DataHolderBuilderCreator r3) {
            this(r1, null);
        }

        static /* synthetic */ String[] access$200(Builder r0) {
            return r0.builderColumns;
        }

        static /* synthetic */ ArrayList access$300(Builder r0) {
            return r0.dataCollectionList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DataHolder build(int r3) {
            return new DataHolder(this, r3, null, 0 == true ? 1 : 0);
        }

        public DataHolder build(int r8, Bundle r9) {
            return new DataHolder(this, r8, r9, -1, null);
        }

        public Builder setDataForContentValuesHashMap(HashMap<String, Object> r5) {
            Preconditions.checkNotNull(r5, "contentValuesHashMap cannot be null");
            String r0 = this.type;
            boolean r1 = false;
            if (r0 == null) goto L10;
            Object r2 = r5.get(r0);
            if (r2 == null) goto L10;
            Integer r3 = this.typeAndDataCollectionCountMapping.get(r2);
            if (r3 == null) goto L9;
            int r4 = r3.intValue();
            r1 = true;
        L11:
            if (r1 == false) goto L13;
            this.dataCollectionList.remove(r4);
            this.dataCollectionList.add(r4, r5);
        L14:
            return this;
        L13:
            this.dataCollectionList.add(r5);
            goto L14
        L9:
            this.typeAndDataCollectionCountMapping.put(r2, Integer.valueOf(this.dataCollectionList.size()));
        L10:
            r4 = 0;
            goto L11
        }

        public Builder withRow(ContentValues r4) {
            Preconditions.checkNotNull(r4, "contentValues cannot be null");
            HashMap<String, Object> r0 = new HashMap(r4.size());
            Iterator<Map.Entry<String, Object>> r5 = r4.valueSet().iterator();
        L4:
            if (r5.hasNext() == false) goto L7;
            Map.Entry<String, Object> r1 = r5.next();
            r0.put(r1.getKey(), r1.getValue());
            goto L4
        L7:
            return setDataForContentValuesHashMap(r0);
        }
    }

    public static class DataHolderException extends RuntimeException {
        public DataHolderException(String r1) {
            super(r1);
        }
    }

    static {
        CREATOR = new DataHolderCreator();
        BUILDER = new DataHolderBuilderCreator(new String[0], null);
    }

    DataHolder(int r2, String[] r3, CursorWindow[] r4, int r5, Bundle r6) {
        this.mClosed = false;
        this.isInstance = true;
        this.version = r2;
        this.columns = r3;
        this.cursorWindows = r4;
        this.statusCode = r5;
        this.metadata = r6;
        collectColumsAndCount();
    }

    public DataHolder(Cursor r2, int r3, Bundle r4) {
        this(new HMSCursorWrapper(r2), r3, r4);
    }

    private DataHolder(Builder r2, int r3, Bundle r4) {
        this(Builder.access$200(r2), getCursorWindows(r2, -1), r3, null);
    }

    private DataHolder(Builder r2, int r3, Bundle r4, int r5) {
        this(Builder.access$200(r2), getCursorWindows(r2, -1), r3, r4);
    }

    /* synthetic */ DataHolder(Builder r1, int r2, Bundle r3, int r4, AnonymousClass1 r5) {
        this(r1, r2, r3, r4);
    }

    /* synthetic */ DataHolder(Builder r1, int r2, Bundle r3, AnonymousClass1 r4) {
        this(r1, r2, r3);
    }

    private DataHolder(HMSCursorWrapper r2, int r3, Bundle r4) {
        this(r2.getColumnNames(), getCursorWindows(r2), r3, r4);
    }

    public DataHolder(String[] r2, CursorWindow[] r3, int r4, Bundle r5) {
        Preconditions.checkNotNull(r2, "columnsP cannot be null");
        Preconditions.checkNotNull(r3, "cursorWindowP cannot be null");
        this.mClosed = false;
        this.isInstance = true;
        this.version = 1;
        this.columns = r2;
        this.cursorWindows = r3;
        this.statusCode = r4;
        this.metadata = r5;
        collectColumsAndCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Builder builder(String[] r2) {
        return new Builder(r2, null, 0 == true ? 1 : 0);
    }

    private void checkAvailable(String r2, int r3) {
        Bundle r0 = this.columnsBundle;
        if (r0 != null) goto L5;
    L16:
        String r4 = "cannot find column: " + r2;
    L17:
        Preconditions.checkArgument(r4.isEmpty(), r4);
        return;
    L5:
        if (r0.containsKey(r2) == false) goto L16;
        if (isClosed() == false) goto L10;
        r4 = "buffer has been closed";
        goto L17
    L10:
        if (r3 >= 0) goto L12;
    L15:
        r4 = "row is out of index:" + r3;
        goto L17
    L12:
        if (r3 >= this.dataCount) goto L15;
        r4 = "";
        goto L17
    }

    public static DataHolder empty(int r3) {
        return new DataHolder(BUILDER, r3, null);
    }

    private static CursorWindow[] getCursorWindows(Builder r2, int r3) {
        if (Builder.access$200(r2).length == 0) goto L5;
        if (r3 >= 0) goto L8;
    L9:
        r3 = Builder.access$300(r2).size();
    L10:
        ArrayList<CursorWindow> r4 = iterCursorWindow(r2, r3, Builder.access$300(r2).subList(0, r3));
        return (CursorWindow[]) r4.toArray(new CursorWindow[r4.size()]);
    L8:
        if (r3 < Builder.access$300(r2).size()) goto L10;
    L5:
        return new CursorWindow[0];
    }

    private static CursorWindow[] getCursorWindows(HMSCursorWrapper r5) {
        ArrayList r0 = new ArrayList();
        int r2 = r5.getCount();     // Catch: Throwable -> L12
        CursorWindow r3 = r5.getWindow();     // Catch: Throwable -> L12
        if (r3 != null) goto L6;
    L8:
        int r4 = 0;
    L9:
        r0.addAll(iterCursorWrapper(r5, r4, r2));     // Catch: Throwable -> L12
        CursorWindow[] r1 = (CursorWindow[]) r0.toArray(new CursorWindow[r0.size()]);     // Catch: Throwable -> L12
        r5.close();
        return r1;
    L6:
        if (r3.getStartPosition() != 0) goto L8;
        r3.acquireReference();     // Catch: Throwable -> L12
        r5.setWindow(null);     // Catch: Throwable -> L12
        r0.add(r3);     // Catch: Throwable -> L12
        r4 = r3.getNumRows();     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        HMSLog.e(TAG, "fail to getCursorWindows: " + th.getMessage());     // Catch: Throwable -> L17
        CursorWindow[] r6 = new CursorWindow[0];     // Catch: Throwable -> L17
        r5.close();
        return r6;
    L17:
        th = move-exception;
        r5.close();
        throw th;
    }

    private static ArrayList<CursorWindow> iterCursorWindow(Builder r10, int r11, List r12) {
        ArrayList<CursorWindow> r0 = new ArrayList();
        CursorWindow r1 = new CursorWindow(null);
        r1.setNumColumns(Builder.access$200(r10).length);
        r0.add(r1);
        int r4 = 0;
    L3:
        if (r4 >= r11) goto L29;
    L23:
        e = move-exception;
        Iterator<CursorWindow> r13 = r0.iterator();
    L26:
        if (r13.hasNext() == false) goto L28;
        r13.next().close();
        goto L26
    L28:
        throw e;
    L6:
        if (r1.allocRow() == true) goto L12;
        HMSLog.d(TAG, "Failed to allocate a row");     // Catch: RuntimeException -> L23
        r1 = new CursorWindow(null);     // Catch: RuntimeException -> L23
        r1.setStartPosition(r4);     // Catch: RuntimeException -> L23
        r1.setNumColumns(Builder.access$200(r10).length);     // Catch: RuntimeException -> L23
        if (r1.allocRow() == false) goto L9;
        r0.add(r1);     // Catch: RuntimeException -> L23
        goto L12
    L9:
        HMSLog.e(TAG, "Failed to retry to allocate a row");     // Catch: RuntimeException -> L23
        return r0;
    L12:
        HashMap r5 = (HashMap) r12.get(r4);     // Catch: RuntimeException -> L23
        boolean r7 = true;
        int r8 = 0;
    L14:
        if (r8 >= Builder.access$200(r10).length) goto L19;
        r7 = putValue(r1, r5.get(Builder.access$200(r10)[r8]), r4, r8);     // Catch: RuntimeException -> L23
        if (r7 == false) goto L19;
        r8 = r8 + 1;     // Catch: RuntimeException -> L23
    L19:
        if (r7 == false) goto L20;
        r4 = r4 + 1;
        goto L3
    L20:
        HMSLog.d(TAG, "fail to put data for row " + r4);     // Catch: RuntimeException -> L23
        r1.freeLastRow();     // Catch: RuntimeException -> L23
        CursorWindow r14 = new CursorWindow(null);     // Catch: RuntimeException -> L23
        r14.setStartPosition(r4);     // Catch: RuntimeException -> L23
        r14.setNumColumns(Builder.access$200(r10).length);     // Catch: RuntimeException -> L23
        r0.add(r14);     // Catch: RuntimeException -> L23
    L29:
        return r0;
    }

    private static ArrayList<CursorWindow> iterCursorWrapper(HMSCursorWrapper r3, int r4, int r5) {
        ArrayList<CursorWindow> r0 = new ArrayList();
    L3:
        if (r4 >= r5) goto L14;
        if (r3.moveToPosition(r4) == false) goto L14;
        CursorWindow r1 = r3.getWindow();
        if (r1 != null) goto L9;
        r1 = new CursorWindow(null);
        r1.setStartPosition(r4);
        r3.fillWindow(r4, r1);
    L11:
        if (r1.getNumRows() == 0) goto L14;
        r0.add(r1);
        r4 = r1.getNumRows() + r1.getStartPosition();
        goto L3
    L9:
        r1.acquireReference();
        r3.setWindow(null);
    L14:
        return r0;
    }

    private static boolean putValue(CursorWindow r2, Object r3, int r4, int r5) throws IllegalArgumentException {
        if (r3 != null) goto L6;
        return r2.putNull(r4, r5);
    L6:
        if ((r3 instanceof Boolean) == false) goto L14;
        if (((Boolean) r3).booleanValue() == false) goto L10;
        long r0 = 1;
    L12:
        return r2.putLong(r0, r4, r5);
    L10:
        r0 = 0;
        goto L12
    L14:
        if ((r3 instanceof Integer) == false) goto L18;
        return r2.putLong(((Integer) r3).intValue(), r4, r5);
    L18:
        if ((r3 instanceof Long) == false) goto L22;
        return r2.putLong(((Long) r3).longValue(), r4, r5);
    L22:
        if ((r3 instanceof Float) == false) goto L26;
        return r2.putDouble(((Float) r3).floatValue(), r4, r5);
    L26:
        if ((r3 instanceof Double) == false) goto L30;
        return r2.putDouble(((Double) r3).doubleValue(), r4, r5);
    L30:
        if ((r3 instanceof String) == false) goto L34;
        return r2.putString((String) r3, r4, r5);
    L34:
        if ((r3 instanceof byte[]) == false) goto L38;
        return r2.putBlob((byte[]) r3, r4, r5);
    L38:
        throw new IllegalArgumentException("unsupported type for column: " + r3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.mClosed == true) goto L9;
        CursorWindow[] r0 = this.cursorWindows;     // Catch: Throwable -> L11
        int r1 = r0.length;     // Catch: Throwable -> L11
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L8;
        r0[r2].close();     // Catch: Throwable -> L11
        r2 = r2 + 1;     // Catch: Throwable -> L11
        goto L6
    L8:
        this.mClosed = true;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
    }

    public final void collectColumsAndCount() {
        this.columnsBundle = new Bundle();
        int r0 = 0;
        int r1 = 0;
    L3:
        String[] r2 = this.columns;
        if (r1 >= r2.length) goto L6;
        this.columnsBundle.putInt(r2[r1], r1);
        r1 = r1 + 1;
        goto L3
    L6:
        this.perCursorCounts = new int[this.cursorWindows.length];
        int r3 = 0;
    L7:
        CursorWindow[] r4 = this.cursorWindows;
        if (r0 >= r4.length) goto L10;
        this.perCursorCounts[r0] = r3;
        r3 = r4[r0].getStartPosition() + this.cursorWindows[r0].getNumRows();
        r0 = r0 + 1;
        goto L7
    L10:
        this.dataCount = r3;
    }

    public final void copyToBuffer(String r2, int r3, int r4, CharArrayBuffer r5) {
        checkAvailable(r2, r3);
        this.cursorWindows[r4].copyStringToBuffer(r3, this.columnsBundle.getInt(r2), r5);
    }

    protected final void finalize() throws Throwable {
        if (this.isInstance == true) goto L5;
    L9:
        super.finalize();
        return;
    L5:
        if (this.cursorWindows.length <= 0) goto L9;
        if (isClosed() == true) goto L9;
        close();
        goto L9
    }

    public final int getCount() {
        return this.dataCount;
    }

    public final Bundle getMetadata() {
        return this.metadata;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final Object getValue(String r5, int r6, int r7, String r8) {
        r8.hashCode();
        boolean r1 = true;
        byte r3 = -1;
        switch(r8.hashCode()) {
            case -1092271849: goto L30;
            case -870070237: goto L26;
            case -675993238: goto L22;
            case 445002870: goto L18;
            case 519136353: goto L14;
            case 878975158: goto L10;
            case 1300508295: goto L6;
            default: goto L33;
        };
    L33:
        switch(r3) {
            case 0: goto L52;
            case 1: goto L46;
            case 2: goto L44;
            case 3: goto L42;
            case 4: goto L40;
            case 5: goto L38;
            case 6: goto L36;
            default: goto L34;
        };
    L34:
        return null;
    L36:
        checkAvailable(r5, r6);
        return this.cursorWindows[r7].getBlob(r6, this.columnsBundle.getInt(r5));
    L38:
        checkAvailable(r5, r6);
        return this.cursorWindows[r7].getString(r6, this.columnsBundle.getInt(r5));
    L40:
        checkAvailable(r5, r6);
        return Long.valueOf(this.cursorWindows[r7].getLong(r6, this.columnsBundle.getInt(r5)));
    L42:
        checkAvailable(r5, r6);
        return Double.valueOf(this.cursorWindows[r7].getDouble(r6, this.columnsBundle.getInt(r5)));
    L44:
        checkAvailable(r5, r6);
        return Integer.valueOf(this.cursorWindows[r7].getInt(r6, this.columnsBundle.getInt(r5)));
    L46:
        checkAvailable(r5, r6);
        if (this.cursorWindows[r7].getLong(r6, this.columnsBundle.getInt(r5)) == 1) goto L51;
        r1 = false;
    L51:
        return Boolean.valueOf(r1);
    L52:
        checkAvailable(r5, r6);
        return Float.valueOf(this.cursorWindows[r7].getFloat(r6, this.columnsBundle.getInt(r5)));
    L6:
        if (r8.equals(TYPE_BYTE_ARRAY) == false) goto L33;
        r3 = 6;
        goto L33
    L10:
        if (r8.equals(TYPE_STRING) == false) goto L33;
        r3 = 5;
        goto L33
    L14:
        if (r8.equals(TYPE_LONG) == false) goto L33;
        r3 = 4;
        goto L33
    L18:
        if (r8.equals(TYPE_DOUBLE) == false) goto L33;
        r3 = 3;
        goto L33
    L22:
        if (r8.equals(TYPE_INT) == false) goto L33;
        r3 = 2;
        goto L33
    L26:
        if (r8.equals(TYPE_BOOLEAN) == false) goto L33;
        r3 = 1;
        goto L33
    L30:
        if (r8.equals(TYPE_FLOAT) == false) goto L33;
        r3 = 0;
        goto L33
    }

    public final int getWindowIndex(int r5) {
        int r0 = 0;
        if (r5 < 0) goto L5;
    L8:
        boolean r1 = true;
    L9:
        Preconditions.checkArgument(r1, "rowIndex is out of index:" + r5);
    L10:
        int[] r2 = this.perCursorCounts;
        if (r0 >= r2.length) goto L17;
        if (r5 < r2[r0]) goto L14;
        r0 = r0 + 1;
        goto L10
    L14:
        r0 = r0 - 1;
    L17:
        if (r0 == r2.length) goto L19;
        return r0;
    L19:
        return r0 - 1;
    L5:
        if (r5 < this.dataCount) goto L8;
        r1 = false;
        goto L9
    }

    public final boolean hasColumn(String r2) {
        return this.columnsBundle.containsKey(r2);
    }

    public final boolean hasNull(String r2, int r3, int r4) {
        checkAvailable(r2, r3);
        if (this.cursorWindows[r4].getType(r3, this.columnsBundle.getInt(r2)) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final synchronized boolean isClosed() {
        monitor-enter(this);
        boolean r0 = this.mClosed;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r0 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeStringArray(r6, 1, this.columns, false);
        SafeParcelWriter.writeTypedArray(r6, 2, this.cursorWindows, r7, false);
        SafeParcelWriter.writeInt(r6, 3, getStatusCode());
        SafeParcelWriter.writeBundle(r6, 4, getMetadata(), false);
        SafeParcelWriter.writeInt(r6, 1000, this.version);
        SafeParcelWriter.finishObjectHeader(r6, r0);
        if ((r7 & 1) == 0) goto L6;
        close();
        return;
    }
}
