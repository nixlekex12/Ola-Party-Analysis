package com.yy.appbase.badger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.yy.appbase.badger.ShortcutBadgeException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class g implements com.yy.appbase.badger.a {
    public g() {
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Collections.singletonList("com.htc.launcher");
    }

    @Override // com.yy.appbase.badger.a
    public void b(Context r4, ComponentName r5, int r6) throws ShortcutBadgeException {
        Intent r0 = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        r0.putExtra("com.htc.launcher.extra.COMPONENT", r5.flattenToShortString());
        r0.putExtra("com.htc.launcher.extra.COUNT", r6);
        Intent r1 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        r1.putExtra("packagename", r5.getPackageName());
        r1.putExtra("count", r6);
        com.yy.appbase.badger.b.c(r4, r0);     // Catch: ShortcutBadgeException -> L6
    L8:
        com.yy.appbase.badger.b.c(r4, r1);     // Catch: ShortcutBadgeException -> L7
        return;
    }
}
