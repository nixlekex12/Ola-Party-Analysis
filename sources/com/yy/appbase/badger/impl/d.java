package com.yy.appbase.badger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.yy.appbase.badger.ShortcutBadgeException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class d implements com.yy.appbase.badger.a {
    public d() {
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Arrays.asList(new String[]{"fr.neamar.kiss", "com.quaap.launchtime", "com.quaap.launchtime_official"});
    }

    @Override // com.yy.appbase.badger.a
    public void b(Context r3, ComponentName r4, int r5) throws ShortcutBadgeException {
        Intent r0 = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        r0.putExtra("badge_count", r5);
        r0.putExtra("badge_count_package_name", r4.getPackageName());
        r0.putExtra("badge_count_class_name", r4.getClassName());
        com.yy.appbase.badger.b.b(r3, r0);
    }

    public boolean c(Context r3) {
        if (com.yy.appbase.badger.b.a(r3, new Intent("android.intent.action.BADGE_COUNT_UPDATE")).size() <= 0) goto L5;
    L10:
        return true;
    L5:
        if (Build.VERSION.SDK_INT >= 26) goto L7;
    L9:
        return false;
    L7:
        if (com.yy.appbase.badger.b.a(r3, new Intent("com.yy.hiyo.BADGE_COUNT_UPDATE")).size() <= 0) goto L9;
        goto L9
    }
}
