package com.duowan.sword.plugin.trace.tracer;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.annotation.Nullable;
import com.duowan.sword.plugin.Issue;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.trace.TracePlugin;
import com.duowan.sword.plugin.trace.config.TraceConfig;
import com.duowan.sword.plugin.trace.core.AppMethodBeat;
import com.duowan.sword.utils.l;
import com.yy.appbase.kvo.UserInfoKS;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class IdleHandlerLagTracer extends g {
    private static TraceConfig b;
    private static HandlerThread c;
    private static Handler d;
    private static Runnable f;
    private static TracePlugin g;

    static class MyArrayList<T> extends ArrayList {
        Map<MessageQueue.IdleHandler, b> map;

        MyArrayList() {
            this.map = new HashMap();
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object r3) {
            if ((r3 instanceof MessageQueue.IdleHandler) == false) goto L7;
            MessageQueue.IdleHandler r4 = (MessageQueue.IdleHandler) r3;
            b r0 = new b(r4);
            this.map.put(r4, r0);
            return super.add(r0);
        L7:
            return super.add(r3);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(@Nullable Object r3) {
            if ((r3 instanceof b) == false) goto L6;
            MessageQueue.IdleHandler r0 = b.a((b) r3);
            this.map.remove(r0);
            return super.remove(r3);
        L6:
            b r1 = this.map.remove(r3);
            if (r1 == null) goto L11;
            return super.remove(r1);
        L11:
            return super.remove(r3);
        }
    }

    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
        L12:
            th = move-exception;
            s.b("IdleHandlerLagTracer", "Matrix error, error = " + th.getMessage(), new Object[0]);
            return;
        L4:
            if (IdleHandlerLagTracer.l() != null) goto L6;
            return;
        L6:
            String r2 = l.a();     // Catch: Throwable -> L12
            if (IdleHandlerLagTracer.l().isInBackGround() == true) goto L9;
            boolean r3 = true;
        L10:
            String r5 = AppMethodBeat.getVisibleScene();     // Catch: Throwable -> L12
            JSONObject r6 = new JSONObject();     // Catch: Throwable -> L12
            r6.put(UserInfoKS.kvo_scene, r5);     // Catch: Throwable -> L12
            r6.put("threadStack", r2);     // Catch: Throwable -> L12
            r6.put("isProcessForeground", r3);     // Catch: Throwable -> L12
            Issue r4 = Issue.newIssue(IdleHandlerLagTracer.l());     // Catch: Throwable -> L12
            r4.setTag("Trace_LagIdleHandler");     // Catch: Throwable -> L12
            r4.setContent(r6);     // Catch: Throwable -> L12
            IdleHandlerLagTracer.l().publishIssue(r4);     // Catch: Throwable -> L12
            s.b("IdleHandlerLagTracer", "happens idle handler Lag : %s ", new Object[]{r6.toString()});     // Catch: Throwable -> L12
            return;
        L9:
            r3 = false;
            goto L10
        }
    }

    static class b implements MessageQueue.IdleHandler {
        private final MessageQueue.IdleHandler a;

        b(MessageQueue.IdleHandler r1) {
            this.a = r1;
        }

        static /* bridge */ /* synthetic */ MessageQueue.IdleHandler a(b r0) {
            return r0.a;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            IdleHandlerLagTracer.i().postDelayed(IdleHandlerLagTracer.j(), IdleHandlerLagTracer.k().getIdleHandlerLagThreshold());
            boolean r0 = this.a.queueIdle();
            IdleHandlerLagTracer.i().removeCallbacks(IdleHandlerLagTracer.j());
            return r0;
        }
    }

    public IdleHandlerLagTracer(TraceConfig r1, TracePlugin r2) {
        b = r1;
        g = r2;
    }

    static /* bridge */ /* synthetic */ Handler i() {
        return d;
    }

    static /* bridge */ /* synthetic */ Runnable j() {
        return f;
    }

    static /* bridge */ /* synthetic */ TraceConfig k() {
        return b;
    }

    static /* bridge */ /* synthetic */ TracePlugin l() {
        return g;
    }

    private static void m() {
    L7:
        th = move-exception;
        s.b("IdleHandlerLagTracer", "reflect idle handler error = " + th.getMessage(), new Object[0]);
        return;
    L3:
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return;
    L5:
        MessageQueue r0 = com.apm.insight.b.l.a(Looper.getMainLooper());     // Catch: Throwable -> L7
        Field r1 = MessageQueue.class.getDeclaredField("mIdleHandlers");     // Catch: Throwable -> L7
        r1.setAccessible(true);     // Catch: Throwable -> L7
        r1.set(r0, new MyArrayList());     // Catch: Throwable -> L7
        com.yy.base.taskexecutor.hook.f.h(c, "\u200bcom.duowan.sword.plugin.trace.tracer.IdleHandlerLagTracer").start();     // Catch: Throwable -> L7
        d = new Handler(c.getLooper());     // Catch: Throwable -> L7
    }

    @Override // com.duowan.sword.plugin.trace.tracer.g
    public void e() {
        super.e();
        if (b.isIdleHandlerTraceEnable() == false) goto L6;
        c = new com.yy.base.taskexecutor.hook.b("IdleHandlerLagThread", 10, "\u200bcom.duowan.sword.plugin.trace.tracer.IdleHandlerLagTracer", "com.duowan.sword.plugin.trace.tracer.IdleHandlerLagTracer#onAlive");
        f = new a();
        m();
        return;
    }

    @Override // com.duowan.sword.plugin.trace.tracer.g
    public void g() {
        super.g();
        if (b.isIdleHandlerTraceEnable() == false) goto L6;
        d.removeCallbacksAndMessages(null);
        return;
    }
}
