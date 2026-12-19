package com.yy.hiyo.module.alarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RequiresApi;
import com.yy.appbase.growth.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class AlarmBroadcastReceiver extends BroadcastReceiver {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public AlarmBroadcastReceiver() {
    }

    public static /* synthetic */ void a() {
        c();
    }

    public static /* synthetic */ void b() {
        d();
    }

    private static final void c() {
        v.r().a(com.yy.hiyo.gamelist.base.constants.b.b());     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        m.c("AlarmBroadcastReceiver", "send ACTION_ALARM_RED_POINT error", th, new Object[0]);
    }

    private static final void d() {
        v.r().a(l.c);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        m.c("AlarmBroadcastReceiver", "send UNREGISTER_PUSH_ALARM error", th, new Object[0]);
    }

    @Override // android.content.BroadcastReceiver
    @RequiresApi
    public void onReceive(@Nullable Context r5, @Nullable Intent r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onReceive action: ");
        String r1 = null;
        if (r6 == null) goto L5;
        String r2 = r6.getAction();
    L6:
        r0.append(r2);
        m.l("AlarmBroadcastReceiver", r0.toString(), new Object[0]);
        if (d1.q() == true) goto L11;
        if (r5 == null) goto L11;
        d1.s(r5.getApplicationContext());
    L11:
        if (g.f == false) goto L13;
        ToastUtils.q(r5, "收到定时广播", 1);
    L13:
        if (r6 == null) goto L15;
        r1 = r6.getAction();
    L15:
        if (r1 == null) goto L37;
        int r7 = r1.hashCode();
        if (r7 == (-1583412821)) goto L33;
        if (r7 == 890333575) goto L28;
        if (r7 == 1161440235) goto L24;
        return;
    L24:
        if (r1.equals("action_alarm_red_point") == false) goto L40;
        Runnable r8 = new com.yy.hiyo.module.alarm.a();
        long r3 = 8000;
    L31:
        u.X(r8, r3);
        return;
    L40:
        return;
    L28:
        if (r1.equals("action_alarm_unregistered_push") == false) goto L41;
        r8 = new b();
        r3 = 2000;
        goto L31
    L41:
        return;
    L33:
        if (r1.equals("action_alarm_external_check") == false) goto L42;
        com.yy.hiyo.module.externalpack.a.a.a();
        return;
    L42:
        return;
    L37:
        return;
    L5:
        r2 = null;
        goto L6
    }
}
