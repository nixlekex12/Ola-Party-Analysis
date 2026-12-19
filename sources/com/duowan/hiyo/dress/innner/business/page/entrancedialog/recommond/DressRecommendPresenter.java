package com.duowan.hiyo.dress.innner.business.page.entrancedialog.recommond;

import android.content.Context;
import com.duowan.hiyo.dress.base.bean.DressResourceInfo;
import com.duowan.hiyo.dress.base.bean.f;
import com.duowan.hiyo.dress.innner.business.hiido.e;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.s1;
import com.yy.base.utils.w;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.cbase.guide.queue.MutualTaskQueue;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import commodity.CommodityType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.dressup.EGender;
import net.ihago.money.api.dressup.GetRecommendedDressupReq;
import net.ihago.money.api.dressup.GetRecommendedDressupRes;
import net.ihago.money.api.dressup.RecItem;
import net.ihago.money.api.globalmetadata.Commodity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressRecommendPresenter extends com.duowan.hiyo.dress.innner.business.page.entrancedialog.a {

    @Nullable
    private h d;

    @NotNull
    private final MutualTaskQueue e;

    @NotNull
    private final f f;

    @NotNull
    private final List<com.yy.hiyo.channel.cbase.guide.queue.d> g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;
    private int j;

    @Nullable
    private Function1<? super Boolean, Unit> k;
    private boolean l;

    public DressRecommendPresenter(@Nullable h r2, @NotNull MutualTaskQueue r3, @NotNull f r4, @NotNull com.yy.hiyo.channel.cbase.guide.queue.d r5, @NotNull List<com.yy.hiyo.channel.cbase.guide.queue.d> r6) {
        Intrinsics.checkNotNullParameter(r3, "taskQueue");
        Intrinsics.checkNotNullParameter(r4, "dressPageOpenParam");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r6, "otherDialog");
        super(r3, r5);
        this.d = r2;
        this.e = r3;
        this.f = r4;
        this.g = r6;
        this.h = k.b(DressRecommendPresenter$recommendList$2.INSTANCE);
        this.i = k.b(new DressRecommendPresenter$kvoBinder$2(this));
    }

    public static final /* synthetic */ void e(DressRecommendPresenter r0, boolean r1) {
        r0.k(r1);
    }

    public static final /* synthetic */ h f(DressRecommendPresenter r0) {
        return r0.d;
    }

    public static final /* synthetic */ List g(DressRecommendPresenter r0) {
        return r0.p();
    }

    public static final /* synthetic */ int h(DressRecommendPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ void i(DressRecommendPresenter r0, List r1, GetRecommendedDressupRes r2) {
        r0.q(r1, r2);
    }

    public static final /* synthetic */ void j(DressRecommendPresenter r0, GetRecommendedDressupRes r1) {
        r0.r(r1);
    }

    private final void k(boolean r2) {
        Function1<? super Boolean, Unit> r0 = this.k;
        if (r0 == null) goto L5;
        r0.invoke(Boolean.valueOf(r2));
    L5:
        this.k = null;
    }

    private final void l() {
        m.l("FTDress_Recommend", "cancelOtherDialog otherDialog: " + this.g, new Object[0]);
        Iterator<T> r0 = this.g.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        this.e.d(((com.yy.hiyo.channel.cbase.guide.queue.d) r0.next()).d());
        goto L4
    }

    private final void m() {
        Iterator<T> r0 = p().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if ((!((c) r1).d().isFileValid()) == false) goto L4;
    L10:
        if (((c) r1) == null) goto L12;
        return;
    L12:
        m.l("FTDress_Recommend", "checkLoadFinish had download all finish", new Object[0]);
        o().a();
        t();
        return;
    L8:
        r1 = null;
        goto L10
    }

    private final void n(Function1<? super Boolean, Unit> r8) {
        k(false);
        this.k = r8;
        if (com.yy.appbase.account.a.a().getBoolean("key_dress_recommend_no_tips", false) == false) goto L6;
        m.l("FTDress_Recommend", "checkRecommend no tips again " + com.yy.appbase.account.b.n(), new Object[0]);
        k(false);
        return;
    L6:
        this.j = com.yy.appbase.account.a.a().getInt("key_dress_recommend_count", 0);
        m.l("FTDress_Recommend", "checkRecommend tips count " + com.yy.appbase.account.b.n() + ", count: " + this.j, new Object[0]);
        if (this.j < 2) goto L10;
        k(false);
        return;
    L10:
        long r3 = s1.c.b(s1.l() - com.yy.appbase.account.a.a().getLong("key_dress_recommend_last_show_time", 0));
        m.l("FTDress_Recommend", "checkRecommend tips count " + com.yy.appbase.account.b.n() + ", hour: " + r3, new Object[0]);
        if (r3 > 48) goto L14;
        k(false);
        return;
    L14:
        s();
    }

    private final com.yy.base.event.kvo.helper.a o() {
        return (com.yy.base.event.kvo.helper.a) this.i.getValue();
    }

    private final List<c> p() {
        return (List) this.h.getValue();
    }

    private final void q(List<CommodityItem> r18, GetRecommendedDressupRes r19) {
        if (r18 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L12;
        k(false);
        return;
    L12:
        com.duowan.hiyo.dress.base.b r4 = (com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
        Iterator<T> r5 = r18.iterator();
    L14:
        if (r5.hasNext() == false) goto L51;
        CommodityItem r7 = (CommodityItem) r5.next();
        GameInfo r6 = this.f.a();
        if (r6 != null) goto L18;
    L20:
        boolean r8 = false;
    L21:
        if (r8 == false) goto L23;
        String r9 = r7.getUnityResourceUrl();
    L25:
        if (r9.length() <= 0) goto L27;
        boolean r10 = true;
    L28:
        if (r10 == true) goto L29;
        m.d("FTDress_Recommend", "loadResource " + r7.getIdKey() + ", unity: " + r7.getUnityResourceUrl() + ", laya: " + r7.getResourceUrl(), new Object[0]);
        goto L14
    L29:
        DressResourceInfo r11 = r4.X7(r9);
        List<RecItem> r12 = r19.recommended_list;
        Intrinsics.checkNotNullExpressionValue(r12, "res.recommended_list");
        Iterator<T> r13 = r12.iterator();
    L30:
        Object r14 = null;
        if (r13.hasNext() == false) goto L46;
        Object r15 = r13.next();
        RecItem r16 = (RecItem) r15;
        Long r17 = r16.item.id;
        long r110 = r7.getIdKey().b();
        if (r17 != null) goto L36;
    L43:
        boolean r20 = false;
    L44:
        if (r20 == false) goto L30;
        r14 = r15;
        goto L46
    L36:
        if (r17.longValue() != r110) goto L43;
        Integer r111 = r16.item.category;
        Commodity r112 = r7.getCommodity();
        if (r112 == null) goto L41;
        r14 = Integer.valueOf(r112.getCommodity_typeValue());
    L41:
        if (Intrinsics.c(r111, r14) == false) goto L43;
        r20 = true;
    L46:
        RecItem r113 = (RecItem) r14;
        List<c> r114 = p();
        Intrinsics.e(r113);
        Long r21 = r113.price;
        Intrinsics.checkNotNullExpressionValue(r21, "rec!!.price");
        r114.add(new c(r7, r11, r21.longValue(), r113));
        if (r11.isFileValid() == true) goto L14;
        o().e(r11.getUrl(), r11);
        goto L14
    L27:
        r10 = false;
        goto L28
    L23:
        r9 = r7.getResourceUrl();
        goto L25
    L18:
        if (r6.isUnityGame() != true) goto L20;
        r8 = true;
        goto L21
    L51:
        if (p().isEmpty() == false) goto L53;
        k(false);
        return;
    L53:
        m();
        return;
    L5:
        if (r18.isEmpty() == true) goto L8;
        r3 = false;
        goto L9
    }

    private final void r(final GetRecommendedDressupRes r10) {
        if (r10.recommended_list.isEmpty() == false) goto L6;
        m.l("FTDress_Recommend", "recommended_list is empty", new Object[0]);
        k(false);
        return;
    L6:
        List<RecItem> r0 = r10.recommended_list;
        Intrinsics.checkNotNullExpressionValue(r0, "res.recommended_list");
        ArrayList r3 = new ArrayList(r.w(r0, 10));
        Iterator<T> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        RecItem r2 = (RecItem) r1.next();
        Long r4 = r2.item.id;
        Intrinsics.checkNotNullExpressionValue(r4, "it.item.id");
        long r5 = r4.longValue();
        Integer r6 = r2.item.category;
        Intrinsics.checkNotNullExpressionValue(r6, "it.item.category");
        CommodityType r7 = CommodityType.fromValue(r6.intValue());
        Intrinsics.checkNotNullExpressionValue(r7, "fromValue(it.item.category)");
        r3.add(new com.duowan.hiyo.virtualmall.resource.a(r5, r7));
        goto L8
    L10:
        com.duowan.hiyo.virtualmall.resource.b.a.c((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class), r3, false, new DressRecommendPresenter$parseResult$1(this, r10), new DressRecommendPresenter$parseResult$2(this), 2, null);
    }

    private final void s() {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        if ((r0.flatBit & 2) != 2) goto L6;
        EGender r1 = EGender.GENDER_NONE;
    L9:
        GetRecommendedDressupReq r2 = new GetRecommendedDressupReq.Builder().gender(Integer.valueOf(r1.getValue())).build();
        p0.a r3 = p0.a;
        Object r4 = net.ihago.money.api.dressup.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r4, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r2, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.money.api.dressup.a) ((l) r4)).m(r2).a().a(new DressRecommendPresenter$reqRecommend$1(this)).a(new DressRecommendPresenter$reqRecommend$2(this));
        return;
    L6:
        if (r0.sex != 0) goto L8;
        r1 = EGender.GENDER_WOMEN;
        goto L9
    L8:
        r1 = EGender.GENDER_MAN;
        goto L9
    }

    private final void t() {
        if (this.l == false) goto L6;
        m.l("FTDress_Recommend", "showRecommendDialog isDestroy", new Object[0]);
        return;
    L6:
        h r0 = this.d;
        if (r0 == null) goto L11;
        WeakReference<Context> r1 = r0.b;
        if (r1 == null) goto L11;
        Context r2 = r1.get();
    L12:
        Context r3 = r2;
        if (r3 != null) goto L17;
        k(false);
        return;
    L17:
        if (p().isEmpty() == true) goto L31;
        h r4 = this.d;
        if (r4 != null) goto L21;
    L23:
        boolean r5 = false;
    L24:
        if (r5 == true) goto L31;
        l();
        b r6 = new b(r3, p(), false, 4, null);
        r6.c(new DressRecommendPresenter$showRecommendDialog$dialog$1$1(this));
        h r7 = this.d;
        if (r7 == null) goto L29;
        r7.x(r6);
    L29:
        com.yy.appbase.account.a.a().putLong("key_dress_recommend_last_show_time", s1.l());
        w r8 = com.yy.appbase.account.a.a();
        int r9 = this.j + 1;
        this.j = r9;
        r8.putInt("key_dress_recommend_count", r9);
        e.a.e0(this.j);
        return;
    L21:
        if (r4.m() != true) goto L23;
        r5 = true;
    L31:
        k(false);
        return;
    L11:
        r2 = null;
        goto L12
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.entrancedialog.a
    public boolean c() {
        n(new DressRecommendPresenter$onCheckShowDialog$1(this));
        return true;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.entrancedialog.a
    public void d() {
        this.l = true;
        h r0 = this.d;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.d = null;
        a();
    }

    @KvoMethodAnnotation(name = "kvo_state", sourceClass = DressResourceInfo.class, thread = 1)
    public final void onUpdateState(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r5, "event.source<DressResourceInfo>()");
        DressResourceInfo r6 = (DressResourceInfo) r5;
        if (r6.getState() != DressResourceInfo.State.SUCCESS) goto L6;
        m.l("FTDress_Recommend", "onUpdateState download success " + r6, new Object[0]);
        m();
        return;
    L6:
        if (r6.getState() != DressResourceInfo.State.FAIL) goto L10;
        k(false);
        return;
    }
}
