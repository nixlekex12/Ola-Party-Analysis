package com.yy.hiyo.channel.service.notify;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.Notify;
import net.ihago.money.api.roommsg.MoneyRoomMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class f implements com.yy.hiyo.channel.base.callback.forwardjoinnotify.b, t {

    @NotNull
    public static final a i = null;

    @NotNull
    private final Object a;

    @NotNull
    private final List<com.yy.hiyo.proto.callback.f<?>> b;

    @NotNull
    private final Map<String, Boolean> c;

    @NotNull
    private final Map<String, List<Object>> d;

    @NotNull
    private Map<String, List<com.yy.hiyo.channel.base.callback.forwardjoinnotify.a>> f;

    @NotNull
    private final com.yy.hiyo.proto.callback.f<MoneyRoomMsg> g;

    @NotNull
    private final com.yy.hiyo.proto.callback.f<Notify> h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.proto.callback.f<MoneyRoomMsg> {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull MoneyRoomMsg r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            m.l("JoinRoomNotifyHandler", "MoneyRoomMsg:" + r4.uri.getValue(), new Object[0]);
            f r0 = this.a;
            String r1 = r4.header.roomid;
            Intrinsics.checkNotNullExpressionValue(r1, "notify.header.roomid");
            r0.h(r1, r4);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.roommsg";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((MoneyRoomMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class c implements com.yy.hiyo.proto.callback.f<Notify> {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull Notify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            m.l("JoinRoomNotifyHandler", "mWaitMicNotify:" + r4.uri + " roomId:" + r4.header.roomid, new Object[0]);
            f r0 = this.a;
            String r1 = r4.header.roomid;
            Intrinsics.checkNotNullExpressionValue(r1, "notify.header.roomid");
            r0.h(r1, r4);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.channel.srv.edge";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((Notify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        i = new a(null);
    }

    public f() {
        this.a = new Object();
        ArrayList r0 = new ArrayList();
        this.b = r0;
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.f = new LinkedHashMap();
        b r1 = new b(this);
        this.g = r1;
        c r2 = new c(this);
        this.h = r2;
        r0.add(r1);
        r0.add(r2);
        z.i().p(com.yy.framework.core.e.o, this);
    }

    private final List<com.yy.hiyo.channel.base.callback.forwardjoinnotify.a> e(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        if (this.f.get(r3) != null) goto L10;
        this.f.put(r3, new ArrayList());
    L10:
        return this.f.get(r3);
    }

    private final List<Object> f(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        if (this.d.get(r3) != null) goto L10;
        this.d.put(r3, new ArrayList());
    L10:
        return this.d.get(r3);
    }

    private final void g() {
        m.l("JoinRoomNotifyHandler", "handleTrimMemory", new Object[0]);
        Object r0 = this.a;
        monitor-enter(r0);
        c0 r1 = ServiceManagerProxy.d();     // Catch: Throwable -> L23
        if (r1 == null) goto L9;
        l r2 = (l) r1.U(l.class);     // Catch: Throwable -> L23
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.service.j r3 = r2.T0();     // Catch: Throwable -> L23
    L10:
        Map<String, List<Object>> r4 = this.d;     // Catch: Throwable -> L23
        LinkedHashMap r5 = new LinkedHashMap();     // Catch: Throwable -> L23
        Iterator<Map.Entry<String, List<Object>>> r6 = r4.entrySet().iterator();     // Catch: Throwable -> L23
    L12:
        if (r6.hasNext() == false) goto L20;
        Map.Entry<String, List<Object>> r7 = r6.next();     // Catch: Throwable -> L23
        String r8 = r7.getKey();     // Catch: Throwable -> L23
        if (r3 == null) goto L16;
        String r9 = r3.e();     // Catch: Throwable -> L23
    L18:
        if (Intrinsics.c(r8, r9) == false) goto L12;
        r5.put(r7.getKey(), r7.getValue());     // Catch: Throwable -> L23
        goto L12
    L16:
        r9 = null;
        goto L18
    L20:
        this.d.clear();     // Catch: Throwable -> L23
        this.d.putAll(r5);     // Catch: Throwable -> L23
        Unit r10 = Unit.a;     // Catch: Throwable -> L23
        monitor-exit(r0);
        return;
    L9:
        r3 = null;
    L23:
        th = move-exception;
        throw th;
    }

    private final void j(String r3, Object r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (Intrinsics.c(this.c.get(r3), Boolean.FALSE) == true) goto L13;
        List<Object> r5 = f(r3);
        if (r5 == null) goto L12;
        r5.add(r4);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.forwardjoinnotify.b
    public void a(@NotNull String r4, @NotNull com.yy.hiyo.channel.base.callback.forwardjoinnotify.a r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "forwardJoinRoomCallback");
        m.l("JoinRoomNotifyHandler", "addJoinNotifyCallback cid:" + r4, new Object[0]);
        Object r0 = this.a;
        monitor-enter(r0);
        List<com.yy.hiyo.channel.base.callback.forwardjoinnotify.a> r1 = e(r4);     // Catch: Throwable -> L16
        if (r1 == null) goto L7;
        r1.add(r5);     // Catch: Throwable -> L16
    L7:
        List<Object> r6 = f(r4);     // Catch: Throwable -> L16
        if (r6 == null) goto L14;
        Iterator<T> r7 = r6.iterator();     // Catch: Throwable -> L16
    L11:
        if (r7.hasNext() == false) goto L13;
        r5.u(r7.next());     // Catch: Throwable -> L16
        goto L11
    L13:
        Unit r8 = Unit.a;     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.callback.forwardjoinnotify.b
    public void b(@NotNull String r5, @NotNull com.yy.hiyo.channel.base.callback.forwardjoinnotify.a r6) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "forwardJoinRoomCallback");
        boolean r2 = false;
        m.l("JoinRoomNotifyHandler", "removeJoinNotifyCallback cid:" + r5, new Object[0]);
        Object r0 = this.a;
        monitor-enter(r0);
        List<com.yy.hiyo.channel.base.callback.forwardjoinnotify.a> r1 = e(r5);     // Catch: Throwable -> L16
        if (r1 != null) goto L7;
    L9:
        if (r2 == false) goto L13;
        List<com.yy.hiyo.channel.base.callback.forwardjoinnotify.a> r7 = e(r5);     // Catch: Throwable -> L16
        if (r7 == null) goto L13;
        r7.remove(r6);     // Catch: Throwable -> L16
    L13:
        Unit r8 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(r0);
        return;
    L7:
        if (r1.contains(r6) != true) goto L9;
        r2 = true;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.callback.forwardjoinnotify.b
    public void c(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        if (r3 == true) goto L5;
        Map<String, Boolean> r4 = this.c;
        Boolean r0 = Boolean.FALSE;
    L6:
        r4.put(r2, r0);
        return;
    L5:
        r4 = this.c;
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.callback.forwardjoinnotify.b
    public void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        m.l("JoinRoomNotifyHandler", "cleanChannelPendingNotify cid:" + r4, new Object[0]);
        Object r0 = this.a;
        monitor-enter(r0);
        List<Object> r5 = f(r4);     // Catch: Throwable -> L9
        if (r5 == null) goto L7;
        r5.clear();     // Catch: Throwable -> L9
        Unit r6 = Unit.a;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final void h(@NotNull String r4, @NotNull Object r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        Object r0 = this.a;
        monitor-enter(r0);
        j(r4, r5);     // Catch: Throwable -> L25
        if (TextUtils.isEmpty(r4) == false) goto L16;
        Iterator<Map.Entry<String, List<com.yy.hiyo.channel.base.callback.forwardjoinnotify.a>>> r6 = this.f.entrySet().iterator();     // Catch: Throwable -> L25
    L8:
        if (r6.hasNext() == false) goto L15;
        List<com.yy.hiyo.channel.base.callback.forwardjoinnotify.a> r1 = r6.next().getValue();     // Catch: Throwable -> L25
        if (r1 == null) goto L8;
        Iterator<T> r2 = r1.iterator();     // Catch: Throwable -> L25
    L13:
        if (r2.hasNext() == false) goto L8;
        ((com.yy.hiyo.channel.base.callback.forwardjoinnotify.a) r2.next()).u(r5);     // Catch: Throwable -> L25
    L15:
        Unit r7 = Unit.a;     // Catch: Throwable -> L25
    L23:
        monitor-exit(r0);
        return;
    L16:
        List<com.yy.hiyo.channel.base.callback.forwardjoinnotify.a> r8 = e(r4);     // Catch: Throwable -> L25
        if (r8 == null) goto L23;
        Iterator<T> r9 = r8.iterator();     // Catch: Throwable -> L25
    L20:
        if (r9.hasNext() == false) goto L15;
        ((com.yy.hiyo.channel.base.callback.forwardjoinnotify.a) r9.next()).u(r5);     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }

    public void i() {
        m.l("JoinRoomNotifyHandler", "registerNotify", new Object[0]);
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.hiyo.proto.callback.f r1 = (com.yy.hiyo.proto.callback.f) r0.next();
        r.o().B(r1);
        goto L4
    }

    public void k() {
        m.l("JoinRoomNotifyHandler", "unRegisterNotify", new Object[0]);
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.hiyo.proto.callback.f r1 = (com.yy.hiyo.proto.callback.f) r0.next();
        r.o().S(r1);
        goto L4
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r2) {
        if (r2 == null) goto L4;
        Integer r3 = Integer.valueOf(r2.a);
    L5:
        int r0 = com.yy.framework.core.e.o;
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.intValue() != r0) goto L12;
        g();
        return;
    L12:
        return;
    L4:
        r3 = null;
        goto L5
    }
}
