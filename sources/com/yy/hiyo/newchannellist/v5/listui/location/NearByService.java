package com.yy.hiyo.newchannellist.v5.listui.location;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.util.Log;
import biz.UserInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.v;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.q1;
import com.yy.hiyo.newchannellist.NewChannelListData;
import com.yy.hiyo.newchannellist.h;
import com.yy.hiyo.newchannellist.i;
import com.yy.hiyo.newchannellist.i0;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NearByService implements com.yy.hiyo.newchannellist.v5.listui.location.a {

    @NotNull
    private final Activity a;

    @NotNull
    private final j b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ NearByService a;

        public a(NearByService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
            Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
            if (r0.hideLocation != 1) goto L5;
            boolean r1 = true;
        L6:
            boolean r2 = com.yy.appbase.permission.helper.e.v(NearByService.b(this.a));
            NearByService.c(this.a).setNearbyStatus(new i0(r1, r2));
            NewChannelListData r3 = ((h) ServiceManagerProxy.getService(h.class)).M();
            u.X(new b(this.a, r3, r0), 0);
            return;
        L5:
            r1 = false;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ NearByService a;
        final /* synthetic */ NewChannelListData b;
        final /* synthetic */ UserInfoKS c;

        public b(NearByService r1, NewChannelListData r2, UserInfoKS r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NearByService.d(this.a).d(NearByService.c(this.a));
            NearByService.d(this.a).d(this.b);
            NearByService.d(this.a).d(this.c);
        }
    }

    public static final class c implements v {
        final /* synthetic */ NearByService a;

        c(NearByService r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(@NotNull String r1, long r2) {
            Intrinsics.checkNotNullParameter(r1, "reason");
            ToastUtils.q(g.b, r1, 0);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NotNull UserInfoKS r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            if (NearByService.h(this.a) == false) goto L5;
            NearByService.f(this.a);
            return;
        L5:
            NearByService r3 = this.a;
            NearByService.i(r3, NearByService.b(r3));
        }
    }

    public static final class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ NearByService a;

        d(NearByService r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            NearByService.e(this.a);
        }
    }

    public static final class e implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ NearByService a;

        e(NearByService r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            NearByService.f(this.a);
        }
    }

    public NearByService(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = k.b(NearByService$data$2.INSTANCE);
        this.c = new com.yy.base.event.kvo.helper.a(this);
    }

    public static final /* synthetic */ Activity b(NearByService r0) {
        return r0.a;
    }

    public static final /* synthetic */ NewChannelListData c(NearByService r0) {
        return r0.l();
    }

    @KvoMethodAnnotation(name = "nearByCountry", sourceClass = NewChannelListData.class, thread = 1)
    private final void checkLocationPermission(com.yy.base.event.kvo.b r1) {
        com.yy.hiyo.newchannellist.d r2 = (com.yy.hiyo.newchannellist.d) r1.o();
        if (r2 == null) goto L5;
        Boolean r3 = Boolean.valueOf(i.a(r2));
    L7:
        if (com.yy.appbase.extension.a.a(r3) == true) goto L9;
        return;
    L9:
        if (q() == true) goto L11;
    L12:
        com.yy.location.d.h();
        return;
    L11:
        if (com.yy.location.d.f(true) == null) goto L12;
        return;
    L5:
        r3 = null;
        goto L7
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a d(NearByService r0) {
        return r0.c;
    }

    public static final /* synthetic */ void e(NearByService r0) {
        r0.n();
    }

    public static final /* synthetic */ void f(NearByService r0) {
        r0.p();
    }

    public static final /* synthetic */ boolean h(NearByService r0) {
        return r0.q();
    }

    @KvoMethodAnnotation(name = "hideLocation", sourceClass = UserInfoKS.class, thread = 1)
    private final void hideLocationChanged(com.yy.base.event.kvo.b r8) {
        m.l("NewChannelListService.NearByHelper", "hideLocationChanged hide: " + r8.o(), new Object[0]);
        NewChannelListData r0 = l();
        i0 r2 = l().getNearbyStatus();
        Long r9 = (Long) r8.o();
        if (r9 != null) goto L6;
    L8:
        boolean r10 = false;
    L9:
        r0.setNearbyStatus(i0.b(r2, r10, false, 2, null));
        return;
    L6:
        if (r9.longValue() != 1) goto L8;
        r10 = true;
        goto L9
    }

    public static final /* synthetic */ void i(NearByService r0, Context r1) {
        r0.s(r1);
    }

    private final NewChannelListData l() {
        return (NewChannelListData) this.b.getValue();
    }

    private final void n() {
        if (((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        ((g0) ServiceManagerProxy.getService(g0.class)).ar(new UserInfo.Builder().hide_location(1L).build(), new UserInfo.Builder().hide_location(0L).build(), new c(this));
        return;
    L9:
        if (q() == false) goto L11;
        p();
        return;
    L11:
        s(this.a);
        return;
    L5:
        r1 = false;
        goto L6
    }

    private final void p() {
        l().setNearbyStatus(new i0(false, true));
    }

    private final boolean q() {
        LocationManager r0 = q1.j(g.b);
        if (r0 != null) goto L14;
        return false;
    L14:
    L11:
        th = move-exception;
        m.d("NewSquareNearbyTabView", Log.getStackTraceString(th), new Object[0]);
        return false;
    L6:
        if (r0.isProviderEnabled("gps") == true) goto L9;
        if (r0.isProviderEnabled("network") == true) goto L9;
        return false;
    L9:
        return true;
    }

    private final void s(Context r3) {
        Intent r0 = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        r0.addFlags(268435456);
        if (r3 == null) goto L6;
        r3.startActivity(r0);
        return;
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.location.a
    public void AL() {
        m.l("NewChannelListService.NearByHelper", "checkLocationStatus", new Object[0]);
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(this), 0, r0.a());
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.location.a
    public void bH() {
        if (l().getNearbyStatus().c() == true) goto L9;
        if (l().getNearbyStatus().d() == false) goto L9;
        Activity r0 = this.a;
        com.yy.appbase.permission.helper.a r2 = new d(this);
    L7:
        com.yy.appbase.permission.helper.e.H(r0, r2, true);
        return;
    L9:
        if (l().getNearbyStatus().c() == false) goto L14;
        if (l().getNearbyStatus().d() == false) goto L14;
        com.yy.framework.core.v.r().a(com.yy.appbase.a.E);
        return;
    L14:
        if (l().getNearbyStatus().c() == false) goto L16;
    L18:
        p();
        return;
    L16:
        if (l().getNearbyStatus().d() == true) goto L18;
        r0 = this.a;
        r2 = new e(this);
        goto L7
    }
}
