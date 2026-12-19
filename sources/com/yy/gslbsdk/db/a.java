package com.yy.gslbsdk.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.gslbsdk.util.c;
import com.yy.gslbsdk.util.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static volatile a c;
    private SQLiteDatabase a;
    private b b;

    static {
    }

    private a(Context r9) {
        b r4 = new b(r9, c.h, null, c.i);     // Catch: SQLiteException -> L5
        this.b = r4;     // Catch: SQLiteException -> L5
        this.a = r4.getWritableDatabase();     // Catch: SQLiteException -> L5
        boolean r5 = false;
    L7:
        if (r5 == true) goto L34;
        return;
    L34:
        b r6 = this.b;     // Catch: Throwable -> L18 Exception -> L20
        if (r6 == null) goto L12;
        r6.close();     // Catch: Throwable -> L18 Exception -> L20
    L12:
        SQLiteDatabase r7 = this.a;     // Catch: Throwable -> L18 Exception -> L20
        if (r7 != null) goto L15;
    L17:
        r9.deleteDatabase(c.h);
        this.b = new b(r9, c.h, null, c.i);     // Catch: SQLiteException -> L25
        return;
    L25:
        e = move-exception;
        e.b("DBAccessMgr", String.format(Locale.US, "open db failed again. %s ", new Object[]{e.getMessage()}));
        return;
    L15:
        if (r7.isOpen() == false) goto L17;
        this.a.close();     // Catch: Throwable -> L18 Exception -> L20
    L20:
        e = move-exception;
        e.b("DBAccessMgr", String.format(Locale.US, "close db failed before open it again. %s ", new Object[]{e.getMessage()}));     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        r9.deleteDatabase(c.h);
        throw th;
    L5:
        e = move-exception;
        e.b("DBAccessMgr", String.format(Locale.US, "open db failed. %s ", new Object[]{e.getMessage()}));
        r5 = true;
        goto L7
    }

    private synchronized SQLiteDatabase p() {
        monitor-enter(this);
        SQLiteDatabase r0 = this.a;     // Catch: Throwable -> L9 Exception -> L11
        if (r0 != null) goto L6;
    L7:
        this.a = this.b.getWritableDatabase();     // Catch: Throwable -> L9 Exception -> L11
        e.a("DBAccessMgr", "get new writable database");     // Catch: Throwable -> L9 Exception -> L11
    L13:
        SQLiteDatabase r1 = this.a;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r1;
    L6:
        if (r0.isOpen() == true) goto L13;
    L11:
        e = move-exception;
        e.f("DBAccessMgr", "findDB fail: " + e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public static a u(Context r2) {
        if (c != null) goto L15;
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new a(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(a.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    public synchronized void A(List<ServerV6TB> r7) {
        monitor-enter(this);
        SQLiteDatabase r0 = p();     // Catch: Throwable -> L23
        if (r0 != null) goto L27;
    L16:
        if (r0 == null) goto L21;
        r0.endTransaction();     // Catch: Exception -> L19 Throwable -> L23
    L21:
        monitor-exit(this);
        return;
    L27:
        r0.beginTransaction();     // Catch: Throwable -> L13
        r0.delete("gslb_server_v6", null, null);     // Catch: Throwable -> L13
        if (r7 == null) goto L11;
        Iterator<ServerV6TB> r8 = r7.iterator();     // Catch: Throwable -> L13
    L9:
        if (r8.hasNext() == false) goto L11;
        ServerV6TB r1 = r8.next();     // Catch: Throwable -> L13
        ContentValues r3 = new ContentValues();     // Catch: Throwable -> L13
        r3.put("isp", Integer.valueOf(r1.getIsp()));     // Catch: Throwable -> L13
        r3.put("ip", r1.getIp());     // Catch: Throwable -> L13
        r3.put("ver", Integer.valueOf(r1.getVer()));     // Catch: Throwable -> L13
        r0.insert("gslb_server_v6", null, r3);     // Catch: Throwable -> L13
    L11:
        r0.setTransactionSuccessful();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        r0.endTransaction();     // Catch: Exception -> L19 Throwable -> L23
        throw th;     // Catch: Exception -> L19 Throwable -> L23
    L19:
        e = move-exception;
        e.f("DBAccessMgr", "replaceServers fail: " + e);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    public synchronized int B(HostTB r7) {
        monitor-enter(this);
        ContentValues r0 = new ContentValues();     // Catch: Throwable -> L19
        if (r7.getHost() == null) goto L7;
        r0.put("host", r7.getHost());     // Catch: Throwable -> L19
    L7:
        if (r7.getIsPre() == (-1)) goto L10;
        r0.put("is_pre", Integer.valueOf(r7.getIsPre()));     // Catch: Throwable -> L19
    L10:
        if (r7.getInsertTime() == (-1)) goto L12;
        r0.put("insert_time", Long.valueOf(r7.getInsertTime()));     // Catch: Throwable -> L19
    L12:
        int r1 = 0;
        r1 = p().update("gslb_host", r0, "_id=?", new String[]{String.valueOf(r7.getId())});     // Catch: Exception -> L15 Throwable -> L19
    L17:
        monitor-exit(this);
        return r1;
    L15:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    public synchronized int C(ResultTB r8) {
        monitor-enter(this);
        ContentValues r0 = new ContentValues();     // Catch: Throwable -> L37
        if (r8.getNetwork() == null) goto L7;
        r0.put("network", r8.getNetwork());     // Catch: Throwable -> L37
    L7:
        if (r8.getHost() == null) goto L10;
        r0.put("host", r8.getHost());     // Catch: Throwable -> L37
    L10:
        if (r8.getIp() == null) goto L13;
        r0.put("ip", r8.getIp());     // Catch: Throwable -> L37
    L13:
        if (r8.getTtl() == (-1)) goto L16;
        r0.put(RemoteMessageConst.TTL, Integer.valueOf(r8.getTtl()));     // Catch: Throwable -> L37
    L16:
        if (r8.getEndTime() == (-1)) goto L19;
        r0.put("end_time", Long.valueOf(r8.getEndTime()));     // Catch: Throwable -> L37
    L19:
        if (r8.getCmd() == null) goto L22;
        r0.put("cmd", r8.getCmd());     // Catch: Throwable -> L37
    L22:
        if (r8.getUpdateTime() == (-1)) goto L25;
        r0.put("update_time", Long.valueOf(r8.getUpdateTime()));     // Catch: Throwable -> L37
    L25:
        if (r8.getView() == null) goto L28;
        r0.put("_view", r8.getView());     // Catch: Throwable -> L37
    L28:
        if (r8.getUip() == null) goto L30;
        r0.put("uip", r8.getUip());     // Catch: Throwable -> L37
    L30:
        int r1 = 0;
        r1 = p().update("gslb_result", r0, "_id=?", new String[]{String.valueOf(r8.getId())});     // Catch: Exception -> L33 Throwable -> L37
    L35:
        monitor-exit(this);
        return r1;
    L33:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        throw th;
    }

    public synchronized int D(ResultTB r8) {
        monitor-enter(this);
        ContentValues r0 = new ContentValues();     // Catch: Throwable -> L37
        if (r8.getNetwork() == null) goto L7;
        r0.put("network", r8.getNetwork());     // Catch: Throwable -> L37
    L7:
        if (r8.getHost() == null) goto L10;
        r0.put("host", r8.getHost());     // Catch: Throwable -> L37
    L10:
        if (r8.getIp() == null) goto L13;
        r0.put("ip", r8.getIp());     // Catch: Throwable -> L37
    L13:
        if (r8.getTtl() == (-1)) goto L16;
        r0.put(RemoteMessageConst.TTL, Integer.valueOf(r8.getTtl()));     // Catch: Throwable -> L37
    L16:
        if (r8.getEndTime() == (-1)) goto L19;
        r0.put("end_time", Long.valueOf(r8.getEndTime()));     // Catch: Throwable -> L37
    L19:
        if (r8.getCmd() == null) goto L22;
        r0.put("cmd", r8.getCmd());     // Catch: Throwable -> L37
    L22:
        if (r8.getUpdateTime() == (-1)) goto L25;
        r0.put("update_time", Long.valueOf(r8.getUpdateTime()));     // Catch: Throwable -> L37
    L25:
        if (r8.getView() == null) goto L28;
        r0.put("_view", r8.getView());     // Catch: Throwable -> L37
    L28:
        if (r8.getUip() == null) goto L30;
        r0.put("uip", r8.getUip());     // Catch: Throwable -> L37
    L30:
        int r1 = 0;
        r1 = p().update("gslb_result_v6", r0, "_id=?", new String[]{String.valueOf(r8.getId())});     // Catch: Exception -> L33 Throwable -> L37
    L35:
        monitor-exit(this);
        return r1;
    L33:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        throw th;
    }

    public synchronized Long a(HijackTB r5) {
        monitor-enter(this);
        ContentValues r0 = new ContentValues();     // Catch: Throwable -> L10
        r0.put("host", r5.getHost());     // Catch: Throwable -> L10
        r0.put("nt", Integer.valueOf(r5.getNt()));     // Catch: Throwable -> L10
        r0.put("uip", r5.getUip());     // Catch: Throwable -> L10
        r0.put("dnsip", r5.getDnsip());     // Catch: Throwable -> L10
        r0.put("hip", r5.getHip());     // Catch: Throwable -> L10
        long r6 = 0L;     // Catch: Throwable -> L10
        r6 = Long.valueOf(p().insert("gslb_hijack", null, r0));     // Catch: Exception -> L6 Throwable -> L10
    L8:
        monitor-exit(this);
        return r6;
    L6:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized Long b(HostTB r5) {
        monitor-enter(this);
        ContentValues r0 = new ContentValues();     // Catch: Throwable -> L10
        r0.put("host", r5.getHost());     // Catch: Throwable -> L10
        r0.put("insert_time", Long.valueOf(r5.getInsertTime()));     // Catch: Throwable -> L10
        r0.put("is_pre", Integer.valueOf(r5.getIsPre()));     // Catch: Throwable -> L10
        long r6 = 0L;     // Catch: Throwable -> L10
        r6 = Long.valueOf(p().insert("gslb_host", null, r0));     // Catch: Exception -> L6 Throwable -> L10
    L8:
        monitor-exit(this);
        return r6;
    L6:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized int c(List<ResultTB> r3, boolean r4) {
        monitor-enter(this);
        if (r3 != null) goto L27;
    L25:
        int r5 = 0;
    L20:
        monitor-exit(this);
        return r5;
    L27:
    L22:
        th = move-exception;
        throw th;
    L5:
        if (r3.isEmpty() == true) goto L25;
        SQLiteDatabase r0 = p();     // Catch: Throwable -> L22
        r0.beginTransaction();     // Catch: Exception -> L17 Throwable -> L22
        Iterator<ResultTB> r6 = r3.iterator();     // Catch: Throwable -> L14
    L10:
        if (r6.hasNext() == false) goto L12;
        d(r6.next(), r4);     // Catch: Throwable -> L14
        goto L10
    L12:
        r0.setTransactionSuccessful();     // Catch: Throwable -> L14
        r0.endTransaction();     // Catch: Exception -> L17 Throwable -> L22
    L14:
        th = move-exception;
        r0.endTransaction();     // Catch: Exception -> L17 Throwable -> L22
        throw th;     // Catch: Exception -> L17 Throwable -> L22
    L17:
        e = move-exception;
        e.c("DBAccessMgr", e);     // Catch: Throwable -> L22
        r5 = 8;
        goto L20
    }

    public synchronized Long d(ResultTB r3, boolean r4) {
        monitor-enter(this);
        List<ResultTB> r0 = v(r3.getNetwork(), r3.getHost());     // Catch: Throwable -> L14
        if (r0.isEmpty() == false) goto L8;
        Long r5 = g(r3);     // Catch: Throwable -> L14
        monitor-exit(this);
        return r5;
    L8:
        if (r4 == false) goto L12;
        r3.setId(r0.get(0).getId());     // Catch: Throwable -> L14
        C(r3);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return 0L;
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized int e(List<ResultTB> r3, boolean r4) {
        monitor-enter(this);
        if (r3 != null) goto L27;
    L25:
        int r5 = 0;
    L20:
        monitor-exit(this);
        return r5;
    L27:
    L22:
        th = move-exception;
        throw th;
    L5:
        if (r3.isEmpty() == true) goto L25;
        SQLiteDatabase r0 = p();     // Catch: Throwable -> L22
        r0.beginTransaction();     // Catch: Exception -> L17 Throwable -> L22
        Iterator<ResultTB> r6 = r3.iterator();     // Catch: Throwable -> L14
    L10:
        if (r6.hasNext() == false) goto L12;
        f(r6.next(), r4);     // Catch: Throwable -> L14
        goto L10
    L12:
        r0.setTransactionSuccessful();     // Catch: Throwable -> L14
        r0.endTransaction();     // Catch: Exception -> L17 Throwable -> L22
    L14:
        th = move-exception;
        r0.endTransaction();     // Catch: Exception -> L17 Throwable -> L22
        throw th;     // Catch: Exception -> L17 Throwable -> L22
    L17:
        e = move-exception;
        e.c("DBAccessMgr", e);     // Catch: Throwable -> L22
        r5 = 8;
        goto L20
    }

    public synchronized Long f(ResultTB r3, boolean r4) {
        monitor-enter(this);
        List<ResultTB> r0 = w(r3.getNetwork(), r3.getHost());     // Catch: Throwable -> L14
        if (r0.isEmpty() == false) goto L8;
        Long r5 = h(r3);     // Catch: Throwable -> L14
        monitor-exit(this);
        return r5;
    L8:
        if (r4 == false) goto L12;
        r3.setId(r0.get(0).getId());     // Catch: Throwable -> L14
        D(r3);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return 0L;
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized Long g(ResultTB r6) {
        monitor-enter(this);
        ContentValues r0 = new ContentValues();     // Catch: Throwable -> L12
        r0.put("network", r6.getNetwork());     // Catch: Throwable -> L12
        r0.put("host", r6.getHost());     // Catch: Throwable -> L12
        r0.put("ip", r6.getIp());     // Catch: Throwable -> L12
        r0.put(RemoteMessageConst.TTL, Integer.valueOf(r6.getTtl()));     // Catch: Throwable -> L12
        r0.put("end_time", Long.valueOf(r6.getEndTime()));     // Catch: Throwable -> L12
        r0.put("cmd", r6.getCmd());     // Catch: Throwable -> L12
        r0.put("update_time", Long.valueOf(r6.getUpdateTime()));     // Catch: Throwable -> L12
        r0.put("_view", r6.getView());     // Catch: Throwable -> L12
        r0.put("uip", r6.getUip());     // Catch: Throwable -> L12
        long r1 = 0;
        r1 = p().insert("gslb_result", null, r0);     // Catch: Exception -> L7 Throwable -> L12
    L9:
        Long r7 = Long.valueOf(r1);     // Catch: Throwable -> L12
        monitor-exit(this);
        return r7;
    L7:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized Long h(ResultTB r5) {
        monitor-enter(this);
        ContentValues r0 = new ContentValues();     // Catch: Throwable -> L10
        r0.put("network", r5.getNetwork());     // Catch: Throwable -> L10
        r0.put("host", r5.getHost());     // Catch: Throwable -> L10
        r0.put("ip", r5.getIp());     // Catch: Throwable -> L10
        r0.put(RemoteMessageConst.TTL, Integer.valueOf(r5.getTtl()));     // Catch: Throwable -> L10
        r0.put("end_time", Long.valueOf(r5.getEndTime()));     // Catch: Throwable -> L10
        r0.put("cmd", r5.getCmd());     // Catch: Throwable -> L10
        r0.put("update_time", Long.valueOf(r5.getUpdateTime()));     // Catch: Throwable -> L10
        r0.put("_view", r5.getView());     // Catch: Throwable -> L10
        r0.put("uip", r5.getUip());     // Catch: Throwable -> L10
        long r6 = 0L;     // Catch: Throwable -> L10
        r6 = Long.valueOf(p().insert("gslb_result_v6", null, r0));     // Catch: Exception -> L6 Throwable -> L10
    L8:
        monitor-exit(this);
        return r6;
    L6:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized int i() {
        monitor-enter(this);
        int r0 = p().delete("gslb_server", null, null);     // Catch: Throwable -> L6 Exception -> L8
        monitor-exit(this);
        return r0;
    L8:
        e = move-exception;
        e.f("DBAccessMgr", "clear server fail: " + e);     // Catch: Throwable -> L6
        return 0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized int j() {
        monitor-enter(this);
        int r0 = p().delete("gslb_server_v6", null, null);     // Catch: Throwable -> L6 Exception -> L8
        monitor-exit(this);
        return r0;
    L8:
        e = move-exception;
        e.f("DBAccessMgr", "clear server fail: " + e);     // Catch: Throwable -> L6
        return 0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized int k(HijackTB r6) {
        monitor-enter(this);
        LinkedList r0 = new LinkedList();     // Catch: Throwable -> L40
        LinkedList r1 = new LinkedList();     // Catch: Throwable -> L40
    L36:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L40
        return -1;
    L6:
        if (r6.getId() == (-1)) goto L9;
        r0.add("_id=?");     // Catch: Exception -> L36 Throwable -> L40
        r1.add(String.valueOf(r6.getId()));     // Catch: Exception -> L36 Throwable -> L40
    L9:
        if (r6.getHost() == null) goto L12;
        r0.add("host=?");     // Catch: Exception -> L36 Throwable -> L40
        r1.add(String.valueOf(r6.getHost()));     // Catch: Exception -> L36 Throwable -> L40
    L12:
        if (r6.getNt() == (-1)) goto L15;
        r0.add("nt=?");     // Catch: Exception -> L36 Throwable -> L40
        r1.add(String.valueOf(r6.getNt()));     // Catch: Exception -> L36 Throwable -> L40
    L15:
        if (r6.getUip() == null) goto L18;
        r0.add("uip=?");     // Catch: Exception -> L36 Throwable -> L40
        r1.add(String.valueOf(r6.getUip()));     // Catch: Exception -> L36 Throwable -> L40
    L18:
        if (r6.getDnsip() == null) goto L21;
        r0.add("dnsip=?");     // Catch: Exception -> L36 Throwable -> L40
        r1.add(String.valueOf(r6.getDnsip()));     // Catch: Exception -> L36 Throwable -> L40
    L21:
        if (r6.getHip() == null) goto L23;
        r0.add("hip=?");     // Catch: Exception -> L36 Throwable -> L40
        r1.add(String.valueOf(r6.getHip()));     // Catch: Exception -> L36 Throwable -> L40
    L23:
        String r7 = "";
        int r2 = 0;
        int r3 = 0;
    L25:
        if (r3 >= r0.size()) goto L43;
        r7 = r7 + ((String) r0.get(r3));     // Catch: Throwable -> L40
        if (r3 == (r0.size() - 1)) goto L29;
        r7 = r7 + " and ";     // Catch: Throwable -> L40
    L29:
        r3 = r3 + 1;
        goto L25
    L43:
        r2 = p().delete("gslb_hijack", r7, (String[]) r1.toArray(new String[0]));     // Catch: Exception -> L32 Throwable -> L40
    L34:
        monitor-exit(this);
        return r2;
    L32:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        throw th;
    }

    public synchronized int l(HostTB r6) {
        monitor-enter(this);
        LinkedList r0 = new LinkedList();     // Catch: Throwable -> L31
        LinkedList r1 = new LinkedList();     // Catch: Throwable -> L31
    L27:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L31
        return -1;
    L6:
        if (r6.getId() == (-1)) goto L9;
        r0.add("_id=?");     // Catch: Exception -> L27 Throwable -> L31
        r1.add(String.valueOf(r6.getId()));     // Catch: Exception -> L27 Throwable -> L31
    L9:
        if (r6.getHost() == null) goto L12;
        r0.add("host=?");     // Catch: Exception -> L27 Throwable -> L31
        r1.add(String.valueOf(r6.getHost()));     // Catch: Exception -> L27 Throwable -> L31
    L12:
        if (r6.getIsPre() == (-1)) goto L14;
        r0.add("is_pre=?");     // Catch: Exception -> L27 Throwable -> L31
        r1.add(String.valueOf(r6.getIsPre()));     // Catch: Exception -> L27 Throwable -> L31
    L14:
        String r7 = "";
        int r2 = 0;
        int r3 = 0;
    L16:
        if (r3 >= r0.size()) goto L34;
        r7 = r7 + ((String) r0.get(r3));     // Catch: Throwable -> L31
        if (r3 == (r0.size() - 1)) goto L20;
        r7 = r7 + " and ";     // Catch: Throwable -> L31
    L20:
        r3 = r3 + 1;
        goto L16
    L34:
        r2 = p().delete("gslb_host", r7, (String[]) r1.toArray(new String[0]));     // Catch: Exception -> L23 Throwable -> L31
    L25:
        monitor-exit(this);
        return r2;
    L23:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        throw th;
    }

    public synchronized int m(ResultTB r6) {
        monitor-enter(this);
        LinkedList r0 = new LinkedList();     // Catch: Throwable -> L34
        LinkedList r1 = new LinkedList();     // Catch: Throwable -> L34
    L30:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L34
        return -1;
    L6:
        if (r6.getId() == (-1)) goto L9;
        r0.add("_id=?");     // Catch: Exception -> L30 Throwable -> L34
        r1.add(String.valueOf(r6.getId()));     // Catch: Exception -> L30 Throwable -> L34
    L9:
        if (r6.getNetwork() == null) goto L12;
        r0.add("network=?");     // Catch: Exception -> L30 Throwable -> L34
        r1.add(String.valueOf(r6.getNetwork()));     // Catch: Exception -> L30 Throwable -> L34
    L12:
        if (r6.getHost() == null) goto L15;
        r0.add("host=?");     // Catch: Exception -> L30 Throwable -> L34
        r1.add(String.valueOf(r6.getHost()));     // Catch: Exception -> L30 Throwable -> L34
    L15:
        if (r6.getIp() == null) goto L17;
        r0.add("ip=?");     // Catch: Exception -> L30 Throwable -> L34
        r1.add(String.valueOf(r6.getIp()));     // Catch: Exception -> L30 Throwable -> L34
    L17:
        String r7 = "";
        int r2 = 0;
        int r3 = 0;
    L19:
        if (r3 >= r0.size()) goto L40;
        r7 = r7 + ((String) r0.get(r3));     // Catch: Throwable -> L34
        if (r3 == (r0.size() - 1)) goto L23;
        r7 = r7 + " and ";     // Catch: Throwable -> L34
    L23:
        r3 = r3 + 1;
        goto L19
    L40:
        r2 = p().delete("gslb_result", r7, (String[]) r1.toArray(new String[0]));     // Catch: Exception -> L26 Throwable -> L34
    L28:
        monitor-exit(this);
        return r2;
    L26:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        throw th;
    }

    public synchronized int n(String r6) {
        monitor-enter(this);
        int r0 = 0;
        if (r6 != null) goto L25;
        monitor-exit(this);
        return 0;
    L25:
        LinkedList r1 = new LinkedList();     // Catch: Throwable -> L20
        LinkedList r2 = new LinkedList();     // Catch: Throwable -> L20
        r1.add("host=?");     // Catch: Throwable -> L20
        r2.add(r6);     // Catch: Throwable -> L20
        String r7 = "";
        int r3 = 0;
    L9:
        if (r3 >= r1.size()) goto L23;
        r7 = r7 + ((String) r1.get(r3));     // Catch: Throwable -> L20
        if (r3 == (r1.size() - 1)) goto L13;
        r7 = r7 + " and ";     // Catch: Throwable -> L20
    L13:
        r3 = r3 + 1;
        goto L9
    L23:
        r0 = p().delete("gslb_result", r7, (String[]) r2.toArray(new String[0]));     // Catch: Exception -> L16 Throwable -> L20
    L18:
        monitor-exit(this);
        return r0;
    L16:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    public synchronized int o(String r6) {
        monitor-enter(this);
        int r0 = 0;
        if (r6 != null) goto L25;
        monitor-exit(this);
        return 0;
    L25:
        LinkedList r1 = new LinkedList();     // Catch: Throwable -> L20
        LinkedList r2 = new LinkedList();     // Catch: Throwable -> L20
        r1.add("host=?");     // Catch: Throwable -> L20
        r2.add(r6);     // Catch: Throwable -> L20
        String r7 = "";
        int r3 = 0;
    L9:
        if (r3 >= r1.size()) goto L23;
        r7 = r7 + ((String) r1.get(r3));     // Catch: Throwable -> L20
        if (r3 == (r1.size() - 1)) goto L13;
        r7 = r7 + " and ";     // Catch: Throwable -> L20
    L13:
        r3 = r3 + 1;
        goto L9
    L23:
        r0 = p().delete("gslb_result_v6", r7, (String[]) r2.toArray(new String[0]));     // Catch: Exception -> L16 Throwable -> L20
    L18:
        monitor-exit(this);
        return r0;
    L16:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    public synchronized List<HostTB> q() {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L14
        Cursor r1 = p().query("gslb_host", null, null, null, null, null, "insert_time DESC");     // Catch: Exception -> L10 Throwable -> L14
        r1.moveToFirst();     // Catch: Exception -> L10 Throwable -> L14
    L6:
        if (r1.isAfterLast() == true) goto L8;
        HostTB r2 = new HostTB();     // Catch: Exception -> L10 Throwable -> L14
        r2.setId(r1.getInt(0));     // Catch: Exception -> L10 Throwable -> L14
        r2.setHost(r1.getString(1));     // Catch: Exception -> L10 Throwable -> L14
        r2.setIsPre(r1.getInt(2));     // Catch: Exception -> L10 Throwable -> L14
        r2.setInsertTime(r1.getLong(3));     // Catch: Exception -> L10 Throwable -> L14
        r0.add(r2);     // Catch: Exception -> L10 Throwable -> L14
        r1.moveToNext();     // Catch: Exception -> L10 Throwable -> L14
        goto L6
    L8:
        r1.close();     // Catch: Exception -> L10 Throwable -> L14
    L12:
        monitor-exit(this);
        return r0;
    L10:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized List<ServerTB> r() {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L14
        Cursor r1 = p().query("gslb_server", null, null, null, null, null, "_id");     // Catch: Exception -> L10 Throwable -> L14
        r1.moveToFirst();     // Catch: Exception -> L10 Throwable -> L14
    L6:
        if (r1.isAfterLast() == true) goto L8;
        ServerTB r2 = new ServerTB();     // Catch: Exception -> L10 Throwable -> L14
        r2.setId(r1.getInt(0));     // Catch: Exception -> L10 Throwable -> L14
        r2.setIsp(r1.getInt(1));     // Catch: Exception -> L10 Throwable -> L14
        r2.setIp(r1.getString(2));     // Catch: Exception -> L10 Throwable -> L14
        r2.setVer(r1.getInt(3));     // Catch: Exception -> L10 Throwable -> L14
        r0.add(r2);     // Catch: Exception -> L10 Throwable -> L14
        r1.moveToNext();     // Catch: Exception -> L10 Throwable -> L14
        goto L6
    L8:
        r1.close();     // Catch: Exception -> L10 Throwable -> L14
    L12:
        monitor-exit(this);
        return r0;
    L10:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized List<ServerV6TB> s() {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L14
        Cursor r1 = p().query("gslb_server_v6", null, null, null, null, null, "_id");     // Catch: Exception -> L10 Throwable -> L14
        r1.moveToFirst();     // Catch: Exception -> L10 Throwable -> L14
    L6:
        if (r1.isAfterLast() == true) goto L8;
        ServerV6TB r2 = new ServerV6TB();     // Catch: Exception -> L10 Throwable -> L14
        r2.setId(r1.getInt(0));     // Catch: Exception -> L10 Throwable -> L14
        r2.setIsp(r1.getInt(1));     // Catch: Exception -> L10 Throwable -> L14
        r2.setIp(r1.getString(2));     // Catch: Exception -> L10 Throwable -> L14
        r2.setVer(r1.getInt(3));     // Catch: Exception -> L10 Throwable -> L14
        r0.add(r2);     // Catch: Exception -> L10 Throwable -> L14
        r1.moveToNext();     // Catch: Exception -> L10 Throwable -> L14
        goto L6
    L8:
        r1.close();     // Catch: Exception -> L10 Throwable -> L14
    L12:
        monitor-exit(this);
        return r0;
    L10:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized List<HostTB> t(String r12) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L14
        Cursor r13 = p().query("gslb_host", null, "host=?", new String[]{String.valueOf(r12)}, null, null, null);     // Catch: Exception -> L10 Throwable -> L14
        r13.moveToFirst();     // Catch: Exception -> L10 Throwable -> L14
    L6:
        if (r13.isAfterLast() == true) goto L8;
        HostTB r1 = new HostTB();     // Catch: Exception -> L10 Throwable -> L14
        r1.setId(r13.getInt(0));     // Catch: Exception -> L10 Throwable -> L14
        r1.setHost(r13.getString(1));     // Catch: Exception -> L10 Throwable -> L14
        r1.setIsPre(r13.getInt(2));     // Catch: Exception -> L10 Throwable -> L14
        r1.setInsertTime(r13.getLong(3));     // Catch: Exception -> L10 Throwable -> L14
        r0.add(r1);     // Catch: Exception -> L10 Throwable -> L14
        r13.moveToNext();     // Catch: Exception -> L10 Throwable -> L14
        goto L6
    L8:
        r13.close();     // Catch: Exception -> L10 Throwable -> L14
    L12:
        monitor-exit(this);
        return r0;
    L10:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized List<ResultTB> v(String r12, String r13) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L14
        Cursor r14 = p().query("gslb_result", null, "network=? and host=?", new String[]{r12, r13}, null, null, null);     // Catch: Exception -> L10 Throwable -> L14
        r14.moveToFirst();     // Catch: Exception -> L10 Throwable -> L14
    L6:
        if (r14.isAfterLast() == true) goto L8;
        ResultTB r1 = new ResultTB();     // Catch: Exception -> L10 Throwable -> L14
        r1.setId(r14.getInt(0));     // Catch: Exception -> L10 Throwable -> L14
        r1.setNetwork(r14.getString(1));     // Catch: Exception -> L10 Throwable -> L14
        r1.setHost(r14.getString(2));     // Catch: Exception -> L10 Throwable -> L14
        r1.setIp(r14.getString(3));     // Catch: Exception -> L10 Throwable -> L14
        r1.setTtl(r14.getInt(4));     // Catch: Exception -> L10 Throwable -> L14
        r1.setEndTime(r14.getLong(5));     // Catch: Exception -> L10 Throwable -> L14
        r1.setCmd(r14.getString(6));     // Catch: Exception -> L10 Throwable -> L14
        r1.setUpdateTime(r14.getLong(7));     // Catch: Exception -> L10 Throwable -> L14
        r1.setView(r14.getString(8));     // Catch: Exception -> L10 Throwable -> L14
        r1.setUip(r14.getString(9));     // Catch: Exception -> L10 Throwable -> L14
        r1.setSource(r14.getInt(10));     // Catch: Exception -> L10 Throwable -> L14
        r0.add(r1);     // Catch: Exception -> L10 Throwable -> L14
        r14.moveToNext();     // Catch: Exception -> L10 Throwable -> L14
        goto L6
    L8:
        r14.close();     // Catch: Exception -> L10 Throwable -> L14
    L12:
        monitor-exit(this);
        return r0;
    L10:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized List<ResultTB> w(String r12, String r13) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L14
        Cursor r14 = p().query("gslb_result_v6", null, "network=? and host=?", new String[]{r12, r13}, null, null, null);     // Catch: Exception -> L10 Throwable -> L14
        r14.moveToFirst();     // Catch: Exception -> L10 Throwable -> L14
    L6:
        if (r14.isAfterLast() == true) goto L8;
        ResultTB r1 = new ResultTB();     // Catch: Exception -> L10 Throwable -> L14
        r1.setId(r14.getInt(0));     // Catch: Exception -> L10 Throwable -> L14
        r1.setNetwork(r14.getString(1));     // Catch: Exception -> L10 Throwable -> L14
        r1.setHost(r14.getString(2));     // Catch: Exception -> L10 Throwable -> L14
        r1.setIp(r14.getString(3));     // Catch: Exception -> L10 Throwable -> L14
        r1.setTtl(r14.getInt(4));     // Catch: Exception -> L10 Throwable -> L14
        r1.setEndTime(r14.getLong(5));     // Catch: Exception -> L10 Throwable -> L14
        r1.setCmd(r14.getString(6));     // Catch: Exception -> L10 Throwable -> L14
        r1.setUpdateTime(r14.getLong(7));     // Catch: Exception -> L10 Throwable -> L14
        r1.setView(r14.getString(8));     // Catch: Exception -> L10 Throwable -> L14
        r1.setUip(r14.getString(9));     // Catch: Exception -> L10 Throwable -> L14
        r1.setSource(r14.getInt(10));     // Catch: Exception -> L10 Throwable -> L14
        r0.add(r1);     // Catch: Exception -> L10 Throwable -> L14
        r14.moveToNext();     // Catch: Exception -> L10 Throwable -> L14
        goto L6
    L8:
        r14.close();     // Catch: Exception -> L10 Throwable -> L14
    L12:
        monitor-exit(this);
        return r0;
    L10:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized List<ServerTB> x(int r10) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L14
        Cursor r11 = p().query("gslb_server", null, "isp=" + r10, null, null, null, "_id");     // Catch: Exception -> L10 Throwable -> L14
        r11.moveToFirst();     // Catch: Exception -> L10 Throwable -> L14
    L6:
        if (r11.isAfterLast() == true) goto L8;
        ServerTB r1 = new ServerTB();     // Catch: Exception -> L10 Throwable -> L14
        r1.setId(r11.getInt(0));     // Catch: Exception -> L10 Throwable -> L14
        r1.setIsp(r11.getInt(1));     // Catch: Exception -> L10 Throwable -> L14
        r1.setIp(r11.getString(2));     // Catch: Exception -> L10 Throwable -> L14
        r1.setVer(r11.getInt(3));     // Catch: Exception -> L10 Throwable -> L14
        r0.add(r1);     // Catch: Exception -> L10 Throwable -> L14
        r11.moveToNext();     // Catch: Exception -> L10 Throwable -> L14
        goto L6
    L8:
        r11.close();     // Catch: Exception -> L10 Throwable -> L14
    L12:
        monitor-exit(this);
        return r0;
    L10:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized List<ServerV6TB> y(int r10) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L14
        Cursor r11 = p().query("gslb_server_v6", null, "isp=" + r10, null, null, null, "_id");     // Catch: Exception -> L10 Throwable -> L14
        r11.moveToFirst();     // Catch: Exception -> L10 Throwable -> L14
    L6:
        if (r11.isAfterLast() == true) goto L8;
        ServerV6TB r1 = new ServerV6TB();     // Catch: Exception -> L10 Throwable -> L14
        r1.setId(r11.getInt(0));     // Catch: Exception -> L10 Throwable -> L14
        r1.setIsp(r11.getInt(1));     // Catch: Exception -> L10 Throwable -> L14
        r1.setIp(r11.getString(2));     // Catch: Exception -> L10 Throwable -> L14
        r1.setVer(r11.getInt(3));     // Catch: Exception -> L10 Throwable -> L14
        r0.add(r1);     // Catch: Exception -> L10 Throwable -> L14
        r11.moveToNext();     // Catch: Exception -> L10 Throwable -> L14
        goto L6
    L8:
        r11.close();     // Catch: Exception -> L10 Throwable -> L14
    L12:
        monitor-exit(this);
        return r0;
    L10:
        e = move-exception;
        e.g("DBAccessMgr", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized void z(List<ServerTB> r7) {
        monitor-enter(this);
        SQLiteDatabase r0 = p();     // Catch: Throwable -> L23
        if (r0 != null) goto L27;
    L16:
        if (r0 == null) goto L21;
        r0.endTransaction();     // Catch: Exception -> L19 Throwable -> L23
    L21:
        monitor-exit(this);
        return;
    L27:
        r0.beginTransaction();     // Catch: Throwable -> L13
        r0.delete("gslb_server", null, null);     // Catch: Throwable -> L13
        if (r7 == null) goto L11;
        Iterator<ServerTB> r8 = r7.iterator();     // Catch: Throwable -> L13
    L9:
        if (r8.hasNext() == false) goto L11;
        ServerTB r1 = r8.next();     // Catch: Throwable -> L13
        ContentValues r3 = new ContentValues();     // Catch: Throwable -> L13
        r3.put("isp", Integer.valueOf(r1.getIsp()));     // Catch: Throwable -> L13
        r3.put("ip", r1.getIp());     // Catch: Throwable -> L13
        r3.put("ver", Integer.valueOf(r1.getVer()));     // Catch: Throwable -> L13
        r0.insert("gslb_server", null, r3);     // Catch: Throwable -> L13
    L11:
        r0.setTransactionSuccessful();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        r0.endTransaction();     // Catch: Exception -> L19 Throwable -> L23
        throw th;     // Catch: Exception -> L19 Throwable -> L23
    L19:
        e = move-exception;
        e.f("DBAccessMgr", "replaceServers fail: " + e);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }
}
