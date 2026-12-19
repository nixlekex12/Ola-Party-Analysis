package com.bytedance.sdk.component.sUS.pvs.pvs.pvs;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.sUS.pvs.so;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class icD {
    private Context icD;
    private C0217icD pvs;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.sUS.pvs.pvs.pvs.icD$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.sUS.pvs.pvs.pvs.icD$icD, reason: collision with other inner class name */
    public class C0217icD {
        private volatile SQLiteDatabase icD;
        final /* synthetic */ icD pvs;

        public C0217icD(icD r1) {
            this.pvs = r1;
        }

        private boolean icD() {
            SQLiteDatabase r0 = this.icD;
            if (r0 != null) goto L5;
            return false;
        L5:
            if (r0.inTransaction() == false) goto L10;
            return true;
        L10:
            return false;
        }

        private void pvs() {
        L19:
            th = move-exception;
            if (icD() == true) goto L23;
            return;
        L23:
            throw th;
        L3:
            if (this.icD != null) goto L5;
        L8:
            monitor-enter(this);     // Catch: Throwable -> L19
        L16:
            th = move-exception;
            throw th;     // Catch: Throwable -> L19
        L10:
            if (this.icD != null) goto L12;
        L13:
            this.icD = so.yiw().Jd().pvs(so.yiw().sUS());     // Catch: Throwable -> L16
            this.icD.setLockingEnabled(false);     // Catch: Throwable -> L16
        L14:
            monitor-exit(this);     // Catch: Throwable -> L16
            return;
        L12:
            if (this.icD.isOpen() == true) goto L14;
        L5:
            if (this.icD.isOpen() == false) goto L8;
        }

        public int pvs(String r2, ContentValues r3, String r4, String[] r5) {
            pvs();     // Catch: Exception -> L4
            return this.icD.update(r2, r3, r4, r5);
        L4:
            e = move-exception;
            if (icD() == true) goto L9;
            return 0;
        L9:
            throw e;
        }

        public int pvs(String r2, String r3, String[] r4) {
            pvs();     // Catch: Exception -> L4
            return this.icD.delete(r2, r3, r4);
        L4:
            e = move-exception;
            if (icD() == true) goto L9;
            return 0;
        L9:
            throw e;
        }

        public long pvs(String r2, String r3, ContentValues r4) {
            pvs();     // Catch: Exception -> L4
            return this.icD.insert(r2, r3, r4);
        L4:
            e = move-exception;
            if (icD() == false) goto L8;
            throw e;
        L8:
            return -1;
        }

        public Cursor pvs(String r9, String[] r10, String r11, String[] r12, String r13, String r14, String r15) {
            pvs();     // Catch: Throwable -> L4
            return this.icD.query(r9, r10, r11, r12, r13, r14, r15);
        L4:
            th = move-exception;
            pvs r16 = new pvs(this.pvs, null);
            if (icD() == false) goto L8;
            throw th;
        L8:
            return r16;
        }

        public void pvs(String r2) throws SQLException {
            pvs();     // Catch: Throwable -> L4
            this.icD.execSQL(r2);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            if (icD() == true) goto L8;
            return;
        L8:
            throw th;
        }

        public synchronized void pvs(String r8, String r9, List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r10) {
            monitor-enter(this);
            pvs();     // Catch: Throwable -> L30 Exception -> L32
            this.icD.beginTransaction();     // Catch: Throwable -> L30 Exception -> L32
            ContentValues r0 = new ContentValues();     // Catch: Throwable -> L30 Exception -> L32
            int r2 = 0;
        L5:
            if (r2 >= r10.size()) goto L24;
            com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3 = r10.get(r2);     // Catch: Throwable -> L30 Exception -> L32
            if (r3 == null) goto L23;
            JSONObject r4 = r3.yiw();     // Catch: Throwable -> L30 Exception -> L32
            if (r4 == null) goto L23;
            r0.put("id", r3.vG());     // Catch: Throwable -> L30 Exception -> L32
            String r5 = so.yiw().mnm().icD(r4.toString());     // Catch: Throwable -> L30 Exception -> L32
            if (TextUtils.isEmpty(r5) == true) goto L22;
            r0.put("value", r5);     // Catch: Throwable -> L30 Exception -> L32
            r0.put("gen_time", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L30 Exception -> L32
            r0.put("retry", 0);     // Catch: Throwable -> L30 Exception -> L32
            r0.put("encrypt", 1);     // Catch: Throwable -> L30 Exception -> L32
            if (com.bytedance.sdk.component.sUS.pvs.vG.pvs.Jd() == true) goto L15;
        L21:
            this.icD.insert(r8, r9, r0);     // Catch: Throwable -> L30 Exception -> L32
            goto L22
        L15:
            if (r3.Wyp() <= 0) goto L21;
            if (r3.Jd() != 0) goto L19;
        L20:
            r0.put("channel", Integer.valueOf(r3.Wyp()));     // Catch: Throwable -> L30 Exception -> L32
            goto L21
        L19:
            if (r3.Jd() != 3) goto L21;
        L22:
            r0.clear();     // Catch: Throwable -> L30 Exception -> L32
        L23:
            r2 = r2 + 1;     // Catch: Throwable -> L30 Exception -> L32
            goto L5
        L24:
            this.icD.setTransactionSuccessful();     // Catch: Throwable -> L30 Exception -> L32
            r10.size();     // Catch: Throwable -> L30 Exception -> L32
        L26:
            if (this.icD == null) goto L40;
            this.icD.endTransaction();     // Catch: Throwable -> L47
            monitor-exit(this);
            return;
        L40:
            monitor-exit(this);
            return;
        L47:
            th = move-exception;
            throw th;
        L32:
            e = move-exception;
            r10.size();     // Catch: Throwable -> L30
            if (icD() == false) goto L36;
            throw e;     // Catch: Throwable -> L30
        L36:
            if (this.icD == null) goto L40;
            this.icD.endTransaction();     // Catch: Throwable -> L47
            return;
        L30:
            th = move-exception;
            if (this.icD == null) goto L46;
            this.icD.endTransaction();     // Catch: Throwable -> L47
        L46:
            throw th;     // Catch: Throwable -> L47
        }
    }

    private class pvs extends AbstractCursor {
        final /* synthetic */ icD pvs;

        private pvs(icD r1) {
            this.pvs = r1;
        }

        /* synthetic */ pvs(icD r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int r3) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int r1) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int r1) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int r3) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int r1) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int r1) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int r1) {
            return true;
        }
    }

    icD(Context r1) {
        this.icD = r1.getApplicationContext();     // Catch: Throwable -> L7
        if (this.pvs != null) goto L10;
        this.pvs = new C0217icD(this);     // Catch: Throwable -> L7
        return;
    L10:
        return;
    }

    public C0217icD pvs() {
        return this.pvs;
    }
}
