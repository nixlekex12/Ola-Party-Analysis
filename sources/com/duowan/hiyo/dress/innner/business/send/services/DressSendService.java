package com.duowan.hiyo.dress.innner.business.send.services;

import android.content.Context;
import biz.UserInfo;
import com.duowan.hiyo.dress.base.bean.h;
import com.duowan.hiyo.dress.base.f;
import com.duowan.hiyo.dress.innner.business.send.DressSendViewController;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.duowan.hiyo.dress.innner.service.c;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.m;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.BagItem;
import net.ihago.money.api.dressup.EUri;
import net.ihago.money.api.dressup.GiftNotify;
import net.ihago.money.api.dressup.LatestRecvLog;
import net.ihago.money.api.dressup.MountNotify;
import net.ihago.money.api.dressup.NotifyUserDressing;
import net.ihago.money.api.roomnotify.GetDressUpPopReq;
import net.ihago.money.api.roomnotify.GetDressUpPopRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressSendService implements com.duowan.hiyo.dress.innner.business.send.services.b {

    @NotNull
    private final m a;

    @NotNull
    private final net.ihago.money.api.roomnotify.a b;

    @Nullable
    private DressSendViewController c;

    @NotNull
    private final List<WeakReference<f>> d;

    @Nullable
    private com.yy.hiyo.proto.callback.f<NotifyUserDressing> f;

    @Nullable
    private com.yy.hiyo.proto.callback.f<NotifyUserDressing> g;

    @SourceDebugExtension
    public static final class a implements com.yy.hiyo.proto.callback.f<NotifyUserDressing> {
        final /* synthetic */ DressSendService a;

        a(DressSendService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull NotifyUserDressing r5) {
            Intrinsics.checkNotNullParameter(r5, "notify");
            if (r5.uri != EUri.URI_USER_MOUNT) goto L17;
            Iterator r0 = DressSendService.e(this.a).iterator();
        L6:
            if (r0.hasNext() == false) goto L10;
            f r1 = (f) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L6;
            EUri r2 = r5.uri;
            Intrinsics.checkNotNullExpressionValue(r2, "notify.uri");
            r1.a(r2, r5);
            goto L6
        L10:
            DressSendService r3 = this.a;
            MountNotify r6 = r5.mount_info;
            Intrinsics.checkNotNullExpressionValue(r6, "notify.mount_info");
            DressSendService.f(r3, r6);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.showguide";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((NotifyUserDressing) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.proto.callback.f<NotifyUserDressing> {
        final /* synthetic */ DressSendService a;

        b(DressSendService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull NotifyUserDressing r5) {
            Intrinsics.checkNotNullParameter(r5, "notify");
            if (r5.uri != EUri.URI_DRESS_GIFT) goto L17;
            Iterator r0 = DressSendService.e(this.a).iterator();
        L6:
            if (r0.hasNext() == false) goto L10;
            f r1 = (f) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L6;
            EUri r2 = r5.uri;
            Intrinsics.checkNotNullExpressionValue(r2, "notify.uri");
            r1.a(r2, r5);
            goto L6
        L10:
            DressSendService r3 = this.a;
            GiftNotify r6 = r5.gift_info;
            Intrinsics.checkNotNullExpressionValue(r6, "notify.gift_info");
            DressSendService.h(r3, r6);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.dressup";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((NotifyUserDressing) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public DressSendService(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        p0.a r3 = p0.a;
        Object r4 = net.ihago.money.api.roomnotify.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r4, "T::class.java.newInstance()");
        this.b = (net.ihago.money.api.roomnotify.a) ((l) r4);
        this.d = new ArrayList();
    }

    public static final /* synthetic */ List b(DressSendService r0, List r1, List r2) {
        return r0.n(r1, r2);
    }

    public static final /* synthetic */ DressSendViewController c(DressSendService r0) {
        return r0.c;
    }

    public static final /* synthetic */ m d(DressSendService r0) {
        return r0.a;
    }

    public static final /* synthetic */ List e(DressSendService r0) {
        return r0.d;
    }

    public static final /* synthetic */ void f(DressSendService r0, MountNotify r1) {
        r0.t(r1);
    }

    public static final /* synthetic */ void h(DressSendService r0, GiftNotify r1) {
        r0.u(r1);
    }

    public static final /* synthetic */ void i(DressSendService r0, UserInfo r1, List r2, Function0 r3) {
        r0.x(r1, r2, r3);
    }

    public static final /* synthetic */ void l(DressSendService r0, long r1) {
        r0.z(r1);
    }

    private final void m() {
        if (this.f != null) goto L6;
        this.f = q();
        r.o().B(this.f);
        return;
    }

    private final List<h> n(List<LatestRecvLog> r11, List<CommodityItem> r12) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r13 = r12.iterator();
    L4:
        if (r13.hasNext() == false) goto L26;
        CommodityItem r1 = (CommodityItem) r13.next();
        Iterator<T> r2 = r11.iterator();
    L7:
        if (r2.hasNext() == false) goto L22;
        Object r3 = r2.next();
        LatestRecvLog r4 = (LatestRecvLog) r3;
        Long r5 = r4.item.id;
        long r6 = r1.getIdKey().b();
        if (r5 != null) goto L12;
    L19:
        boolean r7 = false;
    L20:
        if (r7 == false) goto L7;
    L23:
        LatestRecvLog r8 = (LatestRecvLog) r3;
        if (r8 == null) goto L4;
        Long r9 = r8.price;
        Intrinsics.checkNotNullExpressionValue(r9, "log.price");
        r0.add(new h(r9.longValue(), r1));
        goto L4
    L12:
        if (r5.longValue() != r6) goto L19;
        Integer r10 = r4.item.category;
        int r14 = r1.getIdKey().a();
        if (r10 == null) goto L19;
        if (r10.intValue() != r14) goto L19;
        r7 = true;
        goto L20
    L22:
        r3 = null;
        goto L23
    L26:
        return r0;
    }

    private final com.yy.hiyo.proto.callback.f<NotifyUserDressing> p() {
        return new a(this);
    }

    private final com.yy.hiyo.proto.callback.f<NotifyUserDressing> q() {
        return new b(this);
    }

    private final void s() {
        DressSendViewController r0 = this.c;
        if (r0 == null) goto L5;
        r0.l();
    L5:
        this.c = null;
    }

    private final void t(MountNotify r7) {
        List<BagItem> r0 = r7.items;
        Intrinsics.checkNotNullExpressionValue(r0, "mountNotify.items");
        if ((!r0.isEmpty()) == false) goto L6;
        final BagItem r8 = r7.items.get(0);
        Long r2 = r8.item.id;
        Intrinsics.checkNotNullExpressionValue(r2, "data.item.id");
        long r3 = r2.longValue();
        Integer r4 = r8.item.category;
        Intrinsics.checkNotNullExpressionValue(r4, "data.item.category");
        ((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).GM(kotlin.collections.r.e(new c(r3, r4.intValue())), false, new DressSendService$handleMountNotify$1(this, r8), DressSendService$handleMountNotify$2.INSTANCE);
        return;
    }

    private final void u(GiftNotify r11) {
        UserInfo r1 = r11.sender;
        Intrinsics.checkNotNullExpressionValue(r1, "info.sender");
        UserInfo r2 = r11.receiver;
        Intrinsics.checkNotNullExpressionValue(r2, "info.receiver");
        List<LatestRecvLog> r3 = r11.gift_list;
        Intrinsics.checkNotNullExpressionValue(r3, "info.gift_list");
        Long r12 = r11.ts;
        Intrinsics.checkNotNullExpressionValue(r12, "info.ts");
        com.duowan.hiyo.dress.innner.business.send.services.b.a.a(this, r1, r2, r3, true, r12.longValue(), null, 32, null);
    }

    private final void v(List<LatestRecvLog> r8, final Function1<? super List<CommodityItem>, Unit> r9) {
        com.duowan.hiyo.virtualmall.resource.b r0 = (com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class);
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        LatestRecvLog r2 = (LatestRecvLog) r10.next();
        Long r4 = r2.item.id;
        Intrinsics.checkNotNullExpressionValue(r4, "it.item.id");
        long r5 = r4.longValue();
        Integer r3 = r2.item.category;
        Intrinsics.checkNotNullExpressionValue(r3, "it.item.category");
        r1.add(new c(r5, r3.intValue()));
        goto L4
    L6:
        r0.GM(r1, false, new DressSendService$obtainCommodityInfo$1(r9), new DressSendService$obtainCommodityInfo$2(r9));
    }

    private final void x(UserInfo r2, List<h> r3, Function0<Unit> r4) {
        DressSendViewController r0 = this.c;
        if (r0 == null) goto L5;
        r0.u(r2, r3, r4);
    L7:
        ArrayList r5 = new ArrayList(kotlin.collections.r.w(r3, 10));
        Iterator<T> r6 = r3.iterator();
    L9:
        if (r6.hasNext() == false) goto L12;
        r5.add(((h) r6.next()).a());
        goto L9
    L12:
        if ((!r5.isEmpty()) == false) goto L16;
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).nc(r5);
        return;
    L16:
        return;
    L5:
        if (r4 == null) goto L7;
        r4.invoke();
        goto L7
    }

    private final void y() {
        if (this.f == null) goto L6;
        r.o().S(this.f);
        this.f = null;
        return;
    }

    private final void z(long r4) {
        if (r4 > 0) goto L5;
        return;
    L5:
        com.yy.appbase.account.a.a().putLong("key_show_receiver_dress_prop_ts", r4);
    }

    @Override // com.duowan.hiyo.dress.innner.business.send.services.b
    public void B0(long r2, boolean r4, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "actId");
        DressSendViewController r0 = this.c;
        if (r0 == null) goto L5;
        r0.x(r2, r5, r6);
    L5:
        com.duowan.hiyo.dress.innner.business.hiido.e.a.X(r4, ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b());
    }

    @Override // com.duowan.hiyo.dress.innner.business.send.services.b
    public void C1(@NotNull f r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.d.add(new WeakReference(r3));
    }

    @Override // com.duowan.hiyo.dress.innner.business.send.services.b
    public void E1() {
        if (this.g != null) goto L6;
        this.g = p();
        r.o().B(this.g);
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.send.services.b
    public void Kf(@NotNull ShoppingCartData r4, @NotNull Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "shopData");
        Intrinsics.checkNotNullParameter(r5, "onClick");
        if (this.c != null) goto L5;
        com.yy.base.logger.m.d("FTDress.SendService", "showFriendsListDialog: dressSendViewController is null", new Object[0]);
        Context r1 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "env.context");
        this.c = new DressSendViewController(r1);
    L5:
        DressSendViewController r0 = this.c;
        if (r0 == null) goto L9;
        r0.t(r4, r5);
        return;
    }

    public void Ux() {
        y();
        s();
        com.yy.base.logger.m.l("FTDress.SendService", "onGameDestroy clear", new Object[0]);
        kotlin.collections.r.H(this.d, DressSendService$onGameDestroy$1.INSTANCE);
    }

    public void cs() {
        if (this.c != null) goto L5;
        Context r1 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "env.context");
        this.c = new DressSendViewController(r1);
    L5:
        m();
    }

    @Override // com.duowan.hiyo.dress.innner.business.send.services.b
    public boolean o1() {
        DressSendViewController r0 = this.c;
        if (r0 == null) goto L7;
        com.yy.framework.core.ui.dialog.frame.h r1 = r0.m();
        if (r1 == null) goto L7;
        Boolean r2 = Boolean.valueOf(r1.m());
    L9:
        return com.yy.appbase.extension.a.a(r2);
    L7:
        r2 = null;
        goto L9
    }

    @Override // com.duowan.hiyo.dress.innner.business.send.services.b
    public void tE(@NotNull final Function1<? super GetDressUpPopRes, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.b.a(new GetDressUpPopReq()).a().a(new DressSendService$reqDressPop$1(r3)).a(new DressSendService$reqDressPop$2(r3));
    }

    @Override // com.duowan.hiyo.dress.innner.business.send.services.b
    public void vf(@NotNull final UserInfo r12, @NotNull final UserInfo r13, @NotNull final List<LatestRecvLog> r14, final boolean r15, final long r16, @Nullable final Function0<Unit> r18) {
        Intrinsics.checkNotNullParameter(r12, "sender");
        Intrinsics.checkNotNullParameter(r13, "receiver");
        Intrinsics.checkNotNullParameter(r14, "list");
        if (r14.isEmpty() == false) goto L8;
        com.yy.base.logger.m.d("FTDress.SendService", "showReceiveDressDialog onError", new Object[0]);
        if (r18 == null) goto L10;
        r18.invoke();
        return;
    L10:
        return;
    L8:
        v(r14, new DressSendService$dealReceiveDressInfo$1(r18, this, r14, r15, r13, r12, r16));
    }
}
