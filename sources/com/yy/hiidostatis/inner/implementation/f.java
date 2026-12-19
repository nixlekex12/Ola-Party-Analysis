package com.yy.hiidostatis.inner.implementation;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class f extends SQLiteOpenHelper {
    public f(Context r3, String r4) {
        super(r3, r4, null, 2);
    }

    private Object[] a(TaskData r4) {
        return new Object[]{r4.getDataId(), r4.getAct(), Long.valueOf(r4.getAid()), r4.getContent(), Integer.valueOf(r4.getTryTimes()), Long.valueOf(r4.getTime()), Long.valueOf(r4.getOrder()), r4.getVerifyMd5(), null, Integer.valueOf(r4.getCrepid())};
    }

    private String b() {
        return "_DATAID ,_ACT,_AID, _CONTENT , _TRYTIMES , _TIME, _ORDER , _VERIFYMD5 , _TYPE,_CREPID";
    }

    private List<TaskData> g(SQLiteDatabase r13) {
        ArrayList r0 = new ArrayList();
        Cursor r1 = null;
        r1 = r13.rawQuery("SELECT _DATAID ,_CONTENT , _TRYTIMES , _TIME, _ORDER , _VERIFYMD5 , _TYPE FROM TASK_DATA", null);     // Catch: Throwable -> L22
        if (r1 == null) goto L20;
    L5:
        if (r1.moveToNext() == false) goto L20;
        r1.getString(0);     // Catch: Throwable -> L22
        String r2 = r1.getString(1);     // Catch: Throwable -> L22
        String[] r3 = r2.split(ContainerUtils.FIELD_DELIMITER);     // Catch: Throwable -> L22
        int r4 = r3.length;     // Catch: Throwable -> L22
        String r5 = "";
        String r6 = "";
        int r7 = 0;
    L10:
        if (r7 >= r4) goto L18;
        String r10 = r3[r7];     // Catch: Throwable -> L22
        if (r10.startsWith("act=") == false) goto L15;
        r5 = r10.substring(4);     // Catch: Throwable -> L22
    L17:
        r7 = r7 + 1;     // Catch: Throwable -> L22
        goto L10
    L15:
        if (r10.startsWith("guid=") == false) goto L17;
        r6 = r10.substring(5);     // Catch: Throwable -> L22
        goto L17
    L18:
        TaskData r8 = new TaskData(r5);     // Catch: Throwable -> L22
        r8.setDataId(r6);     // Catch: Throwable -> L22
        r8.setContent(r2);     // Catch: Throwable -> L22
        r8.setTryTimes(r1.getInt(2));     // Catch: Throwable -> L22
        r8.setTime(r1.getLong(3));     // Catch: Throwable -> L22
        r8.setOrder(r1.getLong(4));     // Catch: Throwable -> L22
        r8.setVerifyMd5(r1.getString(5));     // Catch: Throwable -> L22
        r8.setAid(0);     // Catch: Throwable -> L22
        r8.setCrepid(0);     // Catch: Throwable -> L22
        r0.add(r8);     // Catch: Throwable -> L22
    L20:
        if (r1 != null) goto L24;
    L25:
        return r0;
    L24:
        r1.close();
    L23:
        if (r1 == null) goto L25;
        goto L24
    }

    private String h() {
        return "INSERT INTO TASK_DATA(_DATAID ,_ACT,_AID, _CONTENT , _TRYTIMES , _TIME, _ORDER , _VERIFYMD5 , _TYPE, _CREPID) VALUES(?,?,?,?,?,?,?,?,?,?)";
    }

    private TaskData p(Cursor r4) {
        TaskData r0 = new TaskData(r4.getString(1));
        r0.setDataId(r4.getString(0));
        r0.setAid(r4.getLong(2));
        r0.setContent(r4.getString(3));
        r0.setTryTimes(r4.getInt(4));
        r0.setTime(r4.getLong(5));
        r0.setOrder(r4.getLong(6));
        r0.setVerifyMd5(r4.getString(7));
        r0.setCrepid(r4.getInt(8));
        return r0;
    }

    public ConcurrentHashMap<String, AtomicInteger> c() {
        ConcurrentHashMap<String, AtomicInteger> r0 = new ConcurrentHashMap();
        Cursor r1 = null;
        r1 = getWritableDatabase().rawQuery("select _ACT,COUNT(_ACT) from TASK_DATA group by _ACT", null);     // Catch: Throwable -> L11
        if (r1 != null) goto L6;
    L9:
        if (r1 != null) goto L13;
    L14:
        return r0;
    L13:
        r1.close();
    L6:
        if (r1.moveToNext() == false) goto L9;
        r0.put(r1.getString(0), new AtomicInteger(r1.getInt(1)));     // Catch: Throwable -> L11
    L12:
        if (r1 == null) goto L14;
        goto L13
    }

    public TaskDataSet d(int r5) {
        Cursor r0 = null;
        TaskDataSet r1 = null;
        Cursor r6 = getWritableDatabase().rawQuery(String.format(Locale.ENGLISH, "SELECT %s FROM TASK_DATA ORDER BY _ORDER desc LIMIT 0,%d", new Object[]{b(), Integer.valueOf(r5)}), null);     // Catch: Throwable -> L16
        if (r6 != null) goto L25;
    L14:
        if (r6 == null) goto L29;
        r6.close();
        return r1;
    L29:
        return r1;
    L25:
        TaskDataSet r2 = new TaskDataSet();     // Catch: Throwable -> L12
    L23:
        if (r6.moveToNext() == false) goto L10;
        r2.save(p(r6));     // Catch: Throwable -> L11
    L10:
        r1 = r2;
    L13:
        r0 = r6;
    L17:
        if (r0 == null) goto L20;
        r0.close();
    L20:
        return r2;
    L12:
        r2 = null;
    L16:
        r2 = null;
        goto L17
    }

    public TaskDataSet e(int r6, Collection<String> r7) {
        if (r7 == null) goto L30;
        if (r7.isEmpty() == true) goto L30;
        StringBuilder r0 = new StringBuilder(500);
        r0.append("(");
        Iterator<String> r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L10;
        String r1 = r8.next();
        r0.append("'");
        r0.append(r1);
        r0.append("'");
        r0.append(",");
        goto L8
    L10:
        r0.deleteCharAt(r0.length() - 1);
        r0.append(")");
        Cursor r9 = null;
        TaskDataSet r10 = null;
        Cursor r11 = getWritableDatabase().rawQuery(String.format(Locale.ENGLISH, "SELECT %s FROM TASK_DATA where _DATAID not in %s ORDER BY _ORDER desc LIMIT 0,%d", new Object[]{b(), r0.toString(), Integer.valueOf(r6)}), null);     // Catch: Throwable -> L24
        if (r11 != null) goto L35;
    L22:
        if (r11 == null) goto L40;
        r11.close();
        return r10;
    L40:
        return r10;
    L35:
        TaskDataSet r2 = new TaskDataSet();     // Catch: Throwable -> L20
    L33:
        if (r11.moveToNext() == false) goto L18;
        r2.save(p(r11));     // Catch: Throwable -> L19
    L18:
        r10 = r2;
    L21:
        r9 = r11;
    L25:
        if (r9 == null) goto L28;
        r9.close();
    L28:
        return r2;
    L20:
        r2 = null;
    L24:
        r2 = null;
    L30:
        return d(r6);
    }

    public int i(TaskData r6) {
        return getWritableDatabase().delete("TASK_DATA", "_DATAID = ?", new String[]{r6.getDataId()});
    L5:
        return 0;
    }

    public void j(List<String> r7) {
        SQLiteDatabase r0 = getWritableDatabase();     // Catch: Throwable -> L10
        r0.beginTransaction();     // Catch: Throwable -> L9
        Iterator<String> r8 = r7.iterator();     // Catch: Throwable -> L9
    L5:
        if (r8.hasNext() == false) goto L7;
        r0.delete("TASK_DATA", "_DATAID = ?", new String[]{r8.next()});     // Catch: Throwable -> L9
        goto L5
    L7:
        r0.setTransactionSuccessful();     // Catch: Throwable -> L9
    L12:
        r0.endTransaction();
        return;
    L11:
        if (r0 != null) goto L12;
        return;
    L10:
        r0 = null;
        goto L11
    }

    public void k(TaskDataSet r6) {
        SQLiteDatabase r0 = getWritableDatabase();     // Catch: Throwable -> L12
        r0.beginTransaction();     // Catch: Throwable -> L10
        Iterator<TaskData> r7 = r6.iterator();     // Catch: Throwable -> L10
    L5:
        if (r7.hasNext() == false) goto L7;
        r0.execSQL("DELETE FROM TASK_DATA WHERE _DATAID = ?", new Object[]{r7.next().getDataId()});     // Catch: Throwable -> L10
        goto L5
    L7:
        r0.setTransactionSuccessful();     // Catch: Throwable -> L10
        r0.endTransaction();
        return;
    L10:
        th = th;
    L14:
        if (r0 == null) goto L16;
        r0.endTransaction();
    L16:
        throw th;
    L12:
        th = th;
        r0 = null;
        goto L14
    }

    public void m(Collection<TaskData> r4) {
        SQLiteDatabase r0 = null;
        r0 = getWritableDatabase();     // Catch: Throwable -> L9 Exception -> L11
        r0.beginTransaction();     // Catch: Throwable -> L9 Exception -> L11
        Iterator<TaskData> r5 = r4.iterator();     // Catch: Throwable -> L9 Exception -> L11
    L5:
        if (r5.hasNext() == false) goto L7;
        TaskData r1 = r5.next();     // Catch: Throwable -> L9 Exception -> L11
        r0.execSQL(h(), a(r1));     // Catch: Throwable -> L9 Exception -> L11
        goto L5
    L7:
        r0.setTransactionSuccessful();     // Catch: Throwable -> L9 Exception -> L11
    L14:
        r0.endTransaction();
        return;
    L11:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L9
        if (r0 != null) goto L14;
        return;
    L9:
        th = move-exception;
        if (r0 == null) goto L18;
        r0.endTransaction();
    L18:
        throw th;
    }

    public int n() {
        Cursor r0 = getWritableDatabase().rawQuery("SELECT COUNT(*) FROM TASK_DATA", null);
        if (r0 == null) goto L11;
        int r2 = 0;
    L6:
        if (r0.moveToNext() == false) goto L8;
        r2 = r0.getInt(0);
        goto L6
    L8:
        r0.close();
        return r2;
    L11:
        return 0;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r2) {
        r2.execSQL("CREATE TABLE IF NOT EXISTS TASK_DATA(_DATAID VARCHAR PRIMARY KEY, _ACT VARCHAR(100),_AID BIGINT, _CREPID INTEGER,_CONTENT TEXT, _TRYTIMES INTEGER,_TIME BIGINT, _ORDER BIGINT, _VERIFYMD5 VARCHAR,_TYPE VARCHAR)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r1, int r2, int r3) {
        if (r2 != 1) goto L13;
        List<TaskData> r4 = g(r1);
        r1.execSQL("drop table TASK_DATA");
        onCreate(r1);
        if (r4.isEmpty() == true) goto L14;
        m(r4);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
        return;
    L14:
        return;
    }
}
