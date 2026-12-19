package com.xiaomi.push.providers;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.xiaomi.channel.commonutils.logger.b;

/* JADX INFO: loaded from: classes4.dex */
public class a extends SQLiteOpenHelper {
    private static int a = 1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final Object f612a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String[] f613a = null;

    static {
        f612a = new Object();
        f613a = new String[]{"package_name", "TEXT", "message_ts", " LONG DEFAULT 0 ", "bytes", " LONG DEFAULT 0 ", "network_type", " INT DEFAULT -1 ", "rcv", " INT DEFAULT -1 ", "imsi", "TEXT"};
    }

    public a(Context r4) {
        super(r4, "traffic.db", null, a);
    }

    private void a(SQLiteDatabase r5) {
        StringBuilder r0 = new StringBuilder("CREATE TABLE traffic(_id INTEGER  PRIMARY KEY ,");
        int r1 = 0;
    L3:
        String[] r2 = f613a;
        if (r1 >= (r2.length - 1)) goto L8;
        if (r1 == 0) goto L7;
        r0.append(",");
    L7:
        r0.append(r2[r1]);
        r0.append(" ");
        r0.append(r2[r1 + 1]);
        r1 = r1 + 2;
        goto L3
    L8:
        r0.append(");");
        r5.execSQL(r0.toString());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r2) {
        Object r0 = f612a;
        monitor-enter(r0);
        a(r2);     // Catch: Throwable -> L6 SQLException -> L8
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L6
        return;
    L8:
        e = move-exception;
        b.a(e);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r1, int r2, int r3) {
    }
}
