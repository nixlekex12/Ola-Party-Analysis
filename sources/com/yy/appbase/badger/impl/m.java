package com.yy.appbase.badger.impl;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class m implements com.yy.appbase.badger.a {
    public m() {
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        ArrayList r0 = new ArrayList(2);
        r0.add("com.vivo.launcher");
        r0.add("com.bbk.launcher2");
        return r0;
    }

    @Override // com.yy.appbase.badger.a
    @SuppressLint({"WrongConstant"})
    public void b(Context r4, ComponentName r5, int r6) {
        Intent r0 = new Intent("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");     // Catch: Exception -> L7
        r0.putExtra("packageName", r4.getPackageName());     // Catch: Exception -> L7
        r0.putExtra("className", r5.getClassName());     // Catch: Exception -> L7
        r0.putExtra("notificationNum", r6);     // Catch: Exception -> L7
        if (Build.VERSION.SDK_INT < 26) goto L5;
        r0.addFlags(16777216);     // Catch: Exception -> L7
    L5:
        r4.sendBroadcast(r0);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.e("VivoHomeBadger", e);
    }
}
