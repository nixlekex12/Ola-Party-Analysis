package com.tradplus.ads.base.db.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.tradplus.ads.base.db.entity.EventSimplify;

/* JADX INFO: loaded from: classes4.dex */
public class SimplifyEventDao extends BaseDao<EventSimplify> {
    public SimplifyEventDao() {
    }

    public SimplifyEventDao(SQLiteDatabase r1) {
        super(r1);
    }

    /* JADX INFO: renamed from: bindStateMent, reason: avoid collision after fix types in other method */
    protected void bindStateMent2(SQLiteStatement r4, EventSimplify r5) {
        r4.bindString(1, r5.getId());
        r4.bindString(2, safeText(r5.getExtra()));
        r4.bindLong(3, r5.getCreate_time());
        r4.bindString(4, r5.getContent());
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindStateMent(SQLiteStatement r1, EventSimplify r2) {
        bindStateMent2(r1, r2);
    }

    /* JADX INFO: renamed from: bindUpdateStatement, reason: avoid collision after fix types in other method */
    protected void bindUpdateStatement2(SQLiteStatement r3, EventSimplify r4) {
        r3.bindString(1, safeText(r4.getExtra()));
        r3.bindString(2, r4.getContent());
        r3.bindString(3, r4.getId());
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ void bindUpdateStatement(SQLiteStatement r1, EventSimplify r2) {
        bindUpdateStatement2(r1, r2);
    }

    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    protected ContentValues convert2(EventSimplify r4) {
        ContentValues r0 = new ContentValues();
        r0.put("id", r4.getId());
        r0.put("extra", r4.getExtra());
        r0.put("create_time", Long.valueOf(r4.getCreate_time()));
        r0.put(RemoteMessageConst.Notification.CONTENT, r4.getContent());
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ ContentValues convert(EventSimplify r1) {
        return convert2(r1);
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createInsertStateMentSql() {
        return "insert or replace into \"" + this.table_name + "\"(\"id\", \"extra\", \"create_time\", \"content\") values(?, ?, ?, ?)";
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected String createUpdateStatementSql() {
        return "update \"" + this.table_name + "\" set \"extra\"=?, \"content\"=? where \"" + this.id_name + "\"=?";
    }

    /* JADX INFO: renamed from: getId, reason: avoid collision after fix types in other method */
    protected String getId2(EventSimplify r1) {
        return r1.getId();
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ String getId(EventSimplify r1) {
        return getId2(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected EventSimplify parseCursor(Cursor r4) {
        EventSimplify r0 = new EventSimplify();
        r0.setId(r4.getString(r4.getColumnIndex("id")));
        r0.setCreate_time(r4.getLong(r4.getColumnIndex("create_time")));
        r0.setExtra(r4.getString(r4.getColumnIndex("extra")));
        r0.setContent(r4.getString(r4.getColumnIndex(RemoteMessageConst.Notification.CONTENT)));
        return r0;
    }

    @Override // com.tradplus.ads.base.db.dao.BaseDao
    protected /* bridge */ /* synthetic */ EventSimplify parseCursor(Cursor r1) {
        return parseCursor(r1);
    }
}
