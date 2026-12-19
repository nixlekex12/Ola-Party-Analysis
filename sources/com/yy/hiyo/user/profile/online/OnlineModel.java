package com.yy.hiyo.user.profile.online;

import android.os.Handler;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import biz.ChannelEnterMode;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import kotlin.reflect.l;
import net.ihago.online.srv.online.GetOnlineStatusRes;
import net.ihago.online.srv.online.OnlineStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class OnlineModel implements Closeable {
    static final /* synthetic */ l<Object>[] n = null;

    @NotNull
    private final com.yy.hiyo.user.profile.online.a a;

    @NotNull
    private final t<Class<UserOnlineDBBean>> b;

    @NotNull
    private final Handler c;

    @Nullable
    private com.yy.hiyo.user.profile.online.b d;

    @NotNull
    private final Object f;

    @NotNull
    private final io.objectbox.reactive.a<Class<UserOnlineDBBean>> g;
    private boolean h;
    private volatile boolean i;

    @NotNull
    private final Object j;
    private boolean k;

    @NotNull
    private final Set<Long> l;

    @NotNull
    private final OnlineRequest m;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ OnlineModel a;

        public a(OnlineModel r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (OnlineModel.k(this.a) == false) goto L5;
            m.w("OnlineModel", "check padding call in closed model.", new Object[0]);
            return;
        L5:
            Object r0 = OnlineModel.i(this.a);
            monitor-enter(r0);
        L14:
            th = move-exception;
            throw th;
        L8:
            if (OnlineModel.j(this.a).isEmpty() == false) goto L11;
        L9:
            monitor-exit(r0);
            return;
        L11:
            List r1 = r.U0(OnlineModel.j(this.a));     // Catch: Throwable -> L14
            OnlineModel.j(this.a).clear();     // Catch: Throwable -> L14
            OnlineModel.n(this.a, r1);     // Catch: Throwable -> L14
            Unit r2 = Unit.a;     // Catch: Throwable -> L14
            goto L9
        }
    }

    public static final class b extends com.yy.hiyo.user.profile.online.b {
        final /* synthetic */ OnlineModel c;
        final /* synthetic */ Class<UserOnlineDBBean> d;

        b(OnlineModel r1, Class<UserOnlineDBBean> r2) {
            this.c = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.user.profile.online.b
        protected void b() {
            if (c() == false) goto L5;
            return;
        L5:
            m.l("OnlineModel", "update LiveData", new Object[0]);
            OnlineModel.e(this.c).n(this.d);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ OnlineModel a;
        final /* synthetic */ List b;

        public c(OnlineModel r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (OnlineModel.k(this.a) == false) goto L5;
            m.w("OnlineModel", "request in closed model.", new Object[0]);
            return;
        L5:
            List r0 = this.b;
            ArrayList r2 = new ArrayList();
            Iterator r1 = r0.iterator();
        L6:
            boolean r4 = true;
            if (r1.hasNext() == false) goto L14;
            Object r3 = r1.next();
            if (((Number) r3).longValue() > 0) goto L12;
            r4 = false;
        L12:
            if (r4 == false) goto L6;
            r2.add(r3);
            goto L6
        L14:
            List<? extends Object> r5 = r.Z(r2);
            if (g.e() == false) goto L17;
            m.l("OnlineModel", "request user online status. from " + this.b.size() + " to " + r5.size(), new Object[0]);
        L18:
            Object r6 = OnlineModel.i(this.a);
            monitor-enter(r6);
        L61:
            th = move-exception;
            throw th;
        L21:
            if (OnlineModel.h(this.a) == false) goto L24;
            OnlineModel.j(this.a).addAll(r5);     // Catch: Throwable -> L61
        L27:
            monitor-exit(r6);
            return;
        L24:
            if (r5.isEmpty() == false) goto L29;
            OnlineModel r7 = this.a;     // Catch: Throwable -> L61
        L26:
            OnlineModel.c(r7);     // Catch: Throwable -> L61
            goto L27
        L29:
            j r8 = OnlineModel.d(this.a);     // Catch: Throwable -> L61
            if (r8 == null) goto L32;
            ArrayList r9 = r8.J(r5);     // Catch: Throwable -> L61
        L33:
            if (r9 != null) goto L35;
        L38:
            boolean r10 = true;
        L39:
            if (r10 == true) goto L48;
            r.z(r9, new e());     // Catch: Throwable -> L61
            List<Long> r11 = r.X0(r5);     // Catch: Throwable -> L61
            Iterator<Long> r12 = r11.iterator();     // Catch: Throwable -> L61
        L42:
            if (r12.hasNext() == false) goto L49;
            int r13 = r.k(r9, 0, 0, new OnlineModel$requestUpdateUidInner$1$1$requestUid$checkUidIndex$1(r12.next().longValue()), 3, null);     // Catch: Throwable -> L61
            if (r13 < 0) goto L42;
            if (Math.abs(((UserOnlineDBBean) r9.get(r13)).getUpdateTimestamp() - System.currentTimeMillis()) > 60000) goto L42;
            r12.remove();     // Catch: Throwable -> L61
        L49:
            m.l("OnlineModel", "filter request user online status. " + r11, new Object[0]);     // Catch: Throwable -> L61
            if (r11.isEmpty() == false) goto L53;
            r7 = this.a;     // Catch: Throwable -> L61
            goto L26
        L53:
            if (r11.size() <= 150) goto L58;
            int r14 = r11.size();     // Catch: Throwable -> L61
            int r15 = 150;
        L55:
            if (r15 >= r14) goto L57;
            OnlineModel.j(this.a).add(r11.get(r15));     // Catch: Throwable -> L61
            r15 = r15 + 1;     // Catch: Throwable -> L61
            goto L55
        L57:
            r11 = r11.subList(0, 150);     // Catch: Throwable -> L61
        L58:
            OnlineModel.p(this.a, true);     // Catch: Throwable -> L61
            OnlineModel.g(this.a).a(r11, new d(this.a));     // Catch: Throwable -> L61
            Unit r16 = Unit.a;     // Catch: Throwable -> L61
            goto L27
        L48:
            r11 = r.X0(r5);     // Catch: Throwable -> L61
            goto L49
        L35:
            if (r9.isEmpty() == true) goto L38;
            r10 = false;
            goto L39
        L32:
            r9 = null;
            goto L33
        L17:
            m.l("OnlineModel", "request user online status from " + this.b.size() + " to " + r5.size(), new Object[0]);
            goto L18
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.callback.b<GetOnlineStatusRes> {
        final /* synthetic */ OnlineModel a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ OnlineModel a;
            final /* synthetic */ GetOnlineStatusRes b;
            final /* synthetic */ long c;

            public a(OnlineModel r1, GetOnlineStatusRes r2, long r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                j r0 = OnlineModel.d(this.a);
                if (r0 != null) goto L12;
                m.w("OnlineModel", "db not init in request callback", new Object[0]);
                Object r3 = OnlineModel.i(this.a);
                monitor-enter(r3);
                OnlineModel.p(this.a, false);     // Catch: Throwable -> L9
                OnlineModel.c(this.a);     // Catch: Throwable -> L9
                Unit r1 = Unit.a;     // Catch: Throwable -> L9
            L7:
                monitor-exit(r3);
                return;
            L9:
                th = move-exception;
                throw th;
            L12:
                GetOnlineStatusRes r4 = this.b;
                if (r4 == null) goto L33;
                List<OnlineStatus> r5 = r4.online_list;
                if (r5 == null) goto L33;
                ArrayList r6 = new ArrayList();
                Iterator<T> r7 = r5.iterator();
            L18:
                if (r7.hasNext() == false) goto L34;
                OnlineStatus r8 = (OnlineStatus) r7.next();
                Integer r9 = r8.channel_enter_mode;
                int r10 = ChannelEnterMode.CEM_MEMBER.getValue();
                if (r9 != null) goto L23;
            L31:
                Long r11 = r8.uid;
                Boolean r12 = r8.online;
                Boolean r13 = r8.background;
                Boolean r14 = r8.ingame;
                Boolean r15 = r8.inroom;
                String r16 = r8.gid;
                String r17 = r8.cid;
                String r18 = r8.plugin;
                Intrinsics.checkNotNullExpressionValue(r11, "uid");
                long r19 = r11.longValue();
                Intrinsics.checkNotNullExpressionValue(r12, "online");
                boolean r20 = r12.booleanValue();
                Intrinsics.checkNotNullExpressionValue(r13, "background");
                boolean r21 = r13.booleanValue();
                Intrinsics.checkNotNullExpressionValue(r14, "ingame");
                boolean r110 = r14.booleanValue();
                Intrinsics.checkNotNullExpressionValue(r15, "inroom");
                UserOnlineDBBean r22 = new UserOnlineDBBean(0, r19, r20, r21, r110, r16, r15.booleanValue(), r17, r18, this.c, 1, null);
            L32:
                r6.add(r22);
                goto L18
            L23:
                if (r9.intValue() != r10) goto L31;
                Boolean r23 = r8.online;
                Intrinsics.checkNotNullExpressionValue(r23, "onlineStatus.online");
                if (r23.booleanValue() == false) goto L31;
                Boolean r24 = r8.inroom;
                Intrinsics.checkNotNullExpressionValue(r24, "onlineStatus.inroom");
                if (r24.booleanValue() == false) goto L31;
                if (CommonExtensionsKt.k(r8.cid) == false) goto L31;
                Long r25 = r8.uid;
                Boolean r26 = r8.background;
                Boolean r27 = r8.ingame;
                String r28 = r8.gid;
                Intrinsics.checkNotNullExpressionValue(r25, "uid");
                long r111 = r25.longValue();
                Intrinsics.checkNotNullExpressionValue(r26, "background");
                boolean r112 = r26.booleanValue();
                Intrinsics.checkNotNullExpressionValue(r27, "ingame");
                r22 = new UserOnlineDBBean(0, r111, true, r112, r27.booleanValue(), r28, false, "", "", this.c, 1, null);
            L34:
                r0.v(r6);
                r3 = OnlineModel.i(this.a);
                monitor-enter(r3);
                OnlineModel.p(this.a, false);     // Catch: Throwable -> L39
                OnlineModel.c(this.a);     // Catch: Throwable -> L39
                Unit r2 = Unit.a;     // Catch: Throwable -> L39
            L39:
                th = move-exception;
                throw th;
            L33:
                r6 = null;
                goto L34
            }
        }

        d(OnlineModel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetOnlineStatusRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            m.d("OnlineModel", "request user online status failed, errorCode:" + r3 + " msg:" + r4, new Object[0]);
            Object r6 = OnlineModel.i(this.a);
            OnlineModel r7 = this.a;
            monitor-enter(r6);
            OnlineModel.p(r7, false);     // Catch: Throwable -> L7
            OnlineModel.c(r7);     // Catch: Throwable -> L7
            Unit r8 = Unit.a;     // Catch: Throwable -> L7
            monitor-exit(r6);
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public void a(@Nullable GetOnlineStatusRes r29, @NotNull Object... r30) {
            Intrinsics.checkNotNullParameter(r30, "ext");
            long r14 = System.currentTimeMillis();
            OnlineModel r13 = this.a;
            if (u.O() == false) goto L5;
            u.S(new a(r13, r29, r14));
            return;
        L5:
            j r12 = OnlineModel.d(r13);
            if (r12 != null) goto L15;
            m.w("OnlineModel", "db not init in request callback", new Object[0]);
            Object r2 = OnlineModel.i(r13);
            monitor-enter(r2);
            OnlineModel.p(r13, false);     // Catch: Throwable -> L12
            OnlineModel.c(r13);     // Catch: Throwable -> L12
            Unit r0 = Unit.a;     // Catch: Throwable -> L12
        L10:
            monitor-exit(r2);
            return;
        L12:
            th = move-exception;
            throw th;
        L15:
            if (r29 == null) goto L36;
            List<OnlineStatus> r1 = r29.online_list;
            if (r1 == null) goto L36;
            ArrayList r10 = new ArrayList();
            Iterator<T> r3 = r1.iterator();
        L20:
            if (r3.hasNext() == false) goto L35;
            OnlineStatus r4 = (OnlineStatus) r3.next();
            Integer r5 = r4.channel_enter_mode;
            int r6 = ChannelEnterMode.CEM_MEMBER.getValue();
            if (r5 != null) goto L25;
        L33:
            long r19 = r14;
            Long r7 = r4.uid;
            Boolean r8 = r4.online;
            Boolean r9 = r4.background;
            Boolean r11 = r4.ingame;
            Boolean r15 = r4.inroom;
            String r16 = r4.gid;
            String r17 = r4.cid;
            String r18 = r4.plugin;
            Intrinsics.checkNotNullExpressionValue(r7, "uid");
            long r110 = r7.longValue();
            Intrinsics.checkNotNullExpressionValue(r8, "online");
            boolean r111 = r8.booleanValue();
            Intrinsics.checkNotNullExpressionValue(r9, "background");
            boolean r112 = r9.booleanValue();
            Intrinsics.checkNotNullExpressionValue(r11, "ingame");
            boolean r113 = r11.booleanValue();
            Intrinsics.checkNotNullExpressionValue(r15, "inroom");
            UserOnlineDBBean r20 = new UserOnlineDBBean(0, r110, r111, r112, r113, r16, r15.booleanValue(), r17, r18, r19, 1, null);
        L34:
            ArrayList r21 = r10;
            r21.add(r20);
            r13 = r13;
            r10 = r21;
            r14 = r19;
            r12 = r12;
            goto L20
        L25:
            if (r5.intValue() != r6) goto L33;
            Boolean r22 = r4.online;
            Intrinsics.checkNotNullExpressionValue(r22, "onlineStatus.online");
            if (r22.booleanValue() == false) goto L33;
            Boolean r23 = r4.inroom;
            Intrinsics.checkNotNullExpressionValue(r23, "onlineStatus.inroom");
            if (r23.booleanValue() == false) goto L33;
            if (CommonExtensionsKt.k(r4.cid) == false) goto L33;
            Long r24 = r4.uid;
            Boolean r25 = r4.background;
            Boolean r26 = r4.ingame;
            String r27 = r4.gid;
            Intrinsics.checkNotNullExpressionValue(r24, "uid");
            long r114 = r24.longValue();
            Intrinsics.checkNotNullExpressionValue(r25, "background");
            boolean r115 = r25.booleanValue();
            Intrinsics.checkNotNullExpressionValue(r26, "ingame");
            r19 = r14;
            r20 = new UserOnlineDBBean(0, r114, true, r115, r26.booleanValue(), r27, false, "", "", r14, 1, null);
            goto L34
        L35:
            OnlineModel r210 = r13;
            j r28 = r12;
        L37:
            r28.v(r10);
            r2 = OnlineModel.i(r210);
            monitor-enter(r2);
            OnlineModel r31 = r210;
            OnlineModel.p(r31, false);     // Catch: Throwable -> L43
            OnlineModel.c(r31);     // Catch: Throwable -> L43
            Unit r32 = Unit.a;     // Catch: Throwable -> L43
        L43:
            th = move-exception;
            throw th;
        L36:
            r210 = r13;
            r10 = null;
            r28 = r12;
            goto L37
        }
    }

    @SourceDebugExtension
    public static final class e<T> implements Comparator {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            return kotlin.comparisons.a.d(Long.valueOf(((UserOnlineDBBean) r3).uid), Long.valueOf(((UserOnlineDBBean) r4).uid));
        }
    }

    static {
        n = new l[]{z.i(new PropertyReference1Impl(OnlineModel.class, "dbBox", "getDbBox()Lcom/yy/appbase/data/MyBox;", 0))};
    }

    public OnlineModel() {
        this.a = new com.yy.hiyo.user.profile.online.a(UserOnlineDBBean.class);
        this.b = new t();
        this.c = new Handler(u.D().getLooper());
        this.f = new Object();
        this.g = new com.yy.hiyo.user.profile.online.c(this);
        this.j = new Object();
        this.l = new LinkedHashSet();
        this.m = new OnlineRequest();
    }

    private static final void C(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private final boolean K(UserOnlineDBBean r5) {
        if (Math.abs(r5.getUpdateTimestamp() - System.currentTimeMillis()) <= 900000) goto L5;
        return true;
    L5:
        return false;
    }

    private final void O(List<Long> r13) {
        if (u.O() == false) goto L6;
        u.S(new c(this, r13));
        return;
    L6:
        if (k(this) == false) goto L8;
        m.w("OnlineModel", "request in closed model.", new Object[0]);
        return;
    L8:
        ArrayList r0 = new ArrayList();
        Iterator<T> r2 = r13.iterator();
    L9:
        boolean r4 = true;
        if (r2.hasNext() == false) goto L17;
        Object r3 = r2.next();
        if (((Number) r3).longValue() > 0) goto L15;
        r4 = false;
    L15:
        if (r4 == false) goto L9;
        r0.add(r3);
        goto L9
    L17:
        List<? extends Object> r1 = r.Z(r0);
        if (g.e() == false) goto L20;
        m.l("OnlineModel", "request user online status. from " + r13.size() + " to " + r1.size(), new Object[0]);
    L21:
        Object r14 = i(this);
        monitor-enter(r14);
    L61:
        th = move-exception;
        throw th;
    L24:
        if (h(this) == false) goto L27;
        j(this).addAll(r1);     // Catch: Throwable -> L61
    L59:
        monitor-exit(r14);
        return;
    L27:
        if (r1.isEmpty() == false) goto L29;
    L28:
        c(this);     // Catch: Throwable -> L61
        goto L59
    L29:
        j r5 = d(this);     // Catch: Throwable -> L61
        if (r5 == null) goto L32;
        ArrayList r6 = r5.J(r1);     // Catch: Throwable -> L61
    L33:
        if (r6 != null) goto L35;
    L38:
        boolean r7 = true;
    L39:
        if (r7 == true) goto L48;
        r.z(r6, new e());     // Catch: Throwable -> L61
        List<Long> r8 = r.X0(r1);     // Catch: Throwable -> L61
        Iterator<Long> r9 = r8.iterator();     // Catch: Throwable -> L61
    L42:
        if (r9.hasNext() == false) goto L49;
        int r10 = r.k(r6, 0, 0, new OnlineModel$requestUpdateUidInner$1$1$requestUid$checkUidIndex$1(r9.next().longValue()), 3, null);     // Catch: Throwable -> L61
        if (r10 < 0) goto L42;
        if (Math.abs(((UserOnlineDBBean) r6.get(r10)).getUpdateTimestamp() - System.currentTimeMillis()) > 60000) goto L42;
        r9.remove();     // Catch: Throwable -> L61
    L49:
        m.l("OnlineModel", "filter request user online status. " + r8, new Object[0]);     // Catch: Throwable -> L61
        if (r8.isEmpty() == true) goto L28;
        if (r8.size() <= 150) goto L58;
        int r11 = r8.size();     // Catch: Throwable -> L61
        int r12 = 150;
    L55:
        if (r12 >= r11) goto L57;
        j(this).add(r8.get(r12));     // Catch: Throwable -> L61
        r12 = r12 + 1;     // Catch: Throwable -> L61
        goto L55
    L57:
        r8 = r8.subList(0, 150);     // Catch: Throwable -> L61
    L58:
        p(this, true);     // Catch: Throwable -> L61
        g(this).a(r8, new d(this));     // Catch: Throwable -> L61
        Unit r15 = Unit.a;     // Catch: Throwable -> L61
        goto L59
    L48:
        r8 = r.X0(r1);     // Catch: Throwable -> L61
        goto L49
    L35:
        if (r6.isEmpty() == true) goto L38;
        r7 = false;
        goto L39
    L32:
        r6 = null;
        goto L33
    L20:
        m.l("OnlineModel", "request user online status from " + r13.size() + " to " + r1.size(), new Object[0]);
        goto L21
    }

    private final synchronized void Q(j<UserOnlineDBBean> r4) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.h == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        r4.S(UserOnlineDBBean.class, false, this.g);     // Catch: Throwable -> L10
        this.h = true;     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    private final synchronized void R(j<UserOnlineDBBean> r3) {
        monitor-enter(this);
        r3.T(UserOnlineDBBean.class, this.g);     // Catch: Throwable -> L6
        this.h = false;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void a(OnlineModel r0, Class r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void b(Function1 r0, Object r1) {
        C(r0, r1);
    }

    public static final /* synthetic */ void c(OnlineModel r0) {
        r0.u();
    }

    public static final /* synthetic */ j d(OnlineModel r0) {
        return r0.w();
    }

    public static final /* synthetic */ t e(OnlineModel r0) {
        return r0.b;
    }

    public static final /* synthetic */ OnlineRequest g(OnlineModel r0) {
        return r0.m;
    }

    public static final /* synthetic */ boolean h(OnlineModel r0) {
        return r0.k;
    }

    public static final /* synthetic */ Object i(OnlineModel r0) {
        return r0.j;
    }

    public static final /* synthetic */ Set j(OnlineModel r0) {
        return r0.l;
    }

    public static final /* synthetic */ boolean k(OnlineModel r0) {
        return r0.i;
    }

    public static final /* synthetic */ boolean m(OnlineModel r0, UserOnlineDBBean r1) {
        return r0.K(r1);
    }

    public static final /* synthetic */ void n(OnlineModel r0, List r1) {
        r0.O(r1);
    }

    public static final /* synthetic */ void p(OnlineModel r0, boolean r1) {
        r0.k = r1;
    }

    private final void s() {
        if ((!this.i) == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("OnlineModel is close!!".toString());
    }

    private final void u() {
        if (u.O() == false) goto L6;
        u.S(new a(this));
        return;
    L6:
        if (k(this) == false) goto L8;
        m.w("OnlineModel", "check padding call in closed model.", new Object[0]);
        return;
    L8:
        Object r0 = i(this);
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L11:
        if (j(this).isEmpty() == true) goto L14;
        List r1 = r.U0(j(this));     // Catch: Throwable -> L16
        j(this).clear();     // Catch: Throwable -> L16
        n(this, r1);     // Catch: Throwable -> L16
        Unit r2 = Unit.a;     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);
    }

    private static final void v(OnlineModel r6, Class r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (Intrinsics.c(r7, UserOnlineDBBean.class) == true) goto L5;
        return;
    L5:
        if (r6.i == true) goto L27;
        m.l("OnlineModel", "db update", new Object[0]);
        Object r0 = r6.f;
        monitor-enter(r0);
        com.yy.hiyo.user.profile.online.b r1 = r6.d;     // Catch: Throwable -> L21
        if (r1 != null) goto L12;
    L17:
        m.l("OnlineModel", "db request update LiveData", new Object[0]);     // Catch: Throwable -> L21
        b r2 = new b(r6, r7);     // Catch: Throwable -> L21
        r2.d(r6.c, 10000);     // Catch: Throwable -> L21
        r6.d = r2;     // Catch: Throwable -> L21
    L18:
        Unit r8 = Unit.a;     // Catch: Throwable -> L21
        monitor-exit(r0);
        return;
    L12:
        if (r1.c() == true) goto L17;
        if (r1.a() == false) goto L18;
        m.l("OnlineModel", "db request update LiveData 2", new Object[0]);     // Catch: Throwable -> L21
        r1.d(r6.c, 10000);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    private final j<UserOnlineDBBean> w() {
        return this.a.b(this, n[0]);
    }

    @JvmOverloads
    @Nullable
    public final LiveData<Map<Long, UserOnlineDBBean>> B(@NotNull final List<Long> r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "uid");
        s();
        if (r5 == false) goto L5;
        O(r4);
    L5:
        final j<UserOnlineDBBean> r6 = w();
        if (r6 != null) goto L9;
        return null;
    L9:
        Q(r6);
        final Function1<t<Map<Long, ? extends UserOnlineDBBean>>, Unit> r0 = new OnlineModel$getUserStatus$inflateAction$1(this, r6, r4);
        final androidx.lifecycle.r r7 = new androidx.lifecycle.r();
        t<Class<UserOnlineDBBean>> r8 = this.b;
        final Function1<Class<UserOnlineDBBean>, Unit> r1 = new OnlineModel$getUserStatus$2(r0, r7);
        r7.r(r8, new com.yy.hiyo.user.profile.online.d(r1));
        r0.invoke(r7);
        return r7;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.i = true;
        j<UserOnlineDBBean> r0 = w();
        if (r0 == null) goto L5;
        R(r0);
    L5:
        Object r1 = this.j;
        monitor-enter(r1);
        this.l.clear();     // Catch: Throwable -> L10
        Unit r2 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(r1);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
