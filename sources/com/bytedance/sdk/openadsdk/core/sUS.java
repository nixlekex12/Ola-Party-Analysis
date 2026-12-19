package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class sUS {
    private static final Object vG = null;
    private Context icD;
    private vG pvs;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.sUS$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class icD extends AbstractCursor {
        final /* synthetic */ sUS pvs;

        private icD(sUS r1) {
            this.pvs = r1;
        }

        /* synthetic */ icD(sUS r1, AnonymousClass1 r2) {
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

    private class pvs extends SQLiteOpenHelper {
        final /* synthetic */ sUS icD;
        final Context pvs;

        public pvs(sUS r3, Context r4) {
            this.icD = r3;
            super(r4, "ttopensdk.db", null, 11);
            this.pvs = r4;
        }

        private ArrayList<String> Jd(SQLiteDatabase r4) {
            ArrayList<String> r0 = new ArrayList();
            Cursor r1 = null;
            r1 = r4.rawQuery("select name from sqlite_master where type='table' order by name", null);     // Catch: Exception -> L13 Throwable -> L16
            if (r1 != null) goto L6;
        L14:
            if (r1 != null) goto L21;
        L22:
            return r0;
        L21:
            r1.close();
        L6:
            if (r1.moveToNext() == false) goto L14;
            String r5 = r1.getString(0);     // Catch: Exception -> L13 Throwable -> L16
            if (r5.equals("android_metadata") == true) goto L6;
            if (r5.equals("sqlite_sequence") == true) goto L6;
            r0.add(r5);     // Catch: Exception -> L13 Throwable -> L16
        L16:
            th = move-exception;
            if (r1 == null) goto L19;
            r1.close();
        L19:
            throw th;
        L20:
            if (r1 == null) goto L22;
            goto L21
        }

        private void icD(SQLiteDatabase r2) {
            r2.execSQL(com.bytedance.sdk.openadsdk.core.ugen.pvs.vG.Jd());
        }

        private void pvs(SQLiteDatabase r2) {
            r2.execSQL(com.bytedance.sdk.openadsdk.icD.Jd.icD());
            r2.execSQL(com.bytedance.sdk.openadsdk.icD.Mxy.Jd());
            r2.execSQL(com.bytedance.sdk.openadsdk.icD.IP.icD());
            r2.execSQL(com.bytedance.sdk.openadsdk.icD.Ju.icD());
        }

        private void pvs(SQLiteDatabase r1, Context r2) {
            r1.execSQL(com.bytedance.sdk.openadsdk.icD.Jd.pvs());
            r1.execSQL(com.bytedance.sdk.openadsdk.icD.Mxy.vG());
            r1.execSQL(com.bytedance.sdk.openadsdk.icD.IP.pvs());
            r1.execSQL(com.bytedance.sdk.openadsdk.icD.Ju.pvs());
            r1.execSQL(com.bytedance.sdk.openadsdk.mnm.icD.pvs());
            r1.execSQL(com.bytedance.sdk.openadsdk.icD.mnm.vG());
            r1.execSQL(com.bytedance.sdk.component.adexpress.pvs.icD.icD.vG());
            r1.execSQL(com.bytedance.sdk.openadsdk.core.ugen.pvs.vG.vG());
            r1.execSQL(com.bytedance.sdk.openadsdk.icD.bNS.pvs());
        }

        private void vG(SQLiteDatabase r5) {
            ArrayList<String> r0 = Jd(r5);
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.size() <= 0) goto L12;
            Iterator<String> r1 = r0.iterator();
        L8:
            if (r1.hasNext() == false) goto L13;
            r5.execSQL(String.format("DROP TABLE IF EXISTS %s ;", new Object[]{r1.next()}));
            goto L8
        L13:
            return;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase r2) {
            pvs(r2, this.pvs);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("DBHelper", th.getMessage());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase r1, int r2, int r3) {
            if (r2 <= r3) goto L10;
            vG(r1);     // Catch: Throwable -> L5
            pvs(r1, sUS.icD(this.icD));     // Catch: Throwable -> L5
            return;
        L5:
            th = move-exception;
            com.bytedance.sdk.component.utils.Ju.icD(th.getMessage());
            return;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase r1, int r2, int r3) {
            if (r2 > r3) goto L23;
        L4:
            pvs(r1, sUS.icD(this.icD));     // Catch: Throwable -> L13
            switch(r2) {
                case 1: goto L7;
                case 2: goto L11;
                case 3: goto L10;
                case 4: goto L9;
                case 5: goto L8;
                case 6: goto L7;
                default: goto L15;
            };     // Catch: Throwable -> L13
        L7:
            pvs(r1);     // Catch: Throwable -> L13
            goto L15
        L8:
            r1.execSQL(com.bytedance.sdk.openadsdk.icD.Ju.pvs());     // Catch: Throwable -> L13
            goto L7
        L9:
            r1.execSQL(com.bytedance.sdk.component.adexpress.pvs.icD.icD.vG());     // Catch: Throwable -> L13
            goto L7
        L10:
            r1.execSQL(com.bytedance.sdk.openadsdk.icD.IP.pvs());     // Catch: Throwable -> L13
            goto L7
        L11:
            r1.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");     // Catch: Throwable -> L13
        L15:
            if (r2 >= 11) goto L25;
            icD(r1);     // Catch: Throwable -> L18
            com.bytedance.sdk.openadsdk.mnm.icD.pvs(r1);     // Catch: Throwable -> L18
            return;
        L18:
            th = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("DBHelper", th.getMessage());
            return;
        L25:
            return;
        L23:
            vG(r1);     // Catch: Throwable -> L13
            goto L4
        }
    }

    public class vG {
        private SQLiteDatabase icD;
        final /* synthetic */ sUS pvs;

        public vG(sUS r1) {
            this.pvs = r1;
        }

        private synchronized void NB() {
            monitor-enter(this);
            Object r0 = sUS.icD();     // Catch: Throwable -> L16
            monitor-enter(r0);     // Catch: Throwable -> L16
            SQLiteDatabase r1 = this.icD;     // Catch: Throwable -> L13
            if (r1 != null) goto L8;
        L9:
            sUS r2 = this.pvs;     // Catch: Throwable -> L13
            SQLiteDatabase r3 = new pvs(r2, sUS.pvs(r2)).getWritableDatabase();     // Catch: Throwable -> L13
            this.icD = r3;     // Catch: Throwable -> L13
            r3.setLockingEnabled(false);     // Catch: Throwable -> L13
        L10:
            monitor-exit(r0);     // Catch: Throwable -> L13
            monitor-exit(this);
            return;
        L8:
            if (r1.isOpen() == true) goto L10;
        L13:
            th = move-exception;
            throw th;     // Catch: Throwable -> L16
        L16:
            th = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("DBHelper", th.getMessage());     // Catch: Throwable -> L22
            if (sUS() == false) goto L20;
            throw th;     // Catch: Throwable -> L22
        L20:
            return;
        L22:
            th = move-exception;
            throw th;
        }

        private synchronized boolean sUS() {
            monitor-enter(this);
            SQLiteDatabase r0 = this.icD;     // Catch: Throwable -> L11
            if (r0 == null) goto L10;
            if (r0.inTransaction() == false) goto L10;
            boolean r1 = true;
        L8:
            monitor-exit(this);
            return r1;
        L10:
            r1 = false;
        L11:
            th = move-exception;
            throw th;
        }

        public synchronized void Jd() {
            monitor-enter(this);
            NB();     // Catch: Throwable -> L10
            SQLiteDatabase r0 = this.icD;     // Catch: Throwable -> L10
            if (r0 != null) goto L7;
            monitor-exit(this);
            return;
        L7:
            r0.endTransaction();     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L10:
            th = move-exception;
            throw th;
        }

        public synchronized void icD() {
            monitor-enter(this);
            NB();     // Catch: Throwable -> L10
            SQLiteDatabase r0 = this.icD;     // Catch: Throwable -> L10
            if (r0 != null) goto L7;
            monitor-exit(this);
            return;
        L7:
            r0.beginTransaction();     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L10:
            th = move-exception;
            throw th;
        }

        public synchronized int pvs(String r2, ContentValues r3, String r4, String[] r5) {
            monitor-enter(this);
            NB();     // Catch: Throwable -> L5 Exception -> L7
            int r6 = this.icD.update(r2, r3, r4, r5);     // Catch: Throwable -> L5 Exception -> L7
        L11:
            monitor-exit(this);
            return r6;
        L7:
            e = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("DBHelper", e.getMessage());     // Catch: Throwable -> L5
            if (sUS() == true) goto L13;
            r6 = 0;
            goto L11
        L13:
            throw e;     // Catch: Throwable -> L5
        L5:
            th = move-exception;
            throw th;
        }

        public synchronized int pvs(String r2, String r3, String[] r4) {
            monitor-enter(this);
            NB();     // Catch: Throwable -> L5 Exception -> L7
            int r5 = this.icD.delete(r2, r3, r4);     // Catch: Throwable -> L5 Exception -> L7
        L11:
            monitor-exit(this);
            return r5;
        L7:
            e = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("DBHelper", e.getMessage());     // Catch: Throwable -> L5
            if (sUS() == true) goto L13;
            r5 = 0;
            goto L11
        L13:
            throw e;     // Catch: Throwable -> L5
        L5:
            th = move-exception;
            throw th;
        }

        public synchronized long pvs(String r2, String r3, ContentValues r4) {
            monitor-enter(this);
            NB();     // Catch: Throwable -> L5 Exception -> L7
            long r5 = this.icD.replace(r2, r3, r4);     // Catch: Throwable -> L5 Exception -> L7
        L11:
            monitor-exit(this);
            return r5;
        L7:
            e = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("DBHelper", e.getMessage());     // Catch: Throwable -> L5
            if (sUS() == true) goto L13;
            r5 = -1;
            goto L11
        L13:
            throw e;     // Catch: Throwable -> L5
        L5:
            th = move-exception;
            throw th;
        }

        public synchronized Cursor pvs(String r9, String[] r10, String r11, String[] r12, String r13, String r14, String r15) {
            monitor-enter(this);
            NB();     // Catch: Throwable -> L5
            Cursor r16 = this.icD.query(r9, r10, r11, r12, r13, r14, r15);     // Catch: Throwable -> L5
        L9:
            monitor-exit(this);
            return r16;
        L5:
            th = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("DBHelper", th.getMessage());     // Catch: Throwable -> L12
            icD r17 = new icD(this.pvs, null);     // Catch: Throwable -> L12
            if (sUS() == true) goto L11;
            r16 = r17;
            goto L9
        L11:
            throw th;     // Catch: Throwable -> L12
        L12:
            th = move-exception;
            throw th;
        }

        public SQLiteDatabase pvs() {
            NB();
            return this.icD;
        }

        public synchronized void pvs(String r2) throws SQLException {
            monitor-enter(this);
            NB();     // Catch: Throwable -> L6
            this.icD.execSQL(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
        L12:
            th = move-exception;
            throw th;
        L8:
            if (sUS() == false) goto L10;
            throw th;     // Catch: Throwable -> L12
        }

        public synchronized void vG() {
            monitor-enter(this);
            NB();     // Catch: Throwable -> L10
            SQLiteDatabase r0 = this.icD;     // Catch: Throwable -> L10
            if (r0 != null) goto L7;
            monitor-exit(this);
            return;
        L7:
            r0.setTransactionSuccessful();     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L10:
            th = move-exception;
            throw th;
        }
    }

    static {
        vG = new Object();
    }

    sUS(Context r1) {
        if (r1 != null) goto L5;
        Context r2 = mnm.pvs();     // Catch: Throwable -> L10
    L6:
        this.icD = r2;     // Catch: Throwable -> L10
        if (this.pvs != null) goto L13;
        this.pvs = new vG(this);     // Catch: Throwable -> L10
        return;
    L13:
        return;
    L5:
        r2 = r1.getApplicationContext();     // Catch: Throwable -> L10
    }

    static /* synthetic */ Context icD(sUS r0) {
        return r0.icD;
    }

    static /* synthetic */ Object icD() {
        return vG;
    }

    static /* synthetic */ Context pvs(sUS r0) {
        return r0.vG();
    }

    private Context vG() {
        Context r0 = this.icD;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return mnm.pvs();
    }

    public vG pvs() {
        return this.pvs;
    }
}
