package com.inmobi.media;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class cd {

    @NotNull
    public static final cd a = null;

    @NotNull
    public static final ConcurrentHashMap<String, a> b = null;

    @Nullable
    public static ConnectivityManager.NetworkCallback c;

    public static final class a extends BroadcastReceiver {
        public a() {
        }

        public final void a() {
            Iterator<Map.Entry<String, a>> r0 = cd.b.entrySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            Map.Entry<String, a> r1 = r0.next();
            cd.a.b(r1.getKey());
            goto L4
        L6:
            cd.b.clear();
            cd.c = null;
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public void onReceive(@NotNull Context r9, @NotNull Intent r10) {
            Intrinsics.checkNotNullParameter(r9, "context");
            Intrinsics.checkNotNullParameter(r10, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        L59:
            cd r11 = cd.a;
            return;
        L4:
            if (r10.getAction() != null) goto L6;
            return;
        L6:
            boolean r2 = false;
            if (Intrinsics.c("android.net.conn.CONNECTIVITY_CHANGE", r10.getAction()) == false) goto L34;
            Object r12 = r9.getSystemService("connectivity");     // Catch: Exception -> L59
            if ((r12 instanceof ConnectivityManager) == false) goto L11;
            ConnectivityManager r13 = (ConnectivityManager) r12;     // Catch: Exception -> L59
        L12:
            if (r13 == null) goto L63;
            NetworkInfo r14 = r13.getActiveNetworkInfo();     // Catch: Exception -> L59
            if (r14 != null) goto L17;
        L19:
            boolean r15 = false;
        L20:
            if (r15 == true) goto L32;
            if (r14 != null) goto L24;
        L26:
            cd r16 = cd.a;     // Catch: Exception -> L59
            Intrinsics.checkNotNullExpressionValue("cd", "TAG");     // Catch: Exception -> L59
            h8 r17 = vc.f();     // Catch: Exception -> L59
            if (r2 == false) goto L29;
            String r3 = "available";
        L30:
            e2 r18 = new e2(10, r3, null, 4);     // Catch: Exception -> L59
        L31:
            r17.b(r18);     // Catch: Exception -> L59
            return;
        L29:
            r3 = "lost";
            goto L30
        L24:
            if (r14.isConnected() != true) goto L26;
            r2 = true;
            goto L26
        L32:
            return;
        L17:
            if (r14.isConnected() == true) goto L19;
            r15 = true;
            goto L20
        L63:
            return;
        L11:
            r13 = null;
            goto L12
        L34:
            if (kotlin.text.h.z("android.os.action.DEVICE_IDLE_MODE_CHANGED", r10.getAction(), true) == false) goto L48;
            Object r19 = r9.getSystemService("power");     // Catch: Exception -> L59
            if ((r19 instanceof PowerManager) == false) goto L38;
            PowerManager r20 = (PowerManager) r19;     // Catch: Exception -> L59
        L39:
            if (r20 != null) goto L41;
        L43:
            if (r2 == true) goto L45;
            return;
        L45:
            if (u3.z() == false) goto L66;
            cd r21 = cd.a;     // Catch: Exception -> L59
            Intrinsics.checkNotNullExpressionValue("cd", "TAG");     // Catch: Exception -> L59
            r17 = vc.f();     // Catch: Exception -> L59
            r18 = new e2(11, String.valueOf(r2), null, 4);     // Catch: Exception -> L59
            goto L31
        L66:
            return;
        L41:
            if (Build.VERSION.SDK_INT < 23) goto L43;
            r2 = com.huawei.hms.framework.common.s.a(r20);     // Catch: Exception -> L59
            goto L43
        L38:
            r20 = null;
            goto L39
        L48:
            if (Intrinsics.c("android.intent.action.USER_PRESENT", r10.getAction()) == false) goto L51;
            cd r22 = cd.a;     // Catch: Exception -> L59
            Intrinsics.checkNotNullExpressionValue("cd", "TAG");     // Catch: Exception -> L59
            r17 = vc.f();     // Catch: Exception -> L59
            r18 = new e2(100, null, null, 6);     // Catch: Exception -> L59
            goto L31
        L51:
            if (Intrinsics.c("android.intent.action.ACTION_SHUTDOWN", r10.getAction()) == false) goto L55;
            cd r23 = cd.a;     // Catch: Exception -> L59
            Intrinsics.checkNotNullExpressionValue("cd", "TAG");     // Catch: Exception -> L59
            h8 r24 = vc.f();     // Catch: Exception -> L59
            e2 r110 = new e2(1, null, null, 6);     // Catch: Exception -> L59
        L53:
            r24.b(r110);     // Catch: Exception -> L59
            a();     // Catch: Exception -> L59
            return;
        L55:
            if (Intrinsics.c("android.intent.action.REBOOT", r10.getAction()) == false) goto L57;
            cd r25 = cd.a;     // Catch: Exception -> L59
            Intrinsics.checkNotNullExpressionValue("cd", "TAG");     // Catch: Exception -> L59
            r24 = vc.f();     // Catch: Exception -> L59
            r110 = new e2(2, null, null, 6);     // Catch: Exception -> L59
            goto L53
        L57:
            cd r26 = cd.a;     // Catch: Exception -> L59
            Intrinsics.checkNotNullExpressionValue("cd", "TAG");     // Catch: Exception -> L59
            vc.f().b(new e2(99, r10.getAction(), null, 4));     // Catch: Exception -> L59
        }
    }

    public static final class b extends ConnectivityManager.NetworkCallback {
        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NotNull Network r6) {
            Intrinsics.checkNotNullParameter(r6, "network");
            super.onAvailable(r6);
            vc.f().b(new e2(10, "available", null, 4));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NotNull Network r6) {
            Intrinsics.checkNotNullParameter(r6, "network");
            super.onLost(r6);
            vc.f().b(new e2(10, "lost", null, 4));
        }
    }

    static {
        a = new cd();
        b = new ConcurrentHashMap();
    }

    public cd() {
    }

    public final void a() {
        b("android.intent.action.ACTION_SHUTDOWN");
        b("android.intent.action.REBOOT");
        if (u3.z() == false) goto L5;
        b("android.os.action.DEVICE_IDLE_MODE_CHANGED");
    L5:
        b("android.intent.action.USER_PRESENT");
        if (u3.a.B() == false) goto L8;
        String r0 = "SYSTEM_CONNECTIVITY_CHANGE";
    L9:
        b(r0);
        return;
    L8:
        r0 = "android.net.conn.CONNECTIVITY_CHANGE";
        goto L9
    }

    public final void a(String r4) {
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        return;
    L5:
        if (u3.a.B() == true) goto L7;
    L14:
        ConcurrentHashMap<String, a> r1 = b;
        if (r1.get(r4) != null) goto L21;
        a r2 = new a();
        r1.put(r4, r2);
        r0.registerReceiver(r2, new IntentFilter(r4));
        return;
    L21:
        return;
    L7:
        if (Intrinsics.c("SYSTEM_CONNECTIVITY_CHANGE", r4) == false) goto L14;
        Object r5 = r0.getSystemService("connectivity");
        if ((r5 instanceof ConnectivityManager) == false) goto L11;
        ConnectivityManager r6 = (ConnectivityManager) r5;
    L12:
        if (r6 == null) goto L19;
        b r3 = new b();
        c = r3;
        androidx.work.impl.constraints.trackers.f.a(r6, r3);
        return;
    L19:
        return;
    L11:
        r6 = null;
        goto L12
    }

    public final void b() {
        a("android.intent.action.ACTION_SHUTDOWN");
        a("android.intent.action.REBOOT");
        if (u3.z() == false) goto L5;
        a("android.os.action.DEVICE_IDLE_MODE_CHANGED");
    L5:
        a("android.intent.action.USER_PRESENT");
        if (u3.a.B() == false) goto L8;
        String r0 = "SYSTEM_CONNECTIVITY_CHANGE";
    L9:
        a(r0);
        return;
    L8:
        r0 = "android.net.conn.CONNECTIVITY_CHANGE";
        goto L9
    }

    public final void b(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "action");
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        return;
    L5:
        if (u3.a.B() == true) goto L7;
    L16:
        ConcurrentHashMap<String, a> r1 = b;
        if (r1.get(r4) == null) goto L23;
        r0.unregisterReceiver(r1.get(r4));
        r1.remove(r4);
        return;
    L23:
        return;
    L7:
        if (Intrinsics.c("SYSTEM_CONNECTIVITY_CHANGE", r4) == false) goto L16;
        if (c == null) goto L16;
        Object r5 = r0.getSystemService("connectivity");
        if ((r5 instanceof ConnectivityManager) == false) goto L13;
        ConnectivityManager r6 = (ConnectivityManager) r5;
    L14:
        if (r6 == null) goto L21;
        ConnectivityManager.NetworkCallback r2 = c;
        Intrinsics.e(r2);
        r6.unregisterNetworkCallback(r2);
        c = null;
        return;
    L21:
        return;
    L13:
        r6 = null;
        goto L14
    }
}
