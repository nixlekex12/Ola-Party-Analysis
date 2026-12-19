package com.yy.appbase.badger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.yy.appbase.badger.ShortcutBadgeException;
import com.yy.base.taskexecutor.u;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class p implements com.yy.appbase.badger.a {
    private static final Uri a = null;

    static {
        a = Uri.parse("content://com.yandex.launcher.badges_external");
    }

    public p() {
    }

    public static /* synthetic */ void c(ComponentName r0, int r1, Context r2) {
        e(r0, r1, r2);
    }

    public static boolean d(Context r3) {
        r3.getContentResolver().call(a, "", null, null);     // Catch: IllegalArgumentException -> L5
        return true;
    L5:
        return false;
    }

    private static /* synthetic */ void e(ComponentName r3, int r4, Context r5) {
        Bundle r0 = new Bundle();     // Catch: Exception -> L4
        r0.putString("class", r3.getClassName());     // Catch: Exception -> L4
        r0.putString("package", r3.getPackageName());     // Catch: Exception -> L4
        r0.putString("badges_count", String.valueOf(r4));     // Catch: Exception -> L4
        r5.getContentResolver().call(a, "setBadgeNumber", null, r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("YandexLauncherBadger", e);
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Collections.singletonList("com.yandex.launcher");
    }

    @Override // com.yy.appbase.badger.a
    public void b(final Context r2, final ComponentName r3, final int r4) throws ShortcutBadgeException {
        u.q(new o(r3, r4, r2));
    }
}
