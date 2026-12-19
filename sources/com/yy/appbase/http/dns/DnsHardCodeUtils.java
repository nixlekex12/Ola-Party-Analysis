package com.yy.appbase.http.dns;

import com.hiyo.grace.dns.g;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DnsHardCodeUtils {

    @NotNull
    public static final DnsHardCodeUtils INSTANCE = null;

    @NotNull
    private static Map<String, g> mDefaultMap;

    static {
        DnsHardCodeUtils r0 = new DnsHardCodeUtils();
        INSTANCE = r0;
        HashMap<String, g> r1 = new HashMap();
        if (com.yy.base.env.a.c() == false) goto L6;
        r0.initHagoIp(r1);
    L11:
        mDefaultMap = r1;
        return;
    L6:
        if (com.yy.base.env.a.e() == false) goto L9;
        r0.initOlaIp(r1);
        goto L11
    L9:
        if (com.yy.base.env.a.d() == false) goto L11;
        r0.initHeyLiveIp(r1);
        goto L11
    }

    private DnsHardCodeUtils() {
    }

    private final void initHagoIp(HashMap<String, g> r8) {
        r8.put("i.ihago.net", new g(r.e("161.117.107.48"), false, 2, null));
        r8.put("i-863.ihago.net", new g(r.e("149.129.251.220"), false, 2, null));
        r8.put("i-889.ihago.net", new g(r.e("43.135.208.107"), false, 2, null));
        r8.put("i-872.ihago.net", new g(r.e("47.254.39.182"), false, 2, null));
        r8.put("i-894.ihago.net", new g(r.e("47.91.115.211"), false, 2, null));
        r8.put("i-892.ihago.net", new g(r.e("162.62.3.21"), false, 2, null));
        r8.put("i-875.ihago.net", new g(r.e("147.139.3.59"), false, 2, null));
        r8.put("i-881.ihago.net", new g(r.e("47.74.225.72"), false, 2, null));
        r8.put("yjd-turnover.ihago.net", new g(r.e("149.129.192.91"), false, 2, null));
        r8.put("sbl-turnover.ihago.net", new g(r.e("43.135.207.89"), false, 2, null));
        r8.put("jlp-turnover.ihago.net", new g(r.e("47.74.225.72"), false, 2, null));
        r8.put("mm-turnover.ihago.net", new g(r.e("147.139.3.59"), false, 2, null));
        r8.put("db-turnover.ihago.net", new g(r.e("47.91.97.180"), false, 2, null));
        r8.put("gg-turnover.ihago.net", new g(r.e("47.254.50.150"), false, 2, null));
        r8.put("iab.ihago.net", new g(r.e("161.117.0.147"), false, 2, null));
        r8.put("webapi.ihago.net", new g(r.e("47.74.225.72"), false, 2, null));
        r8.put("i-proxy-875.ihago.net", new g(r.e("34.120.231.150"), false, 2, null));
        r8.put("i-proxy-881.ihago.net", new g(r.e("34.120.231.150"), false, 2, null));
        r8.put("i-proxy-863.ihago.net", new g(r.e("34.120.231.150"), false, 2, null));
    }

    private final void initHeyLiveIp(HashMap<String, g> r7) {
        r7.put("i-875.bolohi.net", new g(r.e("149.129.180.131"), false, 2, null));
        r7.put("i-proxy-875.bolohi.net", new g(r.e("34.120.231.150"), false, 2, null));
        r7.put("iab.bolohi.net", new g(r.e("149.129.128.249"), false, 2, null));
        r7.put("webapi.bolohi.net", new g(r.e("149.129.180.131"), false, 2, null));
        r7.put("mm-turnover.bolohi.net", new g(r.e("149.129.180.131"), false, 2, null));
    }

    private final void initOlaIp(HashMap<String, g> r7) {
        r7.put("i-875.olaparty.com", new g(r.e("149.129.139.126"), false, 2, null));
        r7.put("i-proxy-875.olaparty.com", new g(r.e("34.120.231.150"), false, 2, null));
        r7.put("iab.olaparty.com", new g(r.e("149.129.128.249"), false, 2, null));
        r7.put("webapi.olaparty.com", new g(r.e("149.129.139.126"), false, 2, null));
        r7.put("mm-turnover.olaparty.com", new g(r.e("149.129.139.126"), false, 2, null));
    }

    @Nullable
    public final g getDefaultIPList(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "host");
        return mDefaultMap.get(r2);
    }

    @NotNull
    public final Map<String, g> getDefaultMap() {
        return mDefaultMap;
    }
}
