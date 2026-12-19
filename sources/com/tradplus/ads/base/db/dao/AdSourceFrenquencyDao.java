package com.tradplus.ads.base.db.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.tradplus.ads.base.db.entity.AdSourceFrenquency;

/* JADX INFO: loaded from: classes4.dex */
public class AdSourceFrenquencyDao extends BaseDao<AdSourceFrenquency> {
    public AdSourceFrenquencyDao() {
    }

    public AdSourceFrenquencyDao(SQLiteDatabase r1) {
        super(r1);
    }

    /* JADX INFO: renamed from: bindStateMent, reason: avoid collision after fix types in other method */
    protected void bindStateMent2(SQLiteStatement r4, AdSourceFrenquency r5) {
        r4.bindString(1, safeText(r5.getId()));
        r4.bindLong(2, r5.getCreate_time());
        r4.bindString(3, safeText(r5.getVersion_name()));
        r4.bindString(4, safeText(r5.getDayTime()));
        r4.bindString(5, safeText(r5.getHourTime()));
        r4.bindLong(6, r5.getHourCount());
        r4.bindLong(7, r5.getDayCount());
        r4.bindLong(8, r5.getShowTime());
        r4.bindLong(9, r5.getCapping_day());
        r4.bindLong(10, r5.getCapping_hour());
        r4.bindLong(11, r5.getPacing_min());
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindStateMent(SQLiteStatement r1, AdSourceFrenquency r2) {
        bindStateMent2(r1, r2);
    }

    /* JADX INFO: renamed from: bindUpdateStatement, reason: avoid collision after fix types in other method */
    protected void bindUpdateStatement2(SQLiteStatement r4, AdSourceFrenquency r5) {
        r4.bindString(1, safeText(r5.getDayTime()));
        r4.bindString(2, safeText(r5.getHourTime()));
        r4.bindLong(3, r5.getHourCount());
        r4.bindLong(4, r5.getDayCount());
        r4.bindLong(5, r5.getShowTime());
        r4.bindLong(6, r5.getCapping_day());
        r4.bindLong(7, r5.getCapping_hour());
        r4.bindLong(8, r5.getPacing_min());
        r4.bindString(9, safeText(r5.getId()));
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindUpdateStatement(SQLiteStatement r1, AdSourceFrenquency r2) {
        bindUpdateStatement2(r1, r2);
    }

    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    protected ContentValues convert2(AdSourceFrenquency r4) {
        ContentValues r0 = new ContentValues();
        r0.put("id", r4.getId());
        r0.put("create_time", Long.valueOf(r4.getCreate_time()));
        r0.put("version_name", r4.getVersion_name());
        r0.put("dayTime", r4.getDayTime());
        r0.put("hourTime", r4.getHourTime());
        r0.put("hourCount", Integer.valueOf(r4.getHourCount()));
        r0.put("dayCount", Integer.valueOf(r4.getDayCount()));
        r0.put("showTime", Long.valueOf(r4.getShowTime()));
        r0.put("capping_day", Integer.valueOf(r4.getCapping_day()));
        r0.put("capping_hour", Integer.valueOf(r4.getCapping_hour()));
        r0.put("pacing_min", Integer.valueOf(r4.getPacing_min()));
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ ContentValues convert(AdSourceFrenquency r1) {
        return convert2(r1);
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createInsertStateMentSql() {
        return "insert or replace into \"" + this.table_name + "\"(\"id\", \"create_time\", \"version_name\", \"dayTime\", \"hourTime\", \"hourCount\", \"dayCount\", \"showTime\", \"capping_day\", \"capping_hour\", \"pacing_min\") values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createUpdateStatementSql() {
        return "update \"" + this.table_name + "\" set \"dayTime\"=?, \"hourTime\"=?, \"hourCount\"=?, \"dayCount\"=?, \"showTime\"=?, \"capping_day\"=?, \"capping_hour\"=?, \"pacing_min\"=? where \"" + this.id_name + "\"=?";
    }

    /* JADX INFO: renamed from: getId, reason: avoid collision after fix types in other method */
    protected String getId2(AdSourceFrenquency r1) {
        return r1.getId();
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ String getId(AdSourceFrenquency r1) {
        return getId2(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected AdSourceFrenquency parseCursor(Cursor r4) {
        AdSourceFrenquency r0 = new AdSourceFrenquency();
        r0.setId(r4.getString(r4.getColumnIndex("id")));
        r0.setCreate_time(r4.getLong(r4.getColumnIndex("create_time")));
        r0.setVersion_name(r4.getString(r4.getColumnIndex("version_name")));
        r0.setDayTime(r4.getString(r4.getColumnIndex("dayTime")));
        r0.setHourTime(r4.getString(r4.getColumnIndex("hourTime")));
        r0.setHourCount(r4.getInt(r4.getColumnIndex("hourCount")));
        r0.setDayCount(r4.getInt(r4.getColumnIndex("dayCount")));
        r0.setShowTime(r4.getLong(r4.getColumnIndex("showTime")));
        r0.setCapping_day(r4.getInt(r4.getColumnIndex("capping_day")));
        r0.setCapping_hour(r4.getInt(r4.getColumnIndex("capping_hour")));
        r0.setPacing_min(r4.getInt(r4.getColumnIndex("pacing_min")));
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ AdSourceFrenquency parseCursor(Cursor r1) {
        return parseCursor(r1);
    }
}
