package com.yy.appbase.data;

import android.text.TextUtils;
import com.yy.base.utils.r;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    private JSONObject a;

    private f() {
    }

    public static f e() {
        return new f();
    }

    public synchronized String a() {
        monitor-enter(this);
        JSONObject r0 = this.a;     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        String r1 = r0.toString();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L9:
        monitor-exit(this);
        return "";
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized JSONObject b() {
        monitor-enter(this);
        JSONObject r0 = this.a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized f c(String r6) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r6) == false) goto L16;
        monitor-exit(this);
        return this;
    L16:
        d(com.yy.base.utils.json.a.f(r6));     // Catch: JSONException -> L9 Throwable -> L13
    L11:
        monitor-exit(this);
        return this;
    L9:
        e = move-exception;
        com.yy.base.logger.m.c("JsonStringBuilder", "merge jsonStr: %s", e, new Object[]{r6});     // Catch: Throwable -> L13
        goto L11
    }

    public synchronized f d(JSONObject r4) {
        monitor-enter(this);
        if (r4 != null) goto L19;
        monitor-exit(this);
        return this;
    L19:
    L16:
        th = move-exception;
        throw th;
    L7:
        if (this.a != null) goto L9;
        this.a = com.yy.base.utils.json.a.e();     // Catch: Throwable -> L16
    L9:
        Iterator<String> r0 = r4.keys();     // Catch: Throwable -> L16
    L10:
        if (r0.hasNext() == false) goto L14;
        String r1 = r0.next();     // Catch: Throwable -> L16
        f(r1, r4.opt(r1));     // Catch: Throwable -> L16
        goto L10
    L14:
        monitor-exit(this);
        return this;
    }

    public synchronized f f(String r6, Object r7) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r6) == true) goto L16;
        if (r7 == null) goto L16;
        if (this.a != null) goto L21;
        this.a = com.yy.base.utils.json.a.e();     // Catch: Throwable -> L18
    L21:
        this.a.put(r6, r7);     // Catch: JSONException -> L12 Throwable -> L18
    L14:
        monitor-exit(this);
        return this;
    L12:
        e = move-exception;
        com.yy.base.logger.m.c("JsonStringBuilder", "put json error key: %s, value: %s", e, new Object[]{r6, r7});     // Catch: Throwable -> L18
    L16:
        monitor-exit(this);
        return this;
    }

    public synchronized f g(Map<String, Object> r3) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (r.g(r3) == false) goto L7;
        monitor-exit(this);
        return this;
    L7:
        Iterator<Map.Entry<String, Object>> r4 = r3.entrySet().iterator();     // Catch: Throwable -> L14
    L9:
        if (r4.hasNext() == false) goto L12;
        Map.Entry<String, Object> r0 = r4.next();     // Catch: Throwable -> L14
        f(r0.getKey(), r0.getValue());     // Catch: Throwable -> L14
        goto L9
    L12:
        monitor-exit(this);
        return this;
    }
}
