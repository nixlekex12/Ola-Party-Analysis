package com.yy.gslbsdk.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.yy.gslbsdk.util.e;

/* JADX INFO: loaded from: classes5.dex */
public class b extends SQLiteOpenHelper {
    public b(Context r1, String r2, SQLiteDatabase.CursorFactory r3, int r4) {
        super(r1, r2, r3, r4);
    }

    private void a(SQLiteDatabase r2) {
        r2.execSQL("CREATE TABLE IF NOT EXISTS gslb_hijack(_id INTEGER PRIMARY KEY AUTOINCREMENT,host TEXT,nt INTEGER,uip TEXT,dnsip TEXT,hip TEXT)");
    }

    private void b(SQLiteDatabase r2) {
        r2.execSQL("CREATE TABLE IF NOT EXISTS gslb_host(_id INTEGER PRIMARY KEY AUTOINCREMENT,host TEXT,is_pre INTEGER,insert_time INTEGER)");
    }

    private void c(SQLiteDatabase r2) {
        r2.execSQL("CREATE TABLE IF NOT EXISTS gslb_result(_id INTEGER PRIMARY KEY AUTOINCREMENT,network TEXT,host TEXT,ip TEXT,ttl INTEGER,end_time INTEGER,cmd TEXT,update_time INTEGER,_view TEXT,uip TEXT,src INTEGER)");
        r2.execSQL("CREATE INDEX gslb_result_idx ON gslb_result(network,host)");
    }

    private void d(SQLiteDatabase r2) {
        r2.execSQL("CREATE TABLE IF NOT EXISTS gslb_result_v6(_id INTEGER PRIMARY KEY AUTOINCREMENT,network TEXT,host TEXT,ip TEXT,ttl INTEGER,end_time INTEGER,cmd TEXT,update_time INTEGER,_view TEXT,uip TEXT,src INTEGER)");
        r2.execSQL("CREATE INDEX gslb_result_v6_idx ON gslb_result_v6(network,host)");
    }

    private void e(SQLiteDatabase r2) {
        r2.execSQL("CREATE TABLE IF NOT EXISTS gslb_server(_id INTEGER PRIMARY KEY AUTOINCREMENT,isp INTEGER,ip TEXT,ver TEXT)");
    }

    private void g(SQLiteDatabase r2) {
        r2.execSQL("CREATE TABLE IF NOT EXISTS gslb_server_v6(_id INTEGER PRIMARY KEY AUTOINCREMENT,isp INTEGER,ip TEXT,ver TEXT)");
    }

    private void h(SQLiteDatabase r2) {
        r2.execSQL("DROP TABLE IF EXISTS gslb_delay");
    }

    private void i(SQLiteDatabase r2) {
        r2.execSQL("DROP TABLE IF EXISTS gslb_hijack");
    }

    private void j(SQLiteDatabase r2) {
        r2.execSQL("DROP TABLE IF EXISTS gslb_host");
        e.f("DBInitMgr", "DROP TABLE gslb_host");
    }

    private void k(SQLiteDatabase r2) {
        r2.execSQL("DROP TABLE IF EXISTS gslb_probe");
    }

    private void m(SQLiteDatabase r3) {
        r3.execSQL("DROP INDEX gslb_result_idx ON gslb_result");     // Catch: Exception -> L4
    L5:
        r3.execSQL("DROP TABLE IF EXISTS gslb_result");
        return;
    L4:
        e.f("DBInitMgr", "drop index error");
        goto L5
    }

    private void n(SQLiteDatabase r3) {
        r3.execSQL("DROP INDEX gslb_result_v6_idx ON gslb_result_v6");     // Catch: Exception -> L4
    L5:
        r3.execSQL("DROP TABLE IF EXISTS gslb_result_v6");
        return;
    L4:
        e.f("DBInitMgr", "drop index error");
        goto L5
    }

    private void p(SQLiteDatabase r2) {
        r2.execSQL("DROP TABLE IF EXISTS gslb_server");
    }

    private void s(SQLiteDatabase r2) {
        r2.execSQL("DROP TABLE IF EXISTS gslb_server_v6");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r2) {
        b(r2);
        c(r2);
        d(r2);
        e(r2);
        g(r2);
        a(r2);
        e.d("DBInitMgr", "create all table");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r1, int r2, int r3) {
        j(r1);
        k(r1);
        m(r1);
        n(r1);
        p(r1);
        s(r1);
        h(r1);
        i(r1);
        onCreate(r1);
        e.d("DBInitMgr", "upgrade all table");
    }
}
