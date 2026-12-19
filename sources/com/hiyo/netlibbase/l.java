package com.hiyo.netlibbase;

import com.hago.kmmbase.o;
import com.hiyo.grace.Request;
import com.hiyo.grace.RequestMethod;
import com.hiyo.grace.c0;
import com.hiyo.grace.common.RedirectHostManager;
import com.hiyo.grace.exception.GraceCodeException;
import com.hiyo.grace.exception.NoneCallbackLibException;
import com.hiyo.grace.q0;
import com.hiyo.grace.r0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.hiyo.grace.v;
import com.hiyo.grace.y1;
import com.hiyo.grace.z1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class l {

    @NotNull
    private final r0.a a;

    @NotNull
    private final Request<?> b;

    @Nullable
    private final z1 c;

    @NotNull
    private final a d;

    @Nullable
    private y1 e;

    @NotNull
    private final com.hiyo.netlibbase.stat.a f;

    @Nullable
    private final com.hiyo.netlibbase.stat.b g;

    @NotNull
    private final kotlinx.atomicfu.a h;
    private final long i;

    @Nullable
    private Map<String, String> j;
    private boolean k;

    @Nullable
    private String l;

    @Metadata
    public interface a {
        void a(@NotNull String r1, @NotNull String r2, @Nullable String r3);

        int b();

        @NotNull
        String tag();
    }

    @Metadata
    public static final class b extends com.hiyo.grace.a {

        @NotNull
        private final Map<String, List<String>> a;
        final /* synthetic */ l b;
        final /* synthetic */ int c;

        b(Map<Object, ?> r2, l r3, int r4) {
            this.b = r3;
            this.c = r4;
            this.a = new HashMap();
            if (r2 == null) goto L10;
            Iterator<Map.Entry<Object, ?>> r5 = r2.entrySet().iterator();
        L6:
            if (r5.hasNext() == false) goto L16;
            Map.Entry<Object, ?> r6 = r5.next();
            Object r7 = r6.getKey();
            Object r8 = r6.getValue();
            if ((r7 instanceof String) == false) goto L6;
            this.a.put((String) r7, r.e(String.valueOf(r8)));
            goto L6
        L16:
            return;
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public s1 a() {
            return null;
        }

        @Override // com.hiyo.grace.a
        public void b() {
        }

        @Override // com.hiyo.grace.a
        public int c() {
            return this.c;
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public Map<String, List<String>> d() {
            return this.a;
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public String e(@Nullable String r3) {
            Map<String, List<String>> r0 = this.a;
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            List<String> r4 = r0.get(r3);
            if (r4 != null) goto L8;
        L11:
            boolean r1 = true;
        L12:
            if (r1 == false) goto L14;
            return null;
        L14:
            return r4.get(0);
        L8:
            if (r4.isEmpty() == true) goto L11;
            r1 = false;
            goto L12
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public String f(@Nullable String r1, @Nullable String r2) {
            String r3 = e(r1);
            if (r3 != null) goto L5;
            return r2;
        L5:
            return r3;
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public String g() {
            return this.a.toString();
        }

        @Override // com.hiyo.grace.a
        public boolean h() {
            if (this.c != 200) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public String i() {
            return null;
        }

        @Override // com.hiyo.grace.a
        @NotNull
        public String j() {
            return l.e(this.b).h();
        }

        @Override // com.hiyo.grace.a
        @Nullable
        public String k() {
            return e("req_remote_ip");
        }
    }

    public l(@NotNull r0.a r2, @NotNull Request<?> r3, @Nullable z1 r4, @NotNull a r5) {
        Intrinsics.checkNotNullParameter(r2, "mNetworkContext");
        Intrinsics.checkNotNullParameter(r3, "mRequest");
        Intrinsics.checkNotNullParameter(r5, "mProxy");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.h = kotlinx.atomicfu.b.a(false);
        this.i = o.a.b();
        Object r6 = r3.K(z.b(com.hiyo.netlibbase.stat.c.class));
        if ((r6 instanceof com.hiyo.netlibbase.stat.b) == false) goto L5;
        com.hiyo.netlibbase.stat.b r7 = (com.hiyo.netlibbase.stat.b) r6;
    L6:
        this.g = r7;
        this.f = new com.hiyo.netlibbase.stat.e(r2);
        return;
    L5:
        r7 = null;
        goto L6
    }

    public static /* synthetic */ void a(l r0) {
        g(r0);
    }

    public static /* synthetic */ void b(l r0, r1 r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void c(l r0, r1 r1, int r2, Throwable r3) {
        n(r0, r1, r2, r3);
    }

    public static /* synthetic */ void d(l r0, int r1, String r2) {
        k(r0, r1, r2);
    }

    public static final /* synthetic */ r0.a e(l r0) {
        return r0.a;
    }

    private static final void g(l r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        r5.m(r5.i(40, null), 40, new NoneCallbackLibException(r5.a.h() + '[' + r5.l + ']'));
    }

    private final void h() {
        q0 r0 = this.a.s();
        if (r0 == null) goto L6;
        r0.a r1 = this.a;
        r0.c(r1, this.l, r1.h());
        return;
    }

    private static final void k(l r1, int r2, String r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.v(r2, r3);
    }

    private static final void n(l r1, r1 r2, int r3, Throwable r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$response");
        r1.s(r2);
        r1.w(r3, r4);
    }

    private static final void r(l r1, r1 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$response");
        r1.s(r2);
        r1.x();
    }

    private final void s(r1<?> r11) {
        HashMap r0 = new HashMap();
        String r1 = r11.j().k();
        String r2 = r11.j().e("X-Redirect-Ip");
        if (r2 != null) goto L5;
    L8:
        boolean r4 = true;
    L9:
        String r5 = "";
        if (r4 == true) goto L15;
        String r6 = com.hiyo.grace.bridge.d.d(this.b.A());
        if (r6 != null) goto L14;
        r6 = "";
    L14:
        RedirectHostManager.e(this.a, r6, r1, r2, true);
        this.a.i(this.d.tag(), "receive " + r2 + " from host: " + r6);
        this.d.a(r2, r6, r1);
    L15:
        String r7 = "0";
        r0.put("reqstart", "0");
        r0.put("reqend", String.valueOf(o.a.b() - this.i));
        if (r1 != null) goto L18;
        r1 = "";
    L18:
        r0.put("remoteip", r1);
        if (r2 != null) goto L21;
        r2 = "";
    L21:
        r0.put("ips_redirect", r2);
        String r12 = r11.j().e("Content-Encoding");
        if (r12 != null) goto L24;
        r12 = "";
    L24:
        r0.put("contentencoding", r12);
        if (this.k == false) goto L27;
        r7 = "1";
    L27:
        r0.put("use_direct", r7);
        String r13 = this.b.E("X-Request-WsId");
        if (r13 == null) goto L31;
        r5 = r13;
    L31:
        r0.put("temp_s_1", r5);
        r0.put("device_net", String.valueOf(this.d.b()));
        this.j = r0;
        return;
    L5:
        if (r2.length() == 0) goto L8;
        r4 = false;
        goto L9
    }

    private final void v(int r14, String r15) {
        if (this.h.a(false, true) == false) goto L6;
        this.f.b(this.a.h(), this.g, r14, 1, new GraceCodeException(r14, "onClose: " + r15, null, 4, null), RequestMethod.GET.getValue(), this.b.A(), null, null, false, this.j);
        return;
    }

    private final void w(int r19, Throwable r20) {
        if (this.h.a(false, true) == false) goto L19;
        v r2 = this.a.getDns();
        String r3 = null;
        if (r2 == null) goto L14;
        String r4 = com.hiyo.grace.bridge.d.d(this.b.A());
        if (r4 != null) goto L9;
        r4 = "";
    L9:
        Map<String, String> r5 = this.j;
        if (r5 == null) goto L12;
        String r6 = r5.get("remoteip");
    L13:
        r2.c(r4, r6);
        goto L14
    L12:
        r6 = null;
    L14:
        com.hiyo.netlibbase.stat.a r7 = this.f;
        String r8 = this.a.h();
        com.hiyo.netlibbase.stat.b r9 = this.g;
        long r10 = r19;
        if (r20 == null) goto L17;
        r3 = r20.getMessage();
    L17:
        r7.b(r8, r9, r19, 1, new GraceCodeException(r10, r3, r20), RequestMethod.GET.getValue(), this.b.A(), null, null, false, this.j);
        return;
    }

    private final void x() {
        if (this.h.a(false, true) == false) goto L16;
        v r0 = this.a.getDns();
        if (r0 == null) goto L14;
        String r1 = com.hiyo.grace.bridge.d.d(this.b.A());
        if (r1 != null) goto L9;
        r1 = "";
    L9:
        Map<String, String> r2 = this.j;
        if (r2 == null) goto L12;
        String r3 = r2.get("remoteip");
    L13:
        r0.a(r1, r3);
        goto L14
    L12:
        r3 = null;
    L14:
        this.f.b(this.a.h(), this.g, CrashConfig.DEFAULT_MAX_NO_OF_LINES, 0, null, RequestMethod.GET.getValue(), this.b.A(), null, null, false, this.j);
        return;
    }

    public final void f(long r9) {
        q0 r0 = this.a.s();
        if (r0 == null) goto L5;
        String r1 = r0.b(this.a, this.b.A());
    L6:
        this.l = r1;
        q0 r2 = this.a.s();
        if (r2 == null) goto L10;
        r0.a r3 = this.a;
        r2.d(r3, this.l, r3.h(), r9, new i(this));
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @NotNull
    public final r1<?> i(int r3, @Nullable Map<Object, ?> r4) {
        return r1.g.c(null, new b(r4, this, r3));
    }

    public final void j(@Nullable r1<?> r2, final int r3, @Nullable final String r4) {
        h();
        z1 r5 = this.c;
        if (r5 == null) goto L5;
        r5.a(this.e, r3, r4);
    L5:
        c0 r6 = this.a.queue();
        if (r6 == null) goto L9;
        r6.execute(new h(this, r3, r4));
        return;
    }

    public final void l(@Nullable r1<?> r2, int r3, @Nullable String r4) {
        z1 r5 = this.c;
        if (r5 == null) goto L6;
        r5.b(this.e, r3, r4);
        return;
    }

    public final void m(@NotNull final r1<?> r3, final int r4, @Nullable final Throwable r5) {
        Intrinsics.checkNotNullParameter(r3, "response");
        h();
        z1 r0 = this.c;
        if (r0 == null) goto L5;
        r0.c(this.e, r4, r5);
    L5:
        c0 r1 = this.a.queue();
        if (r1 == null) goto L9;
        r1.execute(new j(this, r3, r4, r5));
        return;
    }

    public final void o(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "text");
        z1 r0 = this.c;
        if (r0 == null) goto L6;
        r0.d(this.e, r3);
        return;
    }

    public final void p(@NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        z1 r0 = this.c;
        if (r0 == null) goto L6;
        r0.e(this.e, r3);
        return;
    }

    public final void q(@NotNull final r1<?> r4) {
        Intrinsics.checkNotNullParameter(r4, "response");
        h();
        z1 r0 = this.c;
        if (r0 == null) goto L5;
        r0.f(this.e, r4, r4.j().k());
    L5:
        c0 r1 = this.a.queue();
        if (r1 == null) goto L9;
        r1.execute(new k(this, r4));
        return;
    }

    public final void t(boolean r1) {
        this.k = r1;
    }

    public final void u(@Nullable y1 r1) {
        this.e = r1;
    }
}
