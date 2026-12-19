package com.huawei.hms.hatool;

import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class v {
    public static e1 a(String r2, String r3) {
        e1 r0 = new e1();
        r0.a(z0.a().a(r2, r3));
        return r0;
    }

    public static f1 a(String r1, String r2, String r3, String r4) {
        f1 r0 = new f1();
        r0.a(r1);
        r0.b(b.f());
        r0.e(r2);
        r0.c(r4);
        StringBuffer r5 = new StringBuffer("hmshi");
        r5.append(r3);
        r5.append("qrt");
        r0.d(r5.toString());
        return r0;
    }

    public static g1 a(String r2, String r3, String r4) {
        g1 r0 = new g1();
        r0.c(b.j());
        r0.e(b.l());
        r0.a(r4);
        r0.b(z0.a().b(r3, r2));
        return r0;
    }

    public static r b(String r2, String r3) {
        y.c("hmsSdk", "generate UploadData EventModelHandlerBase");
        x.d().a(r2, r3);
        if (TextUtils.isEmpty(x.d().a()) == false) goto L7;
        y.f("hmsSdk", "event chifer is empty");
        return null;
    L7:
        return new r(x.d().c());
    }

    public static Map<String, String> c(String r3, String r4) {
        HashMap r0 = new HashMap();
        r0.put("App-Id", b.f());
        r0.put("App-Ver", b.g());
        r0.put("Sdk-Name", "hianalytics");
        r0.put("Sdk-Ver", "2.2.0.313");
        r0.put("Device-Type", Build.MODEL);
        r0.put("servicetag", r3);
        y.a("hmsSdk", "sendData RequestId : %s", new Object[]{r4});
        r0.put("Request-Id", r4);
        return r0;
    }
}
