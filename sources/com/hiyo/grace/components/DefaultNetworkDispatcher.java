package com.hiyo.grace.components;

import com.hago.kmmbase.g;
import com.hiyo.grace.Request;
import com.hiyo.grace.a0;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.components.dispatcher.DispatchType;
import com.hiyo.grace.components.dispatcher.HagoHostDispatcherFactory;
import com.hiyo.grace.dispatcher.host.HostDispatcherManager;
import com.hiyo.grace.dispatcher.network.NetLibDispatcherManager;
import com.hiyo.grace.r0;
import com.hiyo.grace.t0;
import com.hiyo.grace.u;
import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class DefaultNetworkDispatcher implements t0 {

    @NotNull
    public static final a f = null;

    @NotNull
    private final b a;

    @Nullable
    private a0 b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b extends com.hiyo.grace.components.config.a<com.hiyo.grace.components.dispatcher.config.a> {
        public b() {
        }
    }

    @Metadata
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DispatchType.values().length];
            r0[DispatchType.WEBSOCKET.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[DispatchType.VIDEODOWNLOADER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[DispatchType.DOWNLOADER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[DispatchType.IMAGELOADER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[DispatchType.GENERAL.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    static {
        f = new a(null);
    }

    public DefaultNetworkDispatcher(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "configProvider");
        this.a = r2;
        this.c = k.b(DefaultNetworkDispatcher$netLibDispatcher$2.INSTANCE);
        this.d = k.b(DefaultNetworkDispatcher$hostDispatcher$2.INSTANCE);
        this.e = k.b(new DefaultNetworkDispatcher$netConfigChangeListener$2(this));
        r2.c(p());
    }

    public static final /* synthetic */ HostDispatcherManager b(DefaultNetworkDispatcher r0) {
        return r0.o();
    }

    public static final /* synthetic */ NetLibDispatcherManager c(DefaultNetworkDispatcher r0) {
        return r0.q();
    }

    private final DispatchType m(List<? extends List<com.hiyo.grace.dispatcher.bean.a>> r1, DispatchType r2) {
        if (r1 != null) goto L4;
    L7:
        boolean r3 = true;
    L8:
        if (r3 == true) goto L11;
        return r2;
    L11:
        return DispatchType.DEFAULT;
    L4:
        if (r1.isEmpty() == true) goto L7;
        r3 = false;
        goto L8
    }

    private final HostDispatcherManager o() {
        return (HostDispatcherManager) this.d.getValue();
    }

    private final DefaultNetworkDispatcher$netConfigChangeListener$2.a p() {
        return (DefaultNetworkDispatcher$netConfigChangeListener$2.a) this.e.getValue();
    }

    private final NetLibDispatcherManager q() {
        return (NetLibDispatcherManager) this.c.getValue();
    }

    private final void r(u r2, String r3) {
        r2.i("NetworkDispatcher", r3);
    }

    private final DispatchType s(Request.c r4) {
        List<List<com.hiyo.grace.dispatcher.bean.a>> r0 = null;
        if (r4 == null) goto L5;
        Integer r5 = Integer.valueOf(r4.group());
    L6:
        int r1 = BizScenc.VIDEO.getGroup();
        if (r5 != null) goto L10;
    L12:
        int r2 = BizScenc.DOWNLOAD.getGroup();
        if (r5 != null) goto L16;
    L18:
        int r3 = BizScenc.GENERAL_DOWNLOAD.getGroup();
        if (r5 != null) goto L22;
    L24:
        int r6 = BizScenc.IMAGELOADER.getGroup();
        if (r5 != null) goto L28;
    L30:
        int r7 = BizScenc.WEB_SOCKET.getGroup();
        if (r5 != null) goto L34;
    L36:
        DispatchType r8 = DispatchType.GENERAL;
    L37:
        com.hiyo.grace.components.dispatcher.config.a r9 = this.a.getConfig();
        if (r9 == null) goto L40;
        com.hiyo.grace.components.config.c r10 = r9.b();
    L41:
        int r11 = c.a[r8.ordinal()];
        if (r11 == 1) goto L66;
        if (r11 != 2) goto L46;
        if (r10 == null) goto L63;
        r0 = r10.e();
    L63:
        DispatchType r12 = DispatchType.VIDEODOWNLOADER;
    L68:
        return m(r0, r12);
    L46:
        if (r11 != 3) goto L48;
        if (r10 == null) goto L60;
        r0 = r10.b();
    L60:
        r12 = DispatchType.DOWNLOADER;
        goto L68
    L48:
        if (r11 != 4) goto L50;
        if (r10 == null) goto L57;
        r0 = r10.d();
    L57:
        r12 = DispatchType.IMAGELOADER;
        goto L68
    L50:
        if (r11 != 5) goto L67;
        if (r10 == null) goto L54;
        r0 = r10.c();
    L54:
        r12 = DispatchType.GENERAL;
        goto L68
    L67:
        return DispatchType.DEFAULT;
    L66:
        return DispatchType.WEBSOCKET;
    L40:
        r10 = null;
        goto L41
    L34:
        if (r5.intValue() != r7) goto L36;
        r8 = DispatchType.WEBSOCKET;
        goto L37
    L28:
        if (r5.intValue() != r6) goto L30;
        r8 = DispatchType.IMAGELOADER;
        goto L37
    L22:
        if (r5.intValue() != r3) goto L24;
    L17:
        r8 = DispatchType.DOWNLOADER;
        goto L37
    L16:
        if (r5.intValue() != r2) goto L18;
    L10:
        if (r5.intValue() != r1) goto L12;
        r8 = DispatchType.VIDEODOWNLOADER;
        goto L37
    L5:
        r5 = null;
        goto L6
    }

    private final DispatchType t(Request.c r3) {
        if (r3 == null) goto L4;
        Integer r4 = Integer.valueOf(r3.group());
    L5:
        int r0 = BizScenc.VIDEO.getGroup();
        if (r4 != null) goto L9;
    L11:
        int r1 = BizScenc.DOWNLOAD.getGroup();
        if (r4 != null) goto L15;
    L17:
        int r2 = BizScenc.IMAGELOADER.getGroup();
        if (r4 != null) goto L21;
    L23:
        int r5 = BizScenc.WEB_SOCKET.getGroup();
        if (r4 != null) goto L27;
    L29:
        int r6 = BizScenc.HTTP_RPC.getGroup();
        if (r4 != null) goto L33;
    L35:
        int r7 = BizScenc.HTTP_SERVICE.getGroup();
        if (r4 != null) goto L39;
    L41:
        int r8 = BizScenc.NORMAL_LOGIN.getGroup();
        if (r4 != null) goto L45;
    L47:
        int r9 = BizScenc.UPLOAD.getGroup();
        if (r4 != null) goto L51;
    L53:
        int r10 = BizScenc.WEB.getGroup();
        if (r4 == null) goto L60;
        if (r4.intValue() != r10) goto L60;
        return DispatchType.WEB;
    L60:
        return DispatchType.GENERAL;
    L51:
        if (r4.intValue() != r9) goto L53;
        return DispatchType.UPLOAD;
    L45:
        if (r4.intValue() != r8) goto L47;
        return DispatchType.LOGIN;
    L39:
        if (r4.intValue() != r7) goto L41;
        return DispatchType.HTTP;
    L33:
        if (r4.intValue() != r6) goto L35;
        return DispatchType.HTTP_RPC;
    L27:
        if (r4.intValue() != r5) goto L29;
        return DispatchType.WEBSOCKET;
    L21:
        if (r4.intValue() != r2) goto L23;
        return DispatchType.IMAGELOADER;
    L15:
        if (r4.intValue() != r1) goto L17;
        return DispatchType.DOWNLOADER;
    L9:
        if (r4.intValue() != r0) goto L11;
        return DispatchType.VIDEODOWNLOADER;
    L4:
        r4 = null;
        goto L5
    }

    @Override // com.hiyo.grace.b0
    public void a(@NotNull a0 r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        if (Intrinsics.c(this.b, r4) == true) goto L8;
        this.b = r4;
        q().h(new com.hiyo.grace.components.dispatcher.a(r4, this.a));
        o().h(new HagoHostDispatcherFactory(r4, this.a));
        g r5 = r4.logger();
        if (r5 == null) goto L9;
        r5.i("NetworkDispatcher", "update context");
        return;
    L9:
        return;
    }

    @Override // com.hiyo.grace.t0
    @NotNull
    public t0.b e(@NotNull u r5, @Nullable Request.c r6, @NotNull String r7, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
        com.hiyo.grace.dispatcher.host.d r0 = o().f(s(r6));
        if (r0 == null) goto L6;
        com.hiyo.grace.dispatcher.a r1 = r0.e(r7);
        if (r1 == null) goto L6;
    L7:
        DispatchType r2 = t(r6);
        String r3 = q().f(r2, r1.a(), r8);
        if (r3 != null) goto L12;
        r0<?> r4 = r5.b().n();
        if (r4 == null) goto L12;
        r3 = r4.name();
    L12:
        StringBuilder r9 = new StringBuilder();
        r9.append("finalNetwork: ");
        r9.append(r3);
        r9.append(", dispatch group: ");
        if (r6 == null) goto L15;
        Integer r10 = Integer.valueOf(r6.group());
    L16:
        r9.append(r10);
        r9.append(", expectNetwork: ");
        r9.append(r8);
        r9.append(", finalUrl: ");
        r9.append(r1.a());
        r9.append(", url: ");
        r9.append(r7);
        r(r5, r9.toString());
        String r11 = r1.a();
        if (r3 != null) goto L20;
        r3 = "";
    L20:
        return new t0.b(r11, r3);
    L15:
        r10 = null;
    L6:
        r1 = new com.hiyo.grace.dispatcher.a(r7, false);
        goto L7
    }

    @Override // com.hiyo.grace.t0
    @NotNull
    public <T> t0.a<T> i(@NotNull u r10, @NotNull Request<T> r11, int r12) {
        Intrinsics.checkNotNullParameter(r10, "context");
        Intrinsics.checkNotNullParameter(r11, "request");
        Request.c r0 = r11.D();
        String r1 = r11.M();
        v1 r2 = r11.v();
        if (r2 != null) goto L5;
    L9:
        boolean r13 = false;
    L10:
        com.hiyo.grace.dispatcher.host.d r3 = o().f(s(r0));
        Integer r4 = null;
        if (r13 == false) goto L14;
        if (r3 == null) goto L16;
        com.hiyo.grace.dispatcher.a r14 = r3.g(r1);
    L17:
        if (r14 != null) goto L19;
        r14 = new com.hiyo.grace.dispatcher.a(r1, false);
    L19:
        String r5 = q().f(t(r0), r14.a(), r11.f());
        if (r5 != null) goto L25;
        r0<?> r6 = r10.b().n();
        if (r6 == null) goto L25;
        r5 = r6.name();
    L25:
        if (r0 == null) goto L27;
        int r7 = r0.group();
    L28:
        Request.a<T> r8 = r11.H().url(r14.a()).network(r5).tag(z.b(com.hiyo.netlibbase.stat.c.class), new com.hiyo.netlibbase.stat.c("BizTag", r7, false, r14.b()));
        StringBuilder r9 = new StringBuilder();
        r9.append("finalNetwork: ");
        r9.append(r5);
        r9.append(", dispatch group: ");
        if (r0 == null) goto L31;
        r4 = Integer.valueOf(r0.group());
    L31:
        r9.append(r4);
        r9.append(", expectNetwork: ");
        r9.append(r11.f());
        r9.append(", finalUrl: ");
        r9.append(r14.a());
        r9.append(", url: ");
        r9.append(r1);
        r(r10, r9.toString());
        Request<T> r15 = r8.build();
        if (r5 != null) goto L35;
        r5 = "";
    L35:
        return new t0.a(r15, r5);
    L27:
        r7 = -1;
    L16:
        r14 = null;
        goto L17
    L14:
        if (r3 == null) goto L16;
        r14 = r3.e(r1);
        goto L17
    L5:
        if (r2.useBackupHostInLastRetry() == false) goto L9;
        if (r2.retryTimes() != r12) goto L9;
        r13 = true;
        goto L10
    }
}
