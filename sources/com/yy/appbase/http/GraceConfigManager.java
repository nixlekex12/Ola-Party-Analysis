package com.yy.appbase.http;

import android.text.TextUtils;
import com.hago.kmmbase.KsJsonUtils;
import com.hiyo.netquality.config.NetworkQualityServiceConfig;
import com.hiyo.netquality.keep.KeepConnectConfig;
import com.yy.appbase.http.utils.LogUtil;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.j;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GraceConfigManager {

    @NotNull
    public static final GraceConfigManager INSTANCE = null;

    @NotNull
    private static final CopyOnWriteArrayList<ArrayList<com.hiyo.grace.dispatcher.bean.a>> mDefaultHostConfigItems = null;

    @NotNull
    private static final CopyOnWriteArrayList<ArrayList<com.hiyo.grace.dispatcher.bean.a>> mWebsocketHostConfigItems = null;

    @Nullable
    private static volatile com.hiyo.grace.components.dispatcher.config.a sGraceNetDispatcherConfig;

    @Nullable
    private static volatile com.hiyo.grace.components.config.e sGraceNetLibConfig;
    private static volatile boolean sNetLibConfigFetched;

    @Nullable
    private static volatile NetworkConfigWrapper sNetworkConfig;
    private static volatile boolean sNetworkConfigFetched;

    static {
        INSTANCE = new GraceConfigManager();
        mDefaultHostConfigItems = new CopyOnWriteArrayList();
        mWebsocketHostConfigItems = new CopyOnWriteArrayList();
        u.q(new b());
        u.q(new c());
    }

    private GraceConfigManager() {
    }

    private static final void _init_$lambda$0() {
        INSTANCE.initNetworkDispatcherConfig();
    }

    private static final void _init_$lambda$1() {
        INSTANCE.initNetLibConfig();
    }

    public static /* synthetic */ void a() {
        _init_$lambda$1();
    }

    private final void addHostDispatchConfig(boolean r7, ArrayList<com.hiyo.grace.dispatcher.bean.a> r8, String r9) {
        if (r7 == false) goto L4;
        CopyOnWriteArrayList<ArrayList<com.hiyo.grace.dispatcher.bean.a>> r10 = mWebsocketHostConfigItems;
    L5:
        Iterator<T> r0 = r10.iterator();
    L6:
        Object r2 = null;
        if (r0.hasNext() == false) goto L19;
        Object r1 = r0.next();
        ArrayList r3 = (ArrayList) r1;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        Iterator r4 = r3.iterator();
    L10:
        if (r4.hasNext() == false) goto L14;
        Object r5 = r4.next();
        if (Intrinsics.c(((com.hiyo.grace.dispatcher.bean.a) r5).b(), r9) == false) goto L10;
        r2 = r5;
    L14:
        if (r2 == null) goto L16;
        boolean r6 = true;
    L17:
        if (r6 == false) goto L6;
        r2 = r1;
        goto L19
    L16:
        r6 = false;
    L19:
        ArrayList r11 = (ArrayList) r2;
        if (r11 == null) goto L22;
        r10.remove(r11);
    L22:
        r10.add(r8);
        applyConfig2GraceProvider(sGraceNetDispatcherConfig);
        return;
    L4:
        r10 = mDefaultHostConfigItems;
        goto L5
    }

    private final void applyConfig2GraceProvider(com.hiyo.grace.components.dispatcher.config.a r12) {
        Object r0 = null;
        if (r12 == null) goto L32;
        com.hiyo.grace.components.dispatcher.config.a r10 = new com.hiyo.grace.components.dispatcher.config.a(null, null, null, null, null, null, 63, null);
        r10.j(r12.d());
        r10.g(r12.a());
        r10.k(r12.e());
        r10.i(r12.c());
        r10.l(r12.f());
        com.hiyo.grace.components.config.c r1 = new com.hiyo.grace.components.config.c();
        com.hiyo.grace.components.config.c r2 = r12.b();
        if (r2 == null) goto L7;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r3 = r2.b();
    L8:
        r1.l(r3);
        com.hiyo.grace.components.config.c r4 = r12.b();
        if (r4 == null) goto L11;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r5 = r4.d();
    L12:
        r1.n(r5);
        com.hiyo.grace.components.config.c r6 = r12.b();
        if (r6 == null) goto L15;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r7 = r6.e();
    L16:
        r1.o(r7);
        com.hiyo.grace.components.config.c r8 = r12.b();
        if (r8 == null) goto L19;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r9 = r8.c();
    L20:
        r1.m(r9);
        ArrayList r11 = new ArrayList();
        com.hiyo.grace.components.config.c r13 = r12.b();
        if (r13 == null) goto L23;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r14 = r13.a();
    L24:
        if (r14 == null) goto L26;
        r11.addAll(r14);
    L26:
        r11.addAll(mDefaultHostConfigItems);
        r1.k(r11);
        ArrayList r15 = new ArrayList();
        com.hiyo.grace.components.config.c r16 = r12.b();
        if (r16 == null) goto L29;
        r0 = r16.f();
    L29:
        if (r0 == null) goto L31;
        r15.addAll(r0);
    L31:
        r15.addAll(mWebsocketHostConfigItems);
        r1.p(r15);
        r10.h(r1);
        r0 = r10;
        goto L32
    L23:
        r14 = null;
        goto L24
    L19:
        r9 = null;
        goto L20
    L15:
        r7 = null;
        goto L16
    L11:
        r5 = null;
        goto L12
    L7:
        r3 = null;
    L32:
        com.yy.base.okhttp.g.s().d(r0);
    }

    public static /* synthetic */ void b(String r0) {
        setNetLibConfigJson$lambda$6$lambda$5(r0);
    }

    public static /* synthetic */ void c() {
        _init_$lambda$0();
    }

    public static /* synthetic */ void d(String r0) {
        setNetworkConfigJson$lambda$3$lambda$2(r0);
    }

    private final com.hiyo.grace.components.config.e initNetLibConfig() {
        if (sNetLibConfigFetched == true) goto L33;
        if (sGraceNetLibConfig != null) goto L33;
        monitor-enter(this);
    L29:
        th = move-exception;
        throw th;
    L8:
        if (sNetLibConfigFetched == false) goto L10;
    L26:
        Unit r0 = Unit.a;     // Catch: Throwable -> L29
        monitor-exit(this);
        goto L33
    L10:
        if (sGraceNetLibConfig != null) goto L26;
        boolean r2 = true;
        String r1 = com.yy.base.utils.filestorage.b.l().t(true, "hago_lib_json_config");     // Catch: Throwable -> L29
        LogUtil.i("NetLibConfig", "json = " + r1);     // Catch: Throwable -> L29
        Result.a r3 = Result.Companion;     // Catch: Throwable -> L24
        if (TextUtils.isEmpty(r1) == false) goto L15;
        r1 = UnifyConfig.INSTANCE.getLocalDefaultConfigJson(BssCode.NETWORK);     // Catch: Throwable -> L24
        LogUtil.i("NetLibConfig", "json is null retry parse json = " + r1);     // Catch: Throwable -> L24
    L15:
        if (r1 != null) goto L17;
    L20:
        if (r2 == true) goto L22;
        GraceConfigManager r4 = INSTANCE;     // Catch: Throwable -> L24
        Intrinsics.checkNotNullExpressionValue(r1, "json");     // Catch: Throwable -> L24
        r4.parseNetLibConfig(r1);     // Catch: Throwable -> L24
    L22:
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L24
    L17:
        if (r1.length() == 0) goto L20;
        r2 = false;
    L24:
        th = move-exception;
        Result.a r5 = Result.Companion;     // Catch: Throwable -> L29
        Result.m826constructorimpl(n.a(th));     // Catch: Throwable -> L29
    L33:
        return sGraceNetLibConfig;
    }

    private final com.hiyo.grace.components.dispatcher.config.a initNetworkDispatcherConfig() {
        if (sNetworkConfigFetched == true) goto L29;
        if (sGraceNetDispatcherConfig != null) goto L29;
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L8:
        if (sNetworkConfigFetched == false) goto L10;
    L22:
        Unit r0 = Unit.a;     // Catch: Throwable -> L25
        monitor-exit(this);
        goto L29
    L10:
        if (sGraceNetDispatcherConfig != null) goto L22;
        String r1 = com.yy.base.utils.filestorage.b.l().t(true, "hago_network_json_config");     // Catch: Throwable -> L25
        LogUtil.i("NetConfigDispatcher", "json = " + r1);     // Catch: Throwable -> L25
        Result.a r2 = Result.Companion;     // Catch: Throwable -> L20
        if (p1.E(r1) == false) goto L16;
        r1 = UnifyConfig.INSTANCE.getLocalDefaultConfigJson(BssCode.NETWORK);     // Catch: Throwable -> L20
        LogUtil.i("NetworkDispatcherConfig", "json is null retry parse json = " + r1);     // Catch: Throwable -> L20
    L16:
        if (p1.E(r1) == true) goto L18;
        GraceConfigManager r3 = INSTANCE;     // Catch: Throwable -> L20
        Intrinsics.checkNotNullExpressionValue(r1, "json");     // Catch: Throwable -> L20
        r3.parseNetworkConfigWrapper(r1);     // Catch: Throwable -> L20
    L18:
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        Result.a r4 = Result.Companion;     // Catch: Throwable -> L25
        Result.m826constructorimpl(n.a(th));     // Catch: Throwable -> L25
    L29:
        return sGraceNetDispatcherConfig;
    }

    private final void parseGraceUseConfig(String r5) {
        JSONObject r6 = com.yy.base.utils.json.a.f(r5);     // Catch: Exception -> L5
        d1.u("grace_use_hago_thread", r6.optBoolean("grace_use_hago_thread", false));     // Catch: Exception -> L5
        d1.w("grace_net_lib_failure_max", r6.optInt("grace_net_lib_failure_max", 2));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.c("GraceConfigManager", "parseGraceUseConfig fail", e, new Object[0]);
    }

    private final void parseNetLibConfig(String r4) {
        kotlinx.serialization.json.a r0 = KsJsonUtils.a.a();
        sGraceNetLibConfig = (com.hiyo.grace.components.config.e) r0.d(kotlinx.serialization.h.b(r0.a(), z.g(com.hiyo.grace.components.config.e.class)), r4);
        com.yy.base.okhttp.g.w().d(r4);
    }

    private final void parseNetworkConfigWrapper(String r6) {
        parseGraceUseConfig(r6);
        sNetworkConfig = (NetworkConfigWrapper) com.yy.base.utils.json.a.j(r6, NetworkConfigWrapper.class);
        kotlinx.serialization.json.a r0 = KsJsonUtils.a.a();
        com.hiyo.grace.components.dispatcher.config.a r7 = (com.hiyo.grace.components.dispatcher.config.a) r0.d(kotlinx.serialization.h.b(r0.a(), z.m(com.hiyo.grace.components.dispatcher.config.a.class)), r6);
        Iterator r1 = r.g(new String[]{"olaparty.com", "bolohi.net", "olaparty.com"}).iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        String r2 = (String) r1.next();
        if (Intrinsics.c(r2, "ihago.net") == true) goto L4;
        com.hiyo.grace.components.config.c r3 = r7.b();
        if (r3 == null) goto L4;
        GraceConfigManager r4 = INSTANCE;
        r4.replacePackageHost(r3.a(), r2);
        r4.replacePackageHost(r3.d(), r2);
        r4.replacePackageHost(r3.c(), r2);
        r4.replacePackageHost(r3.e(), r2);
        r4.replacePackageHost(r3.b(), r2);
        r4.replacePackageHost(r3.f(), r2);
        goto L4
    L10:
        applyConfig2GraceProvider(r7);
        sGraceNetDispatcherConfig = r7;
    }

    private final void replacePackageHost(List<List<com.hiyo.grace.dispatcher.bean.a>> r16, String r17) {
        if (r16 == null) goto L28;
        ArrayList r1 = new ArrayList();
        int r2 = r16.size();
        int r4 = 0;
    L5:
        if (r4 >= r2) goto L17;
        List<com.hiyo.grace.dispatcher.bean.a> r5 = r16.get(r4);
        ArrayList r6 = new ArrayList();
        Iterator r7 = r5.iterator();
    L8:
        if (r7.hasNext() == false) goto L13;
        com.hiyo.grace.dispatcher.bean.a r8 = (com.hiyo.grace.dispatcher.bean.a) r7.next();
        if (kotlin.text.h.U(r8.b(), "ihago.net", false, 2, null) == false) goto L8;
        com.hiyo.grace.dispatcher.bean.a r9 = new com.hiyo.grace.dispatcher.bean.a();
        r9.f(kotlin.text.h.J(r8.b(), "ihago.net", r17, false, 4, null));
        r9.e(r8.a());
        r9.g(r8.c());
        r9.h(r8.d());
        r6.add(r9);
        goto L8
    L13:
        if ((!r6.isEmpty()) == false) goto L15;
        r1.add(r6);
    L15:
        r4 = r4 + 1;
        goto L5
    L17:
        if ((!r1.isEmpty()) == false) goto L29;
        r16.addAll(r1);
        return;
    L29:
        return;
    }

    private static final void setNetLibConfigJson$lambda$6$lambda$5(String r3) {
        com.yy.base.utils.filestorage.b.l().D(true, r3, "hago_lib_json_config");
    }

    private static final void setNetworkConfigJson$lambda$3$lambda$2(String r3) {
        com.yy.base.utils.filestorage.b.l().D(true, r3, "hago_network_json_config");
    }

    public final void addHostToDispatchGroup(boolean r13, @NotNull String... r14) {
        Intrinsics.checkNotNullParameter(r14, "host");
        m.l("GraceConfigManager", "addHostToDispatchGroup isWebsocket: %s, hosts: %s", new Object[]{Boolean.valueOf(r13), j.U(r14, ",", null, null, 0, null, null, 62, null)});
        if (d1.g("append_hago_host_to_backup_517", true) == false) goto L27;
        ArrayList<com.hiyo.grace.dispatcher.bean.a> r0 = new ArrayList();
        int r1 = r14.length;
        int r4 = 0;
        int r5 = 0;
    L5:
        if (r4 >= r1) goto L21;
        String r6 = r14[r4];
        int r7 = r5 + 1;
        if (r6 != null) goto L9;
    L12:
        boolean r8 = true;
    L13:
        if (r8 == true) goto L19;
        com.hiyo.grace.dispatcher.bean.a r9 = new com.hiyo.grace.dispatcher.bean.a();
        r9.f(r6);
        r9.e(true);
        if (r5 != 0) goto L17;
        int r10 = 100;
        String r11 = "register_host_main_percent";
    L18:
        r9.h(d1.l(r11, r10));
        r0.add(r9);
        goto L19
    L17:
        r10 = 80;
        r11 = "register_host_backup_percent";
    L19:
        r4 = r4 + 1;
        r5 = r7;
        goto L5
    L9:
        if (r6.length() == 0) goto L12;
        r8 = false;
        goto L13
    L21:
        if ((!r0.isEmpty()) == false) goto L28;
        addHostDispatchConfig(r13, r0, (String) j.G(r14));
        return;
    L28:
        return;
    }

    @Nullable
    public final List<Integer> disableRetryGroupConfig() {
        NetworkConfigWrapper r0 = sNetworkConfig;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getDisableRetryGroup();
    }

    @Nullable
    public final KeepConnectConfig getKeepConnectConfig() {
        NetworkConfigWrapper r0 = sNetworkConfig;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getKeepConnectConfig();
    }

    @Nullable
    public final com.hiyo.grace.components.dispatcher.config.a getNetDispatchConfig() {
        return sGraceNetDispatcherConfig;
    }

    @Nullable
    public final com.hiyo.grace.components.config.e getNetLibConfig() {
        return sGraceNetLibConfig;
    }

    @Nullable
    public final NetworkMonitorConfig getNetMonitorConfig() {
        NetworkConfigWrapper r0 = sNetworkConfig;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getNetworkMonitorConfig();
    }

    @Nullable
    public final NetworkQualityServiceConfig getNetQualityServiceConfig() {
        NetworkConfigWrapper r0 = sNetworkConfig;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getNetQualityConfig();
    }

    public final void init() {
    }

    public final synchronized void setNetLibConfigJson(@Nullable final String r4) {
        monitor-enter(this);
        if (r4 != null) goto L17;
    L15:
        monitor-exit(this);
        return;
    L17:
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L6
        sNetLibConfigFetched = true;     // Catch: Throwable -> L6
        INSTANCE.parseNetLibConfig(r4);     // Catch: Throwable -> L6
        u.A().execute(new d(r4));     // Catch: Throwable -> L6
        Object r5 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L6
    L8:
        Throwable r6 = Result.m829exceptionOrNullimpl(r5);     // Catch: Throwable -> L12
        if (r6 == null) goto L15;
        m.c("GraceConfigManager", "setNetLibConfigJson fail", r6, new Object[0]);     // Catch: Throwable -> L12
        goto L15
    L6:
        th = move-exception;
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L12
        r5 = Result.m826constructorimpl(n.a(th));     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized void setNetworkConfigJson(@Nullable final String r4) {
        monitor-enter(this);
        if (r4 != null) goto L25;
    L11:
        boolean r2 = true;
    L12:
        if (r2 == false) goto L27;
    L23:
        monitor-exit(this);
        return;
    L27:
        Result.a r3 = Result.Companion;     // Catch: Throwable -> L15
        sNetworkConfigFetched = true;     // Catch: Throwable -> L15
        INSTANCE.parseNetworkConfigWrapper(r4);     // Catch: Throwable -> L15
        u.A().execute(new a(r4));     // Catch: Throwable -> L15
        Object r5 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L15
    L17:
        Throwable r6 = Result.m829exceptionOrNullimpl(r5);     // Catch: Throwable -> L9
        if (r6 == null) goto L23;
        m.c("GraceConfigManager", "setNetworkConfigJson fail", r6, new Object[0]);     // Catch: Throwable -> L9
        goto L23
    L15:
        th = move-exception;
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L9
        r5 = Result.m826constructorimpl(n.a(th));     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L25:
        if (r4.length() == 0) goto L11;
        r2 = false;
        goto L12
    }
}
