package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import com.xiaomi.push.dq;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class al {
    abstract com.xiaomi.push.ay a(Context r1, int r2, String r3, Map<String, String> r4);

    abstract void a(dq r1, Map<String, String> r2, int r3, Notification r4);

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    abstract boolean m631a(Context r1, int r2, String r3, Map<String, String> r4);

    abstract boolean a(Map<String, String> r1, int r2, Notification r3);
}
