package com.yy.appbase.badger.impl;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class h implements com.yy.appbase.badger.a {
    public h() {
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Collections.singletonList("com.teslacoilsw.launcher");
    }

    @Override // com.yy.appbase.badger.a
    public void b(Context r5, ComponentName r6, int r7) {
        ContentValues r0 = new ContentValues();     // Catch: Exception -> L4
        r0.put(RemoteMessageConst.Notification.TAG, r6.getPackageName() + "/" + r6.getClassName());     // Catch: Exception -> L4
        r0.put("count", Integer.valueOf(r7));     // Catch: Exception -> L4
        r5.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("NovaHomeBadger", e);
    }
}
