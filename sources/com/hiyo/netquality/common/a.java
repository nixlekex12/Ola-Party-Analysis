package com.hiyo.netquality.common;

import com.hiyo.netquality.config.NetworkTesterConfig;
import com.hiyo.netquality.detect.NetworkType;
import com.hiyo.netquality.diagno.model.CheckNetworkType;
import com.hiyo.netquality.diagno.model.resource.connect.ConnectTester;
import com.hiyo.netquality.diagno.model.resource.dns.DnsLookup;
import com.hiyo.netquality.diagno.model.resource.ping.PingBean;
import com.hiyo.netquality.diagno.model.resource.wifiauth.WifiAuthBean;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a {

    @NotNull
    public static final C0509a a = null;

    /* JADX INFO: renamed from: com.hiyo.netquality.common.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0509a {
        private C0509a() {
        }

        public /* synthetic */ C0509a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        private final NetworkType b(String r5, BaseTestResult r6, NetworkTesterConfig r7) {
            if (Intrinsics.c(r5, CheckNetworkType.NS_LOOKUP.name) == false) goto L9;
            Intrinsics.f(r6, "null cannot be cast to non-null type com.hiyo.netquality.diagno.model.resource.dns.DnsLookup.DnsResult");
            if (((DnsLookup.DnsResult) r6).duration <= r7.getMinDnsTime()) goto L37;
            return NetworkType.NET_TYPE_POOR;
        L37:
            if (r6.getResult() == true) goto L41;
            return NetworkType.NET_TYPE_POOR;
        L41:
            return NetworkType.NET_TYPE_GOOD;
        L9:
            if (Intrinsics.c(r5, CheckNetworkType.CONNECT.name) == false) goto L17;
            Intrinsics.f(r6, "null cannot be cast to non-null type com.hiyo.netquality.diagno.model.resource.connect.ConnectTester.Result");
            ConnectTester.Result r8 = (ConnectTester.Result) r6;
            if (r8.getTimeoutTime() != 0) goto L37;
            if (r8.getAvgConnectTime() <= r7.getMinRttTime()) goto L37;
            return NetworkType.NET_TYPE_POOR;
        L17:
            if (Intrinsics.c(r5, CheckNetworkType.PING.name) == false) goto L31;
            Intrinsics.f(r6, "null cannot be cast to non-null type com.hiyo.netquality.diagno.model.resource.ping.PingBean");
            PingBean r9 = (PingBean) r6;
            if (r9.getRttAvg() > r7.getMinRttTime()) goto L29;
            String r10 = r9.getIp();
            if (r10 != null) goto L23;
        L26:
            boolean r11 = true;
        L27:
            if (r11 == false) goto L37;
        L23:
            if (r10.length() == 0) goto L26;
            r11 = false;
        L29:
            return NetworkType.NET_TYPE_POOR;
        L31:
            if (Intrinsics.c(r5, CheckNetworkType.WIFI_AUTH.name) == false) goto L37;
            Intrinsics.f(r6, "null cannot be cast to non-null type com.hiyo.netquality.diagno.model.resource.wifiauth.WifiAuthBean");
            WifiAuthBean r12 = (WifiAuthBean) r6;
            if (r6.getResult() == true) goto L37;
            return NetworkType.NET_TYPE_OFFLINE;
        }

        @JvmStatic
        @NotNull
        public final NetworkType a(@NotNull HashMap<String, Map<String, BaseTestResult>> r5, @NotNull NetworkTesterConfig r6) {
            Intrinsics.checkNotNullParameter(r5, "resultMap");
            Intrinsics.checkNotNullParameter(r6, "netTesterConfig");
            Iterator<Map.Entry<String, Map<String, BaseTestResult>>> r7 = r5.entrySet().iterator();
        L4:
            if (r7.hasNext() == false) goto L12;
            Iterator<Map.Entry<String, BaseTestResult>> r0 = r7.next().getValue().entrySet().iterator();
        L7:
            if (r0.hasNext() == false) goto L4;
            Map.Entry<String, BaseTestResult> r1 = r0.next();
            NetworkType r2 = a.a.b(r1.getKey(), r1.getValue(), r6);
            if (r2 == NetworkType.NET_TYPE_GOOD) goto L7;
            return r2;
        L12:
            return NetworkType.NET_TYPE_GOOD;
        }
    }

    static {
        a = new C0509a(null);
    }
}
