package com.yy.socialplatform.platform.google.login;

import android.content.Intent;
import com.live.party.R;
import com.yy.base.env.l;
import com.yy.base.utils.x0;
import com.yy.socialplatformbase.callback.i;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a {
    protected com.yy.socialplatformbase.data.b a;

    public a() {
    }

    public com.yy.socialplatformbase.data.b a() {
        return this.a;
    }

    public abstract String b();

    String c() {
        return x0.k(R.string.google_client_secret);
    }

    public Map<String, String> d(String r4) {
        HashMap r0 = new HashMap();
        r0.put("grant_type", "authorization_code");
        r0.put("client_id", f());
        r0.put("client_secret", c());
        r0.put("code", r4);
        return r0;
    }

    public abstract String e();

    String f() {
        if (g() == false) goto L5;
        int r0 = R.string.google_test_server_id;
    L7:
        return x0.k(r0);
    L5:
        r0 = R.string.google_server_id;
        goto L7
    }

    boolean g() {
        return l.F();
    }

    public abstract void h(i r1);

    public abstract void i();

    public abstract void j(int r1, int r2, Intent r3);
}
