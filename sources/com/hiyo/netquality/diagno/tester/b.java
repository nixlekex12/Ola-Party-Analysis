package com.hiyo.netquality.diagno.tester;

import android.content.Context;
import com.hiyo.netquality.diagno.model.CheckNetworkType;
import com.hiyo.netquality.diagno.model.resource.connect.ConnectTester;
import com.hiyo.netquality.diagno.model.resource.dns.DnsLookup;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b {

    @NotNull
    public static final a a = null;

    @Metadata
    public static final class a {

        /* JADX INFO: renamed from: com.hiyo.netquality.diagno.tester.b$a$a, reason: collision with other inner class name */
        @Metadata
        public /* synthetic */ class C0511a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[CheckNetworkType.values().length];
                r0[CheckNetworkType.WIFI_MOBILE_SWITCH.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
            L23:
                r0[CheckNetworkType.WIFI_AUTH.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
            L35:
                r0[CheckNetworkType.NS_LOOKUP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
            L25:
                r0[CheckNetworkType.CONNECT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
            L27:
                r0[CheckNetworkType.LOCAL_PROXY.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
            L21:
                r0[CheckNetworkType.PING.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
            L29:
                r0[CheckNetworkType.TRACE_ROUTE.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
            L31:
                r0[CheckNetworkType.VPN.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
            L11:
                a = r0;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final com.hiyo.netquality.diagno.tester.a<?> a(@NotNull CheckNetworkType r2, @Nullable Context r3) {
            Intrinsics.checkNotNullParameter(r2, "type");
            switch(C0511a.a[r2.ordinal()]) {
                case 1: goto L14;
                case 2: goto L21;
                case 3: goto L20;
                case 4: goto L19;
                case 5: goto L18;
                case 6: goto L17;
                case 7: goto L16;
                case 8: goto L15;
                default: goto L5;
            };
        L5:
            throw new NoWhenBranchMatchedException();
        L15:
            return new com.hiyo.netquality.diagno.model.resource.vpn.a(r3);
        L16:
            return new com.hiyo.netquality.diagno.model.resource.traceroute.b();
        L17:
            return new com.hiyo.netquality.diagno.model.resource.ping.a();
        L18:
            return new com.hiyo.netquality.diagno.model.resource.localproxy.a();
        L19:
            return new ConnectTester();
        L20:
            return new DnsLookup(null);
        L21:
            return new com.hiyo.netquality.diagno.model.resource.wifiauth.a();
        L14:
            return new com.hiyo.netquality.diagno.model.resource.wifimobile.b(r3);
        }
    }

    static {
        a = new a(null);
    }
}
