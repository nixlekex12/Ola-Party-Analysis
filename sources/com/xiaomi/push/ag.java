package com.xiaomi.push;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ag {
    private double a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f81a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f82a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<ap> f83a;
    private long b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f84b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    protected String h;
    private String i;
    private String j;

    public ag(String r4) {
        this.f82a = "";
        this.f83a = new ArrayList();
        this.a = 0.1d;
        this.j = "s.mi1.cc";
        this.b = 86400000;
        if (TextUtils.isEmpty(r4) == true) goto L7;
        this.f81a = System.currentTimeMillis();
        this.f83a.add(new ap(r4, -1));
        this.f82a = ak.m260a();
        this.f84b = r4;
        return;
    L7:
        throw new IllegalArgumentException("the host is empty");
    }

    private synchronized void c(String r3) {
        monitor-enter(this);
        Iterator<ap> r0 = this.f83a.iterator();     // Catch: Throwable -> L12
    L5:
        if (r0.hasNext() == false) goto L10;
        if (TextUtils.equals(r0.next().f100a, r3) == false) goto L5;
        r0.remove();     // Catch: Throwable -> L12
        goto L5
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized ag a(JSONObject r4) {
        monitor-enter(this);
        this.f82a = r4.optString("net");     // Catch: Throwable -> L10
        this.b = r4.getLong(RemoteMessageConst.TTL);     // Catch: Throwable -> L10
        this.a = r4.getDouble("pct");     // Catch: Throwable -> L10
        this.f81a = r4.getLong("ts");     // Catch: Throwable -> L10
        this.d = r4.optString("city");     // Catch: Throwable -> L10
        this.c = r4.optString("prv");     // Catch: Throwable -> L10
        this.g = r4.optString("cty");     // Catch: Throwable -> L10
        this.e = r4.optString("isp");     // Catch: Throwable -> L10
        this.f = r4.optString("ip");     // Catch: Throwable -> L10
        this.f84b = r4.optString("host");     // Catch: Throwable -> L10
        this.h = r4.optString("xf");     // Catch: Throwable -> L10
        JSONArray r5 = r4.getJSONArray("fbs");     // Catch: Throwable -> L10
        int r0 = 0;
    L5:
        if (r0 >= r5.length()) goto L8;
        a(new ap().a(r5.getJSONObject(r0)));     // Catch: Throwable -> L10
        r0 = r0 + 1;
        goto L5
    L8:
        monitor-exit(this);
        return this;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized String a() {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(this.i) == true) goto L9;
        String r0 = this.i;     // Catch: Throwable -> L17
        monitor-exit(this);
        return r0;
    L9:
        if (TextUtils.isEmpty(this.e) == false) goto L14;
        monitor-exit(this);
        return "hardcode_isp";
    L14:
        String r1 = ad.a(new String[]{this.e, this.c, this.d, this.g, this.f}, "_");     // Catch: Throwable -> L17
        this.i = r1;     // Catch: Throwable -> L17
        monitor-exit(this);
        return r1;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<String> m251a() {
        monitor-enter(this);
        ArrayList<String> r0 = a(false);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    public ArrayList<String> a(String r8) {
        if (TextUtils.isEmpty(r8) == true) goto L14;
        URL r0 = new URL(r8);
        if (TextUtils.equals(r0.getHost(), this.f84b) == false) goto L12;
        ArrayList<String> r9 = new ArrayList();
        Iterator<String> r1 = a(true).iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        ai r2 = ai.a(r1.next(), r0.getPort());
        r9.add(new URL(r0.getProtocol(), r2.m259a(), r2.a(), r0.getFile()).toString());
        goto L8
    L10:
        return r9;
    L12:
        throw new IllegalArgumentException("the url is not supported by the fallback");
    L14:
        throw new IllegalArgumentException("the url is empty.");
    }

    public synchronized ArrayList<String> a(boolean r9) {
        monitor-enter(this);
        int r0 = this.f83a.size();     // Catch: Throwable -> L17
        ap[] r1 = new ap[r0];     // Catch: Throwable -> L17
        this.f83a.toArray(r1);     // Catch: Throwable -> L17
        Arrays.sort(r1);     // Catch: Throwable -> L17
        ArrayList<String> r2 = new ArrayList();     // Catch: Throwable -> L17
        int r4 = 0;
    L4:
        if (r4 >= r0) goto L15;
        ap r5 = r1[r4];     // Catch: Throwable -> L17
        if (r9 == false) goto L9;
        String r6 = r5.f100a;     // Catch: Throwable -> L17
    L8:
        r2.add(r6);     // Catch: Throwable -> L17
        r4 = r4 + 1;
        goto L4
    L9:
        int r7 = r5.f100a.indexOf(":");     // Catch: Throwable -> L17
        if (r7 == (-1)) goto L12;
        r6 = r5.f100a.substring(0, r7);     // Catch: Throwable -> L17
        goto L8
    L12:
        r6 = r5.f100a;     // Catch: Throwable -> L17
        goto L8
    L15:
        monitor-exit(this);
        return r2;
    L17:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m252a() {
        monitor-enter(this);
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L10
        r0.put("net", this.f82a);     // Catch: Throwable -> L10
        r0.put(RemoteMessageConst.TTL, this.b);     // Catch: Throwable -> L10
        r0.put("pct", this.a);     // Catch: Throwable -> L10
        r0.put("ts", this.f81a);     // Catch: Throwable -> L10
        r0.put("city", this.d);     // Catch: Throwable -> L10
        r0.put("prv", this.c);     // Catch: Throwable -> L10
        r0.put("cty", this.g);     // Catch: Throwable -> L10
        r0.put("isp", this.e);     // Catch: Throwable -> L10
        r0.put("ip", this.f);     // Catch: Throwable -> L10
        r0.put("host", this.f84b);     // Catch: Throwable -> L10
        r0.put("xf", this.h);     // Catch: Throwable -> L10
        JSONArray r1 = new JSONArray();     // Catch: Throwable -> L10
        Iterator<ap> r2 = this.f83a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r2.hasNext() == false) goto L7;
        r1.put(r2.next().a());     // Catch: Throwable -> L10
        goto L5
    L7:
        r0.put("fbs", r1);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r0;
    L10:
        th = move-exception;
        throw th;
    }

    public void a(double r1) {
        this.a = r1;
    }

    public void a(long r4) {
        if (r4 <= 0) goto L7;
        this.b = r4;
        return;
    L7:
        throw new IllegalArgumentException("the duration is invalid " + r4);
    }

    synchronized void a(ap r2) {
        monitor-enter(this);
        c(r2.f100a);     // Catch: Throwable -> L6
        this.f83a.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m253a(String r2) {
        monitor-enter(this);
        a(new ap(r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void a(String r9, int r10, long r11, long r13, Exception r15) {
        a(r9, new af(r10, r11, r13, r15));
    }

    public void a(String r8, long r9, long r11) {
        b(new URL(r8).getHost(), r9, r11);     // Catch: MalformedURLException -> L4
        return;
    }

    public void a(String r9, long r10, long r12, Exception r14) {
        b(new URL(r9).getHost(), r10, r12, r14);     // Catch: MalformedURLException -> L4
        return;
    }

    public synchronized void a(String r4, af r5) {
        monitor-enter(this);
        Iterator<ap> r0 = this.f83a.iterator();     // Catch: Throwable -> L11
    L5:
        if (r0.hasNext() == false) goto L9;
        ap r1 = r0.next();     // Catch: Throwable -> L11
        if (TextUtils.equals(r4, r1.f100a) == false) goto L5;
        r1.a(r5);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized void a(String[] r6) {
        monitor-enter(this);
        int r0 = this.f83a.size() - 1;     // Catch: Throwable -> L25
    L4:
        int r1 = 0;
        if (r0 < 0) goto L13;
        int r2 = r6.length;     // Catch: Throwable -> L25
    L7:
        if (r1 >= r2) goto L12;
        if (TextUtils.equals(this.f83a.get(r0).f100a, r6[r1]) == true) goto L10;
        r1 = r1 + 1;     // Catch: Throwable -> L25
        goto L7
    L10:
        this.f83a.remove(r0);     // Catch: Throwable -> L25
    L12:
        r0 = r0 - 1;     // Catch: Throwable -> L25
        goto L4
    L13:
        Iterator<ap> r3 = this.f83a.iterator();     // Catch: Throwable -> L25
        int r4 = 0;
    L15:
        if (r3.hasNext() == false) goto L19;
        int r5 = r3.next().a;     // Catch: Throwable -> L25
        if (r5 <= r4) goto L15;
        r4 = r5;
    L19:
        if (r1 >= r6.length) goto L23;
        a(new ap(r6[r1], (r6.length + r4) - r1));     // Catch: Throwable -> L25
        r1 = r1 + 1;
        goto L19
    L23:
        monitor-exit(this);
        return;
    L25:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m254a() {
        return TextUtils.equals(this.f82a, ak.m260a());
    }

    public boolean a(ag r2) {
        return TextUtils.equals(this.f82a, r2.f82a);
    }

    public void b(String r1) {
        this.j = r1;
    }

    public void b(String r9, long r10, long r12) {
        a(r9, 0, r10, r12, null);
    }

    public void b(String r9, long r10, long r12, Exception r14) {
        a(r9, -1, r10, r12, r14);
    }

    public boolean b() {
        if ((System.currentTimeMillis() - this.f81a) >= this.b) goto L5;
        return true;
    L5:
        return false;
    }

    boolean c() {
        long r0 = this.b;
        if (864000000 < r0) goto L6;
        r0 = 864000000;
    L6:
        long r2 = System.currentTimeMillis();
        long r4 = this.f81a;
        if ((r2 - r4) <= r0) goto L9;
    L14:
        return true;
    L9:
        if ((r2 - r4) > this.b) goto L11;
    L13:
        return false;
    L11:
        if (this.f82a.startsWith("WIFI-") == false) goto L13;
        goto L13
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.f82a);
        r0.append("\n");
        r0.append(a());
        Iterator<ap> r2 = this.f83a.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        ap r3 = r2.next();
        r0.append("\n");
        r0.append(r3.toString());
        goto L4
    L6:
        r0.append("\n");
        return r0.toString();
    }
}
