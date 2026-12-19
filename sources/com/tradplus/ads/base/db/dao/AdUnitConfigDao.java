package com.tradplus.ads.base.db.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.tradplus.ads.base.db.entity.AdUnitConfig;

/* JADX INFO: loaded from: classes4.dex */
public class AdUnitConfigDao extends BaseDao<AdUnitConfig> {
    public AdUnitConfigDao() {
    }

    public AdUnitConfigDao(SQLiteDatabase r1) {
        super(r1);
    }

    /* JADX INFO: renamed from: bindStateMent, reason: avoid collision after fix types in other method */
    protected void bindStateMent2(SQLiteStatement r5, AdUnitConfig r6) {
        r5.bindString(1, r6.getId());
        String r1 = "";
        if (r6.getVersion_name() != null) goto L5;
        String r0 = "";
    L6:
        r5.bindString(2, r0);
        r5.bindLong(3, r6.getCreate_time());
        if (r6.getBean() == null) goto L10;
        r1 = r6.getBean();
    L10:
        r5.bindString(4, r1);
        return;
    L5:
        r0 = r6.getVersion_name();
        goto L6
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindStateMent(SQLiteStatement r1, AdUnitConfig r2) {
        bindStateMent2(r1, r2);
    }

    /* JADX INFO: renamed from: bindUpdateStatement, reason: avoid collision after fix types in other method */
    protected void bindUpdateStatement2(SQLiteStatement r3, AdUnitConfig r4) {
        r3.bindString(1, safeText(r4.getBean()));
        r3.bindString(2, safeText(r4.getId()));
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindUpdateStatement(SQLiteStatement r1, AdUnitConfig r2) {
        bindUpdateStatement2(r1, r2);
    }

    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    protected ContentValues convert2(AdUnitConfig r4) {
        ContentValues r0 = new ContentValues();
        r0.put("id", r4.getId());
        r0.put("version_name", r4.getVersion_name());
        r0.put("create_time", Long.valueOf(r4.getCreate_time()));
        r0.put("bean", r4.getBean());
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ ContentValues convert(AdUnitConfig r1) {
        return convert2(r1);
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createInsertStateMentSql() {
        return "insert or replace into \"" + this.table_name + "\"(\"id\", \"version_name\", \"create_time\", \"bean\") values(?, ?, ?, ?)";
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createUpdateStatementSql() {
        return "update \"" + this.table_name + "\" set \"bean\"=? where \"" + this.id_name + "\"=?";
    }

    /* JADX INFO: renamed from: getId, reason: avoid collision after fix types in other method */
    protected String getId2(AdUnitConfig r1) {
        return r1.getId();
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ String getId(AdUnitConfig r1) {
        return getId2(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected AdUnitConfig parseCursor(Cursor r4) {
        AdUnitConfig r0 = new AdUnitConfig();
        r0.setId(r4.getString(r4.getColumnIndex("id")));
        r0.setCreate_time(r4.getLong(r4.getColumnIndex("create_time")));
        r0.setVersion_name(r4.getString(r4.getColumnIndex("version_name")));
        r0.setBean(r4.getString(r4.getColumnIndex("bean")));
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ AdUnitConfig parseCursor(Cursor r1) {
        return parseCursor(r1);
    }
}
