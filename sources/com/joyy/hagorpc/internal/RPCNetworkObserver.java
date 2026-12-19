package com.joyy.hagorpc.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RPCNetworkObserver extends BroadcastReceiver {

    @Nullable
    private volatile Boolean a;

    @NotNull
    private final List<com.joyy.hagorpc.g> b;

    public RPCNetworkObserver() {
        this.b = new ArrayList();
    }

    public static /* synthetic */ void a(Context r0, RPCNetworkObserver r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(RPCNetworkObserver r0, Context r1) {
        h(r0, r1);
    }

    private final boolean d(Context r3) {
        NetworkInfo r0 = null;
        if (r3 == null) goto L5;
        Object r4 = r3.getSystemService("connectivity");
    L7:
        if ((r4 instanceof ConnectivityManager) == false) goto L9;
        ConnectivityManager r5 = (ConnectivityManager) r4;
    L10:
        if (r5 == null) goto L13;
        r0 = r5.getActiveNetworkInfo();
    L13:
        if (r0 != null) goto L15;
        return false;
    L15:
        if (r0.isConnected() == false) goto L17;
    L20:
        return true;
    L17:
        if (r0.isAvailable() == true) goto L19;
        return false;
    L19:
        if (r0.isConnectedOrConnecting() == true) goto L20;
        return false;
    L9:
        r5 = null;
        goto L10
    L5:
        r4 = null;
        goto L7
    }

    private static final void g(Context r2, RPCNetworkObserver r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        IntentFilter r0 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        if (r2 == null) goto L5;
        r2.registerReceiver(r3, r0);
    L5:
        r3.j(Boolean.valueOf(r3.e(r2)));
    }

    private static final void h(RPCNetworkObserver r1, Context r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.j(Boolean.valueOf(r1.d(r2)));
    }

    private final void j(Boolean r3) {
        if (Intrinsics.c(this.a, r3) == true) goto L20;
        this.a = r3;
        monitor-enter(this);
        Iterator<T> r4 = this.b.iterator();     // Catch: Throwable -> L17
    L8:
        if (r4.hasNext() == false) goto L14;
        com.joyy.hagorpc.g r0 = (com.joyy.hagorpc.g) r4.next();     // Catch: Throwable -> L17
        Boolean r1 = this.a;     // Catch: Throwable -> L17
        if (r1 == null) goto L12;
        boolean r2 = r1.booleanValue();     // Catch: Throwable -> L17
    L13:
        r0.a(r2);     // Catch: Throwable -> L17
        goto L8
    L12:
        r2 = false;
        goto L13
    L14:
        Unit r5 = Unit.a;     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public final void c(@NotNull com.joyy.hagorpc.g r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.b.contains(r2) == true) goto L7;
        this.b.add(r2);     // Catch: Throwable -> L10
    L7:
        Unit r3 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public final boolean e(@Nullable Context r2) {
        Boolean r0 = this.a;
        if (r0 != null) goto L6;
        r0 = Boolean.valueOf(d(r2));
    L6:
        return r0.booleanValue();
    }

    public final void f(@Nullable final Context r5) {
        l.a.a(new p0("observeNetwork", new c0(r5, this)), 0, 1, null);
    }

    public final void i(@NotNull com.joyy.hagorpc.g r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        monitor-enter(this);
        this.b.remove(r2);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable final Context r4, @Nullable Intent r5) {
        l.a.a(new p0("receiveNetworkChange", new b0(this, r4)), 0, 1, null);
    }
}
