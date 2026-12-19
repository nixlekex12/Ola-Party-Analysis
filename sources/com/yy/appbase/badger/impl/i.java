package com.yy.appbase.badger.impl;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.yy.appbase.badger.ShortcutBadgeException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class i implements com.yy.appbase.badger.a {
    private int a;

    public i() {
        this.a = -1;
    }

    @TargetApi(11)
    private void c(Context r4, int r5) throws ShortcutBadgeException {
        Bundle r0 = new Bundle();     // Catch: Throwable -> L4
        r0.putInt("app_badge_count", r5);     // Catch: Throwable -> L4
        r4.getContentResolver().call(Uri.parse("content://com.android.badge/badge"), "setAppBadgeCount", null, r0);     // Catch: Throwable -> L4
        return;
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Collections.singletonList("com.oppo.launcher");
    }

    @Override // com.yy.appbase.badger.a
    public void b(Context r1, ComponentName r2, int r3) throws ShortcutBadgeException {
        if (this.a != r3) goto L5;
        return;
    L5:
        this.a = r3;
        c(r1, r3);
    }
}
