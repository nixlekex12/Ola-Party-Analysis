package com.hiyo.grace.common;

import com.hago.kmmbase.KsJsonUtils;
import com.hiyo.grace.r0;
import com.hiyo.grace.v;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class RedirectHostManager {

    @NotNull
    public static final RedirectHostManager a = null;

    @NotNull
    private static final kotlin.j b = null;

    @Metadata
    private static final class a {

        @NotNull
        private final String a;

        @NotNull
        private List<String> b;

        @NotNull
        private final kotlinx.atomicfu.c c;

        public a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "host");
            this.a = r2;
            this.b = r.m();
            this.c = kotlinx.atomicfu.b.c(0);
        }

        public final boolean a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "ip");
            return this.b.contains(r2);
        }

        @Nullable
        public final String b(@NotNull r0.a r7) {
            Intrinsics.checkNotNullParameter(r7, "context");
            v r0 = r7.getDns();
            if (r0 == null) goto L6;
            List<String> r1 = r0.lookup(this.a);
            if (r1 == null) goto L6;
        L7:
            boolean r2 = true;
            boolean r4 = false;
            if ((!r1.isEmpty()) == false) goto L23;
            Iterator<String> r3 = r1.iterator();
        L11:
            if (r3.hasNext() == false) goto L15;
            if (this.b.contains(r3.next()) == false) goto L11;
            boolean r5 = true;
        L16:
            if (r5 == true) goto L18;
            r7.i("RedirectHostManager", "check not use direct ip because dns ip not contain redirect ip");
            r4 = r5;
        L24:
            if (r2 == false) goto L26;
            RedirectHostManager.a(RedirectHostManager.a).remove(this.a);
            r7.i("RedirectHostManager", "dns ip not contain redirect ip, so remote cache");
        L26:
            if (r4 == true) goto L28;
            return null;
        L28:
            return (String) r.j0(this.b);
        L18:
            if (this.c.e() >= 2) goto L21;
            r2 = false;
        L21:
            r4 = r2;
            r2 = false;
            goto L24
        L15:
            r5 = false;
            goto L16
        L23:
            r7.i("RedirectHostManager", "check not use direct ip because dns ip is empty");
        L6:
            r1 = r.m();
            goto L7
        }

        public final void c(@NotNull r0.a r13, @NotNull List<String> r14, @Nullable String r15) {
            Intrinsics.checkNotNullParameter(r13, "context");
            Intrinsics.checkNotNullParameter(r14, "ips");
            if (Intrinsics.c(this.b, r14) == true) goto L5;
            this.b = r14;
            this.c.g(0);
            String r16 = "receive " + r.r0(r14, ",", null, null, 0, null, null, 62, null) + " failure reset";
        L12:
            r13.i("RedirectHostManager", r16);
            return;
        L5:
            if (r.Y(r14, r15) == false) goto L9;
        L6:
            int r17 = this.c.f();
            if (r17 < 2) goto L6;
        L10:
            r16 = "receive " + r.r0(r14, ",", null, null, 0, null, null, 62, null) + " failure: " + r17;
            goto L12
        L9:
            r17 = this.c.f();
            goto L10
        }

        @NotNull
        public String toString() {
            return "DirectBundle(host='" + this.a + "', ips=" + r.r0(this.b, ",", null, null, 0, null, null, 62, null) + ')';
        }
    }

    static {
        a = new RedirectHostManager();
        b = kotlin.k.b(RedirectHostManager$mRedirectCache$2.INSTANCE);
    }

    private RedirectHostManager() {
    }

    public static final /* synthetic */ ConcurrentHashMap a(RedirectHostManager r0) {
        return r0.c();
    }

    @JvmStatic
    @Nullable
    public static final String b(@NotNull r0.a r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r2, "host");
        a r3 = a.c().get(r2);
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.b(r1);
    }

    private final ConcurrentHashMap<String, a> c() {
        return (ConcurrentHashMap) b.getValue();
    }

    @JvmStatic
    public static final boolean d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "host");
        if (com.hiyo.grace.common.a.g(r2) == false) goto L11;
        Iterator<Map.Entry<String, a>> r0 = a.c().entrySet().iterator();
    L6:
        if (r0.hasNext() == false) goto L16;
        if (r0.next().getValue().a(r2) == false) goto L6;
        return true;
    L16:
        return false;
    L11:
        return false;
    }

    @JvmStatic
    public static final void e(@NotNull r0.a r6, @NotNull String r7, @Nullable String r8, @Nullable String r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "host");
        if (r9 != null) goto L30;
    L10:
        boolean r2 = true;
    L11:
        if (r2 == false) goto L13;
        return;
    L13:
        com.hago.kmmbase.g r3 = r6.logger();     // Catch: Exception -> L8
        if (r3 == null) goto L16;
        r3.e("RedirectHostManager", "parse websocket: " + r10 + " [" + r7 + " - " + r8 + "] redirect json: " + r9, null);     // Catch: Exception -> L8
    L16:
        kotlinx.serialization.json.a r11 = KsJsonUtils.a.a();     // Catch: Exception -> L8
        j r12 = (j) r11.d(kotlinx.serialization.h.b(r11.a(), z.m(j.class)), r9);     // Catch: Exception -> L8
        long r4 = r12.b() * ((long) 1000);     // Catch: Exception -> L8
        List<String> r13 = r12.a();     // Catch: Exception -> L8
        if (r13 != null) goto L19;
        r13 = r.m();     // Catch: Exception -> L8
    L19:
        RedirectHostManager r14 = a;     // Catch: Exception -> L8
        a r5 = r14.c().get(r7);     // Catch: Exception -> L8
        if (r5 != null) goto L22;
        r5 = new a(r7);     // Catch: Exception -> L8
        r14.c().put(r7, r5);     // Catch: Exception -> L8
    L22:
        r5.c(r6, r13, r8);     // Catch: Exception -> L8
        v r15 = r6.getDns();     // Catch: Exception -> L8
        if (r15 == null) goto L32;
        String[] r16 = (String[]) r13.toArray(new String[0]);     // Catch: Exception -> L8
        r15.b(r7, r4, (String[]) Arrays.copyOf(r16, r16.length));     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.hago.kmmbase.g r17 = r6.logger();
        if (r17 == null) goto L33;
        r17.e("RedirectHostManager", "updateRedirect error", e);
        return;
    L33:
        return;
    L32:
        return;
    L30:
        if (r9.length() == 0) goto L10;
        r2 = false;
        goto L11
    }
}
