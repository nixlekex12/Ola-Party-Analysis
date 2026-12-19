package com.yy.appbase.badger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.yy.appbase.badger.ShortcutBadgeException;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class r implements com.yy.appbase.badger.a {
    public r() {
    }

    public static /* synthetic */ void c(int r0, ComponentName r1, Context r2) {
        d(r0, r1, r2);
    }

    private static /* synthetic */ void d(int r2, ComponentName r3, Context r4) {
        Bundle r0 = new Bundle();     // Catch: Exception -> L4
        r0.putInt("app_badge_count", r2);     // Catch: Exception -> L4
        r0.putString("app_badge_component_name", r3.flattenToString());     // Catch: Exception -> L4
        r4.getContentResolver().call(Uri.parse("content://com.android.launcher3.cornermark.unreadbadge"), "setAppUnreadCount", null, r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return new ArrayList(0);
    }

    @Override // com.yy.appbase.badger.a
    public void b(final Context r2, final ComponentName r3, final int r4) throws ShortcutBadgeException {
        u.q(new q(r4, r3, r2));
    }
}
