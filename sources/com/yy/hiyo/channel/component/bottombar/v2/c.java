package com.yy.hiyo.channel.component.bottombar.v2;

import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelBottomActBean;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.BubbleNotify;
import net.ihago.money.api.appconfigcenter.ExtraType;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGift;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGiftAndBubble;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerShake;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends com.yy.hiyo.channel.service.a implements com.yy.hiyo.channel.base.service.f {

    @Nullable
    private List<? extends ActivityAction> d;
    private long f;

    @NotNull
    private final String g;
    private boolean h;

    @NotNull
    private final ChannelBottomActBean i;

    @NotNull
    private final a j;

    @SourceDebugExtension
    public static final class a implements com.yy.hiyo.wallet.base.e.b {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.e.c
        public /* synthetic */ String a() {
            return com.yy.hiyo.wallet.base.f.a(this);
        }

        @Override // com.yy.hiyo.wallet.base.e.b
        public void b(@Nullable BubbleNotify r2) {
            c.Zh(this.a).setBubble(r2);
        }

        @Override // com.yy.hiyo.wallet.base.e.b
        public void c(boolean r4) {
            if (r4 == false) goto L13;
            List r1 = c.ci(this.a);
            if (r1 != null) goto L7;
        L10:
            boolean r2 = true;
        L11:
            if (r2 == true) goto L13;
            c.Zh(this.a).setVisible(1);
        L14:
            c r0 = this.a;
            c.Wh(r0, r4, c.ci(r0));
            return;
        L7:
            if (r1.isEmpty() == true) goto L10;
            r2 = false;
        L13:
            c.Zh(this.a).setVisible(0);
            goto L14
        }

        @Override // com.yy.hiyo.wallet.base.e.b
        @Nullable
        public RoomDynamicBannerGiftAndBubble d() {
            if (c.bi(this.a) == false) goto L5;
            c.fi(this.a, true);
            return null;
        L5:
            c.fi(this.a, true);
            return c.Zh(this.a).getFloatGiftAndBubbleData();
        }

        @Override // com.yy.hiyo.wallet.base.e.b
        public void e(@Nullable RoomDynamicBannerShake r2) {
            c.Zh(this.a).setShake(r2);
        }

        @Override // com.yy.hiyo.wallet.base.e.b
        public void f(@Nullable RoomDynamicBannerGiftAndBubble r3) {
            c.fi(this.a, false);
            c.Zh(this.a).setFloatGiftAndBubbleData(r3);
        }

        @Override // com.yy.hiyo.wallet.base.e.b
        public void g(@Nullable RoomDynamicBannerGift r2) {
            c.Zh(this.a).setFloatAnim(r2);
        }

        @Override // com.yy.hiyo.wallet.base.e.c
        @Nullable
        public com.yy.hiyo.wallet.base.action.c h(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "roomId");
            return this.a.ki();
        }

        @Override // com.yy.hiyo.wallet.base.e.b
        public void refreshData() {
            this.a.u1();
        }
    }

    public c(@NotNull com.yy.hiyo.channel.base.service.j r3) {
        Intrinsics.checkNotNullParameter(r3, "iChannel");
        super(r3);
        this.f = -1;
        this.g = "net.ihago.money.api.noblecard";
        this.i = new ChannelBottomActBean();
        this.j = new a(this);
    }

    public static /* synthetic */ void Nh(c r0, ActivityActionList r1) {
        si(r0, r1);
    }

    public static /* synthetic */ void Th(c r0, ActivityActionList r1) {
        hi(r0, r1);
    }

    public static final /* synthetic */ void Wh(c r0, boolean r1, List r2) {
        r0.gi(r1, r2);
    }

    public static final /* synthetic */ ChannelBottomActBean Zh(c r0) {
        return r0.i;
    }

    public static final /* synthetic */ boolean bi(c r0) {
        return r0.h;
    }

    public static final /* synthetic */ List ci(c r0) {
        return r0.d;
    }

    public static final /* synthetic */ void fi(c r0, boolean r1) {
        r0.h = r1;
    }

    private final void gi(boolean r7, List<? extends ActivityAction> r8) {
        Integer r0 = null;
        boolean r1 = false;
        if (r8 == null) goto L15;
        Iterator<T> r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L13;
        Object r3 = r9.next();
        if (((ActivityAction) r3).activityType != ActivityAction.ActivityType.ORDER_BOX.type) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == false) goto L6;
    L14:
        ActivityAction r5 = (ActivityAction) r3;
    L16:
        boolean r10 = !r7;
        String r11 = "";
        if (r10 == true) goto L31;
        if (r5 != null) goto L20;
    L22:
        boolean r6 = false;
    L23:
        if (r6 == false) goto L31;
        Map<String, String> r12 = r5.actExtraInfos;
        if (r12 == null) goto L27;
        String r13 = r12.get("box_content");
    L28:
        if (r13 == null) goto L31;
        r11 = r13;
        goto L31
    L27:
        r13 = null;
        goto L28
    L20:
        if (r5.activityType != ActivityAction.ActivityType.ORDER_BOX.type) goto L22;
        r6 = true;
    L31:
        this.i.setBoxToken(r11);
        ChannelBottomActBean r14 = this.i;
        if (r10 == false) goto L34;
    L42:
        r1 = true;
    L43:
        r14.setCloseBox(r1);
        return;
    L34:
        if (r11.length() != 0) goto L36;
        boolean r15 = true;
    L37:
        if (r15 == true) goto L42;
        if (r5 == null) goto L41;
        r0 = Integer.valueOf(r5.countdownRemainSeconds);
    L41:
        if (CommonExtensionsKt.o(r0) > 0) goto L43;
    L36:
        r15 = false;
        goto L37
    L10:
        r4 = false;
        goto L11
    L13:
        r3 = null;
        goto L14
    L15:
        r5 = null;
        goto L16
    }

    private static final void hi(c r6, ActivityActionList r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        ActivityAction r0 = null;
        Object r1 = null;
        boolean r2 = false;
        if (r7 != null) goto L5;
    L36:
        r6.i.setVisible(0);
        r6.i.getList().clear();
        r6.gi(false, null);
        return;
    L5:
        if (com.yy.base.utils.r.f(r7.list) == true) goto L36;
        List<ActivityAction> r8 = r7.list;
        r6.d = r8;
        if (r8 == null) goto L19;
        Iterator<T> r9 = r8.iterator();
    L11:
        if (r9.hasNext() == false) goto L18;
        Object r3 = r9.next();
        if (((ActivityAction) r3).activityType != ActivityAction.ActivityType.ORDER_BOX.type) goto L15;
        boolean r4 = true;
    L16:
        if (r4 == false) goto L11;
        r1 = r3;
        goto L18
    L15:
        r4 = false;
    L18:
        r0 = (ActivityAction) r1;
    L19:
        if (r0 != null) goto L21;
    L23:
        boolean r10 = false;
    L24:
        if (r10 == true) goto L27;
    L25:
        boolean r11 = true;
    L30:
        r6.ui(r6.d);
        r6.i.getList().clear();
        r6.i.setVisible(1);
        List<? extends ActivityAction> r5 = r6.d;
        if (r5 == null) goto L33;
        r6.i.getList().addAll(r5);
    L33:
        if (r11 != true) goto L35;
        r2 = true;
    L35:
        r6.gi(r2, r6.d);
        return;
    L27:
        if (CommonExtensionsKt.o(Integer.valueOf(r0.countdownRemainSeconds)) > 0) goto L25;
        com.yy.base.logger.m.w("BottomPresenter", "requestDynamicAct 宝箱已结束，隐藏", new Object[0]);
        r11 = false;
        goto L30
    L21:
        if (r0.activityType != ActivityAction.ActivityType.ORDER_BOX.type) goto L23;
        r10 = true;
        goto L24
    }

    private final void oi(com.yy.base.callback.a<ActivityActionList> r7) {
        com.yy.hiyo.wallet.base.action.c r2 = ki();
        ABConfig<com.yy.appbase.abtest.i> r0 = com.yy.appbase.abtest.newab.d.s0;
        int r3 = 42;
        int r4 = 10;
        if (r0.matchA() == false) goto L6;
        r3 = 10;
    L21:
        if (r3 >= 0) goto L23;
        return;
    L23:
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).v4(this.a.e(), r2, r3, r7, true);
        return;
    L6:
        if (r0.matchB() == false) goto L13;
        if (ChannelDefine.i(this.a.R2().yf().mode) == true) goto L11;
        r4 = 45;
    L11:
        r3 = r4;
        goto L21
    L13:
        if (r0.matchC() == false) goto L18;
        if (ChannelDefine.i(this.a.R2().yf().mode) == true) goto L21;
    L20:
        r3 = -1;
        goto L21
    L18:
        if (r0.matchC() == false) goto L20;
        goto L20
    }

    private static final void si(c r1, ActivityActionList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChannelBottomActBean r3 = r1.i;
        if (r2 == null) goto L7;
        List<ActivityAction> r4 = r2.list;
        if (r4 == null) goto L7;
        ActivityAction r5 = (ActivityAction) kotlin.collections.r.j0(r4);
    L8:
        r3.setToolsActData(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ui(List<? extends ActivityAction> r15) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L11;
        com.yy.hiyo.channel.base.service.j r2 = r1.tm(this.a.e());
        if (r2 == null) goto L11;
        com.yy.hiyo.channel.base.service.k r3 = r2.u();
        if (r3 == null) goto L11;
        androidx.lifecycle.t r4 = com.yy.hiyo.channel.base.service.k.b.a(r3, null, false, 3, null);
    L12:
        if (r15 == null) goto L48;
        Iterator<T> r16 = r15.iterator();
    L15:
        if (r16.hasNext() == false) goto L59;
        ActivityAction r5 = (ActivityAction) r16.next();
        String r6 = this.g;
        Map<String, String> r7 = r5.actExtraInfos;
        if (r7 == null) goto L20;
        String r8 = r7.get(String.valueOf(ExtraType.Extra_SName.getValue()));
        if (r8 == null) goto L20;
    L22:
        if (Intrinsics.c(r6, r8) == true) goto L23;
        this.f = -1;
        if (r4 == null) goto L44;
        com.yy.hiyo.channel.base.bean.video.a r9 = (com.yy.hiyo.channel.base.bean.video.a) r4.f();
    L45:
        if (r9 == null) goto L15;
        r9.h(false);
        goto L15
    L44:
        r9 = null;
        goto L45
    L23:
        Map<String, String> r10 = r5.actExtraInfos;
        if (r10 == null) goto L26;
        String r11 = r10.get(String.valueOf(ExtraType.Extra_ExpressionId.getValue()));
    L27:
        this.f = p1.Q(r11, -1);
        if (r4 == null) goto L30;
        com.yy.hiyo.channel.base.bean.video.a r12 = (com.yy.hiyo.channel.base.bean.video.a) r4.f();
    L31:
        if (r12 != null) goto L35;
        if (r4 == null) goto L35;
        r4.q(new com.yy.hiyo.channel.base.bean.video.a(false, 0, 0, null, 0, false, 63, null));
    L35:
        if (r4 == null) goto L37;
        com.yy.hiyo.channel.base.bean.video.a r13 = (com.yy.hiyo.channel.base.bean.video.a) r4.f();
    L38:
        if (r13 == null) goto L15;
        r13.h(true);
        goto L15
    L37:
        r13 = null;
        goto L38
    L30:
        r12 = null;
        goto L31
    L26:
        r11 = null;
    L20:
        r8 = "";
        goto L22
    L59:
        return;
    L48:
        return;
    L11:
        r4 = null;
        goto L12
    }

    @Override // com.yy.hiyo.channel.base.service.f
    public void Hf() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.wallet.base.e r1 = (com.yy.hiyo.wallet.base.e) r0.U(com.yy.hiyo.wallet.base.e.class);
        if (r1 == null) goto L9;
        r1.Qk(this.j);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.f
    @NotNull
    public ChannelBottomActBean getData() {
        return this.i;
    }

    @NotNull
    public final com.yy.hiyo.wallet.base.action.c ki() {
        ChannelDetailInfo r0 = this.a.x().a1();
        if (r0 != null) goto L5;
        r0 = new ChannelDetailInfo();
    L5:
        ChannelTagItem r1 = r0.baseInfo.tag.getFirstTag();
        com.yy.hiyo.wallet.base.action.c r2 = new com.yy.hiyo.wallet.base.action.c("" + r1.getTagId(), r1.getName(), this.a.T2().Eb(com.yy.appbase.account.b.n()));
        r2.m(this.a.R2().yf().getMode());
        r2.k(this.a.R2().yf().getPluginId());
        ChannelPluginData r3 = this.a.R2().yf();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.pluginService.curPluginData");
        r2.l(com.yy.hiyo.channel.base.bean.plugins.a.a(r3));
        r2.j(this.a.t3().d4());
        return r2;
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        this.i.reset();
    }

    @Override // com.yy.hiyo.channel.base.service.f
    public void q7() {
        if (this.a.x().z0() == true) goto L5;
    L7:
        this.i.setToolsActData(null);
        return;
    L5:
        if (this.a.t3().O(com.yy.appbase.account.b.n()) == false) goto L7;
        com.yy.hiyo.wallet.base.action.c r3 = ki();
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).v4(this.a.e(), r3, 44, new com.yy.hiyo.channel.component.bottombar.v2.a(this), true);
    }

    @Override // com.yy.hiyo.channel.base.service.f
    public long s1() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.base.service.f
    public void u1() {
        oi(new b(this));
    }
}
