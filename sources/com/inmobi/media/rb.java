package com.inmobi.media;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class rb {

    @NotNull
    public final Context a;
    public final long b;
    public final int c;
    public boolean d;

    @NotNull
    public k7 e;

    @NotNull
    public rc f;
    public List<JSONObject> g;

    @NotNull
    public final ConcurrentHashMap<String, String> h;

    @NotNull
    public final AtomicBoolean i;

    @NotNull
    public String j;

    @NotNull
    public AtomicInteger k;

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ rb a;
        public final /* synthetic */ boolean b;

        public a(rb r1, boolean r2) {
            this.a = r1;
            this.b = r2;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            if (rb.a(this.a) == true) goto L25;
            long r11 = Calendar.getInstance().getTimeInMillis();
            if (this.a.j.length() != 0) goto L8;
            boolean r0 = true;
        L9:
            if (r0 == false) goto L14;
            rb r1 = this.a;
            r7.a r2 = r7.a;
            Context r3 = r1.a;
            Intrinsics.checkNotNullParameter(r3, "context");
            File r4 = new File(r3.getFilesDir() + "/logging");
            if (r4.exists() == true) goto L13;
            r4.mkdirs();
        L13:
            r1.j = r3.getFilesDir() + "/logging/" + r11 + ".txt";
        L14:
            rb r5 = this.a;
            if (s7.a("RemoteLogger", r5.c(), r5.j) == false) goto L25;
            rb r6 = this.a;
            g7 r7 = new g7(r6.j, r11, 0, 0, this.b, r6.k.get(), 12);
            h7 r8 = nc.a.e();
            r8.getClass();
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
            if ((!u1.a(r8, "filename=\"" + r7.a + '\"', null, null, null, null, null, 62, null).isEmpty()) == false) goto L19;
            r8.b2(r7);
            goto L25
        L19:
            int r9 = this.a.c;
            r8.a(r7);
            h7.a r10 = r8.b;
            if (r10 == null) goto L23;
            r10.a();
        L23:
            r7.a r12 = r7.a;
            rb r13 = this.a;
            r12.a(r8, r11 - r13.b, r13.c);
            goto L25
        L8:
            r0 = false;
        L25:
            return Unit.a;
        }
    }

    public rb(@NotNull Context r2, double r3, @NotNull i7 r5, long r6, int r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r5, "logLevel");
        this.a = r2;
        this.b = r6;
        this.c = r8;
        this.d = r9;
        this.e = new k7(r5);
        this.f = new rc(r3);
        this.g = Collections.synchronizedList(new ArrayList());
        this.h = new ConcurrentHashMap();
        this.i = new AtomicBoolean(false);
        this.j = "";
        this.k = new AtomicInteger(0);
    }

    public static final void a(rb r3, i7 r4, JSONObject r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$logLevel");
        Intrinsics.checkNotNullParameter(r5, "$data");
        k7 r0 = r3.e;     // Catch: Exception -> L31
        r0.getClass();     // Catch: Exception -> L31
        Intrinsics.checkNotNullParameter(r4, "eventLogLevel");     // Catch: Exception -> L31
        int r1 = r0.a.ordinal();     // Catch: Exception -> L31
        boolean r2 = true;
        if (r1 == 0) goto L28;
        if (r1 == 1) goto L21;
        if (r1 == 2) goto L16;
        if (r1 != 3) goto L14;
        if (r4 == i7.d) goto L28;
    L27:
        r2 = false;
        goto L28
    L14:
        throw new NoWhenBranchMatchedException();     // Catch: Exception -> L31
    L16:
        if (r4 == i7.c) goto L28;
        if (r4 != i7.d) goto L27;
    L21:
        if (r4 == i7.b) goto L28;
        if (r4 == i7.c) goto L28;
        if (r4 != i7.d) goto L27;
    L28:
        if (r2 == false) goto L35;
        r3.g.add(r5);     // Catch: Exception -> L31
        return;
    L35:
        return;
    L31:
        e = move-exception;
        w5.a.a(new g2(e));
    }

    public static final boolean a(rb r1) {
        if (r1.g.isEmpty() == false) goto L5;
    L10:
        return true;
    L5:
        if (r1.h.isEmpty() == true) goto L10;
        String r2 = r1.c();
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (Intrinsics.c(r2, "{}") == true) goto L10;
        return false;
    }

    public static final void b(rb r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.o("saving checkpoint - ", Integer.valueOf(r2.k.getAndIncrement() + 1));
        r2.a(false);
    }

    public static final void c(rb r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a(true);
    }

    public final void a() {
        if (this.d == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L11;
        return;
    L11:
        if (this.i.get() == true) goto L15;
        r7.a.a(new xj(this));
        return;
    L15:
        return;
    L5:
        if (this.f.a() == true) goto L8;
        r0 = false;
        goto L9
    }

    public final void a(@NotNull final i7 r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "logLevel");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
        if (this.i.get() == false) goto L5;
        return;
    L5:
        final JSONObject r5 = l7.a(r2, r3, r4);
        r7.a.a(new zj(this, r2, r5));
    }

    @WorkerThread
    public final void a(boolean r3) {
        if (Result.m829exceptionOrNullimpl(r7.a.a(new a(this, r3))) == null) goto L12;
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        Result.a r0 = Result.Companion;
        Result.m826constructorimpl(kotlin.n.a(th));
        return;
    }

    public final void b() {
        if (this.d == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L11;
        return;
    L11:
        if (this.i.getAndSet(true) == true) goto L15;
        r7.a.a(new yj(this));
        return;
    L15:
        return;
    L5:
        if (this.f.a() == true) goto L8;
        r0 = false;
        goto L9
    }

    public final String c() {
        JSONObject r0 = new JSONObject();
        JSONObject r2 = new JSONObject();
        ConcurrentHashMap<String, String> r3 = this.h;
        monitor-enter(r3);
        Iterator<Map.Entry<String, String>> r4 = this.h.entrySet().iterator();     // Catch: Throwable -> L23
    L6:
        if (r4.hasNext() == false) goto L8;
        Map.Entry<String, String> r5 = r4.next();     // Catch: Throwable -> L23
        r2.put(r5.getKey(), r5.getValue());     // Catch: Throwable -> L23
        goto L6
    L8:
        Unit r6 = Unit.a;     // Catch: Throwable -> L23
        monitor-exit(r3);
        r0.put("vitals", r2);
        JSONArray r7 = new JSONArray();
        List<JSONObject> r8 = this.g;
        Intrinsics.checkNotNullExpressionValue(r8, "logData");
        monitor-enter(r8);
        List<JSONObject> r9 = this.g;     // Catch: Throwable -> L20
        Intrinsics.checkNotNullExpressionValue(r9, "logData");     // Catch: Throwable -> L20
        Iterator<T> r10 = r9.iterator();     // Catch: Throwable -> L20
    L14:
        if (r10.hasNext() == false) goto L16;
        r7.put((JSONObject) r10.next());     // Catch: Throwable -> L20
        goto L14
    L16:
        Unit r11 = Unit.a;     // Catch: Throwable -> L20
        monitor-exit(r8);
        r0.put("log", r7);
        String r1 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "JSONObject().apply {\n   …y())\n        }.toString()");
        return r1;
    L20:
        th = move-exception;
        throw th;
    L23:
        th = move-exception;
        throw th;
    }
}
