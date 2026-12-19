package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.sqlite.CursorWrapper;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@KeepName
@SafeParcelable.Class(creator = "DataHolderCreator", validate = true)
public final class DataHolder extends AbstractSafeParcelable implements Closeable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<DataHolder> CREATOR = null;
    private static final Builder zaf = null;

    @SafeParcelable.VersionField(id = 1000)
    final int zaa;
    Bundle zab;
    int[] zac;
    int zad;
    boolean zae;

    @SafeParcelable.Field(getter = "getColumns", id = 1)
    private final String[] zag;

    @SafeParcelable.Field(getter = "getWindows", id = 2)
    private final CursorWindow[] zah;

    @SafeParcelable.Field(getter = "getStatusCode", id = 3)
    private final int zai;

    @Nullable
    @SafeParcelable.Field(getter = "getMetadata", id = 4)
    private final Bundle zaj;
    private boolean zak;

    @KeepForSdk
    public static class Builder {
        private final String[] zaa;
        private final ArrayList zab;
        private final HashMap zac;

        /* synthetic */ Builder(String[] r1, String r2, zac r3) {
            this.zaa = (String[]) Preconditions.checkNotNull(r1);
            this.zab = new ArrayList();
            this.zac = new HashMap();
        }

        static /* bridge */ /* synthetic */ ArrayList zab(Builder r0) {
            return r0.zab;
        }

        static /* bridge */ /* synthetic */ String[] zac(Builder r0) {
            return r0.zaa;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NonNull
        @KeepForSdk
        public DataHolder build(int r3) {
            return new DataHolder(this, r3, null, 0 == true ? 1 : 0);
        }

        @NonNull
        @KeepForSdk
        public DataHolder build(int r8, @NonNull Bundle r9) {
            return new DataHolder(this, r8, r9, -1, null);
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder withRow(@NonNull ContentValues r4) {
            Asserts.checkNotNull(r4);
            HashMap r0 = new HashMap(r4.size());
            Iterator<Map.Entry<String, Object>> r5 = r4.valueSet().iterator();
        L4:
            if (r5.hasNext() == false) goto L7;
            Map.Entry<String, Object> r1 = r5.next();
            r0.put(r1.getKey(), r1.getValue());
            goto L4
        L7:
            return zaa(r0);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder zaa(@NonNull HashMap r2) {
            Asserts.checkNotNull(r2);
            this.zab.add(r2);
            return this;
        }
    }

    static {
        CREATOR = new zaf();
        zaf = new zab(new String[0], null);
    }

    @SafeParcelable.Constructor
    DataHolder(@SafeParcelable.Param(id = 1000) int r2, @SafeParcelable.Param(id = 1) String[] r3, @SafeParcelable.Param(id = 2) CursorWindow[] r4, @SafeParcelable.Param(id = 3) int r5, @Nullable @SafeParcelable.Param(id = 4) Bundle r6) {
        this.zak = true;
        this.zaa = r2;
        this.zag = r3;
        this.zah = r4;
        this.zai = r5;
        this.zaj = r6;
    }

    @KeepForSdk
    public DataHolder(@NonNull Cursor r8, int r9, @Nullable Bundle r10) {
        CursorWrapper r0 = new CursorWrapper(r8);
        String[] r11 = r0.getColumnNames();
        ArrayList r1 = new ArrayList();
        int r2 = r0.getCount();     // Catch: Throwable -> L23
        CursorWindow r3 = r0.getWindow();     // Catch: Throwable -> L23
        if (r3 != null) goto L6;
    L8:
        int r4 = 0;
    L9:
        if (r4 >= r2) goto L21;
        if (r0.moveToPosition(r4) == false) goto L21;
        CursorWindow r6 = r0.getWindow();     // Catch: Throwable -> L23
        if (r6 == null) goto L15;
        r6.acquireReference();     // Catch: Throwable -> L23
        r0.setWindow(null);     // Catch: Throwable -> L23
    L17:
        if (r6.getNumRows() == 0) goto L21;
        r1.add(r6);     // Catch: Throwable -> L23
        r4 = r6.getStartPosition() + r6.getNumRows();
        goto L9
    L15:
        r6 = new CursorWindow(false);     // Catch: Throwable -> L23
        r6.setStartPosition(r4);     // Catch: Throwable -> L23
        r0.fillWindow(r4, r6);     // Catch: Throwable -> L23
    L21:
        r0.close();
        this(r11, (CursorWindow[]) r1.toArray(new CursorWindow[r1.size()]), r9, r10);
        return;
    L6:
        if (r3.getStartPosition() != 0) goto L8;
        r3.acquireReference();     // Catch: Throwable -> L23
        r0.setWindow(null);     // Catch: Throwable -> L23
        r1.add(r3);     // Catch: Throwable -> L23
        r4 = r3.getNumRows();     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        r0.close();
        throw th;
    }

    private DataHolder(Builder r2, int r3, @Nullable Bundle r4) {
        this(Builder.zac(r2), zaf(r2, -1), r3, null);
    }

    /* synthetic */ DataHolder(Builder r1, int r2, Bundle r3, int r4, zae r5) {
        this(Builder.zac(r1), zaf(r1, -1), r2, r3);
    }

    /* synthetic */ DataHolder(Builder r1, int r2, Bundle r3, zae r4) {
        this(r1, r2, null);
    }

    @KeepForSdk
    public DataHolder(@NonNull String[] r2, @NonNull CursorWindow[] r3, int r4, @Nullable Bundle r5) {
        this.zak = true;
        this.zaa = 1;
        this.zag = (String[]) Preconditions.checkNotNull(r2);
        this.zah = (CursorWindow[]) Preconditions.checkNotNull(r3);
        this.zai = r4;
        this.zaj = r5;
        zad();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    @KeepForSdk
    public static Builder builder(@NonNull String[] r2) {
        return new Builder(r2, null, 0 == true ? 1 : 0);
    }

    @NonNull
    @KeepForSdk
    public static DataHolder empty(int r3) {
        return new DataHolder(zaf, r3, null);
    }

    private final void zae(String r2, int r3) {
        Bundle r0 = this.zab;
        if (r0 == null) goto L17;
        if (r0.containsKey(r2) == false) goto L17;
        if (isClosed() == true) goto L15;
        if (r3 < 0) goto L13;
        if (r3 >= this.zad) goto L13;
        return;
    L13:
        throw new CursorIndexOutOfBoundsException(r3, this.zad);
    L15:
        throw new IllegalArgumentException("Buffer is closed.");
    L17:
        throw new IllegalArgumentException("No such column: ".concat(String.valueOf(r2)));
    }

    private static CursorWindow[] zaf(Builder r12, int r13) {
        int r0 = 0;
        if (Builder.zac(r12).length == 0) goto L5;
        ArrayList r14 = Builder.zab(r12);
        int r1 = r14.size();
        CursorWindow r2 = new CursorWindow(false);
        ArrayList r3 = new ArrayList();
        r3.add(r2);
        r2.setNumColumns(Builder.zac(r12).length);
        int r4 = 0;
        boolean r5 = false;
    L7:
        if (r4 >= r1) goto L62;
    L56:
        e = move-exception;
        int r15 = r3.size();
    L58:
        if (r0 >= r15) goto L60;
        ((CursorWindow) r3.get(r0)).close();
        r0 = r0 + 1;
        goto L58
    L60:
        throw e;
    L9:
        if (r2.allocRow() == true) goto L14;
        r2 = new CursorWindow(false);     // Catch: RuntimeException -> L56
        r2.setStartPosition(r4);     // Catch: RuntimeException -> L56
        r2.setNumColumns(Builder.zac(r12).length);     // Catch: RuntimeException -> L56
        r3.add(r2);     // Catch: RuntimeException -> L56
        if (r2.allocRow() == true) goto L14;
        Log.e("DataHolder", "Unable to allocate row to hold data.");     // Catch: RuntimeException -> L56
        r3.remove(r2);     // Catch: RuntimeException -> L56
        return (CursorWindow[]) r3.toArray(new CursorWindow[r3.size()]);
    L14:
        Map r6 = (Map) r14.get(r4);     // Catch: RuntimeException -> L56
        int r8 = 0;
        boolean r9 = true;
    L16:
        if (r8 >= Builder.zac(r12).length) goto L49;
        if (r9 == false) goto L51;
        String r10 = Builder.zac(r12)[r8];     // Catch: RuntimeException -> L56
        Object r11 = r6.get(r10);     // Catch: RuntimeException -> L56
        if (r11 != null) goto L22;
        r9 = r2.putNull(r4, r8);     // Catch: RuntimeException -> L56
    L46:
        r8 = r8 + 1;     // Catch: RuntimeException -> L56
        goto L16
    L22:
        if ((r11 instanceof String) == false) goto L25;
        r9 = r2.putString((String) r11, r4, r8);     // Catch: RuntimeException -> L56
        goto L46
    L25:
        if ((r11 instanceof Long) == false) goto L29;
        long r16 = ((Long) r11).longValue();     // Catch: RuntimeException -> L56
    L27:
        r9 = r2.putLong(r16, r4, r8);     // Catch: RuntimeException -> L56
        goto L46
    L29:
        if ((r11 instanceof Integer) == false) goto L32;
        r9 = r2.putLong(((Integer) r11).intValue(), r4, r8);     // Catch: RuntimeException -> L56
        goto L46
    L32:
        if ((r11 instanceof Boolean) == false) goto L38;
        if (true == ((Boolean) r11).booleanValue()) goto L36;
        r16 = 0;
        goto L27
    L36:
        r16 = 1;
        goto L27
    L38:
        if ((r11 instanceof byte[]) == false) goto L41;
        r9 = r2.putBlob((byte[]) r11, r4, r8);     // Catch: RuntimeException -> L56
        goto L46
    L41:
        if ((r11 instanceof Double) == false) goto L44;
        r9 = r2.putDouble(((Double) r11).doubleValue(), r4, r8);     // Catch: RuntimeException -> L56
        goto L46
    L44:
        if ((r11 instanceof Float) == false) goto L48;
        r9 = r2.putDouble(((Float) r11).floatValue(), r4, r8);     // Catch: RuntimeException -> L56
        goto L46
    L48:
        throw new IllegalArgumentException("Unsupported object for column " + r10 + ": " + r11.toString());     // Catch: RuntimeException -> L56
    L51:
        if (r5 == true) goto L55;
        r2.freeLastRow();     // Catch: RuntimeException -> L56
        r2 = new CursorWindow(false);     // Catch: RuntimeException -> L56
        r2.setStartPosition(r4);     // Catch: RuntimeException -> L56
        r2.setNumColumns(Builder.zac(r12).length);     // Catch: RuntimeException -> L56
        r3.add(r2);     // Catch: RuntimeException -> L56
        r4 = r4 - 1;     // Catch: RuntimeException -> L56
        r5 = true;
    L53:
        r4 = r4 + 1;     // Catch: RuntimeException -> L56
        goto L7
    L55:
        throw new zad("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");     // Catch: RuntimeException -> L56
    L49:
        if (r9 == false) goto L51;
        r5 = false;
        goto L53
    L62:
        return (CursorWindow[]) r3.toArray(new CursorWindow[r3.size()]);
    L5:
        return new CursorWindow[0];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @KeepForSdk
    public void close() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.zae == true) goto L9;
        this.zae = true;     // Catch: Throwable -> L11
        int r0 = 0;
    L6:
        CursorWindow[] r1 = this.zah;     // Catch: Throwable -> L11
        if (r0 >= r1.length) goto L9;
        r1[r0].close();     // Catch: Throwable -> L11
        r0 = r0 + 1;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
    }

    protected final void finalize() throws Throwable {
    L11:
        th = move-exception;
        super.finalize();
        throw th;
    L3:
        if (this.zak == true) goto L5;
    L9:
        super.finalize();
        return;
    L5:
        if (this.zah.length <= 0) goto L9;
        if (isClosed() == true) goto L9;
        close();     // Catch: Throwable -> L11
        Log.e("DataBuffer", "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: " + toString() + ")");     // Catch: Throwable -> L11
        goto L9
    }

    @KeepForSdk
    public boolean getBoolean(@NonNull String r3, int r4, int r5) {
        zae(r3, r4);
        if (Long.valueOf(this.zah[r5].getLong(r4, this.zab.getInt(r3))).longValue() != 1) goto L6;
        return true;
    L6:
        return false;
    }

    @NonNull
    @KeepForSdk
    public byte[] getByteArray(@NonNull String r2, int r3, int r4) {
        zae(r2, r3);
        return this.zah[r4].getBlob(r3, this.zab.getInt(r2));
    }

    @KeepForSdk
    public int getCount() {
        return this.zad;
    }

    @KeepForSdk
    public int getInteger(@NonNull String r2, int r3, int r4) {
        zae(r2, r3);
        return this.zah[r4].getInt(r3, this.zab.getInt(r2));
    }

    @KeepForSdk
    public long getLong(@NonNull String r2, int r3, int r4) {
        zae(r2, r3);
        return this.zah[r4].getLong(r3, this.zab.getInt(r2));
    }

    @Nullable
    @KeepForSdk
    public Bundle getMetadata() {
        return this.zaj;
    }

    @KeepForSdk
    public int getStatusCode() {
        return this.zai;
    }

    @NonNull
    @KeepForSdk
    public String getString(@NonNull String r2, int r3, int r4) {
        zae(r2, r3);
        return this.zah[r4].getString(r3, this.zab.getInt(r2));
    }

    @KeepForSdk
    public int getWindowIndex(int r4) {
        int r0 = 0;
        if (r4 >= 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        Preconditions.checkState(r1);
    L9:
        int[] r2 = this.zac;
        int r3 = r2.length;
        if (r0 >= r3) goto L15;
        if (r4 < r2[r0]) goto L13;
        r0 = r0 + 1;
        goto L9
    L13:
        r0 = r0 - 1;
    L15:
        if (r0 == r3) goto L17;
        return r0;
    L17:
        return r0 - 1;
    L5:
        if (r4 >= this.zad) goto L7;
        r1 = true;
        goto L8
    }

    @KeepForSdk
    public boolean hasColumn(@NonNull String r2) {
        return this.zab.containsKey(r2);
    }

    @KeepForSdk
    public boolean hasNull(@NonNull String r2, int r3, int r4) {
        zae(r2, r3);
        return this.zah[r4].isNull(r3, this.zab.getInt(r2));
    }

    @KeepForSdk
    public boolean isClosed() {
        monitor-enter(this);
        boolean r0 = this.zae;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r6, int r7) {
        int r0 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeStringArray(r6, 1, this.zag, false);
        SafeParcelWriter.writeTypedArray(r6, 2, this.zah, r7, false);
        SafeParcelWriter.writeInt(r6, 3, getStatusCode());
        SafeParcelWriter.writeBundle(r6, 4, getMetadata(), false);
        SafeParcelWriter.writeInt(r6, 1000, this.zaa);
        SafeParcelWriter.finishObjectHeader(r6, r0);
        if ((r7 & 1) == 0) goto L6;
        close();
        return;
    }

    public final double zaa(@NonNull String r2, int r3, int r4) {
        zae(r2, r3);
        return this.zah[r4].getDouble(r3, this.zab.getInt(r2));
    }

    public final float zab(@NonNull String r2, int r3, int r4) {
        zae(r2, r3);
        return this.zah[r4].getFloat(r3, this.zab.getInt(r2));
    }

    public final void zac(@NonNull String r2, int r3, int r4, @NonNull CharArrayBuffer r5) {
        zae(r2, r3);
        this.zah[r4].copyStringToBuffer(r3, this.zab.getInt(r2), r5);
    }

    public final void zad() {
        this.zab = new Bundle();
        int r0 = 0;
        int r1 = 0;
    L3:
        String[] r2 = this.zag;
        if (r1 >= r2.length) goto L6;
        this.zab.putInt(r2[r1], r1);
        r1 = r1 + 1;
        goto L3
    L6:
        this.zac = new int[this.zah.length];
        int r3 = 0;
    L7:
        CursorWindow[] r4 = this.zah;
        if (r0 >= r4.length) goto L10;
        this.zac[r0] = r3;
        int r5 = r3 - r4[r0].getStartPosition();
        r3 = r3 + (this.zah[r0].getNumRows() - r5);
        r0 = r0 + 1;
        goto L7
    L10:
        this.zad = r3;
    }
}
