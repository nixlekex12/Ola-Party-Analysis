package tv.athena.live.basesdk.thunderblotwrapper;

import android.text.TextUtils;
import com.thunder.livesdk.IThunderCustomServiceChannel;
import com.thunder.livesdk.ThunderCustomServiceChannelReceiver;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.service.transport.ATHCustomTransport;
import tv.athena.service.transport.ATHCustomTransportState;
import tv.athena.service.transport.g;
import tv.athena.service.transport.h;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class AthThunderCustomServiceChannel implements IThunderCustomServiceChannel, h {
    public static final a d = null;
    private ThunderCustomServiceChannelReceiver a;
    private final Function2<tv.athena.service.transport.a, String, Unit> b;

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

    public AthThunderCustomServiceChannel(@NotNull g r2) {
        Intrinsics.g(r2, "transport");
        this.c = r2;
        this.b = new AthThunderCustomServiceChannel$onReceivedNotice$1(this);
    }

    @Override // tv.athena.service.transport.h
    public void a(@NotNull tv.athena.service.transport.a r3, @Nullable String r4) {
        Intrinsics.g(r3, "notice");
        ThunderCustomServiceChannelReceiver r0 = this.a;
        if (r0 == null) goto L6;
        r0.onChannelReceiveMsg(r3.a(), r4, r3.c());
        return;
    }

    @Override // tv.athena.service.transport.h
    public void b(@NotNull ATHCustomTransportState r3) {
        Intrinsics.g(r3, "transportState");
        tv.athena.live.utils.a.f("AthThunderCustomServiceChannel", "onChangedChannelState " + r3 + ' ' + this.c);
        int r4 = c.a[r3.ordinal()];
        int r0 = 2;
        if (r4 == 1) goto L15;
        if (r4 != 2) goto L6;
        ThunderCustomServiceChannelReceiver r5 = this.a;
        if (r5 == null) goto L20;
        r5.onChannelConnectionChanged(1);
        return;
    L20:
        return;
    L6:
        if (r4 != 3) goto L23;
        ThunderCustomServiceChannelReceiver r6 = this.a;
        if (r6 == null) goto L18;
        r0 = 0;
    L11:
        r6.onChannelConnectionChanged(r0);
        return;
    L18:
        return;
    L23:
        return;
    L15:
        r6 = this.a;
        if (r6 != null) goto L11;
    }

    @NotNull
    public final g c() {
        return this.c;
    }

    @Override // com.thunder.livesdk.IThunderCustomServiceChannel
    public int initChannel(@Nullable ThunderCustomServiceChannelReceiver r3) {
        tv.athena.live.utils.a.f("AthThunderCustomServiceChannel", "initChannel " + r3 + ' ' + this.c);
        this.a = r3;
        this.c.f(this);
        return 0;
    }

    @Override // com.thunder.livesdk.IThunderCustomServiceChannel
    public int registerServiceName(@Nullable String r3) {
        tv.athena.live.utils.a.f("AthThunderCustomServiceChannel", "registerServiceName " + r3 + ' ' + this.c);
        g r0 = this.c;
        if ((r0 instanceof ATHCustomTransport) == true) goto L6;
        r0 = null;
    L6:
        if (((ATHCustomTransport) r0) == null) goto L13;
        if (r3 != null) goto L9;
        return 0;
    L9:
        if (TextUtils.isEmpty(r3) == true) goto L15;
        ((ATHCustomTransport) this.c).n(r3, this.b);
        return 0;
    L15:
        return 0;
    L13:
        return 0;
    }

    @Override // com.thunder.livesdk.IThunderCustomServiceChannel
    public int subscribeBroadcast(@Nullable final String r4) {
        tv.athena.live.utils.a.f("AthThunderCustomServiceChannel", "subscribeBroadcast " + r4 + ' ' + this.c);
        if (r4 != null) goto L5;
        return 0;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L10;
        HashSet r0 = new HashSet();
        r0.add(r4);
        this.c.g(r0, new AthThunderCustomServiceChannel$subscribeBroadcast$1$1(r4), AthThunderCustomServiceChannel$subscribeBroadcast$1$2.INSTANCE);
        return 0;
    L10:
        return 0;
    }

    @Override // com.thunder.livesdk.IThunderCustomServiceChannel
    public int uninitChannel() {
        tv.athena.live.utils.a.f("AthThunderCustomServiceChannel", "uninitChannel " + this.c);
        this.c.b(this);
        return 0;
    }

    @Override // com.thunder.livesdk.IThunderCustomServiceChannel
    public int unregisterServiceName(@Nullable String r3) {
        tv.athena.live.utils.a.f("AthThunderCustomServiceChannel", "unregisterServiceName " + r3 + ' ' + this.c);
        g r0 = this.c;
        if ((r0 instanceof ATHCustomTransport) == true) goto L6;
        r0 = null;
    L6:
        if (((ATHCustomTransport) r0) == null) goto L13;
        if (r3 != null) goto L9;
        return 0;
    L9:
        if (TextUtils.isEmpty(r3) == true) goto L15;
        ((ATHCustomTransport) this.c).q(r3, this.b);
        return 0;
    L15:
        return 0;
    L13:
        return 0;
    }

    @Override // com.thunder.livesdk.IThunderCustomServiceChannel
    public int unsubscribeBroadcast(@Nullable final String r4) {
        tv.athena.live.utils.a.f("AthThunderCustomServiceChannel", "unsubscribeBroadcast " + r4 + ' ' + this.c);
        if (r4 != null) goto L5;
        return 0;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L10;
        HashSet r0 = new HashSet();
        r0.add(r4);
        this.c.c(r0, new AthThunderCustomServiceChannel$unsubscribeBroadcast$1$1(r4), AthThunderCustomServiceChannel$unsubscribeBroadcast$1$2.INSTANCE);
        return 0;
    L10:
        return 0;
    }
}
