package com.yy.hiidostatis.defs;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b implements com.yy.hiidostatis.defs.interf.b {
    private com.yy.hiidostatis.inner.d a;

    public b(Context r1, String r2) {
        this.a = com.yy.hiidostatis.inner.e.d(r1, com.yy.hiidostatis.pref.a.l(r2));
    }

    private JSONObject d(String r1, Map<String, String> r2, Context r3, boolean r4, boolean r5) throws Exception {
        if (r4 == false) goto L4;
        String r6 = this.a.e(r1, r2, r3, r5);
    L5:
        if (r6 != null) goto L7;
    L10:
        return null;
    L7:
        if (r6.length() == 0) goto L10;
        return new JSONObject(r6);
    L4:
        r6 = this.a.d(r1, r2, r3, r5);
        goto L5
    }

    @Override // com.yy.hiidostatis.defs.interf.b
    public JSONObject a(Context r7, boolean r8) {
        HashMap r2 = new HashMap();     // Catch: Throwable -> L4
        r2.put("sys", "2");     // Catch: Throwable -> L4
        return d("api/getSdkListConfig", r2, r7, r8, true);
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(b.class, "geSdkListConfig error! %s", new Object[]{th});
        return null;
    }

    @Override // com.yy.hiidostatis.defs.interf.b
    public JSONObject b(Context r7, boolean r8) {
        HashMap r2 = new HashMap();     // Catch: Throwable -> L4
        r2.put("sys", "2");     // Catch: Throwable -> L4
        r2.put("type", "11");     // Catch: Throwable -> L4
        r2.put("ver", this.a.f().c());     // Catch: Throwable -> L4
        return d("api/getSdkVer", r2, r7, r8, false);
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(b.class, "getSdkVer error! %s", new Object[]{th});
        return null;
    }

    public JSONObject c(Context r7, boolean r8) {
        HashMap r2 = new HashMap();     // Catch: Throwable -> L9
        r2.put("sys", "2");     // Catch: Throwable -> L9
        String r0 = com.yy.hiidostatis.inner.implementation.b.f(r7);     // Catch: Throwable -> L9
        if (r0 != null) goto L5;
    L6:
        r0 = com.yy.hiidostatis.inner.util.hdid.f.d(r7);     // Catch: Throwable -> L9
    L7:
        r2.put("mid", r0);     // Catch: Throwable -> L9
        return d("api/getAppConfig", r2, r7, r8, true);
    L5:
        if (r0.isEmpty() == false) goto L7;
    L9:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(b.class, "getAppListConfig error! %s", new Object[]{th});
        return null;
    }

    public JSONObject e(Context r7, String r8, String r9, long r10, boolean r12) {
        HashMap r2 = new HashMap();     // Catch: Throwable -> L7
        r2.put("appkey", r8);     // Catch: Throwable -> L7
        r2.put("sys", "2");     // Catch: Throwable -> L7
        if (r9 == null) goto L5;
        r2.put("deviceid", r9);     // Catch: Throwable -> L7
    L5:
        r2.put("uid", r10 + "");     // Catch: Throwable -> L7
        return d("api/getDeviceConfig", r2, r7, r12, true);
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(b.class, "getDeviceConfig error! %s", new Object[]{th});
        return null;
    }
}
