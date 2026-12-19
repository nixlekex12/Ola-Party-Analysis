package com.inmobi.media;

import android.os.Build;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class md {

    @NotNull
    public TelemetryConfig a;

    public static final class a extends Lambda implements Function1<e2, Unit> {
        public final /* synthetic */ md a;

        public a(md r1) {
            this.a = r1;
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(e2 r10) {
            e2 r11 = r10;
            Intrinsics.checkNotNullParameter(r11, "it");
            boolean r2 = true;
            ff r4 = null;
            v0 r5 = null;
            switch(r11.a) {
                case 150: goto L44;
                case 151: goto L23;
                case 152: goto L5;
                default: goto L68;
            };
        L5:
            md r0 = this.a;
            Map<String, Object> r12 = r11.c;
            if (r12 != null) goto L8;
            Object r13 = null;
        L10:
            if ((r13 instanceof v0) == false) goto L12;
            r5 = (v0) r13;
        L12:
            r0.getClass();
            if (Build.VERSION.SDK_INT < 30) goto L19;
            if (r5 == null) goto L19;
            if (r5.g != 6) goto L19;
        L20:
            if (r2 == false) goto L68;
            String r14 = "ANREvent";
            md r1 = r0;
            x5 r6 = r5;
        L22:
            r1.a(r14, r6);
        L19:
            r2 = false;
            goto L20
        L8:
            r13 = r12.get(RemoteMessageConst.DATA);
            goto L10
        L23:
            md r3 = this.a;
            Map<String, Object> r15 = r11.c;
            if (r15 != null) goto L26;
            Object r16 = null;
        L28:
            if ((r16 instanceof ff) == false) goto L30;
            r4 = (ff) r16;
        L30:
            r3.getClass();
            if (r4 != null) goto L34;
        L41:
            r2 = false;
        L42:
            if (r2 == false) goto L68;
            r14 = "MainThreadBlockedEvent";
            r1 = r3;
            r6 = r4;
            goto L22
        L34:
            if (me.a(r4) == true) goto L36;
        L38:
            boolean r17 = false;
        L39:
            if (r17 != true) goto L41;
        L36:
            if (u3.a.D() == true) goto L38;
            r17 = true;
            goto L39
        L26:
            r16 = r15.get(RemoteMessageConst.DATA);
            goto L28
        L44:
            md r7 = this.a;
            Map<String, Object> r18 = r11.c;
            if (r18 != null) goto L47;
            Object r19 = null;
        L49:
            if ((r19 instanceof h3) == false) goto L51;
            h3 r110 = (h3) r19;
        L52:
            r7.a("CrashEventOccurred", r110);
            if (r110 == null) goto L68;
            if (Intrinsics.c(new JSONObject(r110.a()).optString("name", ""), OutOfMemoryError.class.getSimpleName()) == false) goto L68;
            StackTraceElement[] r111 = r110.g;
            if (r111 != null) goto L60;
            Intrinsics.x("stackTrace");
            r111 = null;
        L60:
            LinkedHashMap r8 = new LinkedHashMap();
            u3 r9 = u3.a;
            r8.put("manufacturer", r9.l());
            r8.put("modelName", r9.n());
            r8.put("osVersion", r9.s());
            u3.a r20 = r9.a();
            r8.put("maxHeapSize", Long.valueOf(r20.a));
            r8.put("freeHeapSize", Long.valueOf(r20.b));
            r8.put("currentHeapSize", Long.valueOf(r20.c));
            r8.put("activeThreads", Integer.valueOf(Thread.activeCount()));
            Set<Thread> r21 = Thread.getAllStackTraces().keySet();
            ArrayList r22 = new ArrayList();
            Iterator<T> r23 = r21.iterator();
        L62:
            if (r23.hasNext() == false) goto L66;
            Object r24 = r23.next();
            String r25 = ((Thread) r24).getName();
            Intrinsics.checkNotNullExpressionValue(r25, "it.name");
            if (kotlin.text.h.U(r25, "TIM-", false, 2, null) == false) goto L62;
            r22.add(r24);
            goto L62
        L66:
            r8.put("inmobiThreadCount", Integer.valueOf(r22.size()));
            r8.put("isSdkInvolved", Boolean.valueOf(me.b(r111)));
            fd.a("OutOfMemoryEvent", r8, id.a);
            goto L68
        L51:
            r110 = null;
            goto L52
        L47:
            r19 = r18.get(RemoteMessageConst.DATA);
        L68:
            return Unit.a;
        }
    }

    public md(@NotNull TelemetryConfig r3) {
        Intrinsics.checkNotNullParameter(r3, "telemetryConfig");
        this.a = r3;
        a r4 = new a(this);
        vc.f().a(new int[]{150, 152}, r4);
    }

    public final void a(String r2, x5 r3) {
        if (this.a.getPriorityEventsList().contains(r2) == false) goto L14;
        boolean r0 = true;
        if (r3 != null) goto L8;
    L10:
        r0 = false;
    L11:
        if (r0 == false) goto L15;
        fd.a(r2, new LinkedHashMap(), id.a);
        return;
    L15:
        return;
    L8:
        if (me.a(r3) != true) goto L10;
    }
}
