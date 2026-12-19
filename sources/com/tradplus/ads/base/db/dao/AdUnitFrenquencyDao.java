package com.tradplus.ads.base.db.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.tradplus.ads.base.db.entity.AdUnitFrenquency;

/* JADX INFO: loaded from: classes4.dex */
public class AdUnitFrenquencyDao extends BaseDao<AdUnitFrenquency> {
    public AdUnitFrenquencyDao() {
    }

    public AdUnitFrenquencyDao(SQLiteDatabase r1) {
        super(r1);
    }

    /* JADX INFO: renamed from: bindStateMent, reason: avoid collision after fix types in other method */
    protected void bindStateMent2(SQLiteStatement r4, AdUnitFrenquency r5) {
        r4.bindString(1, r5.getId());
        r4.bindLong(2, r5.getCreate_time());
        r4.bindString(3, r5.getVersion_name());
        r4.bindLong(4, r5.getTime_limit());
        r4.bindLong(5, r5.getTime());
        r4.bindLong(6, r5.getLoad_time());
        r4.bindLong(7, r5.getShow_time());
        r4.bindLong(8, r5.getShow_count());
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindStateMent(SQLiteStatement r1, AdUnitFrenquency r2) {
        bindStateMent2(r1, r2);
    }

    /* JADX INFO: renamed from: bindUpdateStatement, reason: avoid collision after fix types in other method */
    protected void bindUpdateStatement2(SQLiteStatement r4, AdUnitFrenquency r5) {
        r4.bindLong(1, r5.getTime_limit());
        r4.bindLong(2, r5.getTime());
        r4.bindLong(3, r5.getLoad_time());
        r4.bindLong(4, r5.getShow_time());
        r4.bindLong(5, r5.getShow_count());
        r4.bindString(6, r5.getId());
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindUpdateStatement(SQLiteStatement r1, AdUnitFrenquency r2) {
        bindUpdateStatement2(r1, r2);
    }

    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    protected ContentValues convert2(AdUnitFrenquency r4) {
        ContentValues r0 = new ContentValues();
        r0.put("id", r4.getId());
        r0.put("create_time", Long.valueOf(r4.getCreate_time()));
        r0.put("version_name", r4.getVersion_name());
        r0.put("time_limit", Integer.valueOf(r4.getTime_limit()));
        r0.put(CrashHianalyticsData.TIME, Integer.valueOf(r4.getTime()));
        r0.put("load_time", Long.valueOf(r4.getLoad_time()));
        r0.put("show_time", Long.valueOf(r4.getShow_time()));
        r0.put("show_count", Integer.valueOf(r4.getShow_count()));
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ ContentValues convert(AdUnitFrenquency r1) {
        return convert2(r1);
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createInsertStateMentSql() {
        return "insert or replace into \"" + this.table_name + "\"(\"id\", \"create_time\", \"version_name\", \"time_limit\", \"time\", \"load_time\", \"show_time\", \"show_count\") values(?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createUpdateStatementSql() {
        return "update \"" + this.table_name + "\" set \"time_limit\"=?, \"time\"=?, \"load_time\"=?, \"show_time\"=?, \"show_count\"=? where \"" + this.id_name + "\"=?";
    }

    /* JADX INFO: renamed from: getId, reason: avoid collision after fix types in other method */
    protected String getId2(AdUnitFrenquency r1) {
        return r1.getId();
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ String getId(AdUnitFrenquency r1) {
        return getId2(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected AdUnitFrenquency parseCursor(Cursor r4) {
        AdUnitFrenquency r0 = new AdUnitFrenquency();
        r0.setId(r4.getString(r4.getColumnIndex("id")));
        r0.setCreate_time(r4.getLong(r4.getColumnIndex("create_time")));
        r0.setVersion_name(r4.getString(r4.getColumnIndex("version_name")));
        r0.setTime_limit(r4.getInt(r4.getColumnIndex("time_limit")));
        r0.setTime(r4.getInt(r4.getColumnIndex(CrashHianalyticsData.TIME)));
        r0.setLoad_time(r4.getLong(r4.getColumnIndex("load_time")));
        r0.setShow_time(r4.getLong(r4.getColumnIndex("show_time")));
        r0.setShow_count(r4.getInt(r4.getColumnIndex("show_count")));
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ AdUnitFrenquency parseCursor(Cursor r1) {
        return parseCursor(r1);
    }
}
