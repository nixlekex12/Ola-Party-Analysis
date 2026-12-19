package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    private String a;
    private int b;

    public t(Context r1) {
        this.b = -1;
    }

    public String a() {
        if (TextUtils.isEmpty(this.a) == false) goto L5;
    L8:
        String r0 = com.apm.insight.i.a().d();
        this.a = r0;
        if (TextUtils.isEmpty(r0) == false) goto L11;
    L15:
        String r1 = s.a().b();
        this.a = r1;
        return r1;
    L11:
        if ("0".equals(this.a) == true) goto L15;
        return this.a;
    L5:
        if ("0".equals(this.a) == true) goto L8;
        return this.a;
    }

    public void a(String r2) {
        this.a = r2;
        s.a().b(r2);
    }

    public boolean b() {
        if (this.a == null) goto L5;
        return true;
    L5:
        return false;
    }
}
