package tv.athena.live.basesdk.liveroom;

import android.text.TextUtils;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.service.transport.c;
import tv.athena.service.transport.d;
import tv.athena.service.transport.e;
import tv.athena.service.transport.f;
import tv.athena.service.transport.g;
import tv.athena.service.transport.h;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class ATHCustomTransportWrapper implements g {
    public static final a d = null;

    @NotNull
    private ConcurrentHashMap<String, String> a;

    @NotNull
    private ConcurrentHashMap<String, String> b;

    @NotNull
    private final g c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public ATHCustomTransportWrapper(@NotNull g r4) {
        Intrinsics.g(r4, "transport");
        this.c = r4;
        this.a = new ConcurrentHashMap(j0.m(new Pair[]{o.a("streamPushCDN", "/LpfMediaCompatService/streamPushCDN"), o.a("streamStopCDN", "/LpfMediaCompatService/streamStopCDN"), o.a("reportLivePublishMediaParam", "/LpfHeartbeatCompatService/reportLivePublishMediaParam"), o.a("getConfigByKeys", "/LpfConfigCompatService/getConfigByKeys"), o.a("getAudienceStreamConfig", "/LpfConfigCompatService/getAudienceStreamConfig"), o.a("getRtcStreamConfig", "/LpfConfigCompatService/getRtcStreamConfig"), o.a("getLiveRoomInfoV2", "/LpfLiveRoomTemplateV2CompatService/getLiveRoomInfoV2")}));
        this.b = new ConcurrentHashMap();
    }

    @Override // tv.athena.service.transport.g
    public void a(@NotNull c r4, @Nullable final Function2<? super Long, ? super d, Unit> r5, @Nullable kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r6) {
        Intrinsics.g(r4, "transportRequest");
        tv.athena.live.utils.a.f("ATHCustomTransportWrapper", "sendRequest " + r4.b());
        if (TextUtils.isEmpty(r4.b()) == true) goto L11;
        String r0 = this.a.get(r4.b());
        if (r0 == null) goto L11;
        ConcurrentHashMap<String, String> r1 = this.b;
        String r2 = r4.b();
        if (r2 != null) goto L10;
        r2 = "";
    L10:
        r1.put(r0, r2);
        r4.e(r0);
    L11:
        this.c.a(r4, new ATHCustomTransportWrapper$sendRequest$2(this, r5), r6);
    }

    @Override // tv.athena.service.transport.g
    public void b(@NotNull h r2) {
        Intrinsics.g(r2, "transportReceiver");
        this.c.b(r2);
    }

    @Override // tv.athena.service.transport.g
    public void c(@NotNull Set<String> r2, @Nullable Function2<? super Long, ? super f, Unit> r3, @Nullable kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r4) {
        Intrinsics.g(r2, "groupIds");
        this.c.c(r2, r3, r4);
    }

    @Override // tv.athena.service.transport.g
    public void d(@NotNull Long[] r2, @NotNull Long[] r3, @Nullable Function2<? super Long, ? super e, Unit> r4, @Nullable kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r5) {
        Intrinsics.g(r2, "groupTypes");
        Intrinsics.g(r3, "groupIds");
        this.c.d(r2, r3, r4, r5);
    }

    @Override // tv.athena.service.transport.g
    public void e(@NotNull Long[] r2, @NotNull Long[] r3, @Nullable Function2<? super Long, ? super f, Unit> r4, @Nullable kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r5) {
        Intrinsics.g(r2, "groupTypes");
        Intrinsics.g(r3, "groupIds");
        this.c.e(r2, r3, r4, r5);
    }

    @Override // tv.athena.service.transport.g
    public void f(@NotNull h r2) {
        Intrinsics.g(r2, "transportReceiver");
        this.c.f(r2);
    }

    @Override // tv.athena.service.transport.g
    public void g(@NotNull Set<String> r2, @Nullable Function2<? super Long, ? super e, Unit> r3, @Nullable kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r4) {
        Intrinsics.g(r2, "groupIds");
        this.c.g(r2, r3, r4);
    }

    @NotNull
    public final ConcurrentHashMap<String, String> h() {
        return this.b;
    }
}
