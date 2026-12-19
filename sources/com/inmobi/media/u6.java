package com.inmobi.media;

import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class u6 implements bb {

    @NotNull
    public CrashConfig a;

    @Nullable
    public k4 b;

    @NotNull
    public y5 c;

    @NotNull
    public Function1<? super e2, Unit> d;

    public static final class a extends Lambda implements Function1<e2, Unit> {
        public final /* synthetic */ u6 a;

        public a(u6 r1) {
            this.a = r1;
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(e2 r4) {
            e2 r5 = r4;
            Intrinsics.checkNotNullParameter(r5, "it");
            int r0 = r5.a;
            boolean r1 = true;
            if (r0 != 1) goto L5;
        L21:
            u6 r6 = this.a;
            k4 r2 = r6.b;
            if (r2 == null) goto L25;
            r2.a();
        L25:
            vc.f().a(r6.d);
        L27:
            return Unit.a;
        L5:
            if (r0 == 2) goto L21;
            switch(r0) {
                case 150: goto L8;
                case 151: goto L8;
                case 152: goto L8;
                default: goto L7;
            };
        L7:
            Intrinsics.o("unwanted event received - ", Integer.valueOf(r0));
            goto L27
        L8:
            Map<String, Object> r3 = r5.c;
            if (r3 != null) goto L12;
        L14:
            r1 = false;
        L15:
            if (r1 == false) goto L27;
            Object r7 = r5.c.get(RemoteMessageConst.DATA);
            if (r7 == null) goto L20;
            u6 r8 = this.a;
            r8.b((x5) r7);
            goto L27
        L20:
            throw new NullPointerException("null cannot be cast to non-null type com.inmobi.commons.core.incident.IncidentEvent");
        L12:
            if (r3.containsKey(RemoteMessageConst.DATA) != true) goto L14;
            goto L14
        }
    }

    public u6(@NotNull CrashConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "crashConfig");
        this.a = r2;
        this.c = new y5(r2);
        this.d = new a(this);
        me.a(new bl(this));
    }

    public static final void a(u6 r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.b = new k4(nc.a.d(), r4, r4.a.getEventConfig(), null);
    }

    public static final void a(u6 r1, g2 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$incident");
        r1.a(r2);
        r1.b();
    }

    public static final void b(u6 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (nc.a.d().b() <= 0) goto L6;
        r1.b();
        return;
    }

    public static final void c(u6 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b();
    }

    @Override // com.inmobi.media.bb
    @Nullable
    public j4 a() {
        int r2 = u3.a.p();
        int r3 = 1;
        if (r2 == 0) goto L7;
        if (r2 != 1) goto L7;
        ga.a r4 = this.a.getWifiConfig();
    L8:
        ArrayList r5 = (ArrayList) nc.a.d().b(r4.a());
        if ((!r5.isEmpty()) == false) goto L62;
        ArrayList r6 = new ArrayList();
        Iterator r7 = r5.iterator();
    L12:
        if (r7.hasNext() == false) goto L48;
        r6.add(Integer.valueOf(((x5) r7.next()).c));
        goto L12
    L48:
        HashMap r8 = new HashMap(u3.a.a(false));     // Catch: JSONException -> L44
        r8.put("im-accid", vc.b());     // Catch: JSONException -> L44
        r8.put("version", "2.0.0");     // Catch: JSONException -> L44
        r8.put("component", CrashHianalyticsData.EVENT_ID_CRASH);     // Catch: JSONException -> L44
        r8.put("mk-version", wc.a());     // Catch: JSONException -> L44
        r8.putAll(w0.f);     // Catch: JSONException -> L44
        JSONObject r9 = new JSONObject(r8);     // Catch: JSONException -> L44
        JSONArray r10 = new JSONArray();     // Catch: JSONException -> L44
        Iterator r11 = r5.iterator();     // Catch: JSONException -> L44
    L17:
        if (r11.hasNext() == false) goto L42;
        x5 r12 = (x5) r11.next();     // Catch: JSONException -> L44
        JSONObject r13 = new JSONObject();     // Catch: JSONException -> L44
        r13.put("eventId", r12.e);     // Catch: JSONException -> L44
        r13.put("eventType", r12.a);     // Catch: JSONException -> L44
        String r14 = r12.a();     // Catch: JSONException -> L44
        int r15 = r14.length() - r3;     // Catch: JSONException -> L44
        int r16 = 0;
        boolean r17 = false;
    L19:
        if (r16 > r15) goto L36;
        if (r17 == true) goto L22;
        int r18 = r16;
    L24:
        if (Intrinsics.h(r14.charAt(r18), 32) > 0) goto L26;
        boolean r19 = true;
    L27:
        if (r17 == true) goto L31;
        if (r19 == false) goto L29;
        r16 = r16 + 1;     // Catch: JSONException -> L44
        goto L19
    L29:
        r17 = true;
        goto L19
    L31:
        if (r19 == false) goto L36;
        r15 = r15 - 1;     // Catch: JSONException -> L44
        goto L19
    L26:
        r19 = false;
        goto L27
    L22:
        r18 = r15;
    L36:
        if (r14.subSequence(r16, r15 + 1).toString().length() <= 0) goto L38;
        boolean r20 = true;
    L39:
        if (r20 == false) goto L41;
        r13.put("crash_report", r12.a());     // Catch: JSONException -> L44
    L41:
        r13.put("ts", r12.b);     // Catch: JSONException -> L44
        r10.put(r13);     // Catch: JSONException -> L44
        r3 = 1;
        goto L17
    L38:
        r20 = false;
        goto L39
    L42:
        r9.put(CrashHianalyticsData.EVENT_ID_CRASH, r10);     // Catch: JSONException -> L44
        String r1 = r9.toString();     // Catch: JSONException -> L44
    L45:
        if (r1 != null) goto L47;
        return null;
    L47:
        return new j4(r6, r1, false);
    L44:
        r1 = null;
        goto L45
    L62:
        return null;
    L7:
        r4 = this.a.getMobileConfig();
        goto L8
    }

    public final void a(@NotNull final g2 r2) {
        Intrinsics.checkNotNullParameter(r2, "incident");
        if (this.a.getCatchConfig().getEnabled() == true) goto L6;
        return;
    L6:
        if (this.c.b.a() == true) goto L8;
        return;
    L8:
        me.a(new cl(this, r2));
    }

    @WorkerThread
    public final void a(x5 r5) {
        nc r0 = nc.a;
        r0.d().a(this.a.getEventTTL());
        int r1 = (r0.d().b() + 1) - this.a.getMaxEventsToPersist();
        if (r1 <= 0) goto L5;
        r0.d().a(r1);
    L5:
        r0.d().a(r5);
    }

    @WorkerThread
    public final void b() {
        h4 r0 = this.a.getEventConfig();
        r0.k = this.a.getUrl();
        k4 r1 = this.b;
        if (r1 != null) goto L5;
        Unit r2 = null;
    L6:
        if (r2 != null) goto L8;
        this.b = new k4(nc.a.d(), this, r0, null);
    L8:
        k4 r3 = this.b;
        if (r3 == null) goto L13;
        r3.a(false);
        return;
    L13:
        return;
    L5:
        r1.a(r0);
        r2 = Unit.a;
        goto L6
    }

    @VisibleForTesting
    public final void b(@NotNull x5 r3) {
        Intrinsics.checkNotNullParameter(r3, "incident");
        CrashConfig.ANRConfig r0 = this.a.getANRConfig();
        if (me.a(r3) == true) goto L6;
        return;
    L6:
        if ((r3 instanceof v0) == false) goto L15;
        if (u3.a.D() == false) goto L15;
        if (r0.getAppExitReason().getUseForReporting() == false) goto L15;
        if (this.c.d.a() == false) goto L15;
        Intrinsics.checkNotNullParameter("ANREvent", "<set-?>");
        r3.a = "ANREvent";
    L20:
        a(r3);
    L28:
        me.a(new al(this));
        return;
    L15:
        if ((r3 instanceof ff) == false) goto L22;
        if (r0.getWatchdog().getUseForReporting() == false) goto L22;
        if (this.c.c.a() == true) goto L20;
    L22:
        if ((r3 instanceof h3) == true) goto L24;
        return;
    L24:
        if (this.a.getCrashConfig().getEnabled() == false) goto L28;
        if (this.c.a.a() == false) goto L28;
        goto L28
    }

    public final void c() {
        me.a(new zk(this));
    }
}
