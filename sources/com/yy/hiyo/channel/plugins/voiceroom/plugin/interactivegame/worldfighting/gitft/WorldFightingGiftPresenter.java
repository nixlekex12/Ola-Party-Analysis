package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.gitft;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.InteractiveGameContext;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Triple;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class WorldFightingGiftPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, InteractiveGameContext> {

    @NotNull
    private final String h;
    private boolean i;

    @Nullable
    private IComGameCallAppCallBack j;

    @NotNull
    private final b k;

    @NotNull
    private final d l;

    public static final class a implements e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> {
        final /* synthetic */ WorldFightingGiftPresenter a;
        final /* synthetic */ JSONObject b;
        final /* synthetic */ IComGameCallAppCallBack c;

        a(WorldFightingGiftPresenter r1, JSONObject r2, IComGameCallAppCallBack r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(@Nullable com.yy.hiyo.wallet.base.revenue.prop.bean.d r4) {
            if (((InteractiveGameContext) this.a.getMvpContext()).isDestroy() == true) goto L6;
            this.b.put("code", 0);
            this.c.callGame(this.b.toString());
            WorldFightingGiftPresenter.nf(this.a, r4);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            a(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            if (((InteractiveGameContext) this.a.getMvpContext()).isDestroy() == true) goto L6;
            this.b.put("code", -5);
            this.c.callGame(this.b.toString());
            return;
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.revenue.gift.e.a {
        final /* synthetic */ WorldFightingGiftPresenter a;

        b(WorldFightingGiftPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.e.a
        public void Qd() {
            WorldFightingGiftPresenter.qf(this.a, true);
            WorldFightingGiftPresenter.pf(this.a);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.e.a
        public void be() {
        }
    }

    public static final class c implements e<List<? extends GiftItemInfo>> {
        final /* synthetic */ JSONObject a;
        final /* synthetic */ IComGameCallAppCallBack b;
        final /* synthetic */ WorldFightingGiftPresenter c;
        final /* synthetic */ long d;
        final /* synthetic */ int e;
        final /* synthetic */ int f;

        c(JSONObject r1, IComGameCallAppCallBack r2, WorldFightingGiftPresenter r3, long r4, int r6, int r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r6;
            this.f = r7;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r9) {
            if (r9 == null) goto L4;
            GiftItemInfo r10 = (GiftItemInfo) r.j0(r9);
        L5:
            GiftItemInfo r3 = r10;
            if (r3 != null) goto L9;
            this.a.put("code", -4);
            this.b.callGame(this.a.toString());
            return;
        L9:
            WorldFightingGiftPresenter r0 = this.c;
            long r1 = this.d;
            int r4 = this.e;
            int r5 = this.f;
            JSONObject r6 = this.a;
            Intrinsics.checkNotNullExpressionValue(r6, "res");
            WorldFightingGiftPresenter.mf(r0, r1, r3, r4, r5, r6, this.b);
            return;
        L4:
            r10 = null;
            goto L5
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            this.a.put("code", -4);
            this.b.callGame(this.a.toString());
        }
    }

    public static final class d implements e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> {
        final /* synthetic */ WorldFightingGiftPresenter a;

        d(WorldFightingGiftPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable com.yy.hiyo.wallet.base.revenue.prop.bean.d r2) {
            WorldFightingGiftPresenter.nf(this.a, r2);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r4, @Nullable String r5) {
            m.d(WorldFightingGiftPresenter.lf(this.a), "send gift failed code: " + r4 + " , msg: " + r5, new Object[0]);
        }
    }

    public WorldFightingGiftPresenter() {
        this.h = "WorldFightingGiftPresenter";
        this.k = new b(this);
        this.l = new d(this);
    }

    public static final /* synthetic */ void jf(WorldFightingGiftPresenter r0, List r1, List r2, JSONObject r3) {
        r0.rf(r1, r2, r3);
    }

    public static final /* synthetic */ IComGameCallAppCallBack kf(WorldFightingGiftPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ String lf(WorldFightingGiftPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void mf(WorldFightingGiftPresenter r0, long r1, GiftItemInfo r3, int r4, int r5, JSONObject r6, IComGameCallAppCallBack r7) {
        r0.sf(r1, r3, r4, r5, r6, r7);
    }

    public static final /* synthetic */ void nf(WorldFightingGiftPresenter r0, com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
        r0.tf(r1);
    }

    public static final /* synthetic */ void pf(WorldFightingGiftPresenter r0) {
        r0.vf();
    }

    public static final /* synthetic */ void qf(WorldFightingGiftPresenter r0, boolean r1) {
        r0.i = r1;
    }

    private final void rf(List<? extends GiftItemInfo> r17, List<Triple<Long, Integer, Boolean>> r18, JSONObject r19) {
        if (r17 != null) goto L5;
    L8:
        boolean r4 = true;
    L10:
        if (r4 == false) goto L15;
        r19.put("code", -2);
        IComGameCallAppCallBack r2 = this.j;
        if (r2 == null) goto L73;
        r2.callGame(r19.toString());
        return;
    L73:
        return;
    L15:
        JSONArray r5 = new JSONArray();
        Intrinsics.e(r17);
        Iterator<? extends GiftItemInfo> r6 = r17.iterator();
    L17:
        if (r6.hasNext() == false) goto L56;
        GiftItemInfo r7 = r6.next();
        String r8 = r7.getStaticIcon();
        String r9 = "";
        if (r8 != null) goto L21;
        r8 = "";
    L21:
        String r10 = r7.getName();
        if (r10 == null) goto L25;
        r9 = r10;
    L25:
        int r11 = r7.getPropsId();
        Iterator<T> r12 = r18.iterator();
    L27:
        if (r12.hasNext() == false) goto L34;
        Object r13 = r12.next();
        if (((int) ((Number) ((Triple) r13).getFirst()).longValue()) != r11) goto L31;
        boolean r14 = true;
    L32:
        if (r14 == false) goto L27;
    L35:
        Triple r15 = (Triple) r13;
        if (r15 == null) goto L38;
        int r16 = ((Number) r15.getSecond()).intValue();
    L39:
        if (r15 == null) goto L41;
        boolean r110 = ((Boolean) r15.getThird()).booleanValue();
    L42:
        ArrayList<GiftItemInfo.Pricing> r20 = r7.getPricingList();
        Intrinsics.checkNotNullExpressionValue(r20, "gift.pricingList");
        Iterator<T> r21 = r20.iterator();
    L44:
        if (r21.hasNext() == false) goto L55;
        GiftItemInfo.Pricing r111 = (GiftItemInfo.Pricing) r21.next();
        if (r111.getCurrencyType() != 1805) goto L48;
        boolean r112 = true;
    L49:
        if (r112 == false) goto L44;
        if (r111 == null) goto L52;
        int r22 = r111.getCurrencyAmount();
    L53:
        JSONObject r113 = com.yy.base.utils.json.a.e();
        r113.put("staticIcon", r8);
        r113.put("name", r9);
        r113.put("propsId", r11);
        r113.put("grade", r16);
        r113.put("currencyAmount", r22);
        r113.put("giftChannel", GiftChannel.HAGO_GAME_KINGDOM_ANDROID.getChannel());
        r113.put("currencyType", 1805);
        r113.put("isConvenient", r110);
        r5.put(r113);
        goto L17
    L52:
        r22 = 0;
        goto L53
    L48:
        r112 = false;
        goto L49
    L55:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    L41:
        r110 = false;
        goto L42
    L38:
        r16 = 0;
        goto L39
    L31:
        r14 = false;
        goto L32
    L34:
        r13 = null;
        goto L35
    L56:
        r19.put("code", 0);
        r19.put(RemoteMessageConst.DATA, r5);
        IComGameCallAppCallBack r3 = this.j;
        if (r3 == null) goto L74;
        r3.callGame(r19.toString());
        return;
    L74:
        return;
    L5:
        if (r17.isEmpty() == true) goto L8;
        r4 = false;
        goto L10
    }

    private final void sf(long r9, GiftItemInfo r11, int r12, int r13, JSONObject r14, IComGameCallAppCallBack r15) {
        ArrayList r1 = new ArrayList();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        r0.n(((g0) ServiceManagerProxy.getService(g0.class)).u3(r9));
        r0.j(0);
        r1.add(r0);
        com.yy.hiyo.wallet.base.revenue.prop.bean.e r10 = new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r1, r11, r12, r13, false, "", new a(this, r14, r15));
        r10.r(true);
        com.yy.hiyo.wallet.base.revenue.prop.e r16 = ((k) ServiceManagerProxy.getService(k.class)).qm(e());
        if (r16 == null) goto L6;
        r16.c(r10);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void tf(com.yy.hiyo.wallet.base.revenue.prop.bean.d r19) {
        if (((InteractiveGameContext) getMvpContext()).isDestroy() == false) goto L6;
        m.d(this.h, "WorldFightingGiftPresenter is destroyed.", new Object[0]);
        return;
    L6:
        if (r19 == null) goto L8;
        String r0 = r19.i;
    L9:
        if (r0 != null) goto L11;
    L14:
        boolean r3 = true;
    L15:
        if (r3 == false) goto L37;
        m.d(this.h, "send gift response is invalid.", new Object[0]);
        return;
    L37:
        JSONObject r1 = com.yy.base.utils.json.a.f(r0);     // Catch: Exception -> L34
        int r4 = r1.optInt("cmd", 0);     // Catch: Exception -> L34
        int r5 = r1.optInt("propsId", 0);     // Catch: Exception -> L34
        String r7 = com.yy.base.utils.json.a.f(r1.optString("expand")).optString("sign", "");     // Catch: Exception -> L34
        JSONArray r6 = r1.getJSONArray("usedRecIds");     // Catch: Exception -> L34
        JSONArray r8 = new JSONArray();     // Catch: Exception -> L34
        int r9 = r6.length();     // Catch: Exception -> L34
        int r11 = 0;
    L20:
        if (r11 >= r9) goto L22;
        r8.put(r6.optLong(r11, 0));     // Catch: Exception -> L34
        r11 = r11 + 1;     // Catch: Exception -> L34
        goto L20
    L22:
        JSONArray r10 = new JSONArray();     // Catch: Exception -> L34
        if (r4 != 2009) goto L25;
        long r14 = r1.optLong("senderuid", 0);     // Catch: Exception -> L34
        r10.put(r1.optLong("recveruid", 0));     // Catch: Exception -> L34
    L27:
        if (r4 != 2042) goto L32;
        long r12 = r1.getJSONObject("senderUserInfo").optLong("uid", 0);     // Catch: Exception -> L34
        JSONArray r13 = r1.getJSONArray("recverUserInfos");     // Catch: Exception -> L34
        int r15 = r13.length();     // Catch: Exception -> L34
        int r16 = 0;
    L29:
        if (r16 >= r15) goto L31;
        r10.put(r13.optJSONObject(r16).optLong("uid", 0));     // Catch: Exception -> L34
        r16 = r16 + 1;     // Catch: Exception -> L34
        r12 = r12;
        goto L29
    L31:
        r14 = r12;
    L32:
        int r17 = r1.optInt("count", 0) * r8.length();     // Catch: Exception -> L34
        Intrinsics.checkNotNullExpressionValue(r7, "sign");     // Catch: Exception -> L34
        uf(r5, r17, r14, r10, r7, r8);     // Catch: Exception -> L34
        return;
    L25:
        r14 = 0;
    L34:
        e = move-exception;
        m.d(this.h, "parse response failed: " + e, new Object[0]);
        return;
    L11:
        if (h.C(r0) == true) goto L14;
        r3 = false;
        goto L15
    L8:
        r0 = null;
        goto L9
    }

    private final void uf(int r4, int r5, long r6, JSONArray r8, String r9, JSONArray r10) {
        if (r4 <= 0) goto L15;
        if (r5 > 0) goto L5;
        return;
    L5:
        if (r6 > 0) goto L7;
        return;
    L7:
        if (r8.length() > 0) goto L9;
        return;
    L9:
        if (h.C(r9) == false) goto L11;
        return;
    L11:
        if (r10.length() <= 0) goto L20;
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("giftId", r4);
        r0.put("count", r5);
        r0.put("senderUid", r6);
        r0.put("receiverUids", r8);
        r0.put("signKey", r9);
        r0.put("orderNumbers", r10);
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).hd(AppNotifyGameDefine.WorldFightingSendTroops, r0.toString());
        return;
    L20:
        return;
    }

    private final void vf() {
        String r0 = this.h;
        StringBuilder r1 = new StringBuilder();
        r1.append("callback: ");
        if (this.j != null) goto L5;
        boolean r2 = true;
    L6:
        r1.append(r2);
        r1.append(", receiveInitFinish: ");
        r1.append(this.i);
        m.l(r0, r1.toString(), new Object[0]);
        if (this.j != null) goto L10;
        return;
    L10:
        if (this.i == true) goto L12;
        return;
    L12:
        ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).im(cf(), new WorldFightingGiftPresenter$onFetchGiftList$1(this));
        return;
    L5:
        r2 = false;
        goto L6
    }

    public final void P9(@NotNull IComGameCallAppCallBack r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.j = r2;
        vf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        wf((InteractiveGameContext) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.wallet.base.revenue.prop.e r0 = ((k) ServiceManagerProxy.getService(k.class)).qm(e());
        if (r0 == null) goto L7;
        com.yy.hiyo.wallet.base.revenue.gift.e r1 = r0.I();
        if (r1 == null) goto L7;
        r1.b(this.k);
    L7:
        this.j = null;
        this.i = false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        wf((InteractiveGameContext) r1);
    }

    public void wf(@NotNull InteractiveGameContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        com.yy.hiyo.wallet.base.revenue.prop.e r4 = ((k) ServiceManagerProxy.getService(k.class)).qm(e());
        if (r4 == null) goto L7;
        com.yy.hiyo.wallet.base.revenue.gift.e r5 = r4.I();
        if (r5 == null) goto L7;
        r5.c(this.k);
    L7:
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).If(this.l);
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Ef(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void xb(@Nullable Object r17, @NotNull IComGameCallAppCallBack r18) {
        Intrinsics.checkNotNullParameter(r18, "callback");
        JSONObject r10 = com.yy.base.utils.json.a.e();
        if (((InteractiveGameContext) getMvpContext()).isDestroy() == false) goto L8;
        m.d(this.h, "WorldFightingGiftPresenter is destroyed.", new Object[0]);
        int r0 = -1;
    L5:
        r10.put("code", r0);
        r18.callGame(r10.toString());
        return;
    L8:
        if ((r17 instanceof String) == false) goto L10;
        String r1 = (String) r17;
    L12:
        if (r1 != null) goto L14;
    L17:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L46;
        m.d(this.h, "request json is invalid.", new Object[0]);
        r0 = -2;
        goto L5
    L46:
        JSONObject r3 = com.yy.base.utils.json.a.f(r1);     // Catch: Exception -> L41
        long r5 = r3.optLong("uid", 0);     // Catch: Exception -> L41
        int r4 = r3.optInt("giftId", 0);     // Catch: Exception -> L41
        int r7 = r3.optInt("count", 1);     // Catch: Exception -> L41
        int r13 = r3.optInt(RemoteMessageConst.FROM, 0);     // Catch: Exception -> L41
        int r14 = r3.optInt("giftChannel", 0);     // Catch: Exception -> L41
        int r6 = r3.optInt("currencyType", 0);     // Catch: Exception -> L41
        m.l(com.yy.appbase.extensions.b.a(this), "receiver: " + r5 + " , giftId: " + r4 + " , count: " + r7 + " , from: " + r13, new Object[0]);     // Catch: Exception -> L41
        if (r5 <= 0) goto L48;
        if (r4 <= 0) goto L48;
        if (r14 <= 0) goto L52;
    L29:
        if (r6 > 0) goto L31;
        int r15 = 1805;
    L50:
        ((k) ServiceManagerProxy.getService(k.class)).Hz(r14, r.r(new Integer[]{Integer.valueOf(r4)}), r15, new c(r10, r18, this, r5, r13, r7));     // Catch: Exception -> L34
        return;
    L34:
        WorldFightingGiftPresenter r8 = this;
        IComGameCallAppCallBack r9 = r18;
    L43:
        m.d(r8.h, "parse json error.", new Object[0]);
        r10.put("code", -6);
        r9.callGame(r10.toString());
        return;
    L31:
        r15 = r6;
        goto L50
    L52:
        r14 = GiftChannel.HAGO_GAME_KINGDOM_ANDROID.getChannel();     // Catch: Exception -> L28
    L28:
        r8 = this;
        r9 = r18;
    L48:
        r10.put("code", -3);     // Catch: Exception -> L40
        r9 = r18;
        r9.callGame(r10.toString());     // Catch: Exception -> L45
        return;
    L42:
        r8 = this;
    L40:
        r9 = r18;
    L41:
        r9 = r18;
        goto L42
    L14:
        if (h.C(r1) == true) goto L17;
        r2 = false;
        goto L18
    L10:
        r1 = null;
        goto L12
    }
}
