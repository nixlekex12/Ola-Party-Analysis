package tv.athena.live.player.vodplayer;

import com.yy.transvod.preference.DnsHostInfo;
import com.yy.transvod.preference.OnDnsHostResolveCallback;
import com.yy.transvod.preference.Preference;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.AthDnsHostInfo;
import tv.athena.live.api.IAthDnsHostResolve;
import tv.athena.live.api.LivePlatformConfig;
import tv.athena.live.utils.f;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class d {

    @Nullable
    private static IAthDnsHostResolve a;
    private static OnDnsHostResolveCallback b;
    public static final d c = null;

    @Metadata
    static final class a implements OnDnsHostResolveCallback {
        public static final a a = null;

        static {
            a = new a();
        }

        a() {
        }

        @Override // com.yy.transvod.preference.OnDnsHostResolveCallback
        public final DnsHostInfo onDnsHostResolve(String r10) {
            StringBuilder r0 = new StringBuilder();
            r0.append("OnDnsHostResolveCallback ---------------------- ");
            d r1 = d.c;
            r0.append(r1.a());
            tv.athena.live.utils.a.f("VodPlayerPreference", r0.toString());
            IAthDnsHostResolve r2 = r1.a();
            if (r2 == null) goto L5;
            long r3 = System.currentTimeMillis();
            DnsHostInfo r4 = new DnsHostInfo();
            long r5 = System.currentTimeMillis();
            tv.athena.core.sly.a.C2841a r7 = tv.athena.core.sly.a.a;
            Intrinsics.d(r10, "host");
            r7.a(new tv.athena.live.player.vodplayer.a(r10, (int) (r5 - r3)));
            AthDnsHostInfo r11 = r2.onResolveHost(r10);
            r4.ipsV4 = r11.getIpsV4();
            r4.ipsV6 = r11.getIpsV6();
            r4.dnsResolveType = r11.getDnsResolveType();
            r4.errMsg = r11.getErrMsg();
            r4.success = r11.getSuccess();
            return r4;
        L5:
            f r6 = f.d;
            if (r6.c() == false) goto L18;
            tv.athena.live.utils.a.f("VodPlayerPreference", "use gslb host = " + r10);
            DnsHostInfo r8 = new DnsHostInfo();
            long r9 = System.currentTimeMillis();
            Intrinsics.d(r10, "host");
            com.yy.gslbsdk.b r12 = r6.a(r10);
            tv.athena.core.sly.a.a.a(new tv.athena.live.player.vodplayer.a(r10, (int) (System.currentTimeMillis() - r9)));
            if (r12 == null) goto L10;
            String[] r13 = r12.d;
        L11:
            r8.ipsV4 = r13;
            if (r12 != null) goto L14;
        L16:
            boolean r14 = false;
        L17:
            r8.success = r14;
            r8.dnsResolveType = 1;
            r8.errMsg = null;
            return r8;
        L14:
            if (r12.b != 0) goto L16;
            r14 = true;
            goto L17
        L10:
            r13 = null;
            goto L11
        L18:
            tv.athena.live.utils.a.f("VodPlayerPreference", "not use gslb");
            return null;
        }
    }

    static {
        c = new d();
        b = a.a;
    }

    private d() {
    }

    @Nullable
    public final IAthDnsHostResolve a() {
        return a;
    }

    public final void b() {
        tv.athena.live.utils.a.f("VodPlayerPreference", "initVodPlayerDns ----------------------");
        Preference.setDnsHostResolveCallback(b);
        tv.athena.live.basesdk.liveroom.b r0 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r0, "LivePlatformSdk.getInstance()");
        LivePlatformConfig r1 = r0.l();
        if (r1 == null) goto L5;
        IAthDnsHostResolve r2 = r1.getMIAthDnsHostResolve();
    L6:
        a = r2;
        return;
    L5:
        r2 = null;
        goto L6
    }

    public final void c(@Nullable HashMap<String, String> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if ((!r2.isEmpty()) == false) goto L8;
        Preference.setMediaConfig(r2);
        return;
    }
}
