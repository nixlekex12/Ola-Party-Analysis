package com.yy.hiyo.wallet.ai;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.live.party.R;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.ui.toast.GlobalLayoutToastUtils;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.ai.ui.AiCimPackBuyPanel;
import com.yy.hiyo.wallet.base.ai.data.AiCimModuleInfo;
import com.yy.hiyo.wallet.base.ai.data.AiCimNewUserItemInfo;
import com.yy.hiyo.wallet.base.ai.data.AiCimPackItemInfo;
import com.yy.hiyo.wallet.base.ai.data.AiDetail;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.prop.buy.proto.res.ConsumeConfirmBroInfo;
import com.yy.hiyo.wallet.prop.buy.proto.res.GiftBagAcquireBroInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.aipack.AIDetail;
import net.ihago.money.api.aipack.AIPackBcInfo;
import net.ihago.money.api.aipack.AIStatus;
import net.ihago.money.api.aipack.ChatStat;
import net.ihago.money.api.aipack.EBcType;
import net.ihago.money.api.aipack.GetConfigReq;
import net.ihago.money.api.aipack.GetConfigRes;
import net.ihago.money.api.aipack.GetPackInfoReq;
import net.ihago.money.api.aipack.GetUserAIDetailReq;
import net.ihago.money.api.aipack.GetUserAIDetailRes;
import net.ihago.money.api.aipack.PackInfo;
import net.ihago.money.api.aipack.PackMeta;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AiCimService implements com.yy.hiyo.wallet.base.ai.a, t {

    @NotNull
    public static final a j = null;

    @NotNull
    private final net.ihago.money.api.aipack.a a;

    @NotNull
    private final net.ihago.money.api.aipack.b b;

    @NotNull
    private final AiCimModuleInfo c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @Nullable
    private com.yy.hiyo.wallet.prop.buy.b g;

    @Nullable
    private GetConfigRes h;

    @NotNull
    private final c i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.wallet.prop.buy.proto.callback.a {
        final /* synthetic */ AiCimService a;

        b(AiCimService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.prop.buy.proto.callback.a
        public void a(@NotNull ConsumeConfirmBroInfo r3) {
            Intrinsics.checkNotNullParameter(r3, "info");
            m.l("AiCimService", "buyProp onConsumeConfirmBro info: %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.wallet.prop.buy.proto.callback.a
        public void b(@NotNull GiftBagAcquireBroInfo r3) {
            Intrinsics.checkNotNullParameter(r3, "info");
            m.l("AiCimService", "buyProp onAcquireGiftBagBro info: %s", new Object[]{r3});
            AiCimService.f(this.a);
        }

        @Override // com.yy.hiyo.wallet.prop.buy.proto.callback.a
        public void c(@NotNull com.yy.hiyo.wallet.base.pay.bean.c r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            m.l("AiCimService", "buyProp onRechargeSuccess data: %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.wallet.prop.buy.proto.callback.a
        public void d(@NotNull com.yy.hiyo.wallet.base.revenue.prop.bean.d r3) {
            Intrinsics.checkNotNullParameter(r3, "result");
            m.l("AiCimService", "buyProp onBuyPropResponse result: %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.wallet.prop.buy.proto.callback.a
        public void onFail(int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            m.d("AiCimService", "buyProp onFail code: %d, msg: %s", new Object[]{Integer.valueOf(r3), r4});
            AiCimService.f(this.a);
        }
    }

    public static final class c implements f<AIPackBcInfo> {
        final /* synthetic */ AiCimService a;

        c(AiCimService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull AIPackBcInfo r9) {
            Intrinsics.checkNotNullParameter(r9, "notify");
            m.l("AiCimService", "onNotify " + r9.uri, new Object[0]);
            Integer r0 = r9.uri;
            int r1 = EBcType.AI_DATA_CHANGE.getValue();
            if (r0 != null) goto L6;
        L8:
            Integer r10 = r9.ai_data_change.info.info.ai_status;
            int r2 = AIStatus.AI_STATUS_EFFECTING.getValue();
            if (r10 != null) goto L12;
            return;
        L12:
            if (r10.intValue() != r2) goto L15;
            GlobalLayoutToastUtils.a.d(x0.k(R.string.short_tips_recharge_success), 3000, R.layout.layout_pack_success_toast, (float) (((double) a1.f().e()) * 0.5d));
            return;
        L15:
            return;
        L6:
            if (r0.intValue() != r1) goto L8;
            AiCimService r3 = this.a;
            AIDetail r4 = r9.ai_data_change.info.info;
            Intrinsics.checkNotNullExpressionValue(r4, "notify.ai_data_change.info.info");
            AiCimService.l(r3, r4);
            goto L8
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.aipack";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((AIPackBcInfo) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ AiCimService a;

        public d(AiCimService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AiCimService.h(this.a);
        }
    }

    static {
        j = new a(null);
    }

    public AiCimService() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.money.api.aipack.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.a = (net.ihago.money.api.aipack.a) ((l) r1);
        Object r2 = net.ihago.money.api.aipack.b.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        this.b = (net.ihago.money.api.aipack.b) ((l) r2);
        this.c = new AiCimModuleInfo();
        this.d = k.b(AiCimService$mContext$2.INSTANCE);
        this.f = k.b(new AiCimService$dialogLinkManager$2(this));
        c r3 = new c(this);
        this.i = r3;
        z.i().p(com.yy.framework.core.e.r, this);
        r.o().B(r3);
    }

    private final com.yy.hiyo.wallet.prop.buy.proto.param.a A(AiCimPackItemInfo r13) {
        String r0 = x0.k(R.string.title_ai_pack_name);
        com.yy.hiyo.wallet.prop.data.param.d r1 = com.yy.hiyo.wallet.prop.data.param.d.k().u((int) r13.getData().pack_id.longValue()).p(1).s(false).t(r0).n();
        com.yy.hiyo.wallet.base.pay.bean.d r2 = com.yy.hiyo.wallet.base.pay.bean.d.z().u(r13.getPack().product_id).w(1).y(r13.getPack().price.price.floatValue()).x(r13.getPack().price.currency_symbol).q(1).z(PayUtils.t(-1)).n();
        Integer r11 = Integer.valueOf(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        r2.A(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        r2.c(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, -1, false, "", "");
        r2.a("giftBagId", Integer.valueOf((int) r13.getData().pack_id.longValue()));
        r2.a("giftBagName", r0);
        r2.a("fromType", r11);
        r2.B(false);
        com.yy.appbase.data.f r3 = com.yy.appbase.data.f.e();
        r3.f("packageName", g.m);
        r3.f("fromType", r11);
        com.yy.hiyo.wallet.prop.buy.proto.param.a r14 = com.yy.hiyo.wallet.prop.buy.proto.param.a.e().h(r1).i(r2).j(2).g(r3.a()).k(PayUtils.t(-1)).f();
        Intrinsics.checkNotNullExpressionValue(r14, RemoteMessageConst.MessageBody.PARAM);
        return r14;
    }

    private final void C(AIDetail r4) {
        AiDetail r0 = this.c.getAiDetail();
        Long r1 = r4.begin_ts;
        Intrinsics.checkNotNullExpressionValue(r1, "begin_ts");
        r0.setBeginTime(r1.longValue());
        AiDetail r2 = this.c.getAiDetail();
        Long r3 = r4.end_ts;
        Intrinsics.checkNotNullExpressionValue(r3, "end_ts");
        r2.setEndTime(r3.longValue());
        AiDetail r5 = this.c.getAiDetail();
        Long r6 = r4.remain_seconds;
        Intrinsics.checkNotNullExpressionValue(r6, "remain_seconds");
        r5.setRemainSeconds(r6.longValue());
        AiDetail r7 = this.c.getAiDetail();
        Integer r8 = r4.pack_lv;
        Intrinsics.checkNotNullExpressionValue(r8, "pack_lv");
        r7.setPackLv(r8.intValue());
        AiDetail r9 = this.c.getAiDetail();
        Integer r10 = r4.ai_status;
        Intrinsics.checkNotNullExpressionValue(r10, "ai_status");
        r9.setAiStatus(r10.intValue());
    }

    private final void D(ChatStat r4) {
        com.yy.hiyo.wallet.base.ai.data.ChatStat r0 = this.c.getChatStat();
        Long r1 = r4.remain;
        Intrinsics.checkNotNullExpressionValue(r1, "remain");
        r0.setRemain(r1.longValue());
        com.yy.hiyo.wallet.base.ai.data.ChatStat r2 = this.c.getChatStat();
        Long r3 = r4.total;
        Intrinsics.checkNotNullExpressionValue(r3, "total");
        r2.setTotal(r3.longValue());
        com.yy.hiyo.wallet.base.ai.data.ChatStat r5 = this.c.getChatStat();
        Long r6 = r4.used;
        Intrinsics.checkNotNullExpressionValue(r6, "used");
        r5.setUsed(r6.longValue());
    }

    private final List<AiCimPackItemInfo> E(List<PackInfo> r8, int r9) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r8.iterator();
        int r1 = -1;
    L4:
        if (r10.hasNext() == false) goto L24;
        PackInfo r2 = (PackInfo) r10.next();
        Integer r4 = r2.props_id;
        Intrinsics.checkNotNullExpressionValue(r4, "it.props_id");
        PackMeta r5 = v(r4.intValue());
        if (r5 == null) goto L4;
        Integer r6 = r2.props_id;
        if (r6 != null) goto L12;
    L14:
        AiCimPackItemInfo r7 = new AiCimPackItemInfo(r5, r2);
    L15:
        Integer r11 = r2.props_id;
        int r12 = getData().getSelectId();
        if (r11 != null) goto L19;
    L23:
        r0.add(r7);
        goto L4
    L19:
        if (r11.intValue() != r12) goto L23;
        if (getData().getSelectId() <= 0) goto L23;
        r7.setSelected(true);
        r1 = r2.props_id.intValue();
        goto L23
    L12:
        if (r9 != r6.intValue()) goto L14;
        r7 = new AiCimNewUserItemInfo(r5, r2);
        goto L15
    L24:
        if (r1 >= 0) goto L28;
        AiCimPackItemInfo r13 = (AiCimPackItemInfo) kotlin.collections.r.j0(r0);
        if (r13 == null) goto L28;
        r13.setSelected(true);
        getData().setSelectId((int) r13.getData().pack_id.longValue());
    L28:
        return r0;
    }

    public static /* synthetic */ Activity b() {
        return s();
    }

    public static final /* synthetic */ GetConfigRes c(AiCimService r0) {
        return r0.h;
    }

    public static final /* synthetic */ AiCimModuleInfo d(AiCimService r0) {
        return r0.c;
    }

    public static final /* synthetic */ Context e(AiCimService r0) {
        return r0.u();
    }

    public static final /* synthetic */ void f(AiCimService r0) {
        r0.x();
    }

    public static final /* synthetic */ void h(AiCimService r0) {
        r0.y();
    }

    public static final /* synthetic */ void i(AiCimService r0, GetConfigRes r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void l(AiCimService r0, AIDetail r1) {
        r0.C(r1);
    }

    public static final /* synthetic */ void n(AiCimService r0, ChatStat r1) {
        r0.D(r1);
    }

    public static final /* synthetic */ List p(AiCimService r0, List r1, int r2) {
        return r0.E(r1, r2);
    }

    private final void q(com.yy.hiyo.wallet.prop.buy.proto.param.a r3) {
        z();
        com.yy.hiyo.wallet.prop.buy.b r0 = new com.yy.hiyo.wallet.prop.buy.b(new com.yy.hiyo.wallet.ai.b());
        this.g = r0;
        r0.e(r3, new b(this));
    }

    private static final Activity s() {
        return ((h) ServiceManagerProxy.getService(h.class)).mN().getActivity();
    }

    private final com.yy.framework.core.ui.dialog.frame.h t() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.f.getValue();
    }

    private final Context u() {
        return (Context) this.d.getValue();
    }

    private final PackMeta v(int r8) {
        GetConfigRes r0 = this.h;
        if (r0 == null) goto L22;
        List<PackMeta> r1 = r0.pack;
        if (r1 == null) goto L22;
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L18;
        Object r3 = r2.next();
        PackMeta r4 = (PackMeta) r3;
        boolean r5 = false;
        if (r4 == null) goto L16;
        Long r6 = r4.pack_id;
        if (r6 == null) goto L16;
        if (r8 != ((int) r6.longValue())) goto L16;
        r5 = true;
    L16:
        if (r5 == false) goto L8;
    L19:
        PackMeta r7 = (PackMeta) r3;
        if (r7 == null) goto L22;
        return r7;
    L18:
        r3 = null;
    L22:
        return null;
    }

    private final void x() {
        t().a();
    }

    private final void y() {
        if (this.h != null) goto L5;
        this.h = (GetConfigRes) this.a.a(new GetConfigReq()).e().getRes();
    L5:
        this.b.a(new GetPackInfoReq(0L, "", CommonHttpHeader.getAppVer(), "", "", "", "", 0)).a().a(new AiCimService$reqPack$1(this)).a(AiCimService$reqPack$2.INSTANCE);
    }

    private final void z() {
        m0 r0 = new m0();
        r0.h(false);
        t().x(r0);
    }

    @Override // com.yy.hiyo.wallet.base.ai.a
    public void KM() {
        List<AiCimPackItemInfo> r0 = this.c.getPackList();
        AiCimPackItemInfo r2 = null;
        Object r3 = null;
        if (r0 == null) goto L14;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L13;
        Object r4 = r1.next();
        if (((int) ((AiCimPackItemInfo) r4).getData().pack_id.longValue()) != this.c.getSelectId()) goto L10;
        boolean r5 = true;
    L11:
        if (r5 == false) goto L6;
        r3 = r4;
        goto L13
    L10:
        r5 = false;
    L13:
        r2 = (AiCimPackItemInfo) r3;
    L14:
        if (r2 != null) goto L17;
        m.l("AiCimService", "buyProp doOnError selectedProp is null " + this.c.getSelectId(), new Object[0]);
        return;
    L17:
        q(A(r2));
    }

    @Override // com.yy.hiyo.wallet.base.ai.a
    public void Kv(@Nullable final com.yy.appbase.callback.b<GetUserAIDetailRes> r4) {
        this.a.b(new GetUserAIDetailReq(Boolean.TRUE)).a().a(new AiCimService$reqUserAiDetail$1(this, r4)).a(new AiCimService$reqUserAiDetail$2(r4));
    }

    @Override // com.yy.hiyo.wallet.base.ai.a
    public void P3(int r6) {
        m.l("AiCimService", "onSelectPack  id: " + r6, new Object[0]);
        this.c.setSelectId(r6);
        List<AiCimPackItemInfo> r0 = this.c.getPackList();
        if (r0 == null) goto L12;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        AiCimPackItemInfo r2 = (AiCimPackItemInfo) r1.next();
        if (r6 != ((int) r2.getData().pack_id.longValue())) goto L10;
        boolean r3 = true;
    L11:
        r2.setSelected(r3);
        goto L6
    L10:
        r3 = false;
        goto L11
    L16:
        return;
    }

    @Override // com.yy.hiyo.wallet.base.ai.a
    public void We(@NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "source");
        if (u.O() == false) goto L5;
        u.S(new d(this));
    L6:
        a0.a(((h) ServiceManagerProxy.getService(h.class)).mN().getActivity());
        Context r1 = u();
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        new AiCimPackBuyPanel(r1).X(r5, r6);
        com.yy.hiyo.wallet.ai.a.a.d(String.valueOf(this.c.getAiDetail().getAiStatus()), String.valueOf(r6), String.valueOf(this.c.getChatStat().getRemain()), r5);
        return;
    L5:
        h(this);
        goto L6
    }

    @Override // com.yy.hiyo.wallet.base.ai.a
    @NotNull
    public AiCimModuleInfo getData() {
        return this.c;
    }

    @Override // com.yy.hiyo.wallet.base.ai.a
    public void i4(long r4) {
        Context r1 = u();
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        com.yy.hiyo.wallet.ai.ui.f r0 = new com.yy.hiyo.wallet.ai.ui.f.a(r1, r4).l();
        t().x(r0);
        com.yy.hiyo.wallet.ai.a.a.f(String.valueOf(r4));
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        this.c.cleanCache();
        return;
    L10:
        return;
    L5:
        if (com.yy.framework.core.e.r != r3.a) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.wallet.base.ai.a
    public void uE(@NotNull AiCimModuleInfo r6, long r7, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r9, "source");
        Message r1 = Message.obtain();
        Bundle r2 = new Bundle();
        r2.putString("aiState", String.valueOf(r6.getAiDetail().getAiStatus()));
        r2.putString("targetUid", String.valueOf(r7));
        r2.putString("remainNum", String.valueOf(r6.getChatStat().getRemain()));
        r2.putString("source", r9);
        r1.setData(r2);
        r1.what = com.yy.appbase.a.Y;
        v.r().v(r1);
    }
}
