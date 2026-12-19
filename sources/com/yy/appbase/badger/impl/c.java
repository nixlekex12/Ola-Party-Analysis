package com.yy.appbase.badger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.yy.appbase.badger.ShortcutBadgeException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c implements com.yy.appbase.badger.a {
    private final Uri a;

    public c() {
        this.a = Uri.parse("content://com.android.badge/");
    }

    private void c(Context r4, ComponentName r5, int r6) {
        Intent r0 = new Intent("com.sonyericsson.home.action.UPDATE_BADGE");
        r0.putExtra("com.sonyericsson.home.intent.extra.badge.PACKAGE_NAME", r5.getPackageName());
        r0.putExtra("com.sonyericsson.home.intent.extra.badge.ACTIVITY_NAME", r5.getClassName());
        r0.putExtra("com.sonyericsson.home.intent.extra.badge.MESSAGE", String.valueOf(r6));
        if (r6 <= 0) goto L5;
        boolean r7 = true;
    L6:
        r0.putExtra("com.sonyericsson.home.intent.extra.badge.SHOW_MESSAGE", r7);
        r4.sendBroadcast(r0);
        return;
    L5:
        r7 = false;
        goto L6
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Arrays.asList(new String[]{"com.asus.launcher"});
    }

    @Override // com.yy.appbase.badger.a
    public void b(Context r1, ComponentName r2, int r3) throws ShortcutBadgeException {
        c(r1, r2, r3);
    }
}
