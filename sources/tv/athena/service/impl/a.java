package tv.athena.service.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.klog.api.KLog;
import tv.athena.service.api.ISvcConfig;
import tv.athena.service.api.Service;
import tv.athena.service.api.hide.IService;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a implements ISvcConfig {
    private static long a;
    private static String b;
    private static int c;
    private static String d;
    private static int e;
    private static Map<String, String> f;
    private static Map<String, String> g;
    private static IService h;
    public static final a i = null;

    static {
        i = new a();
        b = "";
        c = 80;
        d = "";
        e = 50230;
        f = new LinkedHashMap();
        g = new LinkedHashMap();
    }

    private a() {
    }

    @NotNull
    public a a(@NotNull String r2) {
        Intrinsics.g(r2, "areaCode");
        d = r2;
        return this;
    }

    @Override // tv.athena.service.api.ISvcConfig
    public boolean apply() {
        Service.INSTANCE.setServiceImpl(h);
        IService r2 = h;
        if (r2 == null) goto L5;
        r2.start(a, d, b, c, f, g, e);
    L5:
        KLog.i("SvcConfig", "service config: iService: " + h + " appId: " + a + " serverIp: " + b + "serverPort: " + c + "areaCode: " + d + "sCode: " + e + "defaultHeaders: " + f + "defaultRouteArgs: " + g);
        return false;
    }

    @Override // tv.athena.service.api.ISvcConfig
    @NotNull
    public ISvcConfig setAppId(long r1) {
        a = r1;
        return this;
    }

    @Override // tv.athena.service.api.ISvcConfig
    public /* bridge */ /* synthetic */ ISvcConfig setAreaCode(String r1) {
        return a(r1);
    }

    @Override // tv.athena.service.api.ISvcConfig
    @NotNull
    public ISvcConfig setDefaultHeaders(@NotNull Map<String, String> r2) {
        Intrinsics.g(r2, "headers");
        f = r2;
        return this;
    }

    @Override // tv.athena.service.api.ISvcConfig
    @NotNull
    public ISvcConfig setDefaultRouteArgs(@NotNull Map<String, String> r2) {
        Intrinsics.g(r2, "routeArgs");
        g = r2;
        return this;
    }

    @Override // tv.athena.service.api.ISvcConfig
    @NotNull
    public ISvcConfig setIService(@NotNull IService r2) {
        Intrinsics.g(r2, "service");
        h = r2;
        return this;
    }

    @Override // tv.athena.service.api.ISvcConfig
    @NotNull
    public ISvcConfig setSCode(int r1) {
        e = r1;
        return this;
    }

    @Override // tv.athena.service.api.ISvcConfig
    @NotNull
    public ISvcConfig setServerIp(@NotNull String r2) {
        Intrinsics.g(r2, "serverIp");
        b = r2;
        return this;
    }

    @Override // tv.athena.service.api.ISvcConfig
    @NotNull
    public ISvcConfig setServerPort(int r1) {
        c = r1;
        return this;
    }
}
