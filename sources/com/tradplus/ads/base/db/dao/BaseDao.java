package com.tradplus.ads.base.db.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import com.tradplus.ads.base.db.TableEntity;
import com.tradplus.ads.base.db.TableUtils;
import com.tradplus.ads.base.db.api.cache.Store;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseDao<T> implements Store<String, T> {
    private SQLiteDatabase db;
    protected String id_name;
    protected String table_name;

    public BaseDao() {
        this.table_name = "null";
        this.id_name = "null";
    }

    public BaseDao(SQLiteDatabase r3) {
        TableEntity r1 = new TableEntity((Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0]);
        r1.createTableIfNotExists(r3);
        this.db = r3;
        this.table_name = r1.getName();
        this.id_name = r1.getId().getName();
    }

    private void beginTransaction() {
    L9:
        th = move-exception;
        th.printStackTrace();
        return;
    L3:
        if (PrivacyDataInfo.getInstance().getOSVersion() >= 16) goto L5;
    L7:
        this.db.beginTransaction();     // Catch: Throwable -> L9
    L12:
        return;
    L5:
        if (this.db.isWriteAheadLoggingEnabled() == false) goto L7;
        this.db.beginTransactionNonExclusive();     // Catch: Throwable -> L9
        goto L12
    }

    private void endTransaction() {
        this.db.endTransaction();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.printStackTrace();
    }

    private void setTransactionSuccessful() {
        this.db.setTransactionSuccessful();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.printStackTrace();
    }

    protected abstract void bindStateMent(SQLiteStatement r1, T r2);

    protected abstract void bindUpdateStatement(SQLiteStatement r1, T r2);

    @Override // com.tradplus.ads.base.db.api.cache.Store
    public void clear() {
        this.db.execSQL("delete from " + this.table_name);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.printStackTrace();
    }

    protected abstract ContentValues convert(T r1);

    @Override // com.tradplus.ads.base.db.api.cache.Store
    public int count() {
        int r0 = 0;
        Cursor r1 = null;
        r1 = this.db.query(this.table_name, new String[]{"count(*)"}, null, null, null, null, null, null);     // Catch: Throwable -> L5
        r1.moveToNext();     // Catch: Throwable -> L5
        r0 = r1.getInt(0);     // Catch: Throwable -> L5
    L7:
        TableUtils.closeCursor(r1);
        return r0;
    L5:
        th = move-exception;
        th.printStackTrace();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        TableUtils.closeCursor(r1);
        throw th;
    }

    protected abstract String createInsertStateMentSql();

    protected abstract String createUpdateStatementSql();

    @Override // com.tradplus.ads.base.db.api.cache.Store
    public /* bridge */ /* synthetic */ void delete(String[] r1) {
        delete2(r1);
    }

    /* JADX INFO: renamed from: delete, reason: avoid collision after fix types in other method */
    public void delete2(String... r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.length == 0) goto L34;
        int r2 = 0;
        if (r8.length == 1) goto L30;
        beginTransaction();     // Catch: Throwable -> L18
        SQLiteStatement r0 = this.db.compileStatement("delete from " + this.table_name + " where " + this.id_name + "=?");     // Catch: Throwable -> L18
        int r1 = r8.length;     // Catch: Throwable -> L18
    L14:
        if (r2 >= r1) goto L16;
        r0.bindString(1, r8[r2]);     // Catch: Throwable -> L18
        r0.execute();     // Catch: Throwable -> L18
        r2 = r2 + 1;     // Catch: Throwable -> L18
        goto L14
    L16:
        setTransactionSuccessful();     // Catch: Throwable -> L18
    L20:
        endTransaction();
        return;
    L18:
        th = move-exception;
        th.printStackTrace();     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        endTransaction();
        throw th;
    L30:
        this.db.delete(this.table_name, this.id_name + "=?", new String[]{r8[0]});     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        th.printStackTrace();
        return;
    }

    @Override // com.tradplus.ads.base.db.api.cache.Store
    public /* bridge */ /* synthetic */ Object get(String r1) {
        return get2(r1);
    }

    /* JADX INFO: renamed from: get, reason: avoid collision after fix types in other method */
    public T get2(String r12) {
        T r1 = null;
        if (TextUtils.isEmpty(r12) == false) goto L24;
        return null;
    L24:
        Cursor r13 = this.db.query(this.table_name, null, this.id_name + "=?", new String[]{r12}, null, null, null, "1");     // Catch: Throwable -> L12
    L10:
        th = th;
    L20:
        th.printStackTrace();     // Catch: Throwable -> L17
    L15:
        TableUtils.closeCursor(r13);
        return r1;
    L17:
        th = move-exception;
        TableUtils.closeCursor(r13);
        throw th;
    L7:
        if (r13.moveToNext() == false) goto L15;
        r1 = parseCursor(r13);     // Catch: Throwable -> L10
    L12:
        th = th;
        r13 = null;
        goto L20
    }

    protected abstract String getId(T r1);

    @Override // com.tradplus.ads.base.db.api.cache.Store
    public List<T> getList(int r11) {
        Cursor r0 = null;
        if (r11 <= 0) goto L5;
        String r9 = String.valueOf(r11);
    L6:
        ArrayList r12 = new ArrayList();
        r0 = this.db.query(this.table_name, null, null, null, null, null, null, r9);     // Catch: Throwable -> L12
    L9:
        if (r0.moveToNext() == false) goto L14;
        r12.add(parseCursor(r0));     // Catch: Throwable -> L12
    L14:
        TableUtils.closeCursor(r0);
        return r12;
    L12:
        th = move-exception;
        th.printStackTrace();     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        TableUtils.closeCursor(r0);
        throw th;
    L5:
        r9 = null;
        goto L6
    }

    protected abstract T parseCursor(Cursor r1);

    protected String safeText(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return "";
    L6:
        return r2;
    }

    @Override // com.tradplus.ads.base.db.api.cache.Store
    public void save(T... r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.length == 0) goto L34;
        int r1 = 0;
        if (r5.length != 1) goto L30;
        this.db.replace(this.table_name, null, convert(r5[0]));     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        th.printStackTrace();
        return;
    L30:
        beginTransaction();     // Catch: Throwable -> L18
        SQLiteStatement r0 = this.db.compileStatement(createInsertStateMentSql());     // Catch: Throwable -> L18
        int r2 = r5.length;     // Catch: Throwable -> L18
    L14:
        if (r1 >= r2) goto L16;
        bindStateMent(r0, r5[r1]);     // Catch: Throwable -> L18
        r0.executeInsert();     // Catch: Throwable -> L18
        r1 = r1 + 1;     // Catch: Throwable -> L18
        goto L14
    L16:
        setTransactionSuccessful();     // Catch: Throwable -> L18
    L20:
        endTransaction();
        return;
    L18:
        th = move-exception;
        th.printStackTrace();     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        endTransaction();
        throw th;
    }

    public void update(T... r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.length == 0) goto L34;
        int r1 = 0;
        if (r5.length != 1) goto L30;
        this.db.insertWithOnConflict(this.table_name, null, convert(r5[0]), 5);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        th.printStackTrace();
        return;
    L30:
        beginTransaction();     // Catch: Throwable -> L18
        SQLiteStatement r0 = this.db.compileStatement(createUpdateStatementSql());     // Catch: Throwable -> L18
        int r2 = r5.length;     // Catch: Throwable -> L18
    L14:
        if (r1 >= r2) goto L16;
        bindUpdateStatement(r0, r5[r1]);     // Catch: Throwable -> L18
        r0.executeUpdateDelete();     // Catch: Throwable -> L18
        r1 = r1 + 1;     // Catch: Throwable -> L18
        goto L14
    L16:
        setTransactionSuccessful();     // Catch: Throwable -> L18
    L20:
        endTransaction();
        return;
    L18:
        th = move-exception;
        th.printStackTrace();     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        endTransaction();
        throw th;
    }
}
