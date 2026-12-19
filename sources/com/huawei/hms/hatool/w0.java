package com.huawei.hms.hatool;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.UserManager;

/* JADX INFO: loaded from: classes4.dex */
public class w0 {
    public static w0 c;
    public boolean a;
    public Context b;

    static {
        c = new w0();
    }

    public w0() {
        this.a = false;
        this.b = b.i();
    }

    public static w0 b() {
        return c;
    }

    @TargetApi(24)
    public boolean a() {
        if (this.a == true) goto L16;
        Context r0 = this.b;
        if (r0 != null) goto L8;
        return false;
    L8:
        if (Build.VERSION.SDK_INT < 24) goto L13;
        UserManager r1 = (UserManager) r0.getSystemService("user");
        if (r1 == null) goto L12;
        boolean r2 = androidx.core.os.p.a(r1);
    L14:
        this.a = r2;
        goto L16
    L12:
        this.a = false;
        goto L16
    L13:
        r2 = true;
    L16:
        return this.a;
    }
}
