package com.hiyo.grace.bridge;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.hiyo.grace.a0;
import com.hiyo.grace.c0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class NetworkChangeReceiver extends BroadcastReceiver {

    @NotNull
    public static final NetworkChangeReceiver a = null;

    @NotNull
    private static final AtomicBoolean b = null;

    @NotNull
    private static final CopyOnWriteArrayList<com.hiyo.grace.common.i> c = null;

    static {
        a = new NetworkChangeReceiver();
        b = new AtomicBoolean(false);
        c = new CopyOnWriteArrayList();
    }

    private NetworkChangeReceiver() {
    }

    public static /* synthetic */ void a(com.hiyo.grace.common.i r0) {
        c(r0);
    }

    private static final void c(com.hiyo.grace.common.i r2) {
        Intrinsics.checkNotNullParameter(r2, "$listener");
        CopyOnWriteArrayList<com.hiyo.grace.common.i> r0 = c;
        if (r0.contains(r2) == true) goto L6;
        r0.add(r2);
        return;
    }

    public final void b(@NotNull a0 r5, @NotNull final com.hiyo.grace.common.i r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "listener");
        Object r0 = r5.appContext();
        if ((r0 instanceof Context) == true) goto L5;
        return;
    L5:
        AtomicBoolean r1 = b;
        if (r1.compareAndSet(false, true) == false) goto L9;
        ((Context) r0).getApplicationContext().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    L9:
        if (r1.get() == false) goto L14;
        c0 r7 = r5.v();
        if (r7 == null) goto L15;
        r7.execute(new k(r6));
        return;
    L15:
        return;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context r1, @Nullable Intent r2) {
        if (r2 == null) goto L4;
        String r3 = r2.getAction();
    L6:
        if (Intrinsics.c(r3, "android.net.conn.CONNECTIVITY_CHANGE") == false) goto L11;
        Iterator<T> r4 = c.iterator();
    L9:
        if (r4.hasNext() == false) goto L13;
        ((com.hiyo.grace.common.i) r4.next()).a();
        goto L9
    L13:
        return;
    L11:
        return;
    L4:
        r3 = null;
        goto L6
    }
}
