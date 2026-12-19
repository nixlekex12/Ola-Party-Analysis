package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class xn {
    private final com.applovin.impl.sdk.k a;
    private boolean b;
    private List c;

    public xn(com.applovin.impl.sdk.k r4) {
        this.a = r4;
        qj r0 = qj.f828J;
        if (((Boolean) r4.a(r0, Boolean.FALSE)).booleanValue() == false) goto L5;
    L10:
        boolean r1 = true;
    L11:
        this.b = r1;
        r4.c(r0);
        return;
    L5:
        if (t0.a(com.applovin.impl.sdk.k.k()).a("applovin.sdk.is_test_environment") == true) goto L10;
        if (AppLovinSdkUtils.isEmulator() == true) goto L10;
        r1 = false;
        goto L11
    }

    private void e() {
        com.applovin.impl.sdk.h r0 = this.a.o();
        if (this.b == false) goto L5;
        r0.b(this.c);
        return;
    L5:
        r0.a(this.c);
    }

    public void a() {
        this.a.b(qj.f828J, Boolean.TRUE);
    }

    public void a(String r2) {
        if (StringUtils.isValidString(r2) == false) goto L5;
        List r3 = Collections.singletonList(r2);
    L6:
        a(r3);
        return;
    L5:
        r3 = null;
        goto L6
    }

    public void a(List r2) {
        if (r2 == null) goto L4;
    L6:
        if (r2 != null) goto L8;
    L10:
        this.c = r2;
        e();
        return;
    L8:
        if (r2.equals(this.c) == false) goto L10;
        return;
    L4:
        if (this.c != null) goto L6;
    }

    public void a(JSONObject r5) {
        if (this.b == false) goto L5;
        return;
    L5:
        JSONArray r6 = JsonUtils.getJSONArray(r5, "test_mode_idfas", new JSONArray());
        String r1 = null;
        if (this.a.y() == null) goto L14;
        com.applovin.impl.sdk.n r0 = this.a.z();
        boolean r2 = r0.G();
        l0.a r3 = r0.d();
        if (r3 == null) goto L10;
        String r4 = r3.a();
    L11:
        com.applovin.impl.sdk.n.c r7 = r0.h();
        if (r7 == null) goto L17;
        r1 = r7.a();
    L17:
        if (r2 == false) goto L19;
    L24:
        boolean r8 = true;
    L25:
        this.b = r8;
        return;
    L19:
        if (JsonUtils.containsCaseInsensitiveString(r4, r6) == true) goto L24;
        if (JsonUtils.containsCaseInsensitiveString(r1, r6) == true) goto L24;
        r8 = false;
        goto L25
    L10:
        r4 = null;
        goto L11
    L14:
        com.applovin.impl.sdk.l r9 = this.a.x();
        r2 = r9.L();
        r4 = r9.f().a();
        com.applovin.impl.sdk.l.b r10 = r9.B();
        if (r10 == null) goto L17;
        r1 = r10.a;
        goto L17
    }

    public List b() {
        return this.c;
    }

    public boolean c() {
        return this.b;
    }

    public boolean d() {
        List r0 = this.c;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isEmpty() == true) goto L7;
        return true;
    }
}
