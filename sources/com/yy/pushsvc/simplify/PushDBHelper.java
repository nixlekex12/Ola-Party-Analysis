package com.yy.pushsvc.simplify;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.pushsvc.util.PushLog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public class PushDBHelper extends SQLiteOpenHelper {
    private static String mDBName = "com.yy.shortpushsvc.db";
    private static int mDBVer = 5;
    private static volatile PushDBHelper mInstance;

    public static class PushAccountInfo {
        public String mAccount;
        public int mAppID;
        public String mAppver;
        public boolean mMulti;
        public byte[] mSysToken;
        public byte[] mThirdToken;
        public byte[] mTicket;

        public PushAccountInfo() {
            this.mAppID = -1;
            this.mAccount = "";
            this.mTicket = "".getBytes();
            this.mMulti = false;
            this.mAppver = "";
            this.mSysToken = "".getBytes();
            this.mThirdToken = "".getBytes();
        }
    }

    public static class PushDeviceInfo {
        public byte[] mDeviceID;
        public byte[] mMac;
        public String mToken;

        public PushDeviceInfo() {
            this.mToken = "";
        }

        public PushDeviceInfo(String r1, byte[] r2, byte[] r3) {
            this.mToken = r1;
            this.mDeviceID = r2;
            this.mMac = r3;
        }
    }

    public static class PushRecvMsg {
        public String account;
        public long msgId;
        public String token;
        public String tokentype;

        public PushRecvMsg(long r1, String r3, String r4, String r5) {
            this.msgId = r1;
            this.account = r3;
            this.tokentype = r4;
            this.token = r5;
        }
    }

    static {
    }

    public PushDBHelper(Context r4) {
        super(r4, mDBName, null, mDBVer);
    }

    private int convertChannelType(String r5) {
        r5.hashCode();
        switch(r5.hashCode()) {
            case -1675632421: goto L18;
            case 69424: goto L14;
            case 2432928: goto L10;
            case 2141820391: goto L6;
            default: goto L4;
        };
    L4:
        byte r6 = -1;
    L21:
        switch(r6) {
            case 0: goto L28;
            case 1: goto L26;
            case 2: goto L24;
            case 3: goto L23;
            default: goto L22;
        };
    L22:
        return -1;
    L23:
        return 2;
    L24:
        return 32;
    L26:
        return TJ.FLAG_FORCESSE3;
    L28:
        return 1;
    L6:
        if (r5.equals("HUAWEI") == false) goto L4;
        r6 = 3;
        goto L21
    L10:
        if (r5.equals("OPPO") == false) goto L4;
        r6 = 2;
        goto L21
    L14:
        if (r5.equals(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L4;
        r6 = 1;
        goto L21
    L18:
        if (r5.equals("Xiaomi") == false) goto L4;
        r6 = 0;
        goto L21
    }

    public static PushDBHelper getInstance(Context r2) {
        if (mInstance != null) goto L15;
        monitor-enter(PushDBHelper.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new PushDBHelper(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(PushDBHelper.class);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    private int isTableEmpty(String r6) {
        int r0 = -1;
        if (r6 != null) goto L5;
        return -1;
    L5:
        Cursor r1 = null;
        SQLiteDatabase r2 = getWritableDatabase();     // Catch: Throwable -> L25 SQLException -> L27
        if (r2 != null) goto L9;
        return -1;
    L9:
        r1 = r2.rawQuery("SELECT count(*) FROM " + r6, null);     // Catch: Throwable -> L25 SQLException -> L27
        if (r1 != null) goto L12;
    L21:
        PushLog.inst().log("PushDBHelper.isTableEmpty is empty");     // Catch: Throwable -> L25 SQLException -> L27
    L22:
        r0 = 1;
    L23:
        if (r1 == null) goto L31;
    L24:
        r1.close();
    L31:
        return r0;
    L12:
        if (r1.moveToNext() == false) goto L21;
        int r3 = r1.getColumnIndex("count(*)");     // Catch: Throwable -> L25 SQLException -> L27
        if (r3 == (-1)) goto L20;
        int r4 = r1.getInt(r3);     // Catch: Throwable -> L25 SQLException -> L27
        if (r4 == 0) goto L22;
        if (r4 <= 0) goto L23;
        r0 = 0;
        goto L23
    L20:
        PushLog.inst().log("PushDBHelper.isTableEmpty invalid index=" + r3);     // Catch: Throwable -> L25 SQLException -> L27
    L27:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.isTableEmpty can not open db for writeable: " + e.toString());     // Catch: Throwable -> L25
        if (0 == 0) goto L31;
    L25:
        th = move-exception;
        if (0 == 0) goto L34;
        r1.close();
    L34:
        throw th;
    }

    private void rebuildDB(SQLiteDatabase r3) {
        PushLog.inst().log("PushDBHelper.rebuildDB");
        if (isTableExist(r3, "push_info") == false) goto L6;
        r3.execSQL("drop table push_info;");
    L6:
        if (isTableExist(r3, "recv_msg") == false) goto L9;
        r3.execSQL("drop table recv_msg;");
    L9:
        if (isTableExist(r3, "str_2_str_table") == false) goto L12;
        r3.execSQL("drop table str_2_str_table;");
    L12:
        if (isTableExist(r3, "report_recv_msg_by_http") == false) goto L14;
        r3.execSQL("drop table  report_recv_msg_by_http;");
    L14:
        r3.execSQL("create table push_info(token varchar(256), deviceid varchar(64), mac varchar(64));");
        r3.execSQL("create table recv_msg(id integer primary key autoincrement, msg_id long, account varchar(64),tokentype varchar(64), token varchar(256));");
        r3.execSQL("create table str_2_str_table(id integer primary key autoincrement, key_str varchar(128), val_str varchar(256));");
        r3.execSQL("create table report_recv_msg_by_http(id integer primary key autoincrement, type varchar(64),msgid long, pushid long, stat varchar(64), thirdToken varchar(256));");
    }

    public synchronized void addOrUpdateStrKey2StrVal(String r3, String r4) {
        monitor-enter(this);
        if (r3 == null) goto L18;
        if (r4 == null) goto L18;
    L15:
        th = move-exception;
        throw th;
    L7:
        if (hasStrKey(r3) == true) goto L9;
        addStrKey2StrVal(r3, r4);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L9:
        if (r4.equals(getStrVal(r3)) == true) goto L11;
        updateStrKey2StrVal(r3, r4);     // Catch: Throwable -> L15
        goto L13
    L11:
        PushLog.inst().log("PushDBHelper.addOrUpdateStrKey2StrVal db has key:" + r3);     // Catch: Throwable -> L15
    L18:
        monitor-exit(this);
    }

    public synchronized void addStrKey2StrVal(String r5, String r6) {
        monitor-enter(this);
        if (r5 == null) goto L21;
        if (r6 == null) goto L21;
        if (hasStrKey(r5) == false) goto L27;
        PushLog.inst().log("PushDBHelper.addStrKey2StrVal already have key=" + r5);     // Catch: Throwable -> L24
    L27:
        SQLiteDatabase r0 = getWritableDatabase();     // Catch: SQLException -> L17 Throwable -> L24
        if (r0 != null) goto L13;
        monitor-exit(this);
        return;
    L13:
        PushLog.inst().log("PushDBHelper.addStrKey2StrVal key=" + r5 + ", value=" + r6);     // Catch: SQLException -> L17 Throwable -> L24
        ContentValues r1 = new ContentValues();     // Catch: SQLException -> L17 Throwable -> L24
        r1.put("key_str", r5);     // Catch: SQLException -> L17 Throwable -> L24
        r1.put("val_str", r6);     // Catch: SQLException -> L17 Throwable -> L24
        if (r0.insert("str_2_str_table", null, r1) >= 0) goto L19;
        PushLog.inst().log("PushDBHelper.addStrKey2StrVal failed on saving to db");     // Catch: SQLException -> L17 Throwable -> L24
    L19:
        monitor-exit(this);
        return;
    L17:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.addStrKey2StrVal can not open db for writeable: " + e.toString());     // Catch: Throwable -> L24
    L21:
        PushLog.inst().log("PushDBHelper.addStrKey2StrVal invalid args, key=" + r5 + ", value=" + r6);     // Catch: Throwable -> L24
        monitor-exit(this);
        return;
    L24:
        th = move-exception;
        throw th;
    }

    public synchronized void clearReportStatistics(long r11, long r13) {
        monitor-enter(this);
        PushLog.inst().log("PushDBHelper.clearReportStatistics, msgid : " + r11 + ", state:" + r13);     // Catch: Throwable -> L29
        Cursor r0 = null;
        SQLiteDatabase r9 = getWritableDatabase();     // Catch: Throwable -> L18 SQLiteException -> L20
        if (r9 != null) goto L10;
        PushLog.inst().log("PushDBHelper.clearReportStatistics, db is null");     // Catch: Throwable -> L18 SQLiteException -> L20
        monitor-exit(this);
        return;
    L10:
        r0 = r9.query("report_recv_msg_by_http", null, "msgid = " + r11 + " and stat = " + r13, null, null, null, null);     // Catch: Throwable -> L18 SQLiteException -> L20
        if (r0.moveToNext() == false) goto L14;
        r9.execSQL("delete from report_recv_msg_by_http where msgid = " + r11 + " and stat = " + r13);     // Catch: Throwable -> L18 SQLiteException -> L20
        PushLog r12 = PushLog.inst();     // Catch: Throwable -> L18 SQLiteException -> L20
        String r14 = "PushDBHelper.clearReportStatistics, delete msg from db";
    L13:
        r12.log(r14);     // Catch: Throwable -> L18 SQLiteException -> L20
    L16:
        r0.close();     // Catch: Throwable -> L29
    L24:
        monitor-exit(this);
        return;
    L14:
        r12 = PushLog.inst();     // Catch: Throwable -> L18 SQLiteException -> L20
        r14 = "PushDBHelper.clearReportStatistics, db has no msg";
    L20:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.clearReportStatistics, exception:" + e.getMessage());     // Catch: Throwable -> L18
        if (0 == 0) goto L24;
    L18:
        th = move-exception;
        if (0 == 0) goto L28;
        r0.close();     // Catch: Throwable -> L29
    L28:
        throw th;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    }

    public synchronized PushDeviceInfo getPushDeviceInfo() {
        monitor-enter(this);
        Cursor r0 = null;
        PushDeviceInfo r1 = new PushDeviceInfo();     // Catch: Throwable -> L29 SQLException -> L31
        SQLiteDatabase r2 = getReadableDatabase();     // Catch: Throwable -> L29 SQLException -> L31
        if (r2 != null) goto L8;
        monitor-exit(this);
        return null;
    L8:
        Cursor r3 = r2.query("push_info", null, null, null, null, null, null);     // Catch: Throwable -> L29 SQLException -> L31
    L27:
        e = e;
    L33:
        PushLog.inst().log("PushDBHelper.getPushDeviceInfo can not open db for readable: " + e.toString());     // Catch: Throwable -> L38
        if (r3 == null) goto L36;
        r3.close();     // Catch: Throwable -> L42
    L36:
        monitor-exit(this);
        return null;
    L10:
        if (r3.moveToFirst() == false) goto L23;
        r1.mToken = r3.getString(r3.getColumnIndex("token"));     // Catch: SQLException -> L27 Throwable -> L38
        int r4 = r3.getColumnIndex("deviceid");     // Catch: SQLException -> L27 Throwable -> L38
        if (r4 == (-1)) goto L14;
        r1.mDeviceID = r3.getBlob(r4);     // Catch: SQLException -> L27 Throwable -> L38
    L15:
        int r5 = r3.getColumnIndex("mac");     // Catch: SQLException -> L27 Throwable -> L38
        if (r5 == (-1)) goto L18;
        r1.mMac = r3.getBlob(r5);     // Catch: SQLException -> L27 Throwable -> L38
    L19:
        PushLog.inst().log("PushDBHelper.getPushDeviceInfo pushDeviceInfo is not null");     // Catch: SQLException -> L27 Throwable -> L38
        r3.close();     // Catch: Throwable -> L42
        monitor-exit(this);
        return r1;
    L18:
        r1.mMac = null;     // Catch: SQLException -> L27 Throwable -> L38
        PushLog.inst().log("PushDBHelper.getPushDeviceInfo invalid mac col=" + r5);     // Catch: SQLException -> L27 Throwable -> L38
        goto L19
    L14:
        r1.mDeviceID = null;     // Catch: SQLException -> L27 Throwable -> L38
        PushLog.inst().log("PushDBHelper.getPushDeviceInfo invalid deviceid col=" + r4);     // Catch: SQLException -> L27 Throwable -> L38
        goto L15
    L23:
        PushLog.inst().log("PushDBHelper.getPushDeviceInfo pushDeviceInfo is null");     // Catch: SQLException -> L27 Throwable -> L38
        r3.close();     // Catch: Throwable -> L42
        monitor-exit(this);
        return null;
    L38:
        Throwable th = th;
    L39:
        if (0 == 0) goto L41;
        r0.close();     // Catch: Throwable -> L42
    L41:
        throw th;     // Catch: Throwable -> L42
    L31:
        e = e;
        r3 = null;
    L29:
        th = move-exception;
        th = th;
    L42:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8, types: [android.database.Cursor] */
    public synchronized String getStrVal(String r7) {
        monitor-enter(this);
        String r0 = null;
        if (r7 != 0) goto L41;
        monitor-exit(this);
        return null;
    L41:
        SQLiteDatabase r1 = getReadableDatabase();     // Catch: Throwable -> L19 SQLiteException -> L21
        if (r1 != null) goto L11;
        monitor-exit(this);
        return null;
    L11:
        Cursor r8 = r1.rawQuery("select * from str_2_str_table where key_str='" + r7 + "';", null);     // Catch: Throwable -> L19 SQLiteException -> L21
        boolean r2 = r8.moveToNext();     // Catch: SQLiteException -> L17 Throwable -> L28
        r7 = r8;
        if (r2 == false) goto L39;
        r0 = r8.getString(r8.getColumnIndex("val_str"));     // Catch: SQLiteException -> L17 Throwable -> L28
        r7 = r8;
    L39:
        r7.close();     // Catch: Throwable -> L32
    L26:
        monitor-exit(this);
        return r0;
    L32:
        th = move-exception;
        throw th;
    L17:
        e = e;
    L23:
        PushLog.inst().log("PushDBHelper.getStrVal " + e.getMessage());     // Catch: Throwable -> L28
        r7 = r8;
        if (r8 == null) goto L26;
    L21:
        e = e;
        r8 = null;
    L19:
        th = move-exception;
        th = th;
        r7 = 0;
    L29:
        if (r7 == 0) goto L31;
        r7.close();     // Catch: Throwable -> L32
    L31:
        throw th;     // Catch: Throwable -> L32
    L28:
        th = th;
        goto L29
    }

    public synchronized JSONArray getUnReportedStatistics() {
        monitor-enter(this);
        PushLog.inst().log("PushDBHelper.getUnReportedStatistics ");     // Catch: Throwable -> L33
        Cursor r0 = null;
        int r1 = 0;
        JSONArray r2 = new JSONArray();     // Catch: Throwable -> L33
        SQLiteDatabase r3 = getWritableDatabase();     // Catch: Throwable -> L22 SQLiteException -> L24
        if (r3 != null) goto L7;
        PushLog.inst().log("PushDBHelper.getUnReportedStatistics , db is null");     // Catch: Throwable -> L22 SQLiteException -> L24
    L7:
        if (r3 == null) goto L10;
        r0 = r3.query("report_recv_msg_by_http", null, "stat<>0", null, null, null, null, "0,10");     // Catch: Throwable -> L22 SQLiteException -> L24
    L10:
        if (r0.moveToNext() == false) goto L18;
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L13 Throwable -> L22 SQLiteException -> L24
        r4.put("type", r0.getInt(r0.getColumnIndex("type")));     // Catch: JSONException -> L13 Throwable -> L22 SQLiteException -> L24
        r4.put("msgID", r0.getLong(r0.getColumnIndex("msgid")));     // Catch: JSONException -> L13 Throwable -> L22 SQLiteException -> L24
        r4.put("pushID", r0.getLong(r0.getColumnIndex("pushid")));     // Catch: JSONException -> L13 Throwable -> L22 SQLiteException -> L24
        r4.put("stat", r0.getInt(r0.getColumnIndex("stat")));     // Catch: JSONException -> L13 Throwable -> L22 SQLiteException -> L24
        r4.put("thirdToken", r0.getString(r0.getColumnIndex("thirdToken")));     // Catch: JSONException -> L13 Throwable -> L22 SQLiteException -> L24
        r2.put(r4);     // Catch: JSONException -> L13 Throwable -> L22 SQLiteException -> L24
        r1 = r1 + 1;
        goto L10
    L13:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L22 SQLiteException -> L24
        PushLog.inst().log("PushDBHelper.getUnReportedStatistics JSONException:" + e);     // Catch: Throwable -> L22 SQLiteException -> L24
        r0.close();     // Catch: Throwable -> L33
        return r2;
    L18:
        PushLog.inst().log("PushDBHelper.getUnReportedStatistics size = " + r1);     // Catch: Throwable -> L22 SQLiteException -> L24
        r0.close();     // Catch: Throwable -> L33
        monitor-exit(this);
        return r2;
    L22:
        th = move-exception;
        if (0 == 0) goto L32;
        r0.close();     // Catch: Throwable -> L33
    L32:
        throw th;     // Catch: Throwable -> L33
    L24:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.getUnReportedStatistics exception:" + e);     // Catch: Throwable -> L22
        if (0 == 0) goto L29;
        r0.close();     // Catch: Throwable -> L33
    L29:
        return r2;
    L33:
        th = move-exception;
        throw th;
    }

    public synchronized boolean hasStrKey(String r11) {
        monitor-enter(this);
        Cursor r1 = null;
        SQLiteDatabase r2 = getReadableDatabase();     // Catch: Throwable -> L12 SQLiteException -> L14
        if (r2 != null) goto L8;
        monitor-exit(this);
        return false;
    L8:
        r1 = r2.query("str_2_str_table", null, "key_str='" + r11 + "'", null, null, null, null);     // Catch: Throwable -> L12 SQLiteException -> L14
        boolean r12 = r1.moveToFirst();     // Catch: Throwable -> L12 SQLiteException -> L14
        r1.close();     // Catch: Throwable -> L23
        monitor-exit(this);
        return r12;
    L23:
        th = move-exception;
        throw th;
    L14:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.hasStrKey " + e.getMessage());     // Catch: Throwable -> L12
        if (r1 == null) goto L19;
        r1.close();     // Catch: Throwable -> L23
    L19:
        return false;
    L12:
        th = move-exception;
        if (r1 == null) goto L22;
        r1.close();     // Catch: Throwable -> L23
    L22:
        throw th;     // Catch: Throwable -> L23
    }

    public synchronized boolean isDuplicateMsg(long r11) {
        monitor-enter(this);
        Cursor r1 = null;
        SQLiteDatabase r2 = getReadableDatabase();     // Catch: Throwable -> L12 SQLiteException -> L14
        if (r2 != null) goto L8;
        monitor-exit(this);
        return false;
    L8:
        r1 = r2.query("recv_msg", null, "msg_id=" + r11, null, null, null, null);     // Catch: Throwable -> L12 SQLiteException -> L14
        boolean r12 = r1.moveToFirst();     // Catch: Throwable -> L12 SQLiteException -> L14
        r1.close();     // Catch: Throwable -> L23
        monitor-exit(this);
        return r12;
    L12:
        th = move-exception;
        if (r1 == null) goto L22;
        r1.close();     // Catch: Throwable -> L23
    L22:
        throw th;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    L14:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.isDuplicateMsg " + e.getMessage());     // Catch: Throwable -> L12
        if (r1 == null) goto L19;
        r1.close();     // Catch: Throwable -> L23
    L19:
        return false;
    }

    public boolean isTableExist(SQLiteDatabase r5, String r6) {
        boolean r0 = false;
        if (r6 != null) goto L5;
        return false;
    L5:
        Cursor r1 = null;
        r1 = r5.rawQuery("select count(*) as c from sqlite_master where type ='table' and name ='" + r6.trim() + "' ", null);     // Catch: Throwable -> L14 Exception -> L16
        if (r1.moveToNext() == false) goto L12;
        if (r1.getInt(0) <= 0) goto L12;
        r0 = true;
        goto L12
    L12:
        if (r1.isClosed() == true) goto L22;
    L13:
        r1.close();
    L22:
        return r0;
    L16:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.isTableExist... error" + e.getMessage());     // Catch: Throwable -> L14
        if (r1 == null) goto L22;
        if (r1.isClosed() == true) goto L22;
    L14:
        th = move-exception;
        if (r1 != null) goto L25;
    L27:
        throw th;
    L25:
        if (r1.isClosed() == true) goto L27;
        r1.close();
        goto L27
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r4) {
        PushLog.inst().log("PushDBHelper.onCreate ver=" + mDBVer);
        r4.execSQL("create table push_info(token varchar(256), deviceid varchar(64), mac varchar(64));");     // Catch: SQLException -> L5
        r4.execSQL("create table recv_msg(id integer primary key autoincrement, msg_id long, account varchar(64),tokentype varchar(64), token varchar(256));");     // Catch: SQLException -> L5
        r4.execSQL("create table str_2_str_table(id integer primary key autoincrement, key_str varchar(128), val_str varchar(256));");     // Catch: SQLException -> L5
        r4.execSQL("create table report_recv_msg_by_http(id integer primary key autoincrement, type varchar(64), msgid long, pushid long, stat varchar(64), thirdToken varchar(256));");     // Catch: SQLException -> L5
        return;
    L5:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.onCreate can not create db error: " + e.toString());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase r3, int r4, int r5) {
        PushLog.inst().log("PushDBHelper.onDowngrade oldVer=" + r4 + ", newVer=" + r5);     // Catch: SQLException -> L4
        return;
    L4:
        e = move-exception;
        PushLog.inst().log("can not drop db, error=" + e.toString());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r10, int r11, int r12) {
        PushLog.inst().log("PushDBHelper.onUpgrade oldVer=" + r11 + ", newVer=" + r12);
        int r0 = r11;
    L3:
        if (r0 >= r12) goto L17;
        int r1 = r0 + 1;
    L10:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.onUpgrade oldVer=" + r11 + ", newVer=" + r12 + "err=" + e.toString());
        rebuildDB(r10);
        return;
    L6:
        if (((Boolean) getClass().getMethod("onUpgrade" + r0 + RemoteMessageConst.TO + r1, new Class[]{SQLiteDatabase.class}).invoke(this, new Object[]{r10})).booleanValue() == false) goto L7;
        r0 = r1;
        goto L3
    L7:
        rebuildDB(r10);     // Catch: Exception -> L10
        return;
    }

    public boolean onUpgrade1to2(SQLiteDatabase r4) {
        PushLog.inst().log("PushDBHelper.onUpgrade1to2");
        r4.execSQL("create table if not exists report_recv_msg_by_http(id integer primary key autoincrement, type varchar(64), msgid long, pushid long, stat varchar(64));");     // Catch: SQLException -> L6
        return true;
    L6:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.onUpgrade1to2 can not alert db " + e.toString());
        return false;
    }

    public boolean onUpgrade2to3(SQLiteDatabase r4) {
        PushLog.inst().log("PushDBHelper.onUpgrade2to3");
        r4.execSQL("alter table report_recv_msg_by_http add thirdToken varchar(256);");     // Catch: SQLException -> L6
        return true;
    L6:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.onUpgrade2to3 can not alert db " + e.toString());
        return false;
    }

    public boolean onUpgrade3to4(SQLiteDatabase r4) {
        PushLog.inst().log("PushDBHelper.onUpgrade3to4");
        r4.execSQL("create table push_ctl_info(test integer);");     // Catch: SQLException -> L6
        r4.execSQL("create table push_jni_watcher(pid integer);");     // Catch: SQLException -> L6
        r4.execSQL("create table push_account_info(appid integer primary key, account varchar(64), ticket varchar(64), multi bit, appver varchar(64), thirdpartytoken varchar(256), umengtoken varchar(256));");     // Catch: SQLException -> L6
        r4.execSQL("create table push_start_info(start_time long, times integer);");     // Catch: SQLException -> L6
        r4.execSQL("create table push_receivers(id integer primary key autoincrement, pkg_name varchar(128), class_name varchar(128));");     // Catch: SQLException -> L6
        r4.execSQL("create table push_ctl_info_from_server(version integer, stop integer, not_restart integer, no_crash_report integer);");     // Catch: SQLException -> L6
        r4.execSQL("create table push_svc_alive_time_table(id integer primary key autoincrement, start long, end long);");     // Catch: SQLException -> L6
        r4.execSQL("create table push_svc_net_time_table(id integer primary key autoincrement, type integer, start long, end long);");     // Catch: SQLException -> L6
        r4.execSQL("create table push_svc_tcp_time_table(id integer primary key autoincrement, tcp_connected integer, start long, end long);");     // Catch: SQLException -> L6
        r4.execSQL("create table app_running_status_table(id integer primary key autoincrement, status integer, start long, end long);");     // Catch: SQLException -> L6
        r4.execSQL("create table app_net_access_table(id integer primary key autoincrement, status integer, time long);");     // Catch: SQLException -> L6
        r4.execSQL("create table push_cmd_time_table(cmd varchar(64) primary key, cmd_key long, time long);");     // Catch: SQLException -> L6
        r4.execSQL("create table push_account_bind_token(account varchar(64));");     // Catch: SQLException -> L6
        r4.execSQL("create table push_notification_state_statistics(id integer primary key autoincrement, pushchannel varchar(64), state long, pushid long, msgid long);");     // Catch: SQLException -> L6
        return true;
    L6:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.onUpgrade3to4 can not alert db " + e.toString());
        return false;
    }

    public boolean onUpgrade4to5(SQLiteDatabase r4) {
        PushLog.inst().log("PushDBHelper.onUpgrade4to5");
        r4.execSQL("drop table push_ctl_info;");     // Catch: SQLException -> L6
        r4.execSQL("drop table push_jni_watcher;");     // Catch: SQLException -> L6
        r4.execSQL("drop table push_account_info;");     // Catch: SQLException -> L6
        r4.execSQL("drop table push_start_info;");     // Catch: SQLException -> L6
        r4.execSQL("drop table push_receivers;");     // Catch: SQLException -> L6
        r4.execSQL("drop table push_ctl_info_from_server;");     // Catch: SQLException -> L6
        r4.execSQL("drop table push_svc_alive_time_table;");     // Catch: SQLException -> L6
        r4.execSQL("drop table push_svc_net_time_table;");     // Catch: SQLException -> L6
        r4.execSQL("drop table push_svc_tcp_time_table;");     // Catch: SQLException -> L6
        r4.execSQL("drop table app_running_status_table;");     // Catch: SQLException -> L6
        r4.execSQL("drop table app_net_access_table;");     // Catch: SQLException -> L6
        r4.execSQL("drop table push_cmd_time_table;");     // Catch: SQLException -> L6
        r4.execSQL("drop table push_account_bind_token;");     // Catch: SQLException -> L6
        r4.execSQL("drop table push_notification_state_statistics;");     // Catch: SQLException -> L6
        return true;
    L6:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.onUpgrade3to4 can not alert db " + e.toString());
        return false;
    }

    public synchronized void recordReportStatistics(String r4, long r5, long r7, int r9, String r10) {
        monitor-enter(this);
        PushLog.inst().log("PushDBHelper.recordReportStatistics pushchannel:" + r4 + " stat:" + r9);     // Catch: Throwable -> L24
        SQLiteDatabase r0 = getWritableDatabase();     // Catch: SQLiteException -> L20 Throwable -> L24
        if (r0 != null) goto L10;
        monitor-exit(this);
        return;
    L10:
        if (convertChannelType(r4) != (-1)) goto L13;
        monitor-exit(this);
        return;
    L13:
        ContentValues r1 = new ContentValues();     // Catch: SQLiteException -> L20 Throwable -> L24
        r1.put("type", Integer.valueOf(convertChannelType(r4)));     // Catch: SQLiteException -> L20 Throwable -> L24
        r1.put("msgid", Long.valueOf(r5));     // Catch: SQLiteException -> L20 Throwable -> L24
        r1.put("pushid", Long.valueOf(r7));     // Catch: SQLiteException -> L20 Throwable -> L24
        r1.put("stat", Integer.valueOf(r9));     // Catch: SQLiteException -> L20 Throwable -> L24
        r1.put("thirdToken", r10);     // Catch: SQLiteException -> L20 Throwable -> L24
        if (r0.insert("report_recv_msg_by_http", null, r1) >= 0) goto L18;
        PushLog.inst().log("PushDBHelper.recordReportStatistics failed on saving msgid to db");     // Catch: SQLiteException -> L20 Throwable -> L24
        monitor-exit(this);
        return;
    L18:
        PushLog.inst().log("PushDBHelper.recordReportStatistics successfully save msgid to db, msgid:" + r5);     // Catch: SQLiteException -> L20 Throwable -> L24
        r0.execSQL("delete from report_recv_msg_by_http where (select count(id) from report_recv_msg_by_http) > 500 and id in (select id from report_recv_msg_by_http order by id desc limit (select count(id) from report_recv_msg_by_http) offset 500)");     // Catch: SQLiteException -> L20 Throwable -> L24
    L22:
        monitor-exit(this);
        return;
    L20:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.recordReportStatistics, exception:" + e.getMessage());     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    public synchronized void removePushDeviceInfo() {
        monitor-enter(this);
        SQLiteDatabase r0 = getWritableDatabase();     // Catch: Throwable -> L9 SQLiteException -> L11
        if (r0 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        r0.delete("push_info", null, null);     // Catch: Throwable -> L9 SQLiteException -> L11
    L13:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    L11:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.removePushDeviceInfo can not open db for writeable: " + e.toString());     // Catch: Throwable -> L9
        goto L13
    }

    public synchronized void savePushDeviceInfo(PushDeviceInfo r6) {
        monitor-enter(this);
        SQLiteDatabase r0 = getWritableDatabase();     // Catch: Throwable -> L25 SQLiteException -> L27
        if (r0 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        r0.delete("push_info", null, null);     // Catch: Throwable -> L25 SQLiteException -> L27
        if (r6 != null) goto L10;
    L23:
        monitor-exit(this);
        return;
    L10:
        if (r6.mToken == null) goto L23;
        if (r6.mDeviceID == null) goto L23;
        if (r6.mMac == null) goto L23;
        ContentValues r1 = new ContentValues();     // Catch: Throwable -> L25 SQLiteException -> L27
        r1.put("token", r6.mToken);     // Catch: Throwable -> L25 SQLiteException -> L27
        r1.put("deviceid", r6.mDeviceID);     // Catch: Throwable -> L25 SQLiteException -> L27
        r1.put("mac", r6.mMac);     // Catch: Throwable -> L25 SQLiteException -> L27
        if (r0.insert("push_info", null, r1) >= 0) goto L21;
        PushLog.inst().log("PushDBHelper.savePushDeviceInfo failed on saving to db");     // Catch: Throwable -> L25 SQLiteException -> L27
        monitor-exit(this);
        return;
    L21:
        PushLog.inst().log("PushDBHelper.savePushDeviceInfo successfully save to db");     // Catch: Throwable -> L25 SQLiteException -> L27
    L29:
        monitor-exit(this);
        return;
    L25:
        th = move-exception;
        throw th;
    L27:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.savePushDeviceInfo can not open db for writeable: " + e.toString());     // Catch: Throwable -> L25
        goto L29
    }

    public synchronized void saveRecvMsg(PushRecvMsg r7) {
        monitor-enter(this);
        SQLiteDatabase r0 = getWritableDatabase();     // Catch: Throwable -> L14 SQLException -> L16
        if (r0 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        ContentValues r1 = new ContentValues();     // Catch: Throwable -> L14 SQLException -> L16
        r1.put("msg_id", Long.valueOf(r7.msgId));     // Catch: Throwable -> L14 SQLException -> L16
        r1.put("account", r7.account);     // Catch: Throwable -> L14 SQLException -> L16
        r1.put("tokentype", r7.tokentype);     // Catch: Throwable -> L14 SQLException -> L16
        r1.put("token", r7.token);     // Catch: Throwable -> L14 SQLException -> L16
        if (r0.insert("recv_msg", null, r1) >= 0) goto L12;
        PushLog.inst().log("PushDBHelper.saveRecvMsg failed on saving msgid to db");     // Catch: Throwable -> L14 SQLException -> L16
        monitor-exit(this);
        return;
    L12:
        PushLog.inst().log("PushDBHelper.saveRecvMsg successfully save msgid to db, msgid:" + r7.msgId);     // Catch: Throwable -> L14 SQLException -> L16
        r0.execSQL("delete from recv_msg where (select count(id) from recv_msg) > 500 and id in (select id from recv_msg order by id desc limit (select count(id) from recv_msg) offset 500)");     // Catch: Throwable -> L14 SQLException -> L16
    L18:
        monitor-exit(this);
        return;
    L16:
        e = move-exception;
        PushLog.inst().log("PushDBHelper.saveRecvMsg can not open db for writeable: " + e.toString());     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized void updateStrKey2StrVal(String r11, String r12) {
        monitor-enter(this);
        if (r11 == null) goto L35;
        if (r12 == null) goto L35;
        if (hasStrKey(r11) == true) goto L9;
        PushLog.inst().log("PushDBHelper.updateStrKey2StrVal don't have key=" + r11);     // Catch: Throwable -> L38
    L9:
        Cursor r0 = null;
        SQLiteDatabase r9 = getWritableDatabase();     // Catch: Throwable -> L24 SQLException -> L26
        if (r9 != null) goto L14;
        monitor-exit(this);
        return;
    L14:
        Cursor r1 = r9.query("str_2_str_table", null, "key_str='" + r11 + "'", null, null, null, null);     // Catch: Throwable -> L24 SQLException -> L26
    L22:
        e = e;
        r0 = r1;
    L27:
        PushLog.inst().log("PushDBHelper.updateStrKey2StrVal can not open db for writeable: " + e.toString());     // Catch: Throwable -> L24
        if (r0 == null) goto L30;
        r0.close();     // Catch: Throwable -> L38
    L30:
        monitor-exit(this);
        return;
    L20:
        th = th;
        r0 = r1;
    L32:
        if (r0 == null) goto L34;
        r0.close();     // Catch: Throwable -> L38
    L34:
        throw th;     // Catch: Throwable -> L38
    L16:
        if (r1.moveToNext() == false) goto L18;
        ContentValues r2 = new ContentValues();     // Catch: Throwable -> L20 SQLException -> L22
        r2.put("key_str", r11);     // Catch: Throwable -> L20 SQLException -> L22
        r2.put("val_str", r12);     // Catch: Throwable -> L20 SQLException -> L22
        PushLog.inst().log("PushDBHelper.updateStrKey2StrVal, key=" + r11 + ", value=" + r12);     // Catch: Throwable -> L20 SQLException -> L22
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L20 SQLException -> L22
        r3.append("key_str='");     // Catch: Throwable -> L20 SQLException -> L22
        r3.append(r11);     // Catch: Throwable -> L20 SQLException -> L22
        r3.append("'");     // Catch: Throwable -> L20 SQLException -> L22
        r9.update("str_2_str_table", r2, r3.toString(), null);     // Catch: Throwable -> L20 SQLException -> L22
    L18:
        r1.close();     // Catch: Throwable -> L38
    L26:
        e = e;
    L24:
        th = th;
    L35:
        PushLog.inst().log("PushDBHelper.updateStrKey2StrVal invalid args, key=" + r11 + ", value=" + r12);     // Catch: Throwable -> L38
        monitor-exit(this);
        return;
    L38:
        th = move-exception;
        throw th;
    }
}
