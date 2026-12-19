package com.hiyo.grace.dispatcher.backup;

import com.hago.kmmbase.LocalStorage;
import com.hago.kmmbase.g;
import com.hago.kmmbase.p;
import com.hiyo.grace.a0;
import com.hiyo.grace.dispatcher.recovery.DomainDetectorService;
import com.hiyo.grace.n0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlin.o;
import kotlin.reflect.KTypeProjection;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class HostBackupService implements n0.a {

    @NotNull
    public static final a h = null;

    @NotNull
    private final b a;

    @NotNull
    private final CopyOnWriteArrayList<p<c>> b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j e;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public HostBackupService(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = new CopyOnWriteArrayList();
        this.c = k.b(new HostBackupService$failureHostList$2(this));
        this.d = k.b(new HostBackupService$recoveryHostList$2(this));
        this.e = k.b(HostBackupService$defaultConfig$2.INSTANCE);
        this.f = k.b(HostBackupService$defaultDetectConfig$2.INSTANCE);
        this.g = k.b(new HostBackupService$hostDetectorService$2(this));
    }

    private final DomainDetectorService A() {
        return (DomainDetectorService) this.g.getValue();
    }

    private final ConcurrentHashMap<String, RecoveryHostInfo> B() {
        return (ConcurrentHashMap) this.d.getValue();
    }

    private final void C(String r1, String r2) {
        FailureHostInfo r3 = y(r1);
        if (r3 == null) goto L6;
        r3.k(r2);
        S(r3, true);
        return;
    }

    private final ConcurrentHashMap<String, FailureHostInfo> D() {
        ConcurrentHashMap<String, FailureHostInfo> r0 = new ConcurrentHashMap();
        LocalStorage r1 = com.hiyo.grace.bridge.d.e();
        if (r1 == null) goto L5;
        String r2 = (String) r1.a(t(), "");
    L6:
        String r3 = r2;
        a0 r4 = this.a.e();
        if (r4 == null) goto L11;
        g r5 = r4.logger();
        if (r5 == null) goto L11;
        r5.d("HostBackupService", "get local failure host: " + r3);
    L11:
        if (r3 != null) goto L13;
    L16:
        boolean r6 = true;
    L17:
        if (r6 == true) goto L32;
        long r9 = com.hago.kmmbase.c.a.a() - (u().d() * ((long) 1000));
        Iterator r7 = h.J0(r3, new String[]{"##"}, false, 0, 6, null).iterator();     // Catch: Exception -> L26
    L21:
        if (r7.hasNext() == false) goto L32;
        FailureHostInfo r8 = K((String) r7.next(), r9);     // Catch: Exception -> L26
        if (r8 == null) goto L21;
        r0.put(r8.e(), r8);     // Catch: Exception -> L26
    L26:
        e = move-exception;
        a0 r10 = this.a.e();
        if (r10 == null) goto L32;
        g r11 = r10.logger();
        if (r11 == null) goto L32;
        r11.e("HostBackupService", "initFailureHostFromDisk error", e);
    L32:
        return r0;
    L13:
        if (r3.length() == 0) goto L16;
        r6 = false;
        goto L17
    L5:
        r2 = null;
        goto L6
    }

    private final ConcurrentHashMap<String, RecoveryHostInfo> E() {
        ConcurrentHashMap<String, RecoveryHostInfo> r0 = new ConcurrentHashMap();
        LocalStorage r1 = com.hiyo.grace.bridge.d.e();
        if (r1 == null) goto L5;
        String r2 = (String) r1.a(N(), "");
    L6:
        String r3 = r2;
        a0 r4 = this.a.e();
        if (r4 == null) goto L11;
        g r5 = r4.logger();
        if (r5 == null) goto L11;
        r5.d("HostBackupService", "get local recovery host: " + r3);
    L11:
        if (r3 != null) goto L13;
    L16:
        boolean r6 = true;
    L17:
        if (r6 == true) goto L32;
        long r9 = com.hago.kmmbase.c.a.a() - (u().d() * ((long) 1000));
        Iterator r7 = h.J0(r3, new String[]{"##"}, false, 0, 6, null).iterator();     // Catch: Exception -> L26
    L21:
        if (r7.hasNext() == false) goto L32;
        RecoveryHostInfo r8 = L((String) r7.next(), r9);     // Catch: Exception -> L26
        if (r8 == null) goto L21;
        r0.put(r8.j(), r8);     // Catch: Exception -> L26
    L26:
        e = move-exception;
        a0 r10 = this.a.e();
        if (r10 == null) goto L32;
        g r11 = r10.logger();
        if (r11 == null) goto L32;
        r11.e("HostBackupService", "initRecoveryHostFromDisk fail", e);
    L32:
        return r0;
    L13:
        if (r3.length() == 0) goto L16;
        r6 = false;
        goto L17
    L5:
        r2 = null;
        goto L6
    }

    private final boolean F(String r7) {
        List<String> r0 = u().c();
        Object r2 = null;
        if (r0 == null) goto L11;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        Object r3 = r1.next();
        if (h.U(r7, (String) r3, false, 2, null) == false) goto L6;
        r2 = r3;
    L10:
        r2 = (String) r2;
    L11:
        if (r2 == null) goto L17;
        return true;
    L17:
        return false;
    }

    private final RecoveryHostInfo G(String r15, long r16) {
        e r0 = u().e();
        List<d> r1 = r0.g();
        g r2 = null;
        if (r1 == null) goto L12;
        Iterator<T> r3 = r1.iterator();
    L6:
        if (r3.hasNext() == false) goto L10;
        Object r4 = r3.next();
        if (Intrinsics.c(((d) r4).e(), r15) == false) goto L6;
    L11:
        d r5 = (d) r4;
    L14:
        if (r5 == null) goto L16;
        int r6 = r5.j();
    L17:
        int r9 = r6;
        if (r5 == null) goto L20;
        int r7 = r5.i();
    L21:
        int r10 = r7;
        if (r5 == null) goto L24;
        int r8 = r5.c();
    L25:
        int r11 = r8;
        if (r5 == null) goto L28;
        int r12 = r5.b();
    L29:
        int r13 = r12;
        a0 r14 = this.a.e();
        if (r14 == null) goto L33;
        r2 = r14.logger();
    L33:
        return new RecoveryHostInfo(r15, r16, r9, r10, r11, r13, r2);
    L28:
        r12 = r0.e();
        goto L29
    L24:
        r8 = r0.f();
        goto L25
    L20:
        r7 = r0.h();
        goto L21
    L16:
        r6 = r0.i();
        goto L17
    L10:
        r4 = null;
        goto L11
    L12:
        r5 = null;
        goto L14
    }

    static /* synthetic */ RecoveryHostInfo H(HostBackupService r0, String r1, long r2, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = com.hago.kmmbase.c.a.a();
    L6:
        return r0.G(r1, r2);
    }

    private final void I(FailureHostInfo r4) {
        r4.m(true);
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        c r1 = (c) ((p) r0.next()).a();
        if (r1 == null) goto L4;
        r1.b(r4.e());
        goto L4
    L8:
        R(r4);
    }

    private final void J(RecoveryHostInfo r5) {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        c r1 = (c) ((p) r0.next()).a();
        if (r1 == null) goto L4;
        r1.f(r5.j(), r5.l());
        goto L4
    L8:
        int r2 = r5.l();
        if (r2 != 0) goto L11;
    L13:
        q(r5.j(), r5.l());
        return;
    L11:
        if (r2 == 100) goto L13;
    }

    private final FailureHostInfo K(String r9, long r10) {
        if (r9.length() != 0) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L32;
        return null;
    L32:
        kotlinx.serialization.json.a.C2802a r2 = kotlinx.serialization.json.a.d;     // Catch: Exception -> L25
        kotlinx.serialization.modules.d r4 = r2.a();     // Catch: Exception -> L25
        KTypeProjection.a r6 = KTypeProjection.c;     // Catch: Exception -> L25
        Map r0 = (Map) r2.d(kotlinx.serialization.h.b(r4, z.o(Map.class, r6.a(z.m(String.class)), r6.a(z.m(String.class)))), r9);     // Catch: Exception -> L25
        String r3 = (String) r0.get("lastTime");     // Catch: Exception -> L25
        if (r3 == null) goto L12;
        long r5 = Long.parseLong(r3);     // Catch: Exception -> L25
    L14:
        if (r5 >= r10) goto L16;
        return null;
    L16:
        String r11 = (String) r0.get("host");     // Catch: Exception -> L25
        if (r11 == null) goto L24;
        String r12 = (String) r0.get("lastUrl");     // Catch: Exception -> L25
        if (r12 != null) goto L21;
        r12 = "";
    L21:
        FailureHostInfo r7 = new FailureHostInfo(r11);     // Catch: Exception -> L25
        r7.l(true);     // Catch: Exception -> L25
        r7.m(true);     // Catch: Exception -> L25
        r7.g(r5);     // Catch: Exception -> L25
        r7.n(r12);     // Catch: Exception -> L25
        return r7;
    L24:
        throw new IllegalArgumentException("host is null");     // Catch: Exception -> L25
    L12:
        r5 = 0;
    L25:
        e = move-exception;
        a0 r13 = this.a.e();
        if (r13 == null) goto L31;
        g r14 = r13.logger();
        if (r14 == null) goto L31;
        r14.e("HostBackupService", "parseStr2FailureHostInfo " + r9 + " fail", e);
    L31:
        return null;
    L5:
        r1 = false;
        goto L7
    }

    private final RecoveryHostInfo L(String r9, long r10) {
        int r2 = 0;
        if (r9.length() != 0) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L40;
        return null;
    L40:
        kotlinx.serialization.json.a.C2802a r3 = kotlinx.serialization.json.a.d;     // Catch: Exception -> L33
        kotlinx.serialization.modules.d r4 = r3.a();     // Catch: Exception -> L33
        KTypeProjection.a r6 = KTypeProjection.c;     // Catch: Exception -> L33
        Map r0 = (Map) r3.d(kotlinx.serialization.h.b(r4, z.o(Map.class, r6.a(z.m(String.class)), r6.a(z.m(String.class)))), r9);     // Catch: Exception -> L33
        String r5 = (String) r0.get("lastTime");     // Catch: Exception -> L33
        if (r5 == null) goto L12;
        long r7 = Long.parseLong(r5);     // Catch: Exception -> L33
    L14:
        if (r7 >= r10) goto L16;
        return null;
    L16:
        String r11 = (String) r0.get("host");     // Catch: Exception -> L33
        if (r11 == null) goto L32;
        String r12 = (String) r0.get("traffic");     // Catch: Exception -> L33
        if (r12 == null) goto L21;
        int r13 = Integer.parseInt(r12);     // Catch: Exception -> L33
    L22:
        String r8 = (String) r0.get("success");     // Catch: Exception -> L33
        if (r8 == null) goto L25;
        int r14 = Integer.parseInt(r8);     // Catch: Exception -> L33
    L26:
        String r15 = (String) r0.get("failure");     // Catch: Exception -> L33
        if (r15 == null) goto L29;
        r2 = Integer.parseInt(r15);     // Catch: Exception -> L33
    L29:
        RecoveryHostInfo r16 = G(r11, r7);     // Catch: Exception -> L33
        r16.t(r13);     // Catch: Exception -> L33
        r16.u(r14);     // Catch: Exception -> L33
        r16.s(r2);     // Catch: Exception -> L33
        return r16;
    L25:
        r14 = 0;
        goto L26
    L21:
        r13 = 0;
        goto L22
    L32:
        throw new IllegalArgumentException("host is null");     // Catch: Exception -> L33
    L12:
        r7 = 0;
    L33:
        e = move-exception;
        a0 r17 = this.a.e();
        if (r17 == null) goto L39;
        g r18 = r17.logger();
        if (r18 == null) goto L39;
        r18.e("HostBackupService", "parseStr2RecoveryHostInfo " + r9 + " fail", e);
    L39:
        return null;
    L5:
        r1 = false;
        goto L7
    }

    private final String M(RecoveryHostInfo r8) {
        HashMap r1 = j0.j(new Pair[]{o.a("host", r8.j()), o.a("lastTime", String.valueOf(r8.i())), o.a("traffic", String.valueOf(r8.l())), o.a("success", String.valueOf(r8.n())), o.a("failure", String.valueOf(r8.g()))});     // Catch: Exception -> L5
        kotlinx.serialization.json.a.C2802a r2 = kotlinx.serialization.json.a.d;     // Catch: Exception -> L5
        kotlinx.serialization.modules.d r3 = r2.a();     // Catch: Exception -> L5
        KTypeProjection.a r5 = KTypeProjection.c;     // Catch: Exception -> L5
        return r2.c(kotlinx.serialization.h.b(r3, z.o(HashMap.class, r5.a(z.m(String.class)), r5.a(z.m(String.class)))), r1);
    L5:
        e = move-exception;
        a0 r4 = this.a.e();
        if (r4 == null) goto L15;
        g r6 = r4.logger();
        if (r6 == null) goto L16;
        r6.e("HostBackupService", "recoveryHostInfo2Str " + r8 + " fail", e);
        return null;
    L16:
        return null;
    L15:
        return null;
    }

    private final String N() {
        return this.a.c();
    }

    private final void P() {
        StringBuilder r0 = new StringBuilder();
        Iterator<Map.Entry<String, FailureHostInfo>> r1 = z().entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        Map.Entry<String, FailureHostInfo> r2 = r1.next();
        if (r2.getValue().i() == false) goto L4;
        String r3 = s(r2.getValue());
        if (r3 == null) goto L4;
        r0.append(r3);
        r0.append("##");
        goto L4
    L10:
        String r4 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r4, "resultStr.toString()");
        a0 r5 = this.a.e();
        if (r5 == null) goto L15;
        g r6 = r5.logger();
        if (r6 == null) goto L15;
        r6.d("HostBackupService", "save local failure host: " + r4);
    L15:
        LocalStorage r7 = com.hiyo.grace.bridge.d.e();
        if (r7 == null) goto L26;
        r7.c(t(), r4);
        return;
    }

    private final void Q() {
        StringBuilder r0 = new StringBuilder();
        Iterator<Map.Entry<String, RecoveryHostInfo>> r1 = B().entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        String r2 = M(r1.next().getValue());
        if (r2 == null) goto L4;
        r0.append(r2);
        r0.append("##");
        goto L4
    L8:
        String r3 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "resultStr.toString()");
        a0 r4 = this.a.e();
        if (r4 == null) goto L13;
        g r5 = r4.logger();
        if (r5 == null) goto L13;
        r5.d("HostBackupService", "save local recovery host: " + r3);
    L13:
        LocalStorage r6 = com.hiyo.grace.bridge.d.e();
        if (r6 == null) goto L22;
        r6.c(N(), r3);
        return;
    }

    private final void R(FailureHostInfo r9) {
        com.hiyo.grace.dispatcher.host.a r0 = x();
        A().i(r9, new DomainDetectorService.b(r0.c(), r0.a() * ((long) 1000)));
    }

    private final void S(FailureHostInfo r5, boolean r6) {
        e r0 = u().e();
        if (r6 == false) goto L5;
    L12:
        a0 r1 = this.a.e();
        if (r1 == null) goto L17;
        g r2 = r1.logger();
        if (r2 == null) goto L17;
        r2.e("HostBackupService", "execute backup logic " + r5 + ", hasJudge: " + r6, null);
    L17:
        I(r5);
        P();
        q(r5.e(), 0);
        return;
    L5:
        if (r5.i() == true) goto L19;
        a0 r3 = this.a.e();
        if (r3 == null) goto L9;
        g r4 = r3.logger();
    L11:
        if (r5.h(r0, r4) == true) goto L12;
        return;
    L9:
        r4 = null;
        goto L11
    }

    static /* synthetic */ void T(HostBackupService r0, FailureHostInfo r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.S(r1, r2);
    }

    public static final /* synthetic */ void a(HostBackupService r0, String r1, boolean r2, int r3) {
        r0.r(r1, r2, r3);
    }

    public static final /* synthetic */ b c(HostBackupService r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.hiyo.grace.dispatcher.host.a d(HostBackupService r0) {
        return r0.x();
    }

    public static final /* synthetic */ ConcurrentHashMap e(HostBackupService r0) {
        return r0.z();
    }

    public static final /* synthetic */ ConcurrentHashMap f(HostBackupService r0) {
        return r0.B();
    }

    public static final /* synthetic */ void g(HostBackupService r0, String r1, String r2) {
        r0.C(r1, r2);
    }

    public static final /* synthetic */ ConcurrentHashMap i(HostBackupService r0) {
        return r0.D();
    }

    public static final /* synthetic */ ConcurrentHashMap j(HostBackupService r0) {
        return r0.E();
    }

    public static final /* synthetic */ void l(HostBackupService r0, RecoveryHostInfo r1) {
        r0.J(r1);
    }

    public static final /* synthetic */ void n(HostBackupService r0) {
        r0.P();
    }

    public static final /* synthetic */ void o(HostBackupService r0) {
        r0.Q();
    }

    private final boolean p(long r2) {
        return !u().b().contains(Long.valueOf(r2));
    }

    private final void q(String r3, int r4) {
        HashMap<String, String> r0 = new HashMap();
        r0.put("host", r3);
        r0.put("traffic", String.valueOf(r4));
        b r5 = this.a;
        r5.d(r0, r5.g());
    }

    private final void r(String r4, boolean r5, int r6) {
        HashMap<String, String> r0 = new HashMap();
        r0.put("happen_time", String.valueOf(com.hago.kmmbase.c.a.a()));
        r0.put("host", r4);
        r0.put("retry_time", String.valueOf(r6));
        if (r5 == false) goto L5;
        String r7 = "0";
    L6:
        r0.put("result", r7);
        b r8 = this.a;
        r8.d(r0, r8.f());
        return;
    L5:
        r7 = "1";
        goto L6
    }

    private final String s(FailureHostInfo r9) {
        Long r2 = r9.j();     // Catch: Exception -> L11
        if (r2 == null) goto L10;
        long r3 = r2.longValue();     // Catch: Exception -> L11
        Pair[] r4 = new Pair[3];     // Catch: Exception -> L11
        r4[0] = o.a("host", r9.e());     // Catch: Exception -> L11
        String r7 = r9.f();     // Catch: Exception -> L11
        if (r7 != null) goto L8;
        r7 = "";
    L8:
        r4[1] = o.a("lastUrl", r7);     // Catch: Exception -> L11
        r4[2] = o.a("lastTime", String.valueOf(r3));     // Catch: Exception -> L11
        HashMap r5 = j0.j(r4);     // Catch: Exception -> L11
        kotlinx.serialization.json.a.C2802a r6 = kotlinx.serialization.json.a.d;     // Catch: Exception -> L11
        kotlinx.serialization.modules.d r8 = r6.a();     // Catch: Exception -> L11
        KTypeProjection.a r10 = KTypeProjection.c;     // Catch: Exception -> L11
        return r6.c(kotlinx.serialization.h.b(r8, z.o(HashMap.class, r10.a(z.m(String.class)), r10.a(z.m(String.class)))), r5);
    L10:
        return null;
    L11:
        e = move-exception;
        a0 r11 = this.a.e();
        if (r11 == null) goto L17;
        g r12 = r11.logger();
        if (r12 == null) goto L17;
        r12.e("HostBackupService", "failureHostInfo2Str fail info: " + r9, e);
    L17:
        return null;
    }

    private final String t() {
        return this.a.h();
    }

    private final com.hiyo.grace.dispatcher.backup.a u() {
        com.hiyo.grace.dispatcher.backup.a r0 = this.a.b();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return v();
    }

    private final com.hiyo.grace.dispatcher.backup.a v() {
        return (com.hiyo.grace.dispatcher.backup.a) this.e.getValue();
    }

    private final com.hiyo.grace.dispatcher.host.a w() {
        return (com.hiyo.grace.dispatcher.host.a) this.f.getValue();
    }

    private final com.hiyo.grace.dispatcher.host.a x() {
        com.hiyo.grace.dispatcher.host.a r0 = this.a.a();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return w();
    }

    private final FailureHostInfo y(String r3) {
        if (r3.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        FailureHostInfo r1 = z().get(r3);
        if (r1 != null) goto L12;
        FailureHostInfo r2 = new FailureHostInfo(r3);
        z().put(r3, r2);
        return r2;
    L12:
        return r1;
    L10:
        return null;
    L5:
        r0 = false;
        goto L6
    }

    private final ConcurrentHashMap<String, FailureHostInfo> z() {
        return (ConcurrentHashMap) this.c.getValue();
    }

    public final void O(@NotNull c r4) {
        Intrinsics.checkNotNullParameter(r4, "watcher");
        this.b.add(new p(r4));
        Iterator<Map.Entry<String, FailureHostInfo>> r0 = z().entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        FailureHostInfo r1 = r0.next().getValue();
        if (r1.i() == false) goto L4;
        I(r1);
        goto L4
    L8:
        Iterator<Map.Entry<String, RecoveryHostInfo>> r2 = B().entrySet().iterator();
    L10:
        if (r2.hasNext() == false) goto L12;
        J(r2.next().getValue());
        goto L10
    L12:
        a0 r3 = this.a.e();
        boolean r5 = true;
        if (r3 != null) goto L15;
    L17:
        r5 = false;
    L18:
        if (r5 == false) goto L31;
        a0 r6 = this.a.e();
        if (r6 == null) goto L32;
        g r7 = r6.logger();
        if (r7 == null) goto L33;
        r7.d("HostBackupService", "register health watcher: " + this.b.size() + ' ' + z.b(r4.getClass()).f());
        return;
    L33:
        return;
    L32:
        return;
    L31:
        return;
    L15:
        if (r3.isDebuggable() != true) goto L17;
        goto L17
    }

    @Override // com.hiyo.grace.n0.a
    public void b(@NotNull a0 r2, @NotNull String r3, @NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "host");
        if (r4.length() != 0) goto L5;
        boolean r5 = true;
    L6:
        if (r5 == false) goto L8;
        return;
    L8:
        final RecoveryHostInfo r6 = B().get(r4);
        if (r6 == null) goto L11;
        r6.r(new HostBackupService$onSuccess$1(this, r4, r6));
    L11:
        Q();
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.hiyo.grace.n0.a
    public void m(@NotNull a0 r8, @NotNull final String r9, @NotNull final String r10, @NotNull Throwable r11, long r12) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r10, "host");
        Intrinsics.checkNotNullParameter(r11, "e");
        if (r10.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return;
    L9:
        if (u().a() == true) goto L15;
        g r13 = r8.logger();
        if (r13 == null) goto L44;
        r13.e("HostBackupService", "onFailure ignore, backup not enable", null);
        return;
    L44:
        return;
    L15:
        if (r12 == 32) goto L39;
        if ((r11 instanceof IOException) == false) goto L39;
        if (com.hiyo.grace.bridge.d.g() == false) goto L39;
        if (p(r12) == false) goto L39;
        if (F(r10) == false) goto L28;
        g r14 = r8.logger();
        if (r14 == null) goto L45;
        r14.e("HostBackupService", "url: " + r9 + " ignore because in black list", null);
        return;
    L45:
        return;
    L28:
        final RecoveryHostInfo r15 = B().get(r10);
        if (r15 == null) goto L35;
        g r16 = r8.logger();
        if (r16 == null) goto L33;
        r16.d("HostBackupService", "handle recovery failure host: " + r10 + ", url: " + r9);
    L33:
        r15.q(new HostBackupService$onFailure$1(this, r15, r10, r9));
        Q();
        return;
    L35:
        FailureHostInfo r17 = y(r10);
        if (r17 == null) goto L46;
        r17.k(r9);
        T(this, r17, false, 2, null);
        return;
    L46:
        return;
    L39:
        if (r8.isDebuggable() == false) goto L48;
        g r18 = r8.logger();
        if (r18 == null) goto L49;
        r18.d("HostBackupService", "url: " + r9 + " code: " + r12 + " exception: " + r11 + " ignore because not match");
        return;
    L49:
        return;
    L48:
        return;
    L5:
        r0 = false;
        goto L6
    }
}
