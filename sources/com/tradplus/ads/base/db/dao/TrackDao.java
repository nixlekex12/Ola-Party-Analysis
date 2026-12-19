package com.tradplus.ads.base.db.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.tradplus.ads.base.db.entity.Tracks;

/* JADX INFO: loaded from: classes4.dex */
public class TrackDao extends BaseDao<Tracks> {
    public TrackDao() {
    }

    public TrackDao(SQLiteDatabase r1) {
        super(r1);
    }

    /* JADX INFO: renamed from: bindStateMent, reason: avoid collision after fix types in other method */
    protected void bindStateMent2(SQLiteStatement r4, Tracks r5) {
        r4.bindString(1, safeText(r5.getId()));
        r4.bindString(2, safeText(r5.getUrl()));
        r4.bindLong(3, r5.getCreate_time());
        r4.bindString(4, safeText(r5.getContent()));
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindStateMent(SQLiteStatement r1, Tracks r2) {
        bindStateMent2(r1, r2);
    }

    /* JADX INFO: renamed from: bindUpdateStatement, reason: avoid collision after fix types in other method */
    protected void bindUpdateStatement2(SQLiteStatement r3, Tracks r4) {
        r3.bindString(1, safeText(r4.getContent()));
        r3.bindString(2, safeText(r4.getId()));
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindUpdateStatement(SQLiteStatement r1, Tracks r2) {
        bindUpdateStatement2(r1, r2);
    }

    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    protected ContentValues convert2(Tracks r4) {
        ContentValues r0 = new ContentValues();
        r0.put("id", safeText(r4.getId()));
        r0.put(RemoteMessageConst.Notification.URL, safeText(r4.getUrl()));
        r0.put("create_time", Long.valueOf(r4.getCreate_time()));
        r0.put(RemoteMessageConst.Notification.CONTENT, safeText(r4.getContent()));
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ ContentValues convert(Tracks r1) {
        return convert2(r1);
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createInsertStateMentSql() {
        return "insert or replace into \"" + this.table_name + "\"(id, url, create_time, content) values(?, ?, ?, ?)";
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createUpdateStatementSql() {
        return "update \"" + this.table_name + "\" set \"content\"=? where " + this.id_name + "=?";
    }

    /* JADX INFO: renamed from: getId, reason: avoid collision after fix types in other method */
    protected String getId2(Tracks r1) {
        return r1.getId();
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ String getId(Tracks r1) {
        return getId2(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected Tracks parseCursor(Cursor r4) {
        Tracks r0 = new Tracks();
        r0.setId(r4.getString(r4.getColumnIndex("id")));
        r0.setCreate_time(r4.getLong(r4.getColumnIndex("create_time")));
        r0.setUrl(r4.getString(r4.getColumnIndex(RemoteMessageConst.Notification.URL)));
        r0.setContent(r4.getString(r4.getColumnIndex(RemoteMessageConst.Notification.CONTENT)));
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ Tracks parseCursor(Cursor r1) {
        return parseCursor(r1);
    }
}
