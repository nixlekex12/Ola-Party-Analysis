package com.duowan.sword.plugin.trace.tracer;

import android.os.Process;
import com.duowan.sword.plugin.Issue;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.trace.TracePlugin;
import com.duowan.sword.plugin.trace.config.TraceConfig;
import com.duowan.sword.plugin.trace.constants.TraceConstants$Type;
import com.duowan.sword.plugin.trace.core.AppMethodBeat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends g implements com.duowan.sword.plugin.trace.listeners.e {
    private final TraceConfig b;
    private AppMethodBeat.d c;
    private long d;
    private boolean f;
    private TracePlugin g;

    /* JADX INFO: renamed from: com.duowan.sword.plugin.trace.tracer.a$a, reason: collision with other inner class name */
    private class RunnableC0311a implements Runnable {
        long[] a;
        long b;
        long c;
        String d;
        boolean f;
        final /* synthetic */ a g;

        /* JADX INFO: renamed from: com.duowan.sword.plugin.trace.tracer.a$a$a, reason: collision with other inner class name */
        class C0312a implements com.duowan.sword.plugin.trace.util.a.b {
            final /* synthetic */ RunnableC0311a a;

            C0312a(RunnableC0311a r1) {
                this.a = r1;
            }

            @Override // com.duowan.sword.plugin.trace.util.a.b
            public int a() {
                return 60;
            }

            @Override // com.duowan.sword.plugin.trace.util.a.b
            public boolean b(long r5, int r7) {
                if (r5 >= (((long) r7) * 5)) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // com.duowan.sword.plugin.trace.util.a.b
            public void c(List<com.duowan.sword.plugin.trace.items.a> r5, int r6) {
                s.i("EvilMethodTracer", "[fallback] size:%s targetSize:%s stack:%s", new Object[]{Integer.valueOf(r6), 30, r5});
                ListIterator<com.duowan.sword.plugin.trace.items.a> r7 = r5.listIterator(Math.min(r6, 30));
            L4:
                if (r7.hasNext() == false) goto L6;
                r7.next();
                r7.remove();
                goto L4
            }
        }

        RunnableC0311a(a r1, boolean r2, String r3, long[] r4, long r5, long r7) {
            this.g = r1;
            this.f = r2;
            this.d = r3;
            this.b = r5;
            this.a = r4;
            this.c = r7;
        }

        private String b(String r4, int[] r5, boolean r6, StringBuilder r7, long r8, String r10, long r11) {
            StringBuilder r0 = new StringBuilder();
            r0.append(String.format("-\n>>>>>>>>>>>>>>>>>>>>> maybe happens Jankiness!(%sms) <<<<<<<<<<<<<<<<<<<<<\n", new Object[]{Long.valueOf(r11)}));
            r0.append("|* [Status]");
            r0.append("\n");
            r0.append("|*\t\tScene: ");
            r0.append(r4);
            r0.append("\n");
            r0.append("|*\t\tForeground: ");
            r0.append(r6);
            r0.append("\n");
            r0.append("|*\t\tPriority: ");
            r0.append(r5[0]);
            r0.append("\tNice: ");
            r0.append(r5[1]);
            r0.append("\n");
            r0.append("|*\t\tis64BitRuntime: ");
            r0.append(com.duowan.sword.utils.a.a.h());
            r0.append("\n");
            if (r8 <= 0) goto L5;
            r0.append("|*\t\tStackKey: ");
            r0.append(r10);
            r0.append("\n");
            r0.append(r7.toString());
        L6:
            r0.append("=========================================================================");
            return r0.toString();
        L5:
            r0.append(String.format("AppMethodBeat is close[%s].", new Object[]{Boolean.valueOf(AppMethodBeat.getInstance().isAlive())}));
            r0.append("\n");
            goto L6
        }

        void a() {
            int[] r3 = com.duowan.sword.plugin.trace.util.b.a(Process.myPid());
            LinkedList r1 = new LinkedList();
            long[] r2 = this.a;
            if (r2.length <= 0) goto L5;
            com.duowan.sword.plugin.trace.util.a.h(r2, r1, true, this.c);
            com.duowan.sword.plugin.trace.util.a.j(r1, 30, new C0312a(this));
        L5:
            StringBuilder r13 = new StringBuilder();
            StringBuilder r5 = new StringBuilder();
            long r14 = Math.max(this.b, com.duowan.sword.plugin.trace.util.a.f(r1, r13, r5));
            String r9 = com.duowan.sword.plugin.trace.util.a.d(r1, r14);
            if (a.i(this.g).isDebug() == false) goto L8;
            String r12 = "EvilMethodTracer";
            int r15 = 0;
            s.i(r12, "%s", new Object[]{b(this.d, r3, this.f, r5, r1.size(), r9, this.b)});
        L18:
        L15:
            e = move-exception;
            Object[] r4 = new Object[1];
            r4[r15] = e;
            s.b(r12, "[JSONException error: %s", r4);
            return;
        L10:
            if (a.j(this.g) != null) goto L13;
            s.b(r12, "plugin is null", new Object[r15]);     // Catch: JSONException -> L15
            return;
        L13:
            JSONObject r0 = new JSONObject();     // Catch: JSONException -> L15
            r0.put("device_info", a.i(this.g).isFetchDeviceInfo());     // Catch: JSONException -> L15
            r0.put(RemoteMessageConst.Notification.TAG, "Trace_EvilMethod");     // Catch: JSONException -> L15
            r0.put(UserInfoKS.kvo_scene, this.d);     // Catch: JSONException -> L15
            r0.put("detail", TraceConstants$Type.NORMAL);     // Catch: JSONException -> L15
            r0.put("cost", r14);     // Catch: JSONException -> L15
            r0.put("stack", r13.toString());     // Catch: JSONException -> L15
            r0.put("stackKey", r9);     // Catch: JSONException -> L15
            Issue r6 = Issue.newIssue(a.j(this.g));     // Catch: JSONException -> L15
            r6.setKey(r9);     // Catch: JSONException -> L15
            r6.setTag("Trace_EvilMethod");     // Catch: JSONException -> L15
            r6.setContent(r0);     // Catch: JSONException -> L15
            a.j(this.g).publishIssueAndMark(r6);     // Catch: JSONException -> L15
            return;
        L8:
            r12 = "EvilMethodTracer";
            r15 = 0;
            goto L18
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
        }
    }

    public a(TraceConfig r3, TracePlugin r4) {
        this.g = r4;
        this.b = r3;
        this.d = r3.getEvilThresholdMs();
        this.f = r3.isEvilMethodTraceEnable();
    }

    static /* bridge */ /* synthetic */ TraceConfig i(a r0) {
        return r0.b;
    }

    static /* bridge */ /* synthetic */ TracePlugin j(a r0) {
        return r0.g;
    }

    @Override // com.duowan.sword.plugin.trace.listeners.e
    public void b(String r15, long r16, long r18) {
        AppMethodBeat.o(1048574);
        long r6 = (r18 - r16) / 1000000;
    L12:
        th = move-exception;
        this.c.c();
        throw th;
    L4:
        if (r6 >= this.d) goto L6;
    L10:
        this.c.c();
        return;
    L6:
        if (AppMethodBeat.isVisibleSceneValid() == false) goto L8;
    L9:
        long[] r5 = AppMethodBeat.getInstance().copyData(this.c);     // Catch: Throwable -> L12
        String r4 = AppMethodBeat.getVisibleScene();     // Catch: Throwable -> L12
        SwordExecutor.a.m().post(new RunnableC0311a(this, d(), r4, r5, r6, r18 / 1000000));     // Catch: Throwable -> L12
        goto L10
    L8:
        if (this.b.isDebug() == false) goto L10;
        goto L9
    }

    @Override // com.duowan.sword.plugin.trace.listeners.e
    public void c(String r2) {
        AppMethodBeat.i(1048574);
        this.c = AppMethodBeat.getInstance().maskIndex("EvilMethodTracer#dispatchBegin");
    }

    @Override // com.duowan.sword.plugin.trace.tracer.g
    public void e() {
        super.e();
        if (this.f == false) goto L6;
        com.duowan.sword.plugin.trace.core.a.h(this);
        return;
    }

    @Override // com.duowan.sword.plugin.trace.tracer.g
    public void g() {
        super.g();
        if (this.f == false) goto L6;
        com.duowan.sword.plugin.trace.core.a.k(this);
        return;
    }

    @Override // com.duowan.sword.plugin.trace.listeners.e
    public boolean isValid() {
        return true;
    }
}
