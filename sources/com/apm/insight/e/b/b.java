package com.apm.insight.e.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.apm.insight.l.q;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class b extends a<com.apm.insight.e.a.a> {
    public b() {
        super("duplicatelog");
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    protected ContentValues a2(com.apm.insight.e.a.a r4) {
        ContentValues r0 = new ContentValues();
        r0.put("path", r4.a);
        r0.put("insert_time", Long.valueOf(r4.b));
        return r0;
    }

    @Override // com.apm.insight.e.b.a
    protected /* bridge */ /* synthetic */ ContentValues a(com.apm.insight.e.a.a r1) {
        return a2(r1);
    }

    @Override // com.apm.insight.e.b.a
    protected HashMap<String, String> a() {
        HashMap<String, String> r0 = new HashMap();
        r0.put("path", "TEXT");
        r0.put("insert_time", "INTEGER");
        r0.put("ext1", "TEXT");
        r0.put("ext2", "TEXT");
        return r0;
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(SQLiteDatabase r3, com.apm.insight.e.a.a r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (a(r3, r4.a) == true) goto L16;
        super.a(r3, r4);
        r3.execSQL("delete from " + this.b + " where _id in (select _id from " + this.b + " order by insert_time desc limit 1000 offset 500)");     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        q.b(e);
        return;
    }

    @Override // com.apm.insight.e.b.a
    public /* bridge */ /* synthetic */ void a(SQLiteDatabase r1, com.apm.insight.e.a.a r2) {
        a2(r1, r2);
    }

    public boolean a(SQLiteDatabase r11, String r12) {
        if (r11 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r12) == false) goto L21;
        return false;
    L21:
        Cursor r13 = r11.query(this.b, null, "path=?", new String[]{r12}, null, null, null);     // Catch: Throwable -> L13
        int r14 = r13.getCount();     // Catch: Throwable -> L13
        r13.close();     // Catch: Throwable -> L11
    L16:
        if (r14 <= 0) goto L24;
        return true;
    L24:
        return false;
    L11:
        th = th;
    L15:
        q.b(th);
    L13:
        th = th;
        r14 = 0;
        goto L15
    }
}
