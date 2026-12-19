package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class z implements Comparable {
    private final String a;
    private final String b;
    private final MaxAdFormat c;
    private final a0 d;
    private final List f;

    public z(JSONObject r7, Map r8, com.applovin.impl.sdk.k r9) {
        this.a = JsonUtils.getString(r7, "name", "");
        this.b = JsonUtils.getString(r7, "display_name", "");
        a0 r1 = null;
        this.c = MaxAdFormat.formatFromString(JsonUtils.getString(r7, "format", null));
        JSONArray r10 = JsonUtils.getJSONArray(r7, "waterfalls", new JSONArray());
        this.f = new ArrayList(r10.length());
        int r2 = 0;
    L4:
        if (r2 >= r10.length()) goto L10;
        JSONObject r3 = JsonUtils.getJSONObject(r10, r2, null);
        if (r3 == null) goto L8;
        a0 r4 = new a0(r3, r8, this.c, r9);
        this.f.add(r4);
    L8:
        r2 = r2 + 1;
        goto L4
    L10:
        if (this.f.isEmpty() == true) goto L12;
        r1 = (a0) this.f.get(0);
    L12:
        this.d = r1;
    }

    public int a(z r2) {
        return this.b.compareToIgnoreCase(r2.b);
    }

    public MaxAdFormat a() {
        return this.c;
    }

    public String b() {
        MaxAdFormat r0 = this.c;
        if (r0 != null) goto L7;
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L7:
        return r0.getLabel();
    }

    public String c() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return a((z) r1);
    }

    public String d() {
        return this.b;
    }

    public String e() {
        return "\n---------- " + this.b + " ----------\nIdentifier - " + this.a + "\nFormat     - " + b();
    }

    public a0 f() {
        return this.d;
    }

    public List g() {
        return this.f;
    }
}
