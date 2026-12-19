package com.yy.hiyo.me.drawer;

import android.text.TextUtils;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.hgrouter.HgRouter;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.x3;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.d2;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.wallet.base.privilege.service.CheckHadService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.anchor.api.broker2.BrokerPush;
import net.ihago.anchor.api.broker2.GetEntranceConfigReq;
import net.ihago.anchor.api.broker2.Uri;
import net.ihago.money.api.usercard.EntranceInfo;
import net.ihago.money.api.usercard.GetEntranceConfigRes;
import net.ihago.money.api.userlevel.GetPersonalCenterInfoReq;
import net.ihago.money.api.userlevel.GetPersonalCenterInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class DrawerEntryHandler implements com.yy.appbase.unifyconfig.e<com.yy.appbase.unifyconfig.config.a> {

    @NotNull
    public static final a l = null;
    private boolean a;

    @Nullable
    private com.yy.hiyo.me.appshare.a b;

    @Nullable
    private n c;

    @NotNull
    private String d;
    private boolean f;
    private long g;

    @NotNull
    private com.yy.hiyo.me.appshare.a.C2082a h;

    @NotNull
    private final b i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final u<d2> k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.proto.callback.f<BrokerPush> {
        final /* synthetic */ DrawerEntryHandler a;

        b(DrawerEntryHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull BrokerPush r3) {
            Intrinsics.checkNotNullParameter(r3, "notify");
            if (r3.uri.getValue() != Uri.kUriEntranceRedPoint.getValue()) goto L8;
            com.yy.base.logger.m.l("DrawerEntryHandler", "kUriEntranceRedPoint", new Object[0]);
            n r4 = DrawerEntryHandler.c(this.a);
            if (r4 == null) goto L9;
            r4.P1(true);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.anchor.api.broker2";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((BrokerPush) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.hiyo.proto.callback.k<GetEntranceConfigRes> {
        final /* synthetic */ DrawerEntryHandler g;

        c(DrawerEntryHandler r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetEntranceConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.d("DrawerEntryHandler", "onResponse error code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetEntranceConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetEntranceConfigRes r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, CrashHianalyticsData.MESSAGE);
            super.w(r8, r9, r11);
            com.yy.base.logger.m.l("DrawerEntryHandler", "onResponse success code: %d, msg: %s", new Object[]{Long.valueOf(r9), r11});
            if (com.yy.hiyo.proto.r.u(r9) == false) goto L15;
            ArrayList r10 = new ArrayList();
            List<EntranceInfo> r12 = r8.infos;
            if (r12 == null) goto L10;
            Iterator<T> r13 = r12.iterator();
        L8:
            if (r13.hasNext() == false) goto L10;
            EntranceInfo r14 = (EntranceInfo) r13.next();
            Integer r0 = r14.card_type;
            Intrinsics.checkNotNullExpressionValue(r0, "it.card_type");
            int r1 = r0.intValue();
            String r2 = r14.name;
            Intrinsics.checkNotNullExpressionValue(r2, "it.name");
            String r3 = r14.right_icon_url;
            Intrinsics.checkNotNullExpressionValue(r3, "it.right_icon_url");
            String r4 = r14.desc;
            Intrinsics.checkNotNullExpressionValue(r4, "it.desc");
            String r5 = r14.jump_url;
            Intrinsics.checkNotNullExpressionValue(r5, "it.jump_url");
            String r6 = r14.left_icon_url;
            Intrinsics.checkNotNullExpressionValue(r6, "it.left_icon_url");
            r10.add(new j(r1, r2, r3, r4, r5, r6));
        L10:
            n r15 = DrawerEntryHandler.c(this.g);
            if (r15 == null) goto L16;
            r15.Pa(r10);
            return;
        L16:
            return;
        }
    }

    public static final class d implements com.yy.appbase.callback.b<List<? extends e2>> {
        final /* synthetic */ DrawerEntryHandler a;
        final /* synthetic */ long b;

        d(DrawerEntryHandler r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends e2> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @NotNull String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable List<e2> r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            n r0 = DrawerEntryHandler.c(this.a);
            if (r0 == null) goto L5;
            r0.O7(r4);
        L5:
            com.yy.base.logger.m.l("DrawerEntryHandler", "reqUserTags onSuccess " + this.b + ", " + r4, new Object[0]);
            if (r5.length != 0) goto L8;
            boolean r6 = true;
        L10:
            if ((!r6) == true) goto L12;
        L14:
            DrawerEntryHandler.d(this.a);
            return;
        L12:
            if (Intrinsics.c(r5[0], Boolean.TRUE) == false) goto L14;
            DrawerEntryHandler.f(this.a, this.b);
            return;
        L8:
            r6 = false;
            goto L10
        }
    }

    public static final class e implements com.yy.appbase.callback.b<com.yy.hiyo.me.appshare.a.C2082a> {
        final /* synthetic */ DrawerEntryHandler a;

        e(DrawerEntryHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.me.appshare.a.C2082a r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @NotNull String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.l("DrawerEntryHandler", "updateEntranceCache onFail errCode =%s", new Object[]{Integer.valueOf(r2)});
        }

        public void a(@Nullable com.yy.hiyo.me.appshare.a.C2082a r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.l("DrawerEntryHandler", "updateEntranceCache success", new Object[0]);
            int r0 = com.yy.appbase.account.a.a().getInt("app_share_version", 0);
            if (r4 == null) goto L5;
            int r1 = r4.d();
        L6:
            if (r0 >= r1) goto L10;
            if (r4 == null) goto L10;
            r4.h(false);
        L10:
            if (r4 == null) goto L13;
            DrawerEntryHandler.g(this.a, r4);
            return;
        L13:
            return;
        L5:
            r1 = 0;
            goto L6
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<net.ihago.anchor.api.broker2.GetEntranceConfigRes> {
        final /* synthetic */ DrawerEntryHandler g;

        f(DrawerEntryHandler r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((net.ihago.anchor.api.broker2.GetEntranceConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            com.yy.base.logger.m.l("DrawerEntryHandler", "requestDataCenter,onError:code=" + r4 + ",msg=" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((net.ihago.anchor.api.broker2.GetEntranceConfigRes) r1, r2, r4);
        }

        public void x(@NotNull net.ihago.anchor.api.broker2.GetEntranceConfigRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, "res");
            com.yy.base.logger.m.l("DrawerEntryHandler", "requestDataCenter,onResponse:code=" + r8 + ",msg=" + r10 + ",url=" + r7.url + ",showRed=" + r7.has_red_point, new Object[0]);
            n r0 = DrawerEntryHandler.c(this.g);
            if (r0 == null) goto L6;
            Boolean r9 = r7.has;
            Intrinsics.checkNotNullExpressionValue(r9, "res.has");
            boolean r1 = r9.booleanValue();
            String r2 = r7.icon;
            Intrinsics.checkNotNullExpressionValue(r2, "res.icon");
            String r3 = r7.title;
            Intrinsics.checkNotNullExpressionValue(r3, "res.title");
            String r4 = r7.url;
            Intrinsics.checkNotNullExpressionValue(r4, "res.url");
            Boolean r11 = r7.has_red_point;
            Intrinsics.checkNotNullExpressionValue(r11, "res.has_red_point");
            r0.P2(r1, r2, r3, r4, r11.booleanValue());
            return;
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<net.ihago.money.api.privilegemall.GetEntranceConfigRes> {
        final /* synthetic */ DrawerEntryHandler g;
        final /* synthetic */ r h;

        g(DrawerEntryHandler r1, r r2) {
            this.g = r1;
            this.h = r2;
            super("DrawerEntryHandler");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((net.ihago.money.api.privilegemall.GetEntranceConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((net.ihago.money.api.privilegemall.GetEntranceConfigRes) r1, r2, r4);
        }

        public void x(@NotNull net.ihago.money.api.privilegemall.GetEntranceConfigRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            Boolean r5 = r3.has;
            Intrinsics.checkNotNullExpressionValue(r5, "message.has");
            boolean r7 = r5.booleanValue();
            String r8 = r3.icon_url;
            Intrinsics.checkNotNullExpressionValue(r8, "message.icon_url");
            String r0 = r3.title;
            Intrinsics.checkNotNullExpressionValue(r0, "message.title");
            String r9 = r3.jump_url;
            Intrinsics.checkNotNullExpressionValue(r9, "message.jump_url");
            r r10 = new r(r7, r8, r0, r9);
            DrawerEntryHandler.e(this.g, true);
            r r11 = this.h;
            if (r11 != null) goto L5;
        L8:
            DrawerEntryHandler.h(this.g, r10);
            n r12 = DrawerEntryHandler.c(this.g);
            if (r12 == null) goto L13;
            r12.N2(r10);
            return;
        L13:
            return;
        L5:
            if (Intrinsics.c(r11, r10) == false) goto L8;
            com.yy.base.logger.m.l("DrawerEntryHandler", "requestPrivilegeMall same config", new Object[0]);
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<GetPersonalCenterInfoRes> {
        final /* synthetic */ DrawerEntryHandler g;

        h(DrawerEntryHandler r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPersonalCenterInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.l("DrawerEntryHandler", "fetchLevelInfo error: " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPersonalCenterInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetPersonalCenterInfoRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("DrawerEntryHandler", "fetchLevelInfo success: " + r2, new Object[0]);
            n r4 = DrawerEntryHandler.c(this.g);
            if (r4 == null) goto L6;
            r4.w7(r2);
            return;
        }
    }

    static {
        l = new a(null);
    }

    public DrawerEntryHandler() {
        this.d = "1";
        b r0 = new b(this);
        this.i = r0;
        this.j = kotlin.k.b(new DrawerEntryHandler$shareGift$2(this));
        com.yy.hiyo.me.appshare.a.C2082a r1 = new com.yy.hiyo.me.appshare.a.C2082a(false, false, 0, 0, 0, 31, null);
        this.h = r1;
        r1.i(com.yy.appbase.account.a.a().getBoolean("entrance_open", false));
        this.h.h(com.yy.appbase.account.a.a().getBoolean("red_point", true));
        this.h.f(com.yy.appbase.account.a.a().getLong("incr_diamond", 0));
        this.h.g(com.yy.appbase.account.a.a().getLong("diamond_amount", 0));
        com.yy.hiyo.proto.r.o().B(r0);
        this.k = new com.yy.hiyo.me.drawer.d(this);
    }

    private final void A() {
        long r1 = com.yy.appbase.account.b.n();
        if (this.g != r1) goto L5;
    L13:
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L23;
        com.yy.hiyo.channel.base.service.l r0 = (com.yy.hiyo.channel.base.service.l) r2.U(com.yy.hiyo.channel.base.service.l.class);
        if (r0 == null) goto L24;
        t<d2> r3 = r0.Ww();
        if (r3 == null) goto L25;
        r3.o(this.k);
        return;
    L25:
        return;
    L24:
        return;
    L23:
        return;
    L5:
        if (r1 <= 0) goto L13;
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L21;
        com.yy.hiyo.channel.base.service.l r5 = (com.yy.hiyo.channel.base.service.l) r4.U(com.yy.hiyo.channel.base.service.l.class);
        if (r5 == null) goto L22;
        r5.Zy(r1, UserTagLocation.LOCATION_USER_CENTER.getLocation(), new d(this, r1));
        return;
    L22:
        return;
    }

    private final void B() {
        if (this.a == false) goto L5;
        return;
    L5:
        this.a = true;
        o().d(new e(this));
    }

    private final void C() {
        if (com.yy.appbase.account.b.r() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("DrawerEntryHandler", "requestDataCenter", new Object[0]);
        GetEntranceConfigReq r0 = new GetEntranceConfigReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new f(this));
    }

    private final void D(r r4) {
        net.ihago.money.api.privilegemall.GetEntranceConfigReq r0 = new net.ihago.money.api.privilegemall.GetEntranceConfigReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new g(this, r4));
    }

    private final void E() {
        com.yy.hiyo.me.appshare.a.C2082a r10 = new com.yy.hiyo.me.appshare.a.C2082a(false, false, 0, 0, 0, 31, null);
        this.h = r10;
        r10.i(com.yy.appbase.account.a.a().getBoolean("entrance_open", false));
        this.h.h(com.yy.appbase.account.a.a().getBoolean("red_point", true));
        this.h.f(com.yy.appbase.account.a.a().getLong("incr_diamond", 0));
        this.h.g(com.yy.appbase.account.a.a().getLong("diamond_amount", 0));
        this.a = false;
        H();
    }

    private final void H() {
        if (com.yy.appbase.account.b.r() == false) goto L6;
        return;
    L6:
        if (this.h.a() <= 0) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append('+');
        r0.append(this.h.a());
        String r1 = r0.toString();
        String r2 = "2";
    L8:
        this.d = r2;
    L13:
        n r3 = this.c;
        if (r3 == null) goto L17;
        r3.c7(r1, this.h.c());
    L17:
        if (this.h.c() == false) goto L20;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "earn_diamond_show").p("earn_diamond_status", this.d));
        return;
    L20:
        return;
    L10:
        if (this.h.e() == true) goto L12;
        r1 = x0.k(R.string.tips_drawer_new);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_drawer_new)");
        r2 = "3";
        goto L8
    L12:
        r1 = "";
        goto L13
    }

    private final void I(com.yy.hiyo.me.appshare.a.C2082a r5) {
        this.h = r5;
        com.yy.appbase.account.a.a().putBoolean("red_point", r5.e());
        com.yy.appbase.account.a.a().putLong("incr_diamond", r5.a());
        com.yy.appbase.account.a.a().putInt("app_share_version", r5.d());
        com.yy.appbase.account.a.a().putBoolean("entrance_open", r5.c());
        com.yy.appbase.account.a.a().putLong("diamond_amount", r5.b());
        H();
    }

    private final void J() {
        GetPersonalCenterInfoReq r0 = new GetPersonalCenterInfoReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new h(this));
    }

    private final void K(r r5) {
        long r0 = com.yy.appbase.account.b.n();
        if (r5.d() == false) goto L6;
        d1.u("key_privilege_mall_had" + r0, true);
        d1.y("key_privilege_mall_icon" + r0, r5.b());
        d1.y("key_privilege_mall_text" + r0, r5.c());
        d1.y("key_privilege_mall_url" + r0, r5.a());
        return;
    }

    private static final void L(DrawerEntryHandler r0, d2 r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.A();
    }

    public static /* synthetic */ void a(DrawerEntryHandler r0, d2 r1) {
        L(r0, r1);
    }

    public static /* synthetic */ void b(DrawerEntryHandler r0, Boolean r1) {
        j(r0, r1);
    }

    public static final /* synthetic */ n c(DrawerEntryHandler r0) {
        return r0.c;
    }

    public static final /* synthetic */ void d(DrawerEntryHandler r0) {
        r0.y();
    }

    public static final /* synthetic */ void e(DrawerEntryHandler r0, boolean r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void f(DrawerEntryHandler r0, long r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void g(DrawerEntryHandler r0, com.yy.hiyo.me.appshare.a.C2082a r1) {
        r0.I(r1);
    }

    public static final /* synthetic */ void h(DrawerEntryHandler r0, r r1) {
        r0.K(r1);
    }

    private final void i() {
        com.yy.hiyo.wallet.base.g r0 = (com.yy.hiyo.wallet.base.g) HgRouter.g(com.yy.hiyo.wallet.base.g.class);
        if (r0 == null) goto L6;
        r0.UD(new com.yy.hiyo.me.drawer.c(this));
        return;
    }

    private static final void j(DrawerEntryHandler r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        n r3 = r1.c;
        if (r3 == null) goto L9;
        if (r2 != null) goto L6;
        boolean r4 = false;
    L7:
        r3.P6(r4);
        return;
    L6:
        r4 = r2.booleanValue();
        goto L7
    }

    private final void k(BssCode r6) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(r6);
        Object[] r1 = new Object[2];
        if (r0 != null) goto L5;
        boolean r4 = true;
    L6:
        r1[0] = Boolean.valueOf(r4);
        r1[1] = r6;
        com.yy.base.logger.m.l("DrawerEntryHandler", "checkDrawerEntrance config == null: %b, baseCode = %s", r1);
        if ((r0 instanceof x3) == false) goto L10;
        t((x3) r0);
        return;
    L10:
        n r7 = this.c;
        if (r7 == null) goto L14;
        r7.J2(!x3.a(q()));
        return;
    L14:
        return;
    L5:
        r4 = false;
        goto L6
    }

    private final void l() {
        UnifyConfig r0 = UnifyConfig.INSTANCE;
        BssCode r1 = BssCode.FEEDBACK_ENTRY_SWITCH;
        r0.registerListener(r1, this);
        k(r1);
    }

    private final void m() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L9;
        com.yy.hiyo.wallet.base.p r1 = (com.yy.hiyo.wallet.base.p) r0.U(com.yy.hiyo.wallet.base.p.class);
        if (r1 == null) goto L9;
        CheckHadService r2 = (CheckHadService) r1.U(CheckHadService.class);
        if (r2 == null) goto L9;
        Boolean r3 = r2.e(com.yy.appbase.account.b.n(), false);
    L11:
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L16;
        n r4 = this.c;
        if (r4 == null) goto L17;
        r4.Aa();
        return;
    L17:
        return;
    L16:
        return;
    L9:
        r3 = null;
        goto L11
    }

    private final void n() {
        if (this.f == false) goto L5;
        return;
    L5:
        long r0 = com.yy.appbase.account.b.n();
        if (r0 > 0) goto L9;
        com.yy.base.logger.m.d("DrawerEntryHandler", "checkPrivilegeMall uid: %d", new Object[]{Long.valueOf(r0)});
        return;
    L9:
        r r1 = null;
        if (d1.e("key_privilege_mall_had") == false) goto L14;
        r1 = p();
        n r2 = this.c;
        if (r2 == null) goto L14;
        r2.N2(r1);
    L14:
        D(r1);
    }

    private final com.yy.hiyo.me.appshare.a o() {
        if (this.b != null) goto L5;
        this.b = new com.yy.hiyo.me.appshare.a();
    L5:
        com.yy.hiyo.me.appshare.a r0 = this.b;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.me.appshare.AppShareDataModel");
        return r0;
    }

    private final r p() {
        long r0 = com.yy.appbase.account.b.n();
        boolean r2 = d1.g("key_privilege_mall_had" + r0, false);
        String r3 = d1.p("key_privilege_mall_icon" + r0, "");
        String r5 = d1.p("key_privilege_mall_text" + r0, "");
        String r1 = d1.p("key_privilege_mall_url" + r0, "");
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullExpressionValue(r5, "text");
        Intrinsics.checkNotNullExpressionValue(r1, "jumpUri");
        return new r(r2, r3, r5, r1);
    }

    private final String q() {
        String r0 = com.yy.appbase.account.b.v();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        r0 = d1.p("23432fhuhfi2u327382h3h3r4t5y6u7a", "");
    L5:
        Intrinsics.checkNotNullExpressionValue(r0, "code");
        return r0;
    }

    private final ShareGiftModel s() {
        return (ShareGiftModel) this.j.getValue();
    }

    private final void t(x3 r3) {
        n r0 = this.c;
        if (r0 == null) goto L6;
        r0.J2(!r3.b(q()));
        return;
    }

    private final void y() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.service.l r1 = (com.yy.hiyo.channel.base.service.l) r0.U(com.yy.hiyo.channel.base.service.l.class);
        if (r1 == null) goto L11;
        t<d2> r2 = r1.Ww();
        if (r2 == null) goto L12;
        r2.k(this.k);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void z() {
        net.ihago.money.api.usercard.GetEntranceConfigReq r0 = new net.ihago.money.api.usercard.GetEntranceConfigReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new c(this));
    }

    public final void F(@Nullable n r1) {
        this.c = r1;
    }

    public final void G() {
        s().r();
    }

    @Override // com.yy.appbase.unifyconfig.e
    public void le(@Nullable com.yy.appbase.unifyconfig.config.a r4) {
        boolean r0 = true;
        Object[] r1 = new Object[1];
        if (r4 == null) goto L6;
        r0 = false;
    L6:
        r1[0] = Boolean.valueOf(r0);
        com.yy.base.logger.m.l("DrawerEntryHandler", "checkDrawerEntrance onUpdateConfig config == null: %b", r1);
        if ((r4 instanceof x3) == false) goto L10;
        t((x3) r4);
        return;
    }

    @NotNull
    public final String r() {
        return this.d;
    }

    public final void u() {
        this.d = "1";
        this.h.h(true);
        this.h.f(0);
        com.yy.appbase.account.a.a().putBoolean("red_point", this.h.e());
        com.yy.appbase.account.a.a().putLong("incr_diamond", this.h.a());
        this.a = false;
        H();
    }

    public final void v() {
        s().m();
        E();
    }

    public final void w() {
        s().j();
        A();
        z();
        H();
        B();
        l();
        m();
        i();
        n();
        J();
        C();
    }

    public final void x(@NotNull j r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "entranceInfo");
        if (r3 != 1) goto L5;
        s().k(r2);
        return;
    L5:
        s().l(r2);
    }
}
