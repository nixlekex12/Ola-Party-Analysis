package com.tradplus.ads.base.db;

import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class TableEntity<T> {
    private final LinkedHashMap<String, ColumnEntity> columnMap;
    private final Class<T> entityType;
    private ColumnEntity id;
    private volatile boolean isExists;
    private final String name;

    public TableEntity(Class<T> r3) {
        this.entityType = r3;
        this.name = r3.getSimpleName();
        LinkedHashMap<String, ColumnEntity> r4 = TableUtils.findColumns(r3);
        this.columnMap = r4;
        Iterator<ColumnEntity> r5 = r4.values().iterator();
    L4:
        if (r5.hasNext() == false) goto L12;
        ColumnEntity r0 = r5.next();
        if (r0.isId() == false) goto L4;
        this.id = r0;
        return;
    }

    private void checkColumn(String[] r5, SQLiteDatabase r6) {
        HashMap r0 = new HashMap(this.columnMap);
        if (r5 == null) goto L10;
        if (r5.length <= 0) goto L10;
        int r1 = r5.length;
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L10;
        r0.remove(r5[r2]);
        r2 = r2 + 1;
    L10:
        if (r0.size() != 0) goto L12;
        return;
    L12:
        StringBuilder r7 = new StringBuilder();
        r7.append("ALTER TABLE ");
        r7.append(this.name);
        r7.append(" ADD ");
        Iterator r3 = r0.values().iterator();
    L14:
        if (r3.hasNext() == false) goto L16;
        StringBuffer r4 = new StringBuffer(r7);
        r4.append(((ColumnEntity) r3.next()).getSql());
        r6.execSQL(r4.toString());
        goto L14
    }

    private String createSql() {
        StringBuilder r0 = new StringBuilder();
        r0.append("create table if not exists ");
        r0.append("\"");
        r0.append(this.name);
        r0.append("\"");
        r0.append("(");
        Iterator<ColumnEntity> r1 = this.columnMap.values().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        r0.append(r1.next().getSql());
        if (r1.hasNext() == false) goto L4;
        r0.append(",");
        goto L4
    L8:
        r0.append(")");
        return r0.toString();
    }

    private boolean tableExists(boolean r2, SQLiteDatabase r3) {
        if (this.isExists == false) goto L7;
        if (r2 == true) goto L7;
        return this.isExists;
    L7:
        this.isExists = TableUtils.tableExists(r3, this.name);
        return this.isExists;
    }

    public void createTableIfNotExists(SQLiteDatabase r2) {
        String[] r0 = TableUtils.getColumnNames(r2, this.name);
        if (r0 != null) goto L10;
        r2.execSQL(createSql());
        return;
    L10:
        checkColumn(r0, r2);     // Catch: Exception -> L8
        return;
    L8:
        removeTableByName(r2);
        r2.execSQL(createSql());
    }

    public ColumnEntity getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public void removeTableByName(SQLiteDatabase r3) {
        r3.execSQL("drop table " + this.name);
    }
}
