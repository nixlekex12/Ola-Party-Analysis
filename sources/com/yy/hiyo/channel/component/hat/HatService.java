package com.yy.hiyo.channel.component.hat;

import android.os.SystemClock;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.service.n0;
import com.yy.hiyo.channel.component.hat.data.UserHatData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class HatService implements c {

    @NotNull
    public static final a j = null;

    @NotNull
    private String a;

    @NotNull
    private List<com.yy.hiyo.channel.component.hat.data.a> b;

    @NotNull
    private Map<Long, UserHatData> c;

    @NotNull
    private String d;

    @Nullable
    private c.a f;

    @NotNull
    private final j g;
    private long h;

    @NotNull
    private final Runnable i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public HatService() {
        this.a = "";
        this.b = new ArrayList();
        this.c = new LinkedHashMap();
        this.d = "";
        this.g = k.b(HatService$dataModel$2.INSTANCE);
        this.h = 180000;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L7;
        q2 r1 = (q2) r0;
        if (r1.a().Z1 < 0) goto L7;
        this.h = r1.a().Z1;
    L7:
        this.i = new b(this);
    }

    public static /* synthetic */ void b(HatService r0) {
        p(r0);
    }

    public static final /* synthetic */ List c(HatService r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.hat.data.a d(HatService r0, long r1) {
        return r0.q(r1);
    }

    public static final /* synthetic */ String e(HatService r0) {
        return r0.a;
    }

    public static final /* synthetic */ void f(HatService r0) {
        r0.u();
    }

    public static final /* synthetic */ void h(HatService r0) {
        r0.p0();
    }

    public static final /* synthetic */ void i(HatService r0, String r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void l(HatService r0, long r1, com.yy.hiyo.channel.component.hat.data.a r3, long r4) {
        r0.y(r1, r3, r4);
    }

    private final void n() {
        v();
        Iterator<Map.Entry<Long, UserHatData>> r0 = this.c.entrySet().iterator();
        long r1 = SystemClock.elapsedRealtime();
    L3:
        boolean r4 = false;
        if (r0.hasNext() == false) goto L10;
        UserHatData r3 = r0.next().getValue();
        if (r3.getExpiredTime() <= 0) goto L3;
        if ((r3.getExpiredTime() * ((long) 1000)) >= r1) goto L3;
        m.l("HatService", "checkHatExpire data " + r3.getHatConfig() + ' ', new Object[0]);
        r4 = true;
    L10:
        if (r4 == false) goto L17;
        c.a r2 = this.f;
        if (r2 == null) goto L15;
        List<Long> r5 = r2.a();
        if (r5 == null) goto L15;
    L16:
        x(r5, this.d);
    L15:
        r5 = new ArrayList();
    L17:
        t();
    }

    private static final void p(HatService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n();
    }

    private final void p0() {
        s().a(this.a, new HatService$reqConfig$1(this));
    }

    private final com.yy.hiyo.channel.component.hat.data.a q(long r7) {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (((com.yy.hiyo.channel.component.hat.data.a) r1).a() != r7) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L4;
    L12:
        com.yy.hiyo.channel.component.hat.data.a r2 = (com.yy.hiyo.channel.component.hat.data.a) r1;
        m.l("HatService", "getConfigById id " + r7 + " config " + r2, new Object[0]);
        return r2;
    L8:
        r3 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    private final com.yy.hiyo.channel.component.hat.a s() {
        return (com.yy.hiyo.channel.component.hat.a) this.g.getValue();
    }

    private final void t() {
        if (this.h <= 0) goto L6;
        m.l("HatService", "checkHatExpire expireCheckTimeSecs " + this.h, new Object[0]);
        u.X(this.i, this.h);
        return;
    }

    private final void u() {
        m.l("HatService", "refreshUserConfData", new Object[0]);
        Iterator<Map.Entry<Long, UserHatData>> r0 = this.c.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        UserHatData r1 = r0.next().getValue();
        com.yy.hiyo.channel.component.hat.data.a r2 = r1.getHatConfig();
        if (r2 == null) goto L8;
        long r3 = r2.a();
    L9:
        r1.setValue("kvo_config", q(r3));
        goto L4
    L8:
        r3 = 0;
        goto L9
    }

    private final void v() {
        c.a r0 = this.f;
        if (r0 == null) goto L6;
        List<Long> r1 = r0.a();
        if (r1 == null) goto L6;
    L7:
        Set<Long> r2 = this.c.keySet();
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r2.iterator();
    L9:
        if (r4.hasNext() == false) goto L13;
        Object r5 = r4.next();
        if (r1.contains(Long.valueOf(((Number) r5).longValue())) == true) goto L9;
        r3.add(r5);
        goto L9
    L13:
        m.l("HatService", "removeUnSeats keys " + r3 + " seats " + r1, new Object[0]);
        Iterator r6 = r3.iterator();
    L15:
        if (r6.hasNext() == false) goto L17;
        this.c.remove(Long.valueOf(((Number) r6.next()).longValue()));
        goto L15
    L17:
        return;
    L6:
        r1 = new ArrayList();
        goto L7
    }

    private final void x(List<Long> r3, String r4) {
        s().b(r3, r4, new HatService$reqUserHatInfos$1(this));
    }

    private final void y(long r3, com.yy.hiyo.channel.component.hat.data.a r5, long r6) {
        if (this.c.containsKey(Long.valueOf(r3)) == false) goto L5;
        UserHatData r0 = this.c.get(Long.valueOf(r3));
        Intrinsics.e(r0);
        UserHatData r1 = r0;
        r1.setValue("kvo_expired_time", Long.valueOf(r6));
        r1.setValue("kvo_config", r5);
    L6:
        m.l("HatService", "reqUserHatInfos uid " + r3 + " ,data " + r5, new Object[0]);
        this.c.put(Long.valueOf(r3), r1);
        return;
    L5:
        r1 = new UserHatData(r6, r5);
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.hat.c
    @NotNull
    public UserHatData Fk(long r7) {
        if (this.c.containsKey(Long.valueOf(r7)) == true) goto L5;
        Long r0 = Long.valueOf(r7);
        this.c.put(r0, new UserHatData(0, null));
    L5:
        UserHatData r8 = this.c.get(Long.valueOf(r7));
        Intrinsics.e(r8);
        return r8;
    }

    @Override // com.yy.hiyo.channel.component.hat.c
    public void destroy() {
        this.d = "";
        this.f = null;
        u.Z(this.i);
        this.c.clear();
    }

    @Override // com.yy.hiyo.channel.component.hat.c
    public void rL(@NotNull String r5, @NotNull c.a r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r6, "callback");
        u.Z(this.i);
        boolean r1 = false;
        m.l("HatService", "initChannel " + r5, new Object[0]);
        if (this.d.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
    L12:
        this.d = r5;
        this.f = r6;
        ((n0) ServiceManagerProxy.getService(n0.class)).hr(new HatService$initChannel$1(this));
        if (this.a.length() != 0) goto L15;
        r1 = true;
    L15:
        if (r1 == false) goto L17;
        p0();
    L17:
        x(r6.a(), r5);
        t();
        return;
    L8:
        if (g.f == false) goto L12;
        throw new RuntimeException("already has init channel " + this.d);
    L5:
        r0 = false;
        goto L6
    }
}
