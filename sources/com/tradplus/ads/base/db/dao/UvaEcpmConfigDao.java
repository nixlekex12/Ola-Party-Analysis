package com.tradplus.ads.base.db.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.tradplus.ads.base.db.entity.UvaEcpmConfig;

/* JADX INFO: loaded from: classes4.dex */
public class UvaEcpmConfigDao extends BaseDao<UvaEcpmConfig> {
    public UvaEcpmConfigDao() {
    }

    public UvaEcpmConfigDao(SQLiteDatabase r1) {
        super(r1);
    }

    /* JADX INFO: renamed from: bindStateMent, reason: avoid collision after fix types in other method */
    protected void bindStateMent2(SQLiteStatement r3, UvaEcpmConfig r4) {
        r3.bindString(1, safeText(r4.getId()));
        r3.bindString(2, safeText(r4.getBean()));
        r3.bindString(3, safeText(r4.getShow_ecpm()));
        r3.bindString(4, safeText(r4.getUva_ecpm()));
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindStateMent(SQLiteStatement r1, UvaEcpmConfig r2) {
        bindStateMent2(r1, r2);
    }

    /* JADX INFO: renamed from: bindUpdateStatement, reason: avoid collision after fix types in other method */
    protected void bindUpdateStatement2(SQLiteStatement r3, UvaEcpmConfig r4) {
        r3.bindString(1, r4.getBean());
        r3.bindString(2, r4.getShow_ecpm());
        r3.bindString(3, r4.getUva_ecpm());
        r3.bindString(4, safeText(r4.getId()));
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindUpdateStatement(SQLiteStatement r1, UvaEcpmConfig r2) {
        bindUpdateStatement2(r1, r2);
    }

    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    protected ContentValues convert2(UvaEcpmConfig r4) {
        ContentValues r0 = new ContentValues();
        r0.put("id", r4.getId());
        r0.put("bean", r4.getBean());
        r0.put("show_ecpm", r4.getShow_ecpm());
        r0.put("uva_ecpm", r4.getUva_ecpm());
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ ContentValues convert(UvaEcpmConfig r1) {
        return convert2(r1);
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createInsertStateMentSql() {
        return "insert or replace into \"" + this.table_name + "\"( \"id\",\"bean\",\"show_ecpm\",\"uva_ecpm\") values(?, ?, ?, ?)";
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createUpdateStatementSql() {
        return "update \"" + this.table_name + "\" set \"bean\"=?,\"show_ecpm\"=?,\"uva_ecpm\"=? where \"" + this.id_name + "\"=?";
    }

    /* JADX INFO: renamed from: getId, reason: avoid collision after fix types in other method */
    protected String getId2(UvaEcpmConfig r1) {
        return r1.getId();
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ String getId(UvaEcpmConfig r1) {
        return getId2(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected UvaEcpmConfig parseCursor(Cursor r3) {
        UvaEcpmConfig r0 = new UvaEcpmConfig();
        r0.setId(r3.getString(r3.getColumnIndex("id")));
        r0.setBean(r3.getString(r3.getColumnIndex("bean")));
        r0.setShow_ecpm(r3.getString(r3.getColumnIndex("show_ecpm")));
        r0.setShow_ecpm(r3.getString(r3.getColumnIndex("uva_ecpm")));
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ UvaEcpmConfig parseCursor(Cursor r1) {
        return parseCursor(r1);
    }
}
