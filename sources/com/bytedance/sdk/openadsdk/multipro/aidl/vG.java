package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class vG implements Cursor {
    String[] icD;
    Map<String, List<String>> pvs;
    int vG;

    public vG(Map<String, List<String>> r2) {
        if (r2 != null) goto L5;
    L10:
        this.pvs = new HashMap();
        return;
    L5:
        if (r2.keySet() == null) goto L10;
        this.pvs = r2;
        this.icD = (String[]) r2.keySet().toArray(new String[r2.keySet().size()]);     // Catch: Exception -> L12
        return;
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int r1, CharArrayBuffer r2) {
    }

    @Override // android.database.Cursor
    public void deactivate() {
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int r1) {
        return new byte[0];
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        String[] r0 = this.icD;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.length;
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String r5) {
        String[] r0 = this.icD;
        if (r0 != null) goto L5;
        return -1;
    L5:
        if (r0.length == 0) goto L19;
        int r1 = 0;
    L8:
        String[] r2 = this.icD;
        if (r1 >= r2.length) goto L14;
        if (r5.equals(r2[r1]) == true) goto L12;
        r1 = r1 + 1;
        goto L8
    L12:
        return r1;
    L14:
        return 0;
    L19:
        return -1;
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String r1) throws IllegalArgumentException {
        return 0;
    }

    @Override // android.database.Cursor
    public String getColumnName(int r3) {
        if (r3 < 0) goto L7;
        String[] r0 = this.icD;
        if (r3 < r0.length) goto L6;
        return "";
    L6:
        return r0[r3];
    L7:
        return "";
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        return this.icD;
    }

    @Override // android.database.Cursor
    public int getCount() {
        String[] r1 = this.icD;     // Catch: Exception -> L10
        if (r1 != null) goto L6;
        return 0;
    L6:
        if (r1.length == 0) goto L14;
        return this.pvs.get(r1[0]).size();
    L14:
        return 0;
    L15:
        return 0;
    }

    @Override // android.database.Cursor
    public double getDouble(int r3) {
        return Double.parseDouble(getString(r3));
    L4:
        return 0.0d;
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        return null;
    }

    @Override // android.database.Cursor
    public float getFloat(int r1) {
        return Float.parseFloat(getString(r1));
    L4:
        return 0.0f;
    }

    @Override // android.database.Cursor
    public int getInt(int r1) {
        return Integer.parseInt(getString(r1));
    L4:
        return 0;
    }

    @Override // android.database.Cursor
    public long getLong(int r3) {
        return Long.parseLong(getString(r3));
    L4:
        return 0;
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.vG;
    }

    @Override // android.database.Cursor
    public short getShort(int r1) {
        return Short.parseShort(getString(r1));
    L4:
        return 0;
    }

    @Override // android.database.Cursor
    public String getString(int r3) {
        if (r3 >= 0) goto L4;
        return "";
    L4:
        if (r3 < getColumnCount()) goto L7;
        return "";
    L7:
        return this.pvs.get(this.icD[r3]).get(getPosition());
    }

    @Override // android.database.Cursor
    public int getType(int r1) {
        return 0;
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        if (this.vG != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        if (this.vG != (getCount() - 1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.database.Cursor
    public boolean isNull(int r1) {
        if (getString(r1) != null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.database.Cursor
    public boolean move(int r3) {
        if ((this.vG + r3) < getCount()) goto L6;
        return false;
    L6:
        this.vG += r3;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        if (getCount() > 0) goto L5;
        return false;
    L5:
        this.vG = 0;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        if (getCount() > 0) goto L5;
        return false;
    L5:
        this.vG = this.pvs.get(this.icD[0]).size() - 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        if ((this.vG + 1) < getCount()) goto L6;
        return false;
    L6:
        this.vG++;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int r2) {
        if (r2 < getCount()) goto L6;
        return false;
    L6:
        this.vG = r2;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        int r0 = this.vG;
        if ((r0 - 1) >= 0) goto L6;
        return false;
    L6:
        this.vG = r0 - 1;
        return true;
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver r1) {
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver r1) {
    }

    @Override // android.database.Cursor
    public boolean requery() {
        return false;
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle r1) {
        return null;
    }

    @Override // android.database.Cursor
    public void setExtras(Bundle r1) {
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver r1, Uri r2) {
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver r1) {
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver r1) {
    }
}
