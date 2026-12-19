package tv.athena.live.utils;

import android.text.TextUtils;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.GslbSDKConfig;
import tv.athena.live.api.LivePlatformConfig;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class f {
    private static final String a = "GslbUtils";
    private static com.yy.gslbsdk.c b;
    private static boolean c;
    public static final f d = null;

    @Metadata
    static final class a implements com.yy.gslbsdk.statistic.d.c {
        public static final a a = null;

        static {
            a = new a();
        }

        a() {
        }
    }

    static {
        d = new f();
        a = "GslbUtils";
    }

    private f() {
    }

    @Nullable
    public final com.yy.gslbsdk.b a(@NotNull String r8) {
        Intrinsics.g(r8, "host");
        String r0 = a;
        tv.athena.live.utils.a.f(r0, "getIpsByHost (" + r8 + ')');
        com.yy.gslbsdk.c r1 = b;
        if (r1 == null) goto L5;
        com.yy.gslbsdk.b r9 = r1.c(r8);
    L6:
        if (r9 == null) goto L10;
        tv.athena.live.utils.a.f(r0, "getIpsByHost [mErrorCode = " + r9.b + " ] [ size = " + r9.d.length + " ]");
        String[] r2 = r9.d;
        Intrinsics.d(r2, "mIps");
        int r3 = r2.length;
        int r4 = 0;
    L8:
        if (r4 >= r3) goto L10;
        String r5 = r2[r4];
        tv.athena.live.utils.a.f(a, "getIpsByHost mIp = " + r5);
        r4 = r4 + 1;
    L10:
        return r9;
    L5:
        r9 = null;
        goto L6
    }

    public final void b(@NotNull LivePlatformConfig r4) {
        Intrinsics.g(r4, "livePlatformConfig");
        GslbSDKConfig r5 = r4.getGslbSDKConfig();
        if (r5 != null) goto L5;
        tv.athena.live.utils.a.f(a, "initGslbService gslbSDKConfig == null");
        Unit r6 = Unit.a;
        return;
    L5:
        if (r5.getApplication() != null) goto L10;
        String r7 = a;
        String r0 = "initGslbService failed application == null";
    L7:
        tv.athena.live.utils.a.f(r7, r0);
        return;
    L10:
        if (TextUtils.isEmpty(r5.getGslbAppId()) == false) goto L12;
        r7 = a;
        r0 = "initGslbService failed gslbAppId is null";
        goto L7
    L12:
        b = com.yy.gslbsdk.c.i(r5.getApplication(), r5.getGslbAppId(), null, null);
        tv.athena.live.utils.a.f(a, "initGslbService setLogEnabled " + r5.getShouldGslbPrintLog());
        if (r5.getShouldGslbPrintLog() == false) goto L17;
        com.yy.gslbsdk.c r8 = b;
        if (r8 == null) goto L17;
        r8.p(a.a);
    L17:
        c = true;
    }

    public final boolean c() {
        return c;
    }

    public final void d(@NotNull ArrayList<String> r4, long r5) {
        Intrinsics.g(r4, "hostList");
        if (r4.isEmpty() == false) goto L6;
        tv.athena.live.utils.a.f(a, "setPreResolveHosts failed hostList is Empty");
        return;
    L6:
        tv.athena.live.utils.a.f(a, "setPreResolveHosts [size : " + r4.size() + "] - [delayMillis : " + r5 + ']');
        com.yy.gslbsdk.c r0 = b;
        if (r0 == null) goto L10;
        r0.s(r4, r5);
        return;
    }
}
