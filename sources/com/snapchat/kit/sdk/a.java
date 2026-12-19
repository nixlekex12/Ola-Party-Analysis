package com.snapchat.kit.sdk;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.snapchat.kit.sdk.core.models.AuthToken;

/* JADX INFO: loaded from: classes4.dex */
class a {
    private volatile AuthToken a;
    private final com.snapchat.kit.sdk.core.security.g b;

    a(com.snapchat.kit.sdk.core.security.g r3) {
        this.b = r3;
        this.a = (AuthToken) r3.get("auth_token", AuthToken.class);
    }

    synchronized void a(@NonNull AuthToken r6) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L6;
    L7:
        this.a = r6;     // Catch: Throwable -> L10
        this.b.put("auth_token", this.a);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return;
    L6:
        if (this.a.getLastUpdated() > r6.getLastUpdated()) goto L8;
        goto L7
    }

    synchronized boolean a() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.a == null) goto L8;
        if (this.a.isComplete() == true) goto L8;
        boolean r0 = true;
    L9:
        monitor-exit(this);
        return r0;
    L8:
        r0 = false;
        goto L9
    }

    synchronized boolean a(@NonNull String r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.a == null) goto L8;
        if (this.a.hasAccessToScope(r2) == false) goto L8;
        boolean r3 = true;
    L9:
        monitor-exit(this);
        return r3;
    L8:
        r3 = false;
        goto L9
    }

    synchronized boolean b() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L9;
        boolean r0 = false;
    L6:
        monitor-exit(this);
        return r0;
    L9:
        if (this.a.isExpired() == false) goto L11;
        r0 = true;
        goto L6
    L11:
        boolean r1 = this.a.willBeExpiredAfter(300000L);     // Catch: Throwable -> L14
        monitor-exit(this);
        return r1;
    }

    @Nullable
    synchronized String c() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.a == null) goto L14;
        if (this.a.isExpired() == true) goto L14;
        if (this.a.willBeExpiredAfter(300000L) == true) goto L14;
        String r0 = this.a.getAccessToken();     // Catch: Throwable -> L16
        monitor-exit(this);
        return r0;
    L14:
        monitor-exit(this);
        return null;
    }

    @Nullable
    synchronized String d() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L6;
        String r0 = null;
    L7:
        monitor-exit(this);
        return r0;
    L6:
        r0 = this.a.getAccessToken();     // Catch: Throwable -> L9
        goto L7
    }

    @Nullable
    synchronized String e() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L6;
        String r0 = null;
    L7:
        monitor-exit(this);
        return r0;
    L6:
        r0 = this.a.getRefreshToken();     // Catch: Throwable -> L9
        goto L7
    }

    boolean f() {
        return !TextUtils.isEmpty(e());
    }

    synchronized void g() {
        monitor-enter(this);
        this.a = null;     // Catch: Throwable -> L7
        this.b.clearEntry("auth_token");     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
