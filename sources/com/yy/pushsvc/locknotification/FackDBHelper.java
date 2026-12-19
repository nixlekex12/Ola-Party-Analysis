package com.yy.pushsvc.locknotification;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.pushsvc.util.PushLog;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class FackDBHelper extends SQLiteOpenHelper {
    private static final String TAG = null;
    private static String mDBName;
    private static int mDBVer;
    private static volatile FackDBHelper mInstance;

    static {
        TAG = FackDBHelper.class.getSimpleName();
        mDBName = "com.yy.pushsvc.fackdb";
        mDBVer = 1;
    }

    private FackDBHelper(Context r4) {
        super(r4, mDBName, null, mDBVer);
    }

    public static FackDBHelper getInstance(Context r2) {
        if (mInstance != null) goto L15;
        monitor-enter(FackDBHelper.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new FackDBHelper(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(FackDBHelper.class);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    private boolean isTableExist(SQLiteDatabase r5, String r6) {
        boolean r0 = false;
        if (r6 != null) goto L5;
        return false;
    L5:
        Cursor r1 = null;
        r1 = r5.rawQuery("select count(*) as c from sqlite_master where type ='table' and name ='" + r6.trim() + "' ", null);     // Catch: Throwable -> L14
        if (r1.moveToNext() == false) goto L12;
        if (r1.getInt(0) <= 0) goto L12;
        r0 = true;
    L12:
        if (r1.isClosed() == true) goto L20;
    L13:
        r1.close();
    L20:
        return r0;
    L14:
        th = move-exception;
        PushLog.inst().log(TAG + ".isTableExist... error" + th.getMessage());     // Catch: Throwable -> L21
        if (r1 == null) goto L20;
        if (r1.isClosed() == true) goto L20;
    L21:
        th = move-exception;
        if (r1 != null) goto L24;
    L26:
        throw th;
    L24:
        if (r1.isClosed() == true) goto L26;
        r1.close();
        goto L26
    }

    private void rebuildDB(SQLiteDatabase r4) {
    L7:
        th = move-exception;
        PushLog.inst().log(TAG + ".rebuildDB,erro= " + th);
        return;
    L3:
        if (isTableExist(r4, "LockInfo") == false) goto L5;
        r4.execSQL("drop table LockInfo;");     // Catch: Throwable -> L7
    L5:
        r4.execSQL("create table LockInfo(id integer primary key autoincrement,msgId long,pushId long , payload text, channelType varchar(20),extra text);");     // Catch: Throwable -> L7
    }

    public ArrayList<LockInfo> getLockInfos() {
        ArrayList<LockInfo> r0 = new ArrayList();
        Cursor r1 = null;
        SQLiteDatabase r2 = getReadableDatabase();     // Catch: Throwable -> L12
        if (r2 != null) goto L6;
        return r0;
    L6:
        r1 = r2.query("LockInfo", null, null, null, null, null, null);     // Catch: Throwable -> L12
    L8:
        if (r1.moveToNext() == false) goto L11;
        r0.add(new LockInfo(r1.getLong(r1.getColumnIndex(RemoteMessageConst.MSGID)), r1.getLong(r1.getColumnIndex("pushId")), r1.getString(r1.getColumnIndex("payload")), r1.getString(r1.getColumnIndex("channelType")), r1.getString(r1.getColumnIndex("extra"))));     // Catch: Throwable -> L12
    L11:
        r1.close();
    L16:
        return r0;
    L12:
        th = move-exception;
        PushLog.inst().log(TAG + ".saveRecvMsg can not open db for writeable: " + th.toString());     // Catch: Throwable -> L17
        if (r1 == null) goto L16;
    L17:
        th = move-exception;
        if (r1 == null) goto L20;
        r1.close();
    L20:
        throw th;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r4) {
        PushLog.inst().log(TAG + ".onCreate ver=" + mDBVer);
        r4.execSQL("create table LockInfo(id integer primary key autoincrement,msgId long,pushId long , payload text, channelType varchar(20),extra text);");     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        PushLog.inst().log(TAG + ".onCreate can not create db error: " + th.toString());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r9, int r10, int r11) {
        PushLog.inst().log(TAG + "onUpgrade oldVer=" + r10 + ", newVer=" + r11);
        int r0 = r10;
    L3:
        if (r0 >= r11) goto L17;
        int r1 = r0 + 1;
    L10:
        th = move-exception;
        PushLog.inst().log(TAG + ".onUpgrade oldVer=" + r10 + ", newVer=" + r11 + "err=" + th.toString());
        rebuildDB(r9);
        return;
    L6:
        if (((Boolean) getClass().getMethod("onUpgrade" + r0 + RemoteMessageConst.TO + r1, new Class[]{SQLiteDatabase.class}).invoke(this, new Object[]{r9})).booleanValue() == false) goto L7;
        r0 = r1;
        goto L3
    L7:
        rebuildDB(r9);     // Catch: Throwable -> L10
        return;
    }

    public void removeAllLockInfos() {
        SQLiteDatabase r0 = getWritableDatabase();     // Catch: Throwable -> L7
        if (r0 != null) goto L5;
        return;
    L5:
        r0.execSQL("delete from LockInfo where id in (select id from LockInfo)");     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        PushLog.inst().log(TAG + ".saveRecvMsg can not open db for writeable: " + th.toString());
    }

    public boolean saveLockInfo(LockInfo r8) {
        SQLiteDatabase r1 = getWritableDatabase();     // Catch: Throwable -> L13
        if (r1 != null) goto L6;
        return false;
    L6:
        ContentValues r2 = new ContentValues();     // Catch: Throwable -> L13
        r2.put(RemoteMessageConst.MSGID, Long.valueOf(r8.msgId));     // Catch: Throwable -> L13
        r2.put("pushId", Long.valueOf(r8.pushId));     // Catch: Throwable -> L13
        r2.put("payload", r8.payload);     // Catch: Throwable -> L13
        r2.put("channelType", r8.channelType);     // Catch: Throwable -> L13
        r2.put("extra", r8.extra);     // Catch: Throwable -> L13
        r1.execSQL("delete from LockInfo where msgId =  " + r8.msgId);     // Catch: Throwable -> L13
        if (r1.insert("LockInfo", null, r2) >= 0) goto L10;
        PushLog.inst().log(TAG + ".saveLockInfo failed on saving msgid to db");     // Catch: Throwable -> L13
        return false;
    L10:
        PushLog.inst().log(TAG + ".saveLockInfo successfully save msgid to db, msgid:" + r8.msgId);     // Catch: Throwable -> L13
        r1.execSQL("delete from LockInfo where (select count(id) from LockInfo) > 5 and id in (select id from LockInfo order by id desc limit (select count(id) from LockInfo) offset 5)");     // Catch: Throwable -> L13
        return true;
    L13:
        th = move-exception;
        PushLog.inst().log(TAG + ".saveLockInfo can not open db for writeable: " + th.toString());
        return false;
    }
}
