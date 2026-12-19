package com.hiyo.netquality.detect;

import com.hiyo.grace.v0;
import com.hiyo.netquality.config.NetworkTesterConfig;
import com.hiyo.netquality.diagno.model.CheckNetworkType;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import com.hiyo.netquality.monitor.j;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a {

    @NotNull
    private final com.hiyo.netquality.api.c a;

    @NotNull
    private final List<String> b;

    @NotNull
    private final List<CheckNetworkType> c;

    @Nullable
    private Map<String, ? extends Object> d;

    @Nullable
    private j e;

    @NotNull
    private c f;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull com.hiyo.netquality.api.c r2, @NotNull List<String> r3, @NotNull List<? extends CheckNetworkType> r4) {
        Intrinsics.checkNotNullParameter(r2, "contextGetter");
        Intrinsics.checkNotNullParameter(r3, "hostList");
        Intrinsics.checkNotNullParameter(r4, "checkList");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.f = new c();
    }

    public /* synthetic */ a(com.hiyo.netquality.api.c r1, List r2, List r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = r.g(new CheckNetworkType[]{CheckNetworkType.NS_LOOKUP, CheckNetworkType.PING});
    L5:
        this(r1, r2, r3);
    }

    private final NetworkTesterConfig a() {
        return this.a.t().getTesterConfig();
    }

    private final void b(NetworkType r4, Map<String, ? extends Object> r5) {
        this.a.d("NetQuality", "onNetStatusChange :" + r4);
        j r0 = this.e;
        if (r0 == null) goto L6;
        r0.onChange(r4, r5);
        return;
    }

    private final HashMap<String, Map<String, BaseTestResult>> e() {
        return this.f.startDiagnose(this.c, this.b, this.a.appContext());
    }

    public final void c(@Nullable j r1) {
        this.e = r1;
    }

    public final void d(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "networkDiagnose");
        this.f = r2;
    }

    public final void f() {
        if (v0.d(v0.a, null, 1, null) == true) goto L5;
        b(NetworkType.NET_TYPE_OFFLINE, null);
        return;
    L5:
        NetworkTesterConfig r0 = a();
        HashMap<String, Map<String, BaseTestResult>> r1 = e();
        if (this.d == null) goto L8;
        HashMap<String, Map<String, BaseTestResult>> r2 = new HashMap();
        Map<? extends String, ? extends Map<String, BaseTestResult>> r3 = this.d;
        Intrinsics.e(r3);
        r2.putAll(r3);
        r2.putAll(r1);
    L9:
        b(com.hiyo.netquality.common.a.a.a(r1, r0), r2);
        return;
    L8:
        r2 = r1;
        goto L9
    }

    @NotNull
    public final com.hiyo.netquality.monitor.helper.c g() {
        if (v0.d(v0.a, null, 1, null) == false) goto L7;
        NetworkTesterConfig r0 = a();
        HashMap<String, Map<String, BaseTestResult>> r1 = e();
        return new com.hiyo.netquality.monitor.helper.c(com.hiyo.netquality.common.a.a.a(r1, r0), r1);
    L7:
        return new com.hiyo.netquality.monitor.helper.c(NetworkType.NET_TYPE_OFFLINE, null);
    }
}
