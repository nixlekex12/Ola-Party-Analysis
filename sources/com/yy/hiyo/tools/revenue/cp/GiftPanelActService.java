package com.yy.hiyo.tools.revenue.cp;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.t6;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.gift.GiftMenuData;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.interact.GetFlyQuickEntryInfoReq;
import net.ihago.money.api.interact.GetFlyQuickEntryInfoRes;
import net.ihago.money.api.interact.GetQuickEntryInfoReq;
import net.ihago.money.api.interact.GetQuickEntryInfoRes;
import net.ihago.money.api.interact.HoldSeatReq;
import net.ihago.money.api.interact.HoldSeatRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftPanelActService implements com.yy.hiyo.channel.gift.b, com.yy.hiyo.wallet.base.revenue.gift.e.a {

    @NotNull
    public static final a h = null;

    @NotNull
    private String a;
    private int b;
    private boolean c;

    @NotNull
    private final GiftMenuData d;

    @NotNull
    private final j f;

    @Nullable
    private List<Long> g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftItemInfo>> {
        final /* synthetic */ com.yy.base.callback.a<PackageGiftInfo> a;
        final /* synthetic */ GiftPanelActService b;

        b(com.yy.base.callback.a<PackageGiftInfo> r1, GiftPanelActService r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r12) {
            PackageGiftInfo r0 = null;
            if (r12 == null) goto L23;
            GiftPanelActService r3 = this.b;
            com.yy.base.callback.a<PackageGiftInfo> r4 = this.a;
            Iterator<T> r13 = r12.iterator();
        L6:
            if (r13.hasNext() == false) goto L23;
            GiftItemInfo r5 = (GiftItemInfo) r13.next();
            if (com.yy.hiyo.wallet.base.revenue.gift.c.o(r5) <= 0) goto L6;
            k r14 = (k) ServiceManagerProxy.getService(k.class);
            if (r14 == null) goto L16;
            com.yy.hiyo.wallet.base.revenue.prop.e r15 = r14.qm(GiftPanelActService.b(r3));
            if (r15 == null) goto L16;
            com.yy.hiyo.wallet.base.revenue.gift.e r16 = r15.I();
            if (r16 == null) goto L16;
            r0 = r16.e(r5.getPropsId());
        L16:
            if (r0 == null) goto L19;
            r0.setGiftItemInfo(r5);
        L19:
            if (r4 == null) goto L21;
            r4.onResponse(r0);
        L21:
            m.l("CpGiftService", "getGiftCountByCache " + r5.getPropsId(), new Object[0]);
            return;
        L23:
            m.l("CpGiftService", "getGiftCountByCache return null", new Object[0]);
            com.yy.base.callback.a<PackageGiftInfo> r17 = this.a;
            if (r17 == null) goto L30;
            r17.onResponse(null);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            m.l("CpGiftService", "getGiftCountByCache onFailed code " + r2, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.hiyo.proto.callback.d<GetFlyQuickEntryInfoRes> {
        final /* synthetic */ GiftPanelActService d;

        c(GiftPanelActService r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetFlyQuickEntryInfoRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetFlyQuickEntryInfoRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.l(r6, r7, r9);
            StringBuilder r0 = new StringBuilder();
            r0.append("getGiftMenuList code ");
            r0.append(r7);
            r0.append(" msgTip ");
            r0.append(r9);
            r0.append(" gift_ids ");
            List<Long> r10 = r6.gift_ids;
            if (r10 == null) goto L5;
            Integer r11 = Integer.valueOf(r10.size());
        L6:
            r0.append(r11);
            r0.append("  open ");
            r0.append(r6.open);
            m.l("CpGiftService", r0.toString(), new Object[0]);
            if (r.u(r7) == false) goto L37;
            ArrayList r8 = new ArrayList();
            Boolean r12 = r6.open;
            Intrinsics.checkNotNullExpressionValue(r12, "message.open");
            if (r12.booleanValue() == false) goto L24;
            List<Long> r13 = r6.gift_ids;
            if (r13 == null) goto L24;
            GiftPanelActService r1 = this.d;
            Iterator<T> r14 = r13.iterator();
        L14:
            if (r14.hasNext() == false) goto L24;
            Long r2 = (Long) r14.next();
            k r3 = (k) ServiceManagerProxy.getService(k.class);
            if (r3 == null) goto L14;
            com.yy.hiyo.wallet.base.revenue.prop.e r4 = r3.qm(GiftPanelActService.b(r1));
            if (r4 == null) goto L14;
            com.yy.hiyo.wallet.base.revenue.gift.e r5 = r4.I();
            if (r5 == null) goto L14;
            PackageGiftInfo r15 = r5.e((int) r2.longValue());
            if (r15 == null) goto L14;
            r8.add(r15);
        L24:
            GiftMenuData r16 = GiftPanelActService.e(this.d);
            Boolean r17 = r6.open;
            Intrinsics.checkNotNullExpressionValue(r17, "message.open");
            r16.setSwitch(r17.booleanValue());
            GiftPanelActService.e(this.d).setGiftList(r8);
            return;
        L37:
            return;
        L5:
            r11 = null;
            goto L6
        }
    }

    public static final class d implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ com.yy.base.callback.a<PackageGiftInfo> a;
        final /* synthetic */ GiftPanelActService b;
        final /* synthetic */ int c;

        d(com.yy.base.callback.a<PackageGiftInfo> r1, GiftPanelActService r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable GiftItemInfo r4) {
            m.l("CpGiftService", "getGiftInfo: %s", new Object[]{r4});
            PackageGiftInfo r0 = null;
            if (r4 != null) goto L8;
            com.yy.base.callback.a<PackageGiftInfo> r5 = this.a;
            if (r5 == null) goto L22;
            r5.onResponse(null);
            return;
        L22:
            return;
        L8:
            k r1 = (k) ServiceManagerProxy.getService(k.class);
            if (r1 == null) goto L15;
            com.yy.hiyo.wallet.base.revenue.prop.e r2 = r1.qm(GiftPanelActService.b(this.b));
            if (r2 == null) goto L15;
            com.yy.hiyo.wallet.base.revenue.gift.e r3 = r2.I();
            if (r3 == null) goto L15;
            r0 = r3.e(this.c);
        L15:
            if (r0 == null) goto L18;
            r0.setGiftItemInfo(r4);
        L18:
            com.yy.base.callback.a<PackageGiftInfo> r6 = this.a;
            if (r6 == null) goto L23;
            r6.onResponse(r0);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
            com.yy.base.callback.a<PackageGiftInfo> r3 = this.a;
            if (r3 == null) goto L6;
            r3.onResponse(null);
            return;
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<GetQuickEntryInfoRes> {
        final /* synthetic */ GiftPanelActService d;
        final /* synthetic */ com.yy.appbase.callback.b<GetQuickEntryInfoRes> f;

        e(GiftPanelActService r1, com.yy.appbase.callback.b<GetQuickEntryInfoRes> r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetQuickEntryInfoRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetQuickEntryInfoRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            StringBuilder r8 = new StringBuilder();
            r8.append("getQuickGiftEntry onResponse code ");
            r8.append(r5);
            r8.append(", ab_test_flag: ");
            r8.append(r4.ab_test_flag);
            r8.append(" message.gift_ids ");
            List<Long> r0 = r4.gift_ids;
            if (r0 == null) goto L5;
            Integer r1 = Integer.valueOf(r0.size());
        L6:
            r8.append(r1);
            m.l("CpGiftService", r8.toString(), new Object[0]);
            if (r.u(r5) == false) goto L17;
            GiftPanelActService r6 = this.d;
            Boolean r9 = r4.ab_test_flag;
            Intrinsics.checkNotNullExpressionValue(r9, "message.ab_test_flag");
            GiftPanelActService.f(r6, r9.booleanValue());
            List r10 = GiftPanelActService.d(this.d);
            if (r10 == null) goto L11;
            r10.clear();
        L11:
            List r11 = GiftPanelActService.d(this.d);
            if (r11 == null) goto L14;
            List<Long> r12 = r4.gift_ids;
            Intrinsics.checkNotNullExpressionValue(r12, "message.gift_ids");
            r11.addAll(r12);
        L14:
            com.yy.appbase.callback.b<GetQuickEntryInfoRes> r13 = this.f;
            if (r13 == null) goto L21;
            r13.O1(r4, new Object[0]);
            return;
        L21:
            return;
        L17:
            com.yy.appbase.callback.b<GetQuickEntryInfoRes> r14 = this.f;
            if (r14 == null) goto L23;
            r14.W8((int) r5, "", new Object[0]);
            return;
        L23:
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class f implements com.yy.appbase.callback.b<GetQuickEntryInfoRes> {
        final /* synthetic */ GiftPanelActService a;
        final /* synthetic */ com.yy.base.callback.a<PackageGiftInfo> b;

        f(GiftPanelActService r1, com.yy.base.callback.a<PackageGiftInfo> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetQuickEntryInfoRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.callback.a<PackageGiftInfo> r4 = this.b;
            if (r4 == null) goto L5;
            r4.onResponse(null);
        L5:
            m.l("CpGiftService", "getKtvQuickGiftInfo return null", new Object[0]);
        }

        public void a(@Nullable GetQuickEntryInfoRes r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            GiftPanelActService.c(this.a, this.b);
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.d<HoldSeatRes> {
        final /* synthetic */ GiftPanelActService d;

        g(GiftPanelActService r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(HoldSeatRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull HoldSeatRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            m.l("CpGiftService", "reportLongClick code " + r4 + " stop " + r3.stop, new Object[0]);
            if (r.u(r4) == false) goto L6;
            GiftPanelActService.e(this.d).setReportLongClick(!r3.stop.booleanValue());
            return;
        }
    }

    static {
        h = new a(null);
    }

    public GiftPanelActService() {
        this.a = "";
        this.b = -1;
        this.d = new GiftMenuData();
        this.f = kotlin.k.b(GiftPanelActService$giftProgressInfo$2.INSTANCE);
    }

    public static final /* synthetic */ String b(GiftPanelActService r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c(GiftPanelActService r0, com.yy.base.callback.a r1) {
        r0.h(r1);
    }

    private final void clear() {
        m.l("CpGiftService", "clear " + this.a, new Object[0]);
        this.a = "";
        this.d.reset();
        n().b();
        this.c = false;
        List<Long> r0 = this.g;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        this.g = null;
    }

    public static final /* synthetic */ List d(GiftPanelActService r0) {
        return r0.g;
    }

    public static final /* synthetic */ GiftMenuData e(GiftPanelActService r0) {
        return r0.d;
    }

    public static final /* synthetic */ void f(GiftPanelActService r0, boolean r1) {
        r0.c = r1;
    }

    private final void h(com.yy.base.callback.a<PackageGiftInfo> r2) {
        if (dz() == false) goto L5;
        i(r2);
        return;
    L5:
        p(r2);
    }

    private final void i(com.yy.base.callback.a<PackageGiftInfo> r9) {
        List<Long> r1 = this.g;
        boolean r2 = false;
        if (r1 == null) goto L25;
        Iterator<T> r3 = r1.iterator();
    L6:
        if (r3.hasNext() == false) goto L25;
        long r4 = ((Number) r3.next()).longValue();
        k r6 = (k) ServiceManagerProxy.getService(k.class);
        if (r6 == null) goto L14;
        com.yy.hiyo.wallet.base.revenue.prop.e r7 = r6.qm(this.a);
        if (r7 == null) goto L14;
        com.yy.hiyo.wallet.base.revenue.gift.e r8 = r7.I();
        if (r8 == null) goto L14;
        PackageGiftInfo r5 = r8.e((int) r4);
    L15:
        if (r5 == null) goto L17;
        GiftItemInfo r10 = r5.getGiftItemInfo();
    L18:
        if (r10 == null) goto L6;
        if (r5.getCount() <= 0) goto L6;
        if (r9 == null) goto L23;
        r9.onResponse(r5);
    L23:
        m.l("CpGiftService", "getGiftCountByCache " + r5.getPropId(), new Object[0]);
        return;
    L17:
        r10 = null;
    L14:
        r5 = null;
    L25:
        List<Long> r11 = this.g;
        if (r11 == null) goto L31;
        ArrayList r12 = new ArrayList(kotlin.collections.r.w(r11, 10));
        Iterator<T> r13 = r11.iterator();
    L29:
        if (r13.hasNext() == false) goto L32;
        r12.add(Integer.valueOf((int) ((Number) r13.next()).longValue()));
    L32:
        if (r12 != null) goto L34;
    L35:
        r2 = true;
    L36:
        if (r2 == false) goto L40;
        if (r9 == null) goto L49;
        r9.onResponse(null);
        return;
    L49:
        return;
    L40:
        ((k) ServiceManagerProxy.getService(k.class)).PF(r12, new b(r9, this));
        return;
    L34:
        if (r12.isEmpty() == false) goto L36;
    L31:
        r12 = null;
        goto L32
    }

    private final void l() {
        GetFlyQuickEntryInfoReq r0 = new GetFlyQuickEntryInfoReq.Builder().build();
        r.o().I(this.a, r0, new c(this));
    }

    private final com.yy.hiyo.channel.gift.a n() {
        return (com.yy.hiyo.channel.gift.a) this.f.getValue();
    }

    private final void p(com.yy.base.callback.a<PackageGiftInfo> r5) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.KTV_GIFT_CONFIG);
        if ((r0 instanceof t6) == false) goto L14;
        t6 r1 = (t6) r0;
        if (r1.a() == null) goto L11;
        t6.a r2 = r1.a();
        Intrinsics.e(r2);
        if (r2.b() == false) goto L11;
        t6.a r3 = r1.a();
        Intrinsics.e(r3);
        if ((!r3.a().isEmpty()) == false) goto L11;
        t6.a r4 = r1.a();
        Intrinsics.e(r4);
        int r6 = r4.a().get(0).a();
        ((k) ServiceManagerProxy.getService(k.class)).qM(GiftChannel.KTV_ROOM_USED_CHANNEL.getChannel(), r6, new d(r5, this, r6));
        return;
    L11:
        if (r5 == null) goto L16;
        r5.onResponse(null);
        return;
    L16:
        return;
    }

    private final void q(com.yy.appbase.callback.b<GetQuickEntryInfoRes> r5) {
        if (this.g != null) goto L5;
        this.g = new ArrayList();
    L5:
        GetQuickEntryInfoReq r0 = new GetQuickEntryInfoReq.Builder().build();
        r.o().I(this.a, r0, new e(this, r5));
    }

    @Override // com.yy.hiyo.channel.gift.b
    public void Cx() {
        HoldSeatReq r0 = new HoldSeatReq.Builder().build();
        r.o().I(this.a, r0, new g(this));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.e.a
    public void Qd() {
        l();
    }

    @Override // com.yy.hiyo.channel.gift.b
    public void TC(@Nullable com.yy.base.callback.a<PackageGiftInfo> r2) {
        if (this.g != null) goto L5;
        q(new f(this, r2));
        return;
    L5:
        h(r2);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.e.a
    public void be() {
    }

    @Override // com.yy.hiyo.channel.gift.b
    @NotNull
    public com.yy.hiyo.channel.gift.a dt() {
        return n();
    }

    @Override // com.yy.hiyo.channel.gift.b
    public boolean dz() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.gift.b
    @NotNull
    public GiftMenuData h4() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.gift.b
    public void m2(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        m.l("CpGiftService", "destroyService " + r4, new Object[0]);
        if (Intrinsics.c(r4, this.a) == false) goto L5;
        clear();
    L5:
        k r0 = (k) ServiceManagerProxy.getService(k.class);
        if (r0 == null) goto L13;
        com.yy.hiyo.wallet.base.revenue.prop.e r5 = r0.qm(r4);
        if (r5 == null) goto L14;
        com.yy.hiyo.wallet.base.revenue.gift.e r6 = r5.I();
        if (r6 == null) goto L15;
        r6.b(this);
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.channel.gift.b
    public void yC(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        m.l("CpGiftService", "initService " + r4 + " pluginMode " + r5, new Object[0]);
        clear();
        this.a = r4;
        this.b = r5;
        k r6 = (k) ServiceManagerProxy.getService(k.class);
        if (r6 == null) goto L10;
        com.yy.hiyo.wallet.base.revenue.prop.e r7 = r6.qm(r4);
        if (r7 == null) goto L11;
        com.yy.hiyo.wallet.base.revenue.gift.e r8 = r7.I();
        if (r8 == null) goto L12;
        r8.c(this);
        return;
    L12:
        return;
    L11:
        return;
    }
}
