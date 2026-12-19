package com.huawei.hms.hatool;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class t {
    public List<q> a;
    public String b;
    public String c;
    public String d;

    public t(List<q> r1, String r2, String r3, String r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public void a() {
        if ("_default_config_tag".equals(this.c) == false) goto L23;
        ArrayList r0 = new ArrayList();
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        Iterator<q> r5 = this.a.iterator();
    L6:
        if (r5.hasNext() == false) goto L22;
        q r6 = r5.next();
        String r11 = r6.c();
        if (TextUtils.isEmpty(r11) == true) goto L21;
        if ("oper".equals(r11) == true) goto L21;
        if ("maint".equals(r11) == true) goto L14;
        if ("preins".equals(r11) == true) goto L17;
        if ("diffprivacy".equals(r11) == false) goto L6;
        r3.add(r6);
        goto L6
    L17:
        r2.add(r6);
        goto L6
    L14:
        r0.add(r6);
    L21:
        r4.add(r6);
        goto L6
    L22:
        a(r4, "oper", "_default_config_tag");
        a(r0, "maint", "_default_config_tag");
        a(r2, "preins", "_default_config_tag");
        a(r3, "diffprivacy", "_default_config_tag");
        return;
    L23:
        a(this.a, this.c, this.b);
    }

    public final void a(List<q> r13, String r14, String r15) {
        if (r13.isEmpty() == false) goto L5;
        return;
    L5:
        int r0 = (r13.size() / 500) + 1;
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L18;
        int r2 = r1 * 500;
        List<q> r3 = r13.subList(r2, Math.min(r13.size(), r2 + 500));
        String r11 = UUID.randomUUID().toString().replace("-", "");
        long r4 = System.currentTimeMillis();
        long r5 = ((long) c.b(r15, r14)) * 86400000;
        ArrayList r10 = new ArrayList();
        Iterator<q> r6 = r3.iterator();
    L9:
        if (r6.hasNext() == false) goto L14;
        q r7 = r6.next();
        if (q0.a(r7.b(), r4, r5) == true) goto L9;
        r10.add(r7);
        goto L9
    L14:
        if (r10.size() <= 0) goto L16;
        new u(r15, r14, this.d, r10, r11).a();
    L17:
        r1 = r1 + 1;
        goto L6
    L16:
        y.e("hmsSdk", "No data to report handler");
        goto L17
    }
}
