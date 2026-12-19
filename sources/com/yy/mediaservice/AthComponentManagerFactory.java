package com.yy.mediaservice;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hagorpc.WsStatus;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.dns.HTTPDnsUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.BackupHostConfig;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.pubsubgroup.SubGroupReq;
import net.ihago.base.srv.pubsubgroup.SubGroupRes;
import net.ihago.base.srv.pubsubgroup.UnsubGroupReq;
import net.ihago.base.srv.pubsubgroup.UnsubGroupRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.AthDnsHostInfo;
import tv.athena.live.api.GslbSDKConfig;
import tv.athena.live.api.IAthDnsHostResolve;
import tv.athena.live.api.ILivePlatformService;
import tv.athena.live.api.LivePlatformConfig;
import tv.athena.live.api.MediaSDKConfig;
import tv.athena.live.api.ServiceSDKConfig;
import tv.athena.live.api.broadcast.IBroadcastComponentApi;
import tv.athena.live.api.wath.WatchComponentApi;
import tv.athena.live.base.LiveRoomBzMode;
import tv.athena.live.base.manager.LiveRoomComponentManager;
import tv.athena.live.player.vodplayer.AthLiveMediaPlayerFactory;
import tv.athena.service.transport.ATHCustomTransport;
import tv.athena.service.transport.ATHCustomTransportState;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class AthComponentManagerFactory {

    @NotNull
    public static final AthComponentManagerFactory a = null;
    private static long b;
    private static long c;

    @NotNull
    private static final kotlin.j d = null;

    private static final class a extends ATHCustomTransport {

        @NotNull
        private final Set<String> e;

        @NotNull
        private final ConcurrentHashMap<Function2<tv.athena.service.transport.a, String, Unit>, com.yy.hiyo.proto.a<byte[]>> f;

        /* JADX INFO: renamed from: com.yy.mediaservice.AthComponentManagerFactory$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C2648a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[WsStatus.values().length];
                r0[WsStatus.CONNECT_SUCCESS.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
            L9:
                r0[WsStatus.CONNECTING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
            L5:
                a = r0;
            }
        }

        public static final class b extends com.yy.hiyo.proto.a<byte[]> {
            final /* synthetic */ String a;
            final /* synthetic */ Function2<tv.athena.service.transport.a, String, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            b(String r1, Function2<? super tv.athena.service.transport.a, ? super String, Unit> r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.proto.a
            public /* bridge */ /* synthetic */ void a(byte[] r1, com.yy.hiyo.proto.a.C2251a r2) {
                b(r1, r2);
            }

            public void b(@NotNull byte[] r3, @NotNull com.yy.hiyo.proto.a.C2251a r4) {
                Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r4, "extra");
                Function2<tv.athena.service.transport.a, String, Unit> r0 = this.b;
                tv.athena.service.transport.a r1 = new tv.athena.service.transport.a();
                r1.d(r3);
                r1.f(r4.a);
                r1.e(r4.b);
                String r5 = r4.d;
                if (r5 != null) goto L5;
                r5 = "";
            L5:
                r0.invoke(r1, r5);
            }

            @Override // com.yy.hiyo.proto.notify.b
            public boolean g0() {
                return false;
            }

            @Override // com.yy.hiyo.proto.notify.b
            @NotNull
            public String h1() {
                return this.a;
            }

            @Override // com.yy.hiyo.proto.a, com.yy.hiyo.proto.notify.b
            public boolean od() {
                return true;
            }
        }

        public static final class c extends com.yy.hiyo.proto.callback.b<byte[]> {
            final /* synthetic */ tv.athena.service.transport.c d;
            final /* synthetic */ Function2<Long, tv.athena.service.transport.d, Unit> f;
            final /* synthetic */ kotlin.jvm.functions.o<Long, Integer, String, Throwable, Unit> g;
            final /* synthetic */ a h;

            /* JADX WARN: Multi-variable type inference failed */
            c(tv.athena.service.transport.c r1, Function2<? super Long, ? super tv.athena.service.transport.d, Unit> r2, kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r3, a r4) {
                this.d = r1;
                this.f = r2;
                this.g = r3;
                this.h = r4;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public /* bridge */ /* synthetic */ void e(byte[] r1) {
                j(r1);
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean f(boolean r8, @Nullable String r9, int r10) {
                com.yy.base.logger.m.d("LiveComponentFactory", "customSendRequest service: " + this.d.c() + ", function: " + this.d.b() + " onFail code: " + r10 + ", reason: " + r9, new Object[0]);
                if (r8 == true) goto L11;
                com.yy.base.logger.m.d("LiveComponentFactory", "customSendRequest service: " + this.d.c() + ", function: " + this.d.b() + " onFail finally code: " + r10 + ", reason: " + r9, new Object[0]);
                kotlin.jvm.functions.o<Long, Integer, String, Throwable, Unit> r0 = this.g;
                if (r0 == null) goto L11;
                com.yy.hiyo.proto.callback.b.a r1 = a();
                if (r1 == null) goto L9;
                long r2 = r1.d;
            L10:
                r0.invoke(Long.valueOf(r2), Integer.valueOf(a.t(this.h, r10)), r9, null);
                goto L11
            L9:
                r2 = 0;
            L11:
                return r8;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean g(boolean r7) {
                com.yy.base.logger.m.d("LiveComponentFactory", "customSendRequest service: " + this.d.c() + ", function: " + this.d.b() + " onTimeout", new Object[0]);
                if (r7 == true) goto L11;
                com.yy.base.logger.m.d("LiveComponentFactory", "customSendRequest service: " + this.d.c() + ", function: " + this.d.b() + " onTimeout finally", new Object[0]);
                kotlin.jvm.functions.o<Long, Integer, String, Throwable, Unit> r0 = this.g;
                if (r0 == null) goto L11;
                com.yy.hiyo.proto.callback.b.a r1 = a();
                if (r1 == null) goto L9;
                long r2 = r1.d;
            L10:
                r0.invoke(Long.valueOf(r2), Integer.valueOf(a.t(this.h, 99)), "request timeout", null);
                goto L11
            L9:
                r2 = 0;
            L11:
                return r7;
            }

            @Override // com.yy.hiyo.proto.callback.g
            public boolean g0() {
                return false;
            }

            public void j(@Nullable byte[] r4) {
                com.yy.base.logger.m.l("LiveComponentFactory", "customSendRequest service: " + this.d.c() + ", function: " + this.d.b() + " onSuccess，isUiThread: " + com.yy.base.taskexecutor.u.O(), new Object[0]);
                tv.athena.service.transport.d r0 = new tv.athena.service.transport.d();
                r0.f(this.d.c());
                r0.e(this.d.b());
                r0.d(r4);
                Function2<Long, tv.athena.service.transport.d, Unit> r5 = this.f;
                if (r5 == null) goto L10;
                com.yy.hiyo.proto.callback.b.a r1 = a();
                if (r1 == null) goto L7;
                long r2 = r1.d;
            L8:
                r5.invoke(Long.valueOf(r2), r0);
                return;
            L7:
                r2 = 0;
                goto L8
            }
        }

        public static final class d extends com.yy.hiyo.proto.callback.d<SubGroupRes> {
            final /* synthetic */ Set<String> d;
            final /* synthetic */ Function2<Long, tv.athena.service.transport.e, Unit> f;
            final /* synthetic */ kotlin.jvm.functions.o<Long, Integer, String, Throwable, Unit> g;
            final /* synthetic */ a h;

            /* JADX WARN: Multi-variable type inference failed */
            d(Set<String> r1, Function2<? super Long, ? super tv.athena.service.transport.e, Unit> r2, kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r3, a r4) {
                this.d = r1;
                this.f = r2;
                this.g = r3;
                this.h = r4;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean f(boolean r4, @Nullable String r5, int r6) {
                com.yy.base.logger.m.d("LiveComponentFactory", "subscribe group: " + this.d + " onFail code: " + r6 + ", reason: " + r5, new Object[0]);
                if (r4 == true) goto L11;
                kotlin.jvm.functions.o<Long, Integer, String, Throwable, Unit> r0 = this.g;
                if (r0 == null) goto L11;
                com.yy.hiyo.proto.callback.b.a r1 = a();
                if (r1 == null) goto L9;
                long r2 = r1.d;
            L10:
                r0.invoke(Long.valueOf(r2), Integer.valueOf(a.t(this.h, r6)), r5, null);
                goto L11
            L9:
                r2 = 0;
            L11:
                return r4;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean g(boolean r6) {
                if (r6 == true) goto L10;
                com.yy.base.logger.m.d("LiveComponentFactory", "subscribe group: " + this.d + " onTimeout", new Object[0]);
                kotlin.jvm.functions.o<Long, Integer, String, Throwable, Unit> r0 = this.g;
                if (r0 == null) goto L10;
                com.yy.hiyo.proto.callback.b.a r1 = a();
                if (r1 == null) goto L8;
                long r2 = r1.d;
            L9:
                r0.invoke(Long.valueOf(r2), Integer.valueOf(a.t(this.h, 99)), "request timeout", null);
                goto L10
            L8:
                r2 = 0;
            L10:
                return r6;
            }

            @Override // com.yy.hiyo.proto.callback.d
            public long j() {
                return 0;
            }

            @Override // com.yy.hiyo.proto.callback.d
            public /* bridge */ /* synthetic */ void l(SubGroupRes r1, long r2, String r4) {
                m(r1, r2, r4);
            }

            public void m(@NotNull SubGroupRes r3, long r4, @Nullable String r6) {
                Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
                StringBuilder r5 = new StringBuilder();
                r5.append("subscribe group: ");
                r5.append(this.d);
                r5.append(", requestId: ");
                com.yy.hiyo.proto.callback.b.a r7 = a();
                if (r7 == null) goto L5;
                Long r8 = Long.valueOf(r7.d);
            L6:
                r5.append(r8);
                r5.append(", onResponse code:");
                r5.append(r4);
                r5.append(", isUiThread: ");
                r5.append(com.yy.base.taskexecutor.u.O());
                com.yy.base.logger.m.l("LiveComponentFactory", r5.toString(), new Object[0]);
                Function2<Long, tv.athena.service.transport.e, Unit> r9 = this.f;
                if (r9 == null) goto L14;
                com.yy.hiyo.proto.callback.b.a r10 = a();
                if (r10 == null) goto L11;
                long r11 = r10.d;
            L12:
                r9.invoke(Long.valueOf(r11), new tv.athena.service.transport.e());
                return;
            L11:
                r11 = 0;
                goto L12
            L14:
                return;
            L5:
                r8 = null;
                goto L6
            }
        }

        public static final class e extends com.yy.hiyo.proto.callback.d<UnsubGroupRes> {
            final /* synthetic */ Set<String> d;
            final /* synthetic */ Function2<Long, tv.athena.service.transport.f, Unit> f;
            final /* synthetic */ kotlin.jvm.functions.o<Long, Integer, String, Throwable, Unit> g;
            final /* synthetic */ a h;

            /* JADX WARN: Multi-variable type inference failed */
            e(Set<String> r1, Function2<? super Long, ? super tv.athena.service.transport.f, Unit> r2, kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r3, a r4) {
                this.d = r1;
                this.f = r2;
                this.g = r3;
                this.h = r4;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean f(boolean r4, @Nullable String r5, int r6) {
                com.yy.base.logger.m.d("LiveComponentFactory", "subscribe group: " + this.d + " onFail code: " + r6 + ", reason: " + r5, new Object[0]);
                if (r4 == true) goto L11;
                kotlin.jvm.functions.o<Long, Integer, String, Throwable, Unit> r0 = this.g;
                if (r0 == null) goto L11;
                com.yy.hiyo.proto.callback.b.a r1 = a();
                if (r1 == null) goto L9;
                long r2 = r1.d;
            L10:
                r0.invoke(Long.valueOf(r2), Integer.valueOf(a.t(this.h, r6)), r5, null);
                goto L11
            L9:
                r2 = 0;
            L11:
                return r4;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean g(boolean r6) {
                if (r6 == true) goto L10;
                com.yy.base.logger.m.l("LiveComponentFactory", "subscribe group: " + this.d + " onTimeout", new Object[0]);
                kotlin.jvm.functions.o<Long, Integer, String, Throwable, Unit> r0 = this.g;
                if (r0 == null) goto L10;
                com.yy.hiyo.proto.callback.b.a r1 = a();
                if (r1 == null) goto L8;
                long r2 = r1.d;
            L9:
                r0.invoke(Long.valueOf(r2), Integer.valueOf(a.t(this.h, 99)), "request timeout", null);
                goto L10
            L8:
                r2 = 0;
            L10:
                return r6;
            }

            @Override // com.yy.hiyo.proto.callback.d
            public long j() {
                return 0;
            }

            @Override // com.yy.hiyo.proto.callback.d
            public /* bridge */ /* synthetic */ void l(UnsubGroupRes r1, long r2, String r4) {
                m(r1, r2, r4);
            }

            public void m(@NotNull UnsubGroupRes r3, long r4, @Nullable String r6) {
                Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
                StringBuilder r5 = new StringBuilder();
                r5.append("unsubscribe group: ");
                r5.append(this.d);
                r5.append(" requestId: ");
                com.yy.hiyo.proto.callback.b.a r7 = a();
                if (r7 == null) goto L5;
                Long r8 = Long.valueOf(r7.d);
            L6:
                r5.append(r8);
                r5.append(", onResponse code:");
                r5.append(r4);
                r5.append(", isUiThread: ");
                r5.append(com.yy.base.taskexecutor.u.O());
                com.yy.base.logger.m.l("LiveComponentFactory", r5.toString(), new Object[0]);
                Function2<Long, tv.athena.service.transport.f, Unit> r9 = this.f;
                if (r9 == null) goto L14;
                com.yy.hiyo.proto.callback.b.a r10 = a();
                if (r10 == null) goto L11;
                long r11 = r10.d;
            L12:
                r9.invoke(Long.valueOf(r11), new tv.athena.service.transport.f());
                return;
            L11:
                r11 = 0;
                goto L12
            L14:
                return;
            L5:
                r8 = null;
                goto L6
            }
        }

        public a() {
            this.e = new LinkedHashSet();
            this.f = new ConcurrentHashMap();
            com.yy.hiyo.proto.r.o().e(new com.yy.mediaservice.b(this));
            WsStatus r0 = com.yy.hiyo.proto.r.o().k();
            Intrinsics.checkNotNullExpressionValue(r0, "getInstance().currentStatus");
            p(w(r0));
        }

        public static /* synthetic */ void r(a r0, WsStatus r1, String r2, int r3, String r4) {
            s(r0, r1, r2, r3, r4);
        }

        private static final void s(a r0, WsStatus r1, String r2, int r3, String r4) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            com.yy.base.logger.m.l("LiveComponentFactory", "ws state change code: " + r3 + ", status: " + r1, new Object[0]);
            Intrinsics.checkNotNullExpressionValue(r1, "status");
            ATHCustomTransportState r5 = r0.w(r1);
            if (r5 == r0.m()) goto L8;
            r0.p(r5);
            if (r0.m() != ATHCustomTransportState.CONNECTED) goto L9;
            r0.u();
            return;
        L9:
            return;
        }

        public static final /* synthetic */ int t(a r0, int r1) {
            return r0.v(r1);
        }

        private final void u() {
            monitor-enter(this);
            Set<String> r0 = kotlin.collections.r.Z0(this.e);     // Catch: Throwable -> L10
            monitor-exit(this);
            if (r0.isEmpty() == false) goto L8;
            return;
        L8:
            g(r0, null, null);
            return;
        L10:
            th = move-exception;
            throw th;
        }

        private final int v(int r2) {
            if (r2 != 0) goto L4;
            return 0;
        L4:
            if (r2 != 3) goto L6;
            return 200401;
        L6:
            if (r2 != 8) goto L8;
            return 200404;
        L8:
            if (r2 != 21) goto L10;
            return 200502;
        L10:
            if (r2 != 99) goto L18;
            return 110003;
        L18:
            return r2 + 300000;
        }

        private final ATHCustomTransportState w(WsStatus r5) {
            int r6 = C2648a.a[r5.ordinal()];
            if (r6 == 1) goto L12;
            if (r6 == 2) goto L15;
            if (com.yy.appbase.account.b.n() > 0) goto L14;
            return ATHCustomTransportState.CLOSED;
        L14:
            return ATHCustomTransportState.DISCONNECTED;
        L15:
            return ATHCustomTransportState.CONNECTING;
        L12:
            return ATHCustomTransportState.CONNECTED;
        }

        @Override // tv.athena.service.transport.g
        public void c(@NotNull Set<String> r6, @Nullable Function2<? super Long, ? super tv.athena.service.transport.f, Unit> r7, @Nullable kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r8) {
            Intrinsics.checkNotNullParameter(r6, "groupIds");
            monitor-enter(this);
            this.e.removeAll(r6);     // Catch: Throwable -> L8
            monitor-exit(this);
            long r0 = AthComponentManagerFactory.d(AthComponentManagerFactory.a);
            com.yy.base.logger.m.l("LiveComponentFactory", "unsubscribe " + r6 + ", seqId: " + r0, new Object[0]);
            Log.i("LiveComponentFactory", "unsubscribe " + r6 + ", seqId: " + r0);
            com.yy.hiyo.proto.r.o().M(new UnsubGroupReq.Builder().groups(kotlin.collections.r.U0(r6)).seqid(Long.valueOf(r0)).uid(Long.valueOf(AthComponentManagerFactory.b())).build(), new e(r6, r7, r8, this));
            return;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // tv.athena.service.transport.ATHCustomTransport, tv.athena.service.transport.g
        public void d(@NotNull Long[] r1, @NotNull Long[] r2, @Nullable Function2<? super Long, ? super tv.athena.service.transport.e, Unit> r3, @Nullable kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r4) {
            Intrinsics.checkNotNullParameter(r1, "groupTypes");
            Intrinsics.checkNotNullParameter(r2, "groupIds");
        }

        @Override // tv.athena.service.transport.ATHCustomTransport, tv.athena.service.transport.g
        public void e(@NotNull Long[] r1, @NotNull Long[] r2, @Nullable Function2<? super Long, ? super tv.athena.service.transport.f, Unit> r3, @Nullable kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r4) {
            Intrinsics.checkNotNullParameter(r1, "groupTypes");
            Intrinsics.checkNotNullParameter(r2, "groupIds");
        }

        @Override // tv.athena.service.transport.g
        public void g(@NotNull Set<String> r6, @Nullable Function2<? super Long, ? super tv.athena.service.transport.e, Unit> r7, @Nullable kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r8) {
            Intrinsics.checkNotNullParameter(r6, "groupIds");
            monitor-enter(this);
            this.e.addAll(r6);     // Catch: Throwable -> L8
            monitor-exit(this);
            long r0 = AthComponentManagerFactory.d(AthComponentManagerFactory.a);
            com.yy.base.logger.m.l("LiveComponentFactory", "subscribe " + r6 + ", seqId: " + r0, new Object[0]);
            Log.i("LiveComponentFactory", "subscribe " + r6 + ", seqId: " + r0);
            com.yy.hiyo.proto.r.o().M(new SubGroupReq.Builder().groups(kotlin.collections.r.U0(r6)).seqid(Long.valueOf(r0)).uid(Long.valueOf(AthComponentManagerFactory.b())).build(), new d(r6, r7, r8, this));
            return;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // tv.athena.service.transport.ATHCustomTransport
        public void i(@NotNull String r4, @NotNull Function2<? super tv.athena.service.transport.a, ? super String, Unit> r5) {
            Intrinsics.checkNotNullParameter(r4, "serviceName");
            Intrinsics.checkNotNullParameter(r5, "onReceivedNotice");
            com.yy.base.logger.m.l("LiveComponentFactory", "registerServiceName: " + r4, new Object[0]);
            b r0 = new b(r4, r5);
            this.f.put(r5, r0);
            com.yy.hiyo.proto.r.o().C(r0);
        }

        @Override // tv.athena.service.transport.ATHCustomTransport
        public void j(@NotNull tv.athena.service.transport.c r6, @Nullable Function2<? super Long, ? super tv.athena.service.transport.d, Unit> r7, @Nullable kotlin.jvm.functions.o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r8) {
            Intrinsics.checkNotNullParameter(r6, "transportRequest");
            com.yy.base.logger.m.l("LiveComponentFactory", "customSendRequest service: " + r6.c() + ", function: " + r6.b(), new Object[0]);
            com.yy.hiyo.proto.r r0 = com.yy.hiyo.proto.r.o();
            String r1 = r6.c();
            String r2 = "";
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            String r3 = r6.b();
            if (r3 == null) goto L9;
            r2 = r3;
        L9:
            r0.L(r1, r2, r6.a(), new c(r6, r7, r8, this));
        }

        @Override // tv.athena.service.transport.ATHCustomTransport
        public void k(@NotNull String r3, @NotNull Function2<? super tv.athena.service.transport.a, ? super String, Unit> r4) {
            Intrinsics.checkNotNullParameter(r3, "serviceName");
            Intrinsics.checkNotNullParameter(r4, "onReceivedNotice");
            com.yy.base.logger.m.l("LiveComponentFactory", "unregisterServiceName: " + r3, new Object[0]);
            com.yy.hiyo.proto.a<byte[]> r5 = this.f.get(r4);
            if (r5 == null) goto L6;
            this.f.remove(r4);
            com.yy.hiyo.proto.r.o().T(r5);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements IAthDnsHostResolve {
        b() {
        }

        @Override // tv.athena.live.api.IAthDnsHostResolve
        public void onPreResolveHost(@NotNull ArrayList<String> r4) {
            Intrinsics.checkNotNullParameter(r4, "hostList");
            com.yy.base.logger.m.l("LiveComponentFactory", "onPreResolveHost_ath: " + r4, new Object[0]);
            HTTPDnsUtils.INSTANCE.setPreResolveHostList(r4);
        }

        @Override // tv.athena.live.api.IAthDnsHostResolve
        @NotNull
        public AthDnsHostInfo onResolveHost(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "host");
            com.hiyo.grace.dns.i r0 = HTTPDnsUtils.INSTANCE.lookupResult(r5);
            boolean r1 = false;
            com.yy.base.logger.m.l("LiveComponentFactory", "onResolveHost_ath host: " + r5 + ", result: " + r0, new Object[0]);
            AthDnsHostInfo r6 = new AthDnsHostInfo();
            if (r0 == null) goto L6;
            List<String> r2 = r0.d();
            if (r2 == null) goto L6;
        L7:
            r6.setIpsV4((String[]) r2.toArray(new String[0]));
            if (r0 != null) goto L10;
        L12:
            int r3 = 0;
        L13:
            r6.setDnsResolveType(r3);
            if (r0 == null) goto L16;
            r1 = r0.f();
        L16:
            r6.setSuccess(r1);
            return r6;
        L10:
            if (r0.b() != 0) goto L12;
            r3 = 1;
        L6:
            r2 = kotlin.collections.r.m();
            goto L7
        }
    }

    public static final class c implements WatchComponentApi.ATHRewriteListener {
        c() {
        }

        @Override // tv.athena.live.api.wath.WatchComponentApi.ATHRewriteListener
        @NotNull
        public WatchComponentApi.ATHRewriteResult onRewriteQuicOrUrl(boolean r12, boolean r13, boolean r14, @NotNull String r15) {
            Intrinsics.checkNotNullParameter(r15, RemoteMessageConst.Notification.URL);
            boolean r1 = true;
            boolean r0 = com.yy.base.utils.d1.g("cdn_use_quic", true);
            com.yy.base.logger.m.l("LiveComponentFactory", "isStreamSupportQuic:" + r12 + ", isConfigSupportQuic;" + r13 + ", result:" + r14 + "settingUseQuic:" + r0 + ", env:" + com.yy.base.utils.g.e(), new Object[0]);
            if (com.yy.base.utils.g.e() == false) goto L7;
            if (r12 == false) goto L7;
            if (r0 == false) goto L7;
        L9:
            if (com.yy.base.env.a.c() == true) goto L22;
            String r16 = Uri.parse(r15).getHost();
            AthComponentManagerFactory r17 = AthComponentManagerFactory.a;
            if (r16 != null) goto L13;
            String r3 = "";
        L14:
            String r18 = AthComponentManagerFactory.c(r17, r3);
            if (p1.G(r18) == false) goto L20;
            if (r16 != null) goto L18;
            String r6 = "";
        L19:
            String r19 = kotlin.text.h.J(r15, r6, r18, false, 4, null);
        L21:
            com.yy.base.logger.m.l("LiveComponentFactory", "ur:" + r15 + ", host:" + r18 + ", urNew:" + r19, new Object[0]);
            r15 = r19;
            goto L22
        L18:
            r6 = r16;
            goto L19
        L20:
            r19 = r15;
            goto L21
        L13:
            r3 = r16;
        L22:
            com.yy.base.logger.m.l("LiveComponentFactory", "onRewriteQuicOrUrl hago:" + com.yy.base.env.a.c() + ", result:" + r1 + ", rewriteUrl:" + r15, new Object[0]);
            return new WatchComponentApi.ATHRewriteResult(r1, r15);
        L7:
            r1 = false;
            goto L9
        }
    }

    static {
        a = new AthComponentManagerFactory();
        c = System.currentTimeMillis();
        d = kotlin.k.b(AthComponentManagerFactory$mComponentConfig$2.INSTANCE);
    }

    private AthComponentManagerFactory() {
    }

    public static /* synthetic */ void a(List r0) {
        l(r0);
    }

    public static final /* synthetic */ long b() {
        return b;
    }

    public static final /* synthetic */ String c(AthComponentManagerFactory r0, String r1) {
        return r0.i(r1);
    }

    public static final /* synthetic */ long d(AthComponentManagerFactory r2) {
        return r2.j();
    }

    private final void e(IBroadcastComponentApi r4) {
        int r5 = r4.enableAGC(false);
        com.yy.base.logger.m.l("LiveComponentFactory", "disable agc " + r5, new Object[0]);
        if (com.yy.base.utils.g.e() == false) goto L7;
        if (r5 == 0) goto L8;
        ToastUtils.q(com.yy.base.g.b, "disable agc fail " + r5, 1);
        return;
    L8:
        return;
    }

    private final String f() {
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L5;
        return "1164671593";
    L5:
        return "1365812526";
    }

    private final String g() {
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L5;
        return "2147483726";
    L5:
        return "2147483725";
    }

    private final tv.athena.live.base.manager.b h() {
        return (tv.athena.live.base.manager.b) d.getValue();
    }

    private final String i(String r5) {
        String r0 = BackupHostConfig.g.get(r5);
        if (p1.G(r0) == false) goto L6;
        Intrinsics.e(r0);
        com.yy.base.logger.m.l("LiveComponentFactory", "config host:" + r0, new Object[0]);
        return r0;
    L6:
        String r6 = BackupHostConfig.h.get(r5);
        if (p1.G(r6) == false) goto L9;
        Intrinsics.e(r6);
    L10:
        com.yy.base.logger.m.l("LiveComponentFactory", "hard code host:" + r6, new Object[0]);
        return r6;
    L9:
        r6 = "";
        goto L10
    }

    private final long j() {
        long r0 = System.currentTimeMillis();
        long r2 = c;
        if (r0 <= r2) goto L5;
        c = r0;
    L7:
        return c;
    L5:
        c = r2 + 1;
        goto L7
    }

    private final synchronized void k() {
        monitor-enter(this);
        Context r0 = com.yy.base.g.b;     // Catch: Throwable -> L43
        Intrinsics.checkNotNullExpressionValue(r0, "sApplicationContext");     // Catch: Throwable -> L43
        tv.athena.util.g.g(r0);     // Catch: Throwable -> L43
        long r1 = com.yy.appbase.account.b.n();     // Catch: Throwable -> L43
        com.yy.base.logger.m.l("LiveComponentFactory", "initCommon uid :" + r1 + " last:" + b + ' ', new Object[0]);     // Catch: Throwable -> L43
        if (r1 > 0) goto L6;
    L41:
        monitor-exit(this);
        return;
    L6:
        if (b == r1) goto L41;
        com.yy.base.logger.m.l("LiveComponentFactory", "initCommon custom transport matchLiveCustomTransportTest: " + m(), new Object[0]);     // Catch: Throwable -> L43
        b = com.yy.appbase.account.b.n();     // Catch: Throwable -> L43
        long r5 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L43
        String r7 = f();     // Catch: Throwable -> L43
        boolean r9 = true;
        if (com.yy.base.g.f == false) goto L11;
        int r8 = com.yy.base.utils.d1.l("LIVE_AREA_TYPE", 1);     // Catch: Throwable -> L43
    L13:
        if (com.yy.base.utils.d1.g("key_live_cdn_codec_type", false) == false) goto L15;
        AthLiveMediaPlayerFactory.g.b(true);     // Catch: Throwable -> L43
    L15:
        MediaSDKConfig.Builder r10 = new MediaSDKConfig.Builder().setAppId(r7);     // Catch: Throwable -> L43
        Context r11 = com.yy.base.g.b;     // Catch: Throwable -> L43
        Intrinsics.f(r11, "null cannot be cast to non-null type android.app.Application");     // Catch: Throwable -> L43
        MediaSDKConfig.Builder r12 = r10.setContext((Application) r11).setCacheDirectory(((com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class)).I9());     // Catch: Throwable -> L43
        if (com.yy.base.g.f == false) goto L18;
        int r13 = 0;
    L19:
        MediaSDKConfig.Builder r2 = r12.setThunderLogLevel(r13).setThunderLogCallback(new com.yy.voice.mediav1impl.room.b()).setLooper(com.yy.voice.yyvoicemanager.b.d()).setMediaLoadNativeListener(new com.yy.mediaservice.a()).setSceneId(0).setAreaType(r8);     // Catch: Throwable -> L43
        if (m() == false) goto L22;
        r2.setATHCustomTransport(new a());     // Catch: Throwable -> L43
    L22:
        MediaSDKConfig r3 = r2.build();     // Catch: Throwable -> L43
        LivePlatformConfig r4 = new LivePlatformConfig();     // Catch: Throwable -> L43
        r4.setCompAppId(r7);     // Catch: Throwable -> L43
        r4.setMediaConfig(r3);     // Catch: Throwable -> L43
        AthComponentManagerFactory r6 = a;     // Catch: Throwable -> L43
        r4.setChannelBroadcastGroupType(r6.g());     // Catch: Throwable -> L43
        ServiceSDKConfig r14 = new ServiceSDKConfig();     // Catch: Throwable -> L43
        r14.setNeedInitService(true);     // Catch: Throwable -> L43
        r14.setRouteArgs(String.valueOf(UriProvider.q0()));     // Catch: Throwable -> L43
        String r15 = CommonHttpHeader.getAuthToken();     // Catch: Throwable -> L43
        Intrinsics.checkNotNullExpressionValue(r15, "getAuthToken()");     // Catch: Throwable -> L43
        r14.setLoginToken(r15);     // Catch: Throwable -> L43
        String r16 = CommonHttpHeader.getHagoAppVer();     // Catch: Throwable -> L43
        Intrinsics.checkNotNullExpressionValue(r16, "getHagoAppVer()");     // Catch: Throwable -> L43
        r14.setBusinessVersion(r16);     // Catch: Throwable -> L43
        r14.setLoginUid(String.valueOf(b));     // Catch: Throwable -> L43
        if (r6.m() == false) goto L25;
        a r17 = new a();     // Catch: Throwable -> L43
        r17.o("net.ihago.lpf.srv.");     // Catch: Throwable -> L43
        r14.setMLpfTransport(r17);     // Catch: Throwable -> L43
    L25:
        r4.setServiceSDKConfig(r14);     // Catch: Throwable -> L43
        GslbSDKConfig r18 = new GslbSDKConfig();     // Catch: Throwable -> L43
        Context r19 = com.yy.base.g.b;     // Catch: Throwable -> L43
        if ((r19 instanceof Application) == false) goto L28;
        Application r20 = (Application) r19;     // Catch: Throwable -> L43
    L29:
        r18.setApplication(r20);     // Catch: Throwable -> L43
        if (com.yy.base.g.f == false) goto L32;
    L35:
        r18.setShouldGslbPrintLog(r9);     // Catch: Throwable -> L43
        r18.setGslbAppId(HTTPDnsUtils.INSTANCE.getAccountID());     // Catch: Throwable -> L43
        r4.setGslbSDKConfig(r18);     // Catch: Throwable -> L43
        r4.setMIAthDnsHostResolve(new b());     // Catch: Throwable -> L43
        r4.setLogDelegate(new com.yy.voice.yyvoicemanager.yyvoicesdk.a());     // Catch: Throwable -> L43
        ILivePlatformService r21 = (ILivePlatformService) tv.athena.core.axis.a.a.a(ILivePlatformService.class);     // Catch: Throwable -> L43
        if (r21 == null) goto L38;
        r21.init(r4);     // Catch: Throwable -> L43
        com.yy.base.logger.m.l("LiveComponentFactory", "init RtcConfig", new Object[0]);     // Catch: Throwable -> L43
        r21.updateRtcConfig(String.valueOf(r1), "rtctransdefault.json");     // Catch: Throwable -> L43
    L38:
        com.yy.base.logger.m.l("LiveComponentFactory", "cost " + (SystemClock.elapsedRealtime() - r5), new Object[0]);     // Catch: Throwable -> L43
        monitor-exit(this);
        return;
    L32:
        if (com.yy.base.utils.g.e() == true) goto L35;
        r9 = false;
        goto L35
    L28:
        r20 = null;
        goto L29
    L18:
        r13 = 2;
        goto L19
    L11:
        r8 = 1;
    L43:
        th = move-exception;
        throw th;
    }

    private static final void l(List r3) {
        CommonExtensionsKt.l("LiveComponentFactory", "setMediaLoadNativeListener ", r3);
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        String r0 = (String) r4.next();
        if (p1.G(r0) == false) goto L4;
        com.yy.hiyo.aab.h r1 = com.yy.hiyo.aab.h.a;
        Intrinsics.checkNotNullExpressionValue(r0, "so");
        r1.b(r0);
        goto L4
    }

    private final boolean m() {
        if (com.yy.base.utils.g.e() == false) goto L10;
        int r0 = com.yy.base.utils.d1.l("live_custom_transport_debug", 0);
        if (r0 <= 0) goto L10;
        if (r0 != 1) goto L13;
        return true;
    L13:
        return false;
    L10:
        if (com.yy.base.utils.d1.l("live_custom_transport", 1) != 1) goto L14;
        return true;
    L14:
        return false;
    }

    @Nullable
    public final synchronized LiveRoomComponentManager n() {
        monitor-enter(this);
        long r0 = com.yy.appbase.account.b.n();     // Catch: Throwable -> L30
        long r2 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L30
        com.yy.base.logger.m.l("LiveComponentFactory", "initEngine uid:" + r0, new Object[0]);     // Catch: Throwable -> L30
        k();     // Catch: Throwable -> L30
        ILivePlatformService r4 = (ILivePlatformService) tv.athena.core.axis.a.a.a(ILivePlatformService.class);     // Catch: Throwable -> L30
        LiveRoomComponentManager r5 = null;
        if (r4 == null) goto L6;
        tv.athena.live.base.manager.g r1 = r4.createLiveRoomComponentManager(Long.valueOf(r0), h(), LiveRoomBzMode.PURESDK);     // Catch: Throwable -> L30
    L8:
        if ((r1 instanceof LiveRoomComponentManager) == false) goto L10;
        LiveRoomComponentManager r3 = (LiveRoomComponentManager) r1;     // Catch: Throwable -> L30
    L11:
        if (r3 == null) goto L13;
        r3.h();     // Catch: Throwable -> L30
        r5 = r3;
    L13:
        com.yy.base.logger.m.l("LiveComponentFactory", "cost :" + (SystemClock.elapsedRealtime() - r2), new Object[0]);     // Catch: Throwable -> L30
        if (r5 == null) goto L20;
        IBroadcastComponentApi r6 = (IBroadcastComponentApi) r5.b(IBroadcastComponentApi.class);     // Catch: Throwable -> L30
        if (r6 == null) goto L20;
        if (com.yy.hiyo.channel.base.bean.l.b.i() == true) goto L20;
        a.e(r6);     // Catch: Throwable -> L30
    L20:
        if (r5 == null) goto L28;
        WatchComponentApi r7 = (WatchComponentApi) r5.b(WatchComponentApi.class);     // Catch: Throwable -> L30
        if (r7 == null) goto L28;
        if (com.yy.voice.yyvoicemanager.yyvoicesdk.b.a.b() == false) goto L26;
        WatchComponentApi.ATHPlayerMode r8 = WatchComponentApi.ATHPlayerMode.MULTIINSTANCE;     // Catch: Throwable -> L30
    L27:
        r7.setATHPlayerMode(r8);     // Catch: Throwable -> L30
        r7.setATHRewriteListener(new c());     // Catch: Throwable -> L30
        goto L28
    L26:
        r8 = WatchComponentApi.ATHPlayerMode.SINGLETON;     // Catch: Throwable -> L30
    L28:
        monitor-exit(this);
        return r5;
    L10:
        r3 = null;
        goto L11
    L6:
        r1 = null;
    L30:
        th = move-exception;
        throw th;
    }
}
