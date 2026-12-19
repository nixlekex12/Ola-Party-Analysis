package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class cg implements ck {
    private String a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<cg> f252a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String[] f253a;
    private String b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String[] f254b;
    private String c;

    public cg(String r1, String r2, String[] r3, String[] r4) {
        this.a = r1;
        this.b = r2;
        this.f253a = r3;
        this.f254b = r4;
    }

    public cg(String r1, String r2, String[] r3, String[] r4, String r5, List<cg> r6) {
        this.a = r1;
        this.b = r2;
        this.f253a = r3;
        this.f254b = r4;
        this.c = r5;
        this.f252a = r6;
    }

    public static cg a(Bundle r10) {
        String r2 = r10.getString("ext_ele_name");
        String r3 = r10.getString("ext_ns");
        String r6 = r10.getString("ext_text");
        Bundle r0 = r10.getBundle("attributes");
        Set<String> r1 = r0.keySet();
        String[] r4 = new String[r1.size()];
        String[] r5 = new String[r1.size()];
        Iterator<String> r7 = r1.iterator();
        int r8 = 0;
        int r9 = 0;
    L4:
        if (r7.hasNext() == false) goto L7;
        String r11 = r7.next();
        r4[r9] = r11;
        r5[r9] = r0.getString(r11);
        r9 = r9 + 1;
        goto L4
    L7:
        if (r10.containsKey("children") == false) goto L12;
        Parcelable[] r12 = r10.getParcelableArray("children");
        ArrayList r13 = new ArrayList(r12.length);
        int r14 = r12.length;
    L9:
        if (r8 >= r14) goto L11;
        r13.add(a((Bundle) r12[r8]));
        r8 = r8 + 1;
        goto L9
    L11:
        ArrayList r15 = r13;
    L14:
        return new cg(r2, r3, r4, r5, r6, r15);
    L12:
        r15 = null;
        goto L14
    }

    public static Parcelable[] a(List<cg> r1) {
        return a((cg[]) r1.toArray(new cg[r1.size()]));
    }

    public static Parcelable[] a(cg[] r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Parcelable[] r0 = new Parcelable[r3.length];
        int r1 = 0;
    L7:
        if (r1 >= r3.length) goto L9;
        r0[r1] = r3[r1].m423a();
        r1 = r1 + 1;
        goto L7
    L9:
        return r0;
    }

    public Bundle a() {
        Bundle r0 = new Bundle();
        r0.putString("ext_ele_name", this.a);
        r0.putString("ext_ns", this.b);
        r0.putString("ext_text", this.c);
        Bundle r1 = new Bundle();
        String[] r2 = this.f253a;
        if (r2 != null) goto L5;
    L10:
        r0.putBundle("attributes", r1);
        List<cg> r3 = this.f252a;
        if (r3 != null) goto L13;
    L15:
        return r0;
    L13:
        if (r3.size() <= 0) goto L15;
        r0.putParcelableArray("children", a(this.f252a));
        goto L15
    L5:
        if (r2.length <= 0) goto L10;
        int r4 = 0;
    L7:
        String[] r5 = this.f253a;
        if (r4 >= r5.length) goto L10;
        r1.putString(r5[r4], this.f254b[r4]);
        r4 = r4 + 1;
        goto L7
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Parcelable m423a() {
        return a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m424a() {
        return this.a;
    }

    public String a(String r4) {
        if (r4 == null) goto L16;
        if (this.f253a == null) goto L13;
        int r0 = 0;
    L6:
        String[] r1 = this.f253a;
        if (r0 >= r1.length) goto L19;
        if (r4.equals(r1[r0]) == true) goto L11;
        r0 = r0 + 1;
        goto L6
    L11:
        return this.f254b[r0];
    L19:
        return null;
    L13:
        return null;
    L16:
        throw new IllegalArgumentException();
    }

    public void a(cg r2) {
        if (this.f252a != null) goto L6;
        this.f252a = new ArrayList();
    L6:
        if (this.f252a.contains(r2) == true) goto L9;
        this.f252a.add(r2);
        return;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m425a(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        r2 = cu.a(r2);
    L5:
        this.c = r2;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        if (TextUtils.isEmpty(this.c) == true) goto L7;
        return cu.b(this.c);
    L7:
        return this.c;
    }

    @Override // com.xiaomi.push.ck
    public String d() {
        StringBuilder r0 = new StringBuilder();
        r0.append("<");
        r0.append(this.a);
        if (TextUtils.isEmpty(this.b) == true) goto L5;
        r0.append(" ");
        r0.append("xmlns=");
        r0.append("\"");
        r0.append(this.b);
        r0.append("\"");
    L5:
        String[] r1 = this.f253a;
        if (r1 == null) goto L17;
        if (r1.length <= 0) goto L17;
        int r2 = 0;
    L11:
        if (r2 >= this.f253a.length) goto L17;
        if (TextUtils.isEmpty(this.f254b[r2]) == true) goto L15;
        r0.append(" ");
        r0.append(this.f253a[r2]);
        r0.append("=\"");
        r0.append(cu.a(this.f254b[r2]));
        r0.append("\"");
    L15:
        r2 = r2 + 1;
    L17:
        if (TextUtils.isEmpty(this.c) == true) goto L20;
        r0.append(">");
        r0.append(this.c);
    L19:
        r0.append("</");
        r0.append(this.a);
        r0.append(">");
    L30:
        return r0.toString();
    L20:
        List<cg> r3 = this.f252a;
        if (r3 != null) goto L23;
    L28:
        r0.append("/>");
        goto L30
    L23:
        if (r3.size() <= 0) goto L28;
        r0.append(">");
        Iterator<cg> r4 = this.f252a.iterator();
    L26:
        if (r4.hasNext() == false) goto L19;
        r0.append(r4.next().d());
        goto L26
    }

    public String toString() {
        return d();
    }
}
