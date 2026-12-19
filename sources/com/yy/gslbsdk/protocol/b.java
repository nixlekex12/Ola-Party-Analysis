package com.yy.gslbsdk.protocol;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private String a;
    private int b;
    private long c;
    private long d;
    private List<String> e;
    private String f;
    private a g;
    private String h;
    private String i;
    private int j;
    private int k;
    private int l;
    private String m;
    private String n;
    public String[] o;

    public b() {
        this.e = new ArrayList();
        this.f = "";
        this.k = 0;
        this.l = 0;
        this.o = new String[0];
    }

    public void A(String r1) {
        this.n = r1;
    }

    public void B(String[] r1) {
        this.o = r1;
    }

    public void C(int r1) {
        this.k = r1;
    }

    public void D(int r1) {
        this.l = r1;
    }

    public void E(int r7) {
        this.b = r7;
        float r8 = r7;
        this.c = System.currentTimeMillis() + ((long) ((com.yy.gslbsdk.util.c.p * r8) * 1000.0f));
        this.d = System.currentTimeMillis() + ((long) ((r8 * com.yy.gslbsdk.util.c.q) * 1000.0f));
    }

    public void F(String r1) {
        this.i = r1;
    }

    public void G(String r1) {
        this.h = r1;
    }

    public void a(b r3) {
        this.a = r3.a;
        this.i = r3.i;
        this.h = r3.h;
        this.b = r3.b;
        this.d = r3.d;
        this.c = r3.c;
        this.g = r3.g;
        List<String> r0 = r3.e;
        if (r0 != null) goto L5;
        ArrayList r1 = new ArrayList();
    L6:
        this.e = r1;
        this.f = r3.f;
        this.k = r3.k;
        this.l = r3.l;
        this.m = r3.m;
        this.n = r3.n;
        this.o = r3.o;
        return;
    L5:
        r1 = new ArrayList(r0);
        goto L6
    }

    public a b() {
        return this.g;
    }

    public String c() {
        if (this.g != null) goto L9;
    L8:
        return "";
    L9:
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L6
        r0.put("pe", this.g.a());     // Catch: Exception -> L6
        r0.put("re", this.g.b());     // Catch: Exception -> L6
        return r0.toString();
    L6:
        e = move-exception;
        com.yy.gslbsdk.util.e.b("DnsInfo", "getCmdStr() exception:" + e.getMessage());
        goto L8
    }

    public long d() {
        return this.c;
    }

    public String e() {
        return this.a;
    }

    public String f() {
        return this.f;
    }

    public List<String> g() {
        return this.e;
    }

    public int h() {
        return this.j;
    }

    public long i() {
        return this.d;
    }

    public String j() {
        return this.m;
    }

    public String k() {
        return this.n;
    }

    public String[] l() {
        return this.o;
    }

    public int m() {
        return this.k;
    }

    public int n() {
        return this.l;
    }

    public int o() {
        return this.b;
    }

    public String p() {
        return this.i;
    }

    public String q() {
        return this.h;
    }

    public void r(a r1) {
        this.g = r1;
    }

    public void s(String r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.equals("") == true) goto L19;
        JSONObject r2 = new JSONObject(r4);     // Catch: Exception -> L13
        this.g = new a();     // Catch: Exception -> L13
        if (r2.has("pe") == false) goto L10;
        this.g.c(r2.getBoolean("pe"));     // Catch: Exception -> L13
    L10:
        if (r2.has("re") == false) goto L20;
        this.g.d(r2.getBoolean("re"));     // Catch: Exception -> L13
        return;
    L20:
        return;
    L13:
        e = move-exception;
        com.yy.gslbsdk.util.e.b("DnsInfo", "setCmdStr() exception:" + e.getMessage());
        return;
    }

    public void t(long r1) {
        this.c = r1;
    }

    public String toString() {
        return this.a + ":[" + f() + "],ttl=" + String.valueOf(this.b) + ", status=" + String.valueOf(this.l);
    }

    public void u(String r1) {
        this.a = r1;
    }

    public void v(String r3) {
        if (r3 == null) goto L5;
        this.f = r3;
        String[] r4 = r3.split(",");
        ArrayList r0 = new ArrayList(r4.length);
        r0.addAll(Arrays.asList(r4));
        this.e = r0;
        return;
    }

    public void w(List<String> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        this.e = r4;
        int r5 = r4.size();
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L5:
        if (r1 >= r5) goto L10;
        r0.append(this.e.get(r1));
        if (r1 >= (r5 - 1)) goto L9;
        r0.append(",");
    L9:
        r1 = r1 + 1;
        goto L5
    L10:
        this.f = r0.toString();
    }

    public void x(int r1) {
        this.j = r1;
    }

    public void y(long r1) {
        this.d = r1;
    }

    public void z(String r1) {
        this.m = r1;
    }
}
