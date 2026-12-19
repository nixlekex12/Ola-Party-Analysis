package com.tradplus.ads.base.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.tradplus.ads.base.db.annotation.Column;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class TableUtils {
    private TableUtils() {
        throw new RuntimeException("you can't instantiation me 。。。");
    }

    private static void addColumns2Map(Class<?> r6, HashMap<String, ColumnEntity> r7) {
        if (Object.class.equals(r6) == false) goto L23;
        return;
    L23:
        Field[] r0 = r6.getDeclaredFields();     // Catch: Throwable -> L20
        int r1 = r0.length;     // Catch: Throwable -> L20
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L18;
        Field r3 = r0[r2];     // Catch: Throwable -> L20
        int r4 = r3.getModifiers();     // Catch: Throwable -> L20
        if (Modifier.isStatic(r4) == true) goto L17;
        if (Modifier.isTransient(r4) == true) goto L17;
        Column r5 = (Column) r3.getAnnotation(Column.class);     // Catch: Throwable -> L20
        if (r5 != null) goto L15;
    L16:
        ColumnEntity r8 = new ColumnEntity(r3, r5);     // Catch: Throwable -> L20
        r7.put(r8.getName(), r8);     // Catch: Throwable -> L20
        goto L17
    L15:
        if (r5.ignore() == false) goto L16;
    L17:
        r2 = r2 + 1;     // Catch: Throwable -> L20
        goto L6
    L18:
        addColumns2Map(r6.getSuperclass(), r7);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw new RuntimeException(th);
    }

    public static void closeCursor(Cursor r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: Throwable -> L5
        return;
    L9:
        return;
    }

    static LinkedHashMap<String, ColumnEntity> findColumns(Class<?> r1) {
        LinkedHashMap<String, ColumnEntity> r0 = new LinkedHashMap();
        addColumns2Map(r1, r0);
        return r0;
    }

    public static String[] getColumnNames(SQLiteDatabase r3, String r4) {
        String[] r0 = null;
        Cursor r5 = r3.rawQuery("SELECT * FROM " + r4 + " limit 1 ", null);     // Catch: Throwable -> L7
        if (r5 != null) goto L13;
    L8:
        closeCursor(r5);
        return r0;
    L13:
        r0 = r5.getColumnNames();     // Catch: Throwable -> L10
    L7:
        r5 = null;
        goto L8
    }

    static String getTypeText(Class<?> r3) {
        if (r3 != String.class) goto L7;
        return "TEXT";
    L7:
        if (r3 != Long.TYPE) goto L9;
    L45:
        return "INTEGER";
    L9:
        if (r3 == Long.class) goto L45;
        if (r3 == Integer.class) goto L45;
        if (r3 == Integer.TYPE) goto L45;
        if (r3 == Byte.TYPE) goto L45;
        if (r3 == Byte.class) goto L45;
        if (r3 == Character.TYPE) goto L45;
        if (r3 == Character.class) goto L45;
        if (r3 == Short.TYPE) goto L45;
        if (r3 == Short.class) goto L45;
        if (r3 == Boolean.TYPE) goto L45;
        if (r3 == Boolean.class) goto L45;
        if (r3 != Float.TYPE) goto L35;
        return "REAL";
    L35:
        if (r3 != Float.class) goto L37;
        return "REAL";
    L37:
        if (r3 != Double.TYPE) goto L39;
        return "REAL";
    L39:
        if (r3 != Double.class) goto L42;
        return "REAL";
    L42:
        throw new RuntimeException("unsupport type: " + r3.getSimpleName());
    }

    public static boolean tableExists(SQLiteDatabase r2, String r3) {
        Cursor r4 = r2.rawQuery("SELECT COUNT(*) FROM sqlite_master WHERE type='table' AND name='" + r3 + "'", null);
        if (r4 != null) goto L13;
    L11:
        return false;
    L13:
        if (r4.moveToNext() == false) goto L10;
        if (r4.getInt(0) <= 0) goto L10;
        closeCursor(r4);
        return true;
    L10:
        closeCursor(r4);
        goto L11
    }
}
