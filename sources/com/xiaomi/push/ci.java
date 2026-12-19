package com.xiaomi.push;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class ci extends cj {
    private boolean a;
    private String b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f257b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;

    public ci() {
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
    }

    public ci(Bundle r3) {
        super(r3);
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.b = r3.getString("ext_msg_type");
        this.d = r3.getString("ext_msg_lang");
        this.c = r3.getString("ext_msg_thread");
        this.e = r3.getString("ext_msg_sub");
        this.f = r3.getString("ext_msg_body");
        this.g = r3.getString("ext_body_encode");
        this.h = r3.getString("ext_msg_appid");
        this.a = r3.getBoolean("ext_msg_trans", false);
        this.f257b = r3.getBoolean("ext_msg_encrypt", false);
        this.i = r3.getString("ext_msg_seq");
        this.j = r3.getString("ext_msg_mseq");
        this.k = r3.getString("ext_msg_fseq");
        this.l = r3.getString("ext_msg_status");
    }

    @Override // com.xiaomi.push.cj
    public Bundle a() {
        Bundle r0 = super.a();
        if (TextUtils.isEmpty(this.b) == true) goto L5;
        r0.putString("ext_msg_type", this.b);
    L5:
        String r1 = this.d;
        if (r1 == null) goto L8;
        r0.putString("ext_msg_lang", r1);
    L8:
        String r2 = this.e;
        if (r2 == null) goto L11;
        r0.putString("ext_msg_sub", r2);
    L11:
        String r3 = this.f;
        if (r3 == null) goto L15;
        r0.putString("ext_msg_body", r3);
    L15:
        if (TextUtils.isEmpty(this.g) == true) goto L17;
        r0.putString("ext_body_encode", this.g);
    L17:
        String r4 = this.c;
        if (r4 == null) goto L20;
        r0.putString("ext_msg_thread", r4);
    L20:
        String r5 = this.h;
        if (r5 == null) goto L24;
        r0.putString("ext_msg_appid", r5);
    L24:
        if (this.a == false) goto L27;
        r0.putBoolean("ext_msg_trans", true);
    L27:
        if (TextUtils.isEmpty(this.i) == true) goto L30;
        r0.putString("ext_msg_seq", this.i);
    L30:
        if (TextUtils.isEmpty(this.j) == true) goto L33;
        r0.putString("ext_msg_mseq", this.j);
    L33:
        if (TextUtils.isEmpty(this.k) == true) goto L36;
        r0.putString("ext_msg_fseq", this.k);
    L36:
        if (this.f257b == false) goto L39;
        r0.putBoolean("ext_msg_encrypt", true);
    L39:
        if (TextUtils.isEmpty(this.l) == true) goto L41;
        r0.putString("ext_msg_status", this.l);
    L41:
        return r0;
    }

    @Override // com.xiaomi.push.cj
    /* JADX INFO: renamed from: a */
    public String mo427a() {
        StringBuilder r0 = new StringBuilder();
        r0.append("<message");
        if (p() == null) goto L6;
        r0.append(" xmlns=\"");
        r0.append(p());
        r0.append("\"");
    L6:
        if (this.d == null) goto L9;
        r0.append(" xml:lang=\"");
        r0.append(h());
        r0.append("\"");
    L9:
        if (j() == null) goto L12;
        r0.append(" id=\"");
        r0.append(j());
        r0.append("\"");
    L12:
        if (l() == null) goto L15;
        r0.append(" to=\"");
        r0.append(cu.a(l()));
        r0.append("\"");
    L15:
        if (TextUtils.isEmpty(d()) == true) goto L18;
        r0.append(" seq=\"");
        r0.append(d());
        r0.append("\"");
    L18:
        if (TextUtils.isEmpty(e()) == true) goto L21;
        r0.append(" mseq=\"");
        r0.append(e());
        r0.append("\"");
    L21:
        if (TextUtils.isEmpty(f()) == true) goto L24;
        r0.append(" fseq=\"");
        r0.append(f());
        r0.append("\"");
    L24:
        if (TextUtils.isEmpty(g()) == true) goto L27;
        r0.append(" status=\"");
        r0.append(g());
        r0.append("\"");
    L27:
        if (m() == null) goto L30;
        r0.append(" from=\"");
        r0.append(cu.a(m()));
        r0.append("\"");
    L30:
        if (k() == null) goto L33;
        r0.append(" chid=\"");
        r0.append(cu.a(k()));
        r0.append("\"");
    L33:
        if (this.a == false) goto L36;
        r0.append(" transient=\"true\"");
    L36:
        if (TextUtils.isEmpty(this.h) == true) goto L39;
        r0.append(" appid=\"");
        r0.append(c());
        r0.append("\"");
    L39:
        if (TextUtils.isEmpty(this.b) == true) goto L42;
        r0.append(" type=\"");
        r0.append(this.b);
        r0.append("\"");
    L42:
        if (this.f257b == false) goto L44;
        r0.append(" s=\"1\"");
    L44:
        r0.append(">");
        if (this.e == null) goto L48;
        r0.append("<subject>");
        r0.append(cu.a(this.e));
        r0.append("</subject>");
    L48:
        if (this.f == null) goto L54;
        r0.append("<body");
        if (TextUtils.isEmpty(this.g) == true) goto L52;
        r0.append(" encode=\"");
        r0.append(this.g);
        r0.append("\"");
    L52:
        r0.append(">");
        r0.append(cu.a(this.f));
        r0.append("</body>");
    L54:
        if (this.c == null) goto L57;
        r0.append("<thread>");
        r0.append(this.c);
        r0.append("</thread>");
    L57:
        if ("error".equalsIgnoreCase(this.b) == false) goto L61;
        cn r1 = m428a();
        if (r1 == null) goto L61;
        r0.append(r1.m431a());
    L61:
        r0.append(o());
        r0.append("</message>");
        return r0.toString();
    }

    public void a(String r1) {
        this.h = r1;
    }

    public void a(String r1, String r2) {
        this.f = r1;
        this.g = r2;
    }

    public void a(boolean r1) {
        this.a = r1;
    }

    public String b() {
        return this.b;
    }

    public void b(String r1) {
        this.i = r1;
    }

    public void b(boolean r1) {
        this.f257b = r1;
    }

    public String c() {
        return this.h;
    }

    public void c(String r1) {
        this.j = r1;
    }

    public String d() {
        return this.i;
    }

    public void d(String r1) {
        this.k = r1;
    }

    public String e() {
        return this.j;
    }

    public void e(String r1) {
        this.l = r1;
    }

    @Override // com.xiaomi.push.cj
    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L50:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L50;
        ci r6 = (ci) r5;
        if (super.equals(r6) == true) goto L13;
        return false;
    L13:
        String r2 = this.f;
        if (r2 == null) goto L19;
        if (r2.equals(r6.f) == false) goto L20;
    L21:
        String r3 = this.d;
        if (r3 == null) goto L27;
        if (r3.equals(r6.d) == false) goto L28;
    L29:
        String r4 = this.e;
        if (r4 == null) goto L35;
        if (r4.equals(r6.e) == false) goto L36;
    L37:
        String r7 = this.c;
        if (r7 == null) goto L43;
        if (r7.equals(r6.c) == true) goto L46;
    L44:
        return false;
    L46:
        if (this.b == r6.b) goto L51;
        return false;
    L51:
        return true;
    L43:
        if (r6.c == null) goto L46;
    L36:
        return false;
    L35:
        if (r6.e == null) goto L37;
    L28:
        return false;
    L27:
        if (r6.d == null) goto L29;
    L20:
        return false;
    L19:
        if (r6.f == null) goto L21;
        goto L20
    }

    public String f() {
        return this.k;
    }

    public void f(String r1) {
        this.b = r1;
    }

    public String g() {
        return this.l;
    }

    public void g(String r1) {
        this.e = r1;
    }

    public String h() {
        return this.d;
    }

    public void h(String r1) {
        this.f = r1;
    }

    @Override // com.xiaomi.push.cj
    public int hashCode() {
        String r0 = this.b;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        String r4 = this.f;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.c;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        String r10 = this.d;
        if (r10 == null) goto L17;
        int r11 = r10.hashCode();
    L18:
        int r12 = (r9 + r11) * 31;
        String r13 = this.e;
        if (r13 == null) goto L22;
        r1 = r13.hashCode();
    L22:
        return r12 + r1;
    L17:
        r11 = 0;
        goto L18
    L13:
        r8 = 0;
        goto L14
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public void i(String r1) {
        this.c = r1;
    }

    public void j(String r1) {
        this.d = r1;
    }
}
