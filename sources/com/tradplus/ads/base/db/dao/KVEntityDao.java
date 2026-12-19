package com.tradplus.ads.base.db.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.tradplus.ads.base.db.entity.KVEntity;

/* JADX INFO: loaded from: classes4.dex */
public class KVEntityDao extends BaseDao<KVEntity> {
    public KVEntityDao() {
    }

    public KVEntityDao(SQLiteDatabase r1) {
        super(r1);
    }

    /* JADX INFO: renamed from: bindStateMent, reason: avoid collision after fix types in other method */
    protected void bindStateMent2(SQLiteStatement r3, KVEntity r4) {
        r3.bindString(1, r4.getKey());
        r3.bindString(2, r4.getValue());
        r3.bindString(3, r4.getType());
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindStateMent(SQLiteStatement r1, KVEntity r2) {
        bindStateMent2(r1, r2);
    }

    /* JADX INFO: renamed from: bindUpdateStatement, reason: avoid collision after fix types in other method */
    protected void bindUpdateStatement2(SQLiteStatement r3, KVEntity r4) {
        r3.bindString(1, r4.getValue());
        r3.bindString(2, r4.getType());
        r3.bindString(3, r4.getKey());
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindUpdateStatement(SQLiteStatement r1, KVEntity r2) {
        bindUpdateStatement2(r1, r2);
    }

    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    protected ContentValues convert2(KVEntity r4) {
        ContentValues r0 = new ContentValues();
        r0.put("key", r4.getKey());
        r0.put("value", r4.getValue());
        r0.put("type", r4.getType());
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ ContentValues convert(KVEntity r1) {
        return convert2(r1);
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createInsertStateMentSql() {
        return "insert or replace into \"" + this.table_name + "\"(\"key\", \"value\", \"type\") values(?, ?, ?)";
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createUpdateStatementSql() {
        return "update \"" + this.table_name + "\" set \"value\"=?, \"type\"=? where \"" + this.id_name + "\"=?";
    }

    /* JADX INFO: renamed from: getId, reason: avoid collision after fix types in other method */
    protected String getId2(KVEntity r1) {
        return r1.getKey();
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ String getId(KVEntity r1) {
        return getId2(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected KVEntity parseCursor(Cursor r3) {
        KVEntity r0 = new KVEntity();
        r0.setKey(r3.getString(r3.getColumnIndex("key")));
        r0.setValue(r3.getString(r3.getColumnIndex("value")));
        r0.setType(r3.getString(r3.getColumnIndex("type")));
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ KVEntity parseCursor(Cursor r1) {
        return parseCursor(r1);
    }
}
