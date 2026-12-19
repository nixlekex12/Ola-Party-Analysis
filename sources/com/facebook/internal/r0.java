package com.facebook.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class r0 implements ServiceConnection {

    @NotNull
    private final Context a;

    @NotNull
    private final Handler b;

    @Nullable
    private b c;
    private boolean d;

    @Nullable
    private Messenger f;
    private final int g;
    private final int h;

    @NotNull
    private final String i;
    private final int j;

    @Nullable
    private final String k;

    @Metadata
    public static final class a extends Handler {
        final /* synthetic */ r0 a;

        a(r0 r1) {
            this.a = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r2) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
            return;
        L18:
        L13:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return;
        L6:
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
            return;
        L16:
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);     // Catch: Throwable -> L10
            this.a.d(r2);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L13
        }
    }

    @Metadata
    public interface b {
        void a(@Nullable Bundle r1);
    }

    public r0(@NotNull Context r2, int r3, int r4, int r5, @NotNull String r6, @Nullable String r7) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r6, "applicationId");
        Context r0 = r2.getApplicationContext();
        if (r0 == null) goto L6;
        r2 = r0;
    L6:
        this.a = r2;
        this.g = r3;
        this.h = r4;
        this.i = r6;
        this.j = r5;
        this.k = r7;
        this.b = new a(this);
    }

    private final void a(Bundle r2) {
        if (this.d == true) goto L5;
        return;
    L5:
        this.d = false;
        b r0 = this.c;
        if (r0 == null) goto L10;
        r0.a(r2);
        return;
    }

    private final void f() {
        Bundle r0 = new Bundle();
        r0.putString("com.facebook.platform.extra.APPLICATION_ID", this.i);
        String r1 = this.k;
        if (r1 == null) goto L5;
        r0.putString("com.facebook.platform.extra.NONCE", r1);
    L5:
        e(r0);
        Message r2 = Message.obtain(null, this.g);
        r2.arg1 = this.j;
        r2.setData(r0);
        r2.replyTo = new Messenger(this.b);
        Messenger r3 = this.f;     // Catch: RemoteException -> L11
        if (r3 == null) goto L15;
        r3.send(r2);     // Catch: RemoteException -> L11
        return;
    L15:
        return;
    L11:
        a(null);
    }

    public final void b() {
        this.d = false;
    }

    @NotNull
    protected final Context c() {
        return this.a;
    }

    protected final void d(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
        if (r3.what != this.h) goto L13;
        Bundle r4 = r3.getData();
        if (r4.getString("com.facebook.platform.status.ERROR_TYPE") == null) goto L7;
        r4 = null;
    L7:
        a(r4);
        this.a.unbindService(this);     // Catch: IllegalArgumentException -> L10
        return;
    L14:
        return;
    }

    protected abstract void e(@NotNull Bundle r1);

    public final void g(@Nullable b r1) {
        this.c = r1;
    }

    public final boolean h() {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        boolean r1 = false;
        if (this.d == false) goto L8;
        monitor-exit(this);
        return false;
    L8:
        q0 r0 = q0.a;     // Catch: Throwable -> L20
        if (q0.w(this.j) != (-1)) goto L13;
        monitor-exit(this);
        return false;
    L13:
        Intent r2 = q0.m(c());     // Catch: Throwable -> L20
        if (r2 == null) goto L18;
        this.d = true;     // Catch: Throwable -> L20
        c().bindService(r2, this, 1);     // Catch: Throwable -> L20
        r1 = true;
    L18:
        monitor-exit(this);
        return r1;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(@NotNull ComponentName r2, @NotNull IBinder r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "service");
        this.f = new Messenger(r3);
        f();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(@NotNull ComponentName r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.f = null;
        this.a.unbindService(this);     // Catch: IllegalArgumentException -> L6
    L4:
        a(null);
    }
}
