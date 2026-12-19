package com.apm.insight.e.b;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.c;
import com.apm.insight.l.q;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> {
    protected final String a;
    protected final String b;

    protected a(String r2) {
        this.a = "_id";
        this.b = r2;
    }

    protected abstract ContentValues a(T r1);

    protected abstract HashMap<String, String> a();

    public void a(SQLiteDatabase r6) {
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L10
        r0.append("CREATE TABLE ");     // Catch: Throwable -> L10
        r0.append(this.b);     // Catch: Throwable -> L10
        r0.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");     // Catch: Throwable -> L10
        HashMap<String, String> r1 = a();     // Catch: Throwable -> L10
        if (r1 == null) goto L16;
        Iterator<String> r2 = r1.keySet().iterator();     // Catch: Throwable -> L10
    L6:
        if (r2.hasNext() == false) goto L8;
        String r3 = r2.next();     // Catch: Throwable -> L10
        r0.append(r3);     // Catch: Throwable -> L10
        r0.append(" ");     // Catch: Throwable -> L10
        r0.append(r1.get(r3));     // Catch: Throwable -> L10
        r0.append(",");     // Catch: Throwable -> L10
        goto L6
    L8:
        r0.delete(r0.length() - 1, r0.length());     // Catch: Throwable -> L10
        r0.append(")");     // Catch: Throwable -> L10
        r6.execSQL(r0.toString());     // Catch: Throwable -> L10
        return;
    L16:
        return;
    L10:
        th = move-exception;
        c.a().a("NPTH_CATCH", th);
    }

    public void a(SQLiteDatabase r3, T r4) {
        if (r3 == null) goto L11;
        if (r4 == null) goto L12;
        r3.insert(this.b, null, a(r4));     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        q.b(th);
        return;
    L12:
        return;
    }
}
