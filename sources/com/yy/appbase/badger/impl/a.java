package com.yy.appbase.badger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.yy.appbase.badger.ShortcutBadgeException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a implements com.yy.appbase.badger.a {
    public a() {
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Arrays.asList(new String[]{"org.adw.launcher", "org.adwfreak.launcher"});
    }

    @Override // com.yy.appbase.badger.a
    public void b(Context r4, ComponentName r5, int r6) throws ShortcutBadgeException {
        Intent r0 = new Intent("org.adw.launcher.counter.SEND");
        r0.putExtra("PNAME", r5.getPackageName());
        r0.putExtra("CNAME", r5.getClassName());
        r0.putExtra("COUNT", r6);
        com.yy.appbase.badger.b.c(r4, r0);
    }
}
