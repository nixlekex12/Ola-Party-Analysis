package com.yy.appbase.badger.impl;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.yy.base.taskexecutor.u;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class t implements com.yy.appbase.badger.a {
    private final Uri a;

    public t() {
        this.a = Uri.parse("content://com.android.badge/badge");
    }

    public static /* synthetic */ void c(t r0, int r1, Context r2) {
        r0.d(r1, r2);
    }

    private /* synthetic */ void d(int r4, Context r5) {
        Bundle r0 = new Bundle();     // Catch: Exception -> L4
        r0.putInt("app_badge_count", r4);     // Catch: Exception -> L4
        r5.getContentResolver().call(this.a, "setAppBadgeCount", null, r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Collections.singletonList("com.zui.launcher");
    }

    @Override // com.yy.appbase.badger.a
    @TargetApi(11)
    public void b(final Context r1, ComponentName r2, final int r3) {
        u.q(new s(this, r3, r1));
    }
}
