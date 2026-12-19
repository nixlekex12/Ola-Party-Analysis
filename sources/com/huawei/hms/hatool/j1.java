package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class j1 {
    public String a;
    public m b;

    public j1(String r3) {
        this.a = r3;
        this.b = new m(r3);
        i.c().a(this.a, this.b);
    }

    public void a(int r3) {
        y.d("hmsSdk", "onReport. TAG: " + this.a + ", TYPE: " + r3);
        i1.a().a(this.a, r3);
    }

    public void a(int r4, String r5, LinkedHashMap<String, String> r6) {
        y.d("hmsSdk", "onEvent. TAG: " + this.a + ", TYPE: " + r4 + ", eventId : " + r5);
        if (s0.a(r5) == false) goto L5;
    L12:
        y.e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.a + ", TYPE: " + r4);
        return;
    L5:
        if (c(r4) == false) goto L12;
        if (s0.a(r6) == true) goto L10;
        y.e("hmsSdk", "onEvent() parameter mapValue will be cleared.TAG: " + this.a + ", TYPE: " + r4);
        r6 = null;
    L10:
        i1.a().a(this.a, r4, r5, r6);
    }

    public void a(Context r4, String r5, String r6) {
        y.d("hmsSdk", "onEvent(context). TAG: " + this.a + ", eventId : " + r5);
        if (r4 != null) goto L7;
        y.e("hmsSdk", "context is null in onevent ");
        return;
    L7:
        if (s0.a(r5) == false) goto L9;
    L16:
        y.e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.a);
        return;
    L9:
        if (c(0) == false) goto L16;
        if (s0.a("value", r6, 65536) == true) goto L14;
        y.e("hmsSdk", "onEvent() parameter VALUE is overlong, content will be cleared.TAG: " + this.a);
        r6 = "";
    L14:
        i1.a().a(this.a, r4, r5, r6);
    }

    public void a(k r3) {
        y.c("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf() is executed.TAG : " + this.a);
        if (r3 != null) goto L6;
        y.e("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf(): config for maint is null!");
        this.b.a(null);
        return;
    L6:
        this.b.a(r3);
    }

    public final k b(int r2) {
        if (r2 == 0) goto L18;
        if (r2 == 1) goto L16;
        if (r2 == 2) goto L14;
        if (r2 == 3) goto L12;
        return null;
    L12:
        return this.b.a();
    L14:
        return this.b.d();
    L16:
        return this.b.b();
    L18:
        return this.b.c();
    }

    public void b(k r3) {
        y.c("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf() is executed.TAG: " + this.a);
        if (r3 != null) goto L6;
        this.b.b(null);
        y.e("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf(): config for oper is null!");
        return;
    L6:
        this.b.b(r3);
    }

    public final boolean c(int r5) {
        if (r5 == 2) goto L5;
        k r3 = b(r5);
        if (r3 != null) goto L13;
    L16:
        String r6 = "verifyURL(): URL check failed. type: " + r5;
    L7:
        y.e("hmsSdk", r6);
        return false;
    L13:
        if (TextUtils.isEmpty(r3.h()) == true) goto L16;
        return true;
    L5:
        if ("_default_config_tag".equals(this.a) == true) goto L9;
        r6 = "verifyURL(): type: preins. Only default config can report Pre-install data.";
        goto L7
    L9:
        return true;
    }
}
