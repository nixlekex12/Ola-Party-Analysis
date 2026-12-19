package com.bytedance.sdk.openadsdk.IP;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NB implements Jd {
    private Jd icD;
    Handler pvs;

    NB(Jd r1) {
        this.icD = r1;
    }

    private Context so() {
        Method r1 = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);     // Catch: Throwable -> L5
        r1.setAccessible(true);     // Catch: Throwable -> L5
        Object r2 = r1.invoke(null, new Object[0]);     // Catch: Throwable -> L5
        return (Application) r2.getClass().getMethod("getApplication", new Class[0]).invoke(r2, new Object[0]);
    L5:
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.IP.Jd
    public Handler Jd() {
        Jd r0 = this.icD;
        if (r0 != null) goto L5;
    L9:
        b r1 = new b("pag_strategy", -1, "\u200bcom.bytedance.sdk.openadsdk.IP.NB", "com.bytedance.sdk.openadsdk.IP.NB#Jd");
        f.h(r1, "\u200bcom.bytedance.sdk.openadsdk.IP.NB").start();
        Handler r2 = new Handler(r1.getLooper());
        this.pvs = r2;
        return r2;
    L5:
        if (r0.yiw() == null) goto L9;
        return this.icD.Jd();
    }

    @Override // com.bytedance.sdk.openadsdk.IP.Jd
    public String NB() {
        Jd r0 = this.icD;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.NB();
    }

    @Override // com.bytedance.sdk.openadsdk.IP.Jd
    public Context icD() {
        Jd r0 = this.icD;
        if (r0 == null) goto L10;
        if (r0.icD() == null) goto L10;
        return this.icD.icD();
    L10:
        return so();
    }

    @Override // com.bytedance.sdk.openadsdk.IP.Jd
    public ExecutorService pvs() {
        Jd r0 = this.icD;
        if (r0 == null) goto L10;
        if (r0.pvs() == null) goto L10;
        return this.icD.pvs();
    L10:
        return a.b("\u200bcom.bytedance.sdk.openadsdk.IP.NB", "com.bytedance.sdk.openadsdk.IP.NB#pvs");
    }

    @Override // com.bytedance.sdk.openadsdk.IP.Jd
    public JSONObject pvs(JSONObject r2) {
        Jd r0 = this.icD;
        if (r0 != null) goto L5;
        return r2;
    L5:
        return r0.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.IP.Jd
    public JSONObject sUS() {
        Jd r0 = this.icD;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.sUS();
    }

    @Override // com.bytedance.sdk.openadsdk.IP.Jd
    public String vG() {
        Jd r0 = this.icD;
        if (r0 != null) goto L5;
        return "null";
    L5:
        if (TextUtils.isEmpty(r0.vG()) == false) goto L8;
        return "null";
    L8:
        return this.icD.vG();
    }

    @Override // com.bytedance.sdk.openadsdk.IP.Jd
    public Map<String, String> yiw() {
        Jd r0 = this.icD;
        if (r0 == null) goto L10;
        if (r0.yiw() == null) goto L10;
        return this.icD.yiw();
    L10:
        return new HashMap();
    }
}
