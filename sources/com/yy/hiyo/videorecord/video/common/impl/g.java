package com.yy.hiyo.videorecord.video.common.impl;

import android.util.Log;
import com.hiyo.grace.dns.i;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.http.GraceConfigManager;
import com.yy.appbase.http.adapter.netfactory.config.TimeoutConfig;
import com.yy.appbase.http.dns.HTTPDnsUtils;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.aab.h;
import com.yy.hiyo.videorecord.b1;
import com.yy.transvod.net.NetRequestClient;
import com.yy.transvod.net.NetRequestClientFactory;
import com.yy.transvod.preference.CronetConfig;
import com.yy.transvod.preference.DnsHostInfo;
import com.yy.transvod.preference.OnLogCallback;
import com.yy.transvod.preference.Preference;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class g {
    private static volatile boolean a;

    class a implements NetRequestClientFactory {
        a() {
        }

        @Override // com.yy.transvod.net.NetRequestClientFactory
        public NetRequestClient onCreateClient() {
            return new com.yy.hiyo.videodownload.b();
        }

        @Override // com.yy.transvod.net.NetRequestClientFactory
        public void onDestroyClient(NetRequestClient r1) {
        }
    }

    class b implements OnLogCallback {
        b() {
        }

        @Override // com.yy.transvod.preference.OnLogCallback
        public void onDebugLog(String r1, String r2) {
        }

        @Override // com.yy.transvod.preference.OnLogCallback
        public void onErrorLog(String r2, String r3) {
            m.d(r2, r3, new Object[0]);
        }

        @Override // com.yy.transvod.preference.OnLogCallback
        public void onInfoLog(String r2, String r3) {
            m.l(r2, r3, new Object[0]);
        }

        @Override // com.yy.transvod.preference.OnLogCallback
        public void onVerboseLog(String r1, String r2) {
        }

        @Override // com.yy.transvod.preference.OnLogCallback
        public void onWarnLog(String r2, String r3) {
            m.w(r2, r3, new Object[0]);
        }
    }

    static {
    }

    public static /* synthetic */ DnsHostInfo a(String r0) {
        return l(r0);
    }

    public static /* synthetic */ void b(b1 r0) {
        k(r0);
    }

    public static void c() {
        d(null);
    }

    public static void d(final b1 r3) {
        if (a == false) goto L6;
        if (r3 == null) goto L8;
        r3.a(true);
        return;
    L8:
        return;
    L6:
        u.s(new e(r3), 0, u.a);
    }

    private static void e() {
        CronetConfig r0 = new CronetConfig();
        com.hiyo.grace.components.config.e r1 = GraceConfigManager.INSTANCE.getNetLibConfig();
        if (r1 != null) goto L5;
    L15:
        JSONObject r2 = new JSONObject();
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L18
        r3.put("tcp_connect_timeout_ms", TimeoutConfig.getCronetTimeOutConfig().d());     // Catch: JSONException -> L18
        r2.put("tcp_option", r3);     // Catch: JSONException -> L18
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L18
        r4.put("max_time_before_crypto_handshake_seconds", 5);     // Catch: JSONException -> L18
        r4.put("max_idle_time_before_crypto_handshake_seconds", 5);     // Catch: JSONException -> L18
        r4.put("max_server_configs_stored_in_properties", CrashConfig.DEFAULT_MAX_NO_OF_LINES);     // Catch: JSONException -> L18
        r4.put("delay_tcp_race", false);     // Catch: JSONException -> L18
        r4.put("max_number_of_lossy_connections", 10);     // Catch: JSONException -> L18
        r4.put("idle_connection_timeout_seconds", 30);     // Catch: JSONException -> L18
        r2.put("QUIC", r4);     // Catch: JSONException -> L18
        String r5 = r2.toString();     // Catch: JSONException -> L18
        Log.i("[cronet]", "make experimental options: " + r5);     // Catch: JSONException -> L18
        r0.setExperimentalOptions(r5);     // Catch: JSONException -> L18
    L20:
        Preference.setCronetConfig(r0);
        return;
    L18:
        e = move-exception;
        e.printStackTrace();
        goto L20
    L5:
        if (r1.b() == null) goto L15;
        if (r1.b().r() == null) goto L15;
        if (r1.b().r().b() == null) goto L15;
        Iterator<com.hiyo.netlibbase.config.f> r6 = r1.b().r().b().iterator();
    L12:
        if (r6.hasNext() == false) goto L14;
        com.hiyo.netlibbase.config.f r7 = r6.next();
        r0.addQuicHint(r7.b(), r7.c(), r7.a());
        m.l("VideoSdkPreference", "host = " + r7.b() + " port = " + r7.c() + " aPort = " + r7.a(), new Object[0]);
        goto L12
    L14:
        r0.mEnableQuic = r1.b().r().a();
        goto L15
    }

    private static void f() {
        Preference.setDnsHostResolveCallback(new f());
        m.l("VideoSdkPreference", "initVideoDns", new Object[0]);
    }

    private static void g() {
        Preference.registerNetClientFactory(100, new a());
        Preference.setLogCallback(new b());
        m.l("VideoSdkPreference", "initVideoDownloaderClient", new Object[0]);
    }

    private static void h(b1 r6) {
        m.l("VideoSdkPreference", "initVideoSdkPreference  sInitPreference:" + a, new Object[0]);
        if (a == false) goto L18;
    L13:
        if (r6 == null) goto L20;
        r6.a(a);
        return;
    L20:
        return;
    L18:
        i();     // Catch: Throwable -> L7
        a = true;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        m.d("VideoSdkPreference", "video sdk load so fail e " + th, new Object[0]);
        m();
        i();     // Catch: Throwable -> L11
        a = true;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        m.d("VideoSdkPreference", "video sdk retry load so fail e " + th, new Object[0]);
        goto L13
    }

    private static void i() {
        f();
        e();
        g();
    }

    public static boolean j() {
        return a;
    }

    private static /* synthetic */ void k(b1 r0) {
        h(r0);
        com.yy.hiyo.videorecord.utils.d.c(com.yy.base.g.b);
    }

    private static /* synthetic */ DnsHostInfo l(String r6) {
        DnsHostInfo r0 = new DnsHostInfo();
        i r1 = HTTPDnsUtils.INSTANCE.lookupResult(r6);
        m.l("VideoSdkPreference", "onResolveHost_video host: %s, result: %s", new Object[]{r6, r1});
        List<String> r2 = Collections.emptyList();
        if (r1 != null) goto L5;
    L10:
        r0.ipsV4 = (String[]) r2.toArray(new String[0]);
        r0.success = true ^ r2.isEmpty();
        r0.errMsg = null;
        return r0;
    L5:
        if (r1.b() != 0) goto L8;
        r0.dnsResolveType = 1;
    L8:
        if (r1.d() == null) goto L10;
        r2 = r1.d();
        goto L10
    }

    private static void m() {
        m.l("VideoSdkPreference", "ReLinker load libssl.1.1.so", new Object[0]);     // Catch: Exception -> L7
        h r1 = h.a;     // Catch: Exception -> L7
        r1.b("ssl.1.1");     // Catch: Exception -> L7
        m.l("VideoSdkPreference", "ReLinker load libcrypto.1.1.so", new Object[0]);     // Catch: Exception -> L7
        r1.b("crypto.1.1");     // Catch: Exception -> L7
        if (l.D() == true) goto L12;
        m.l("VideoSdkPreference", "ReLinker load  libffmpeg-neon.so", new Object[0]);     // Catch: Exception -> L7
        r1.b("ffmpeg-neon");     // Catch: Exception -> L7
        m.l("VideoSdkPreference", "ReLinker load  libyydec265.so", new Object[0]);     // Catch: Exception -> L7
        r1.b("yydec265");     // Catch: Exception -> L7
        m.l("VideoSdkPreference", "ReLinker load  libtransvod.so", new Object[0]);     // Catch: Exception -> L7
        r1.b("transvod");     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
    }
}
