package com.yy.appbase.badger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class f implements com.yy.appbase.badger.a {
    public f() {
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Collections.singletonList("com.huawei.android.launcher");
    }

    @Override // com.yy.appbase.badger.a
    public void b(Context r4, ComponentName r5, int r6) {
        Bundle r0 = new Bundle();     // Catch: Exception -> L4
        r0.putString("package", r4.getPackageName());     // Catch: Exception -> L4
        r0.putString("class", r5.getClassName());     // Catch: Exception -> L4
        r0.putInt("badgenumber", r6);     // Catch: Exception -> L4
        r4.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", null, r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("HuaweiHomeBadger", e);
    }
}
