package com.yy.appbase.badger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.yy.appbase.badger.ShortcutBadgeException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b implements com.yy.appbase.badger.a {
    public b() {
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Arrays.asList(new String[]{"com.anddoes.launcher"});
    }

    @Override // com.yy.appbase.badger.a
    public void b(Context r4, ComponentName r5, int r6) throws ShortcutBadgeException {
        Intent r0 = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        r0.putExtra("package", r5.getPackageName());
        r0.putExtra("count", r6);
        r0.putExtra("class", r5.getClassName());
        com.yy.appbase.badger.b.c(r4, r0);
    }
}
