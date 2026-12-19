package com.facebook.internal.instrument.crashreport;

import android.util.Log;
import androidx.annotation.RestrictTo;
import com.facebook.GraphResponse;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.instrument.j;
import com.facebook.internal.z0;
import com.facebook.w;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.g0;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class c implements Thread.UncaughtExceptionHandler {

    @NotNull
    public static final a b = null;
    private static final String c = null;

    @Nullable
    private static c d;

    @Nullable
    private final Thread.UncaughtExceptionHandler a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a(List r0, GraphResponse r1) {
            f(r0, r1);
        }

        public static /* synthetic */ int b(InstrumentData r0, InstrumentData r1) {
            return e(r0, r1);
        }

        private final void d() {
            if (z0.b0() == false) goto L5;
            return;
        L5:
            File[] r0 = j.p();
            ArrayList r1 = new ArrayList(r0.length);
            int r2 = r0.length;
            int r4 = 0;
        L6:
            if (r4 >= r2) goto L8;
            r1.add(InstrumentData.a.d(r0[r4]));
            r4 = r4 + 1;
            goto L6
        L8:
            ArrayList r3 = new ArrayList();
            Iterator r5 = r1.iterator();
        L10:
            if (r5.hasNext() == false) goto L14;
            Object r6 = r5.next();
            if (((InstrumentData) r6).f() == false) goto L10;
            r3.add(r6);
            goto L10
        L14:
            final List r7 = r.J0(r3, new com.facebook.internal.instrument.crashreport.a());
            JSONArray r8 = new JSONArray();
            Iterator<Integer> r9 = l.o(0, Math.min(r7.size(), 5)).iterator();
        L16:
            if (r9.hasNext() == false) goto L18;
            r8.put(r7.get(((g0) r9).nextInt()));
            goto L16
        L18:
            j r10 = j.a;
            j.s("crash_reports", r8, new b(r7));
        }

        private static final int e(InstrumentData r1, InstrumentData r2) {
            Intrinsics.checkNotNullExpressionValue(r2, "o2");
            return r1.b(r2);
        }

        private static final void f(List r1, GraphResponse r2) {
            Intrinsics.checkNotNullParameter(r1, "$validReports");
            Intrinsics.checkNotNullParameter(r2, "response");
            if (r2.b() != null) goto L16;
            JSONObject r3 = r2.d();     // Catch: JSONException -> L17
            if (r3 != null) goto L8;
            Boolean r4 = null;
        L10:
            if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L21;
            Iterator r5 = r1.iterator();     // Catch: JSONException -> L17
        L12:
            if (r5.hasNext() == false) goto L23;
            ((InstrumentData) r5.next()).a();     // Catch: JSONException -> L17
            goto L12
        L23:
            return;
        L21:
            return;
        L8:
            r4 = Boolean.valueOf(r3.getBoolean("success"));     // Catch: JSONException -> L17
            goto L10
        L16:
            return;
        }

        @JvmStatic
        public final synchronized void c() {
            monitor-enter(this);
        L14:
            th = move-exception;
            throw th;
        L4:
            if (w.p() == false) goto L7;
            d();     // Catch: Throwable -> L14
        L7:
            if (c.a() == null) goto L11;
            Log.w(c.b(), "Already enabled!");     // Catch: Throwable -> L14
            monitor-exit(this);
            return;
        L11:
            c.c(new c(Thread.getDefaultUncaughtExceptionHandler(), null));     // Catch: Throwable -> L14
            Thread.setDefaultUncaughtExceptionHandler(c.a());     // Catch: Throwable -> L14
            monitor-exit(this);
        }
    }

    static {
        b = new a(null);
        c = c.class.getCanonicalName();
    }

    private c(Thread.UncaughtExceptionHandler r1) {
        this.a = r1;
    }

    public /* synthetic */ c(Thread.UncaughtExceptionHandler r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ c a() {
        return d;
    }

    public static final /* synthetic */ String b() {
        return c;
    }

    public static final /* synthetic */ void c(c r0) {
        d = r0;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NotNull Thread r2, @NotNull Throwable r3) {
        Intrinsics.checkNotNullParameter(r2, "t");
        Intrinsics.checkNotNullParameter(r3, "e");
        if (j.j(r3) == false) goto L5;
        com.facebook.internal.instrument.b.c(r3);
        InstrumentData.a r0 = InstrumentData.a.a;
        InstrumentData.a.b(r3, InstrumentData.Type.CrashReport).g();
    L5:
        Thread.UncaughtExceptionHandler r1 = this.a;
        if (r1 == null) goto L10;
        r1.uncaughtException(r2, r3);
        return;
    }
}
