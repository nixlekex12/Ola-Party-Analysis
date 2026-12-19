package com.yy.appbase.badger.impl;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class e implements com.yy.appbase.badger.a {
    public e() {
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Collections.singletonList("me.everything.launcher");
    }

    @Override // com.yy.appbase.badger.a
    public void b(Context r4, ComponentName r5, int r6) {
        ContentValues r0 = new ContentValues();     // Catch: Exception -> L4
        r0.put("package_name", r5.getPackageName());     // Catch: Exception -> L4
        r0.put("activity_name", r5.getClassName());     // Catch: Exception -> L4
        r0.put("count", Integer.valueOf(r6));     // Catch: Exception -> L4
        r4.getContentResolver().insert(Uri.parse("content://me.everything.badger/apps"), r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("EverythingMeHomeBadger", e);
    }
}
