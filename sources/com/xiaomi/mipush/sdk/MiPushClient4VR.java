package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.push.cz;
import com.xiaomi.push.df;
import com.xiaomi.push.dt;
import com.xiaomi.push.service.aw;

/* JADX INFO: loaded from: classes4.dex */
public class MiPushClient4VR {
    public MiPushClient4VR() {
    }

    public static void uploadData(Context r2, String r3) {
        dt r0 = new dt();
        r0.c(df.O.f298a);
        r0.b(a.m195a(r2).m196a());
        r0.d(r2.getPackageName());
        r0.a(RemoteMessageConst.DATA, r3);
        r0.a(aw.a());
        ag.a(r2).a(r0, cz.i, null);
    }
}
