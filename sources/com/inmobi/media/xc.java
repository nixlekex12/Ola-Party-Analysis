package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class xc {

    @NotNull
    public static final xc a = null;
    public static final /* synthetic */ kotlin.reflect.l<Object>[] b = null;
    public static final String c = null;

    @Nullable
    public static String d;
    public static boolean e;
    public static long f;

    @NotNull
    public static List<Integer> g;

    @NotNull
    public static SignalsConfig.SessionConfig h;

    @NotNull
    public static final AtomicBoolean i = null;

    @Nullable
    public static final t6 j = null;

    @NotNull
    public static final g1<Integer> k = null;

    @NotNull
    public static final g1 l = null;

    @NotNull
    public static final g1<Integer> m = null;

    @NotNull
    public static final g1 n = null;

    public static final class a extends Lambda implements Function0<Integer> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Integer invoke() {
            xc.a.getClass();
            t6 r0 = xc.j;
            int r1 = 0;
            if (r0 == null) goto L7;
            r1 = r0.a("cnt", 0);
        L7:
            return Integer.valueOf(r1);
        }
    }

    public static final class b extends Lambda implements Function0<Integer> {
        public static final b a = null;

        static {
            a = new b();
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Integer invoke() {
            xc.a.getClass();
            t6 r0 = xc.j;
            if (r0 != null) goto L5;
            int r1 = 0;
        L7:
            return Integer.valueOf(r1);
        L5:
            long r2 = System.currentTimeMillis();
            r1 = Math.min((int) ((r2 - r0.a("u-ret", r2)) / 86400000), Integer.MAX_VALUE);
            goto L7
        }
    }

    static {
        b = new kotlin.reflect.l[]{kotlin.jvm.internal.z.i(new PropertyReference1Impl(xc.class, "sessionCnt", "getSessionCnt()I", 0)), kotlin.jvm.internal.z.i(new PropertyReference1Impl(xc.class, "userRetention", "getUserRetention()I", 0))};
        a = new xc();
        c = xc.class.getSimpleName();
        g = kotlin.collections.r.r(new Integer[]{0, 0, 0, 0});
        t6 r3 = null;
        h = ((SignalsConfig) u2.a.a("signals", vc.b(), null)).getSessionConfig();
        i = new AtomicBoolean(false);
        Context r0 = vc.d();
        if (r0 == null) goto L6;
        r3 = t6.b.a(r0, "session_pref_file");
    L6:
        j = r3;
        g1<Integer> r1 = new g1(-1, a.a, false, false, 12);
        k = r1;
        l = r1;
        g1<Integer> r2 = new g1(-1, b.a, false, false, 12);
        m = r2;
        n = r2;
    }

    public xc() {
    }

    @NotNull
    public final JSONObject a() {
        LinkedHashMap r0 = new LinkedHashMap();
        boolean r1 = false;
        if (a(0) == false) goto L6;
        r0.put("st", Long.valueOf(f));
    L6:
        if (a(5) == false) goto L11;
        g1 r2 = l;
        kotlin.reflect.l<?>[] r4 = b;
        if (((Number) r2.getValue(this, r4[0])).intValue() == (-1)) goto L11;
        r0.put("cnt", Integer.valueOf(((Number) r2.getValue(this, r4[0])).intValue()));
    L11:
        if (a(6) == false) goto L15;
        g1 r3 = n;
        kotlin.reflect.l<?>[] r5 = b;
        if (((Number) r3.getValue(this, r5[1])).intValue() == (-1)) goto L15;
        r0.put("u-ret", Integer.valueOf(((Number) r3.getValue(this, r5[1])).intValue()));
    L15:
        List r6 = kotlin.collections.r.X0(g);
        if (a(1) == true) goto L19;
        r6.set(0, -1);
    L19:
        if (a(2) == true) goto L22;
        r6.set(1, -1);
    L22:
        if (a(3) == true) goto L25;
        r6.set(2, -1);
    L25:
        if (a(4) == true) goto L28;
        r6.set(3, -1);
    L28:
        if ((r6 instanceof Collection) == true) goto L30;
    L32:
        Iterator r7 = r6.iterator();
    L34:
        if (r7.hasNext() == false) goto L41;
        if (((Number) r7.next()).intValue() != (-1)) goto L38;
        boolean r8 = true;
    L39:
        if (r8 == true) goto L34;
    L42:
        if (r1 == true) goto L48;
        r0.put("dep", r6);
    L48:
        return new JSONObject(r0);
    L47:
        return new JSONObject();
    L38:
        r8 = false;
    L41:
        r1 = true;
        goto L42
    L30:
        if (r6.isEmpty() == false) goto L32;
        goto L32
    }

    public final boolean a(int r2) {
        if (h.getSigControlList().contains(Integer.valueOf(r2)) == false) goto L6;
        return true;
    L6:
        return false;
    }
}
