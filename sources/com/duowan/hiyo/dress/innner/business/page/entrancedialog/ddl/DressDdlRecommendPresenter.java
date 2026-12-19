package com.duowan.hiyo.dress.innner.business.page.entrancedialog.ddl;

import android.content.Context;
import android.text.TextUtils;
import com.duowan.hiyo.dress.base.b;
import com.duowan.hiyo.dress.base.bean.DressResourceInfo;
import com.duowan.hiyo.dress.base.bean.f;
import com.duowan.hiyo.dress.innner.business.page.entrancedialog.recommond.c;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.cbase.guide.queue.MutualTaskQueue;
import com.yy.hiyo.channel.cbase.guide.queue.d;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import commodity.CommodityType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.dressup.GetDeepLinkRecListReq;
import net.ihago.money.api.dressup.GetDeepLinkRecListRes;
import net.ihago.money.api.dressup.MallItem;
import net.ihago.money.api.globalmetadata.Commodity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressDdlRecommendPresenter extends com.duowan.hiyo.dress.innner.business.page.entrancedialog.a {

    @NotNull
    private final f d;

    @Nullable
    private h e;

    @NotNull
    private final MutualTaskQueue f;

    @NotNull
    private final List<d> g;

    @NotNull
    private final j h;
    private boolean i;

    public DressDdlRecommendPresenter(@NotNull f r2, @Nullable h r3, @NotNull MutualTaskQueue r4, @NotNull d r5, @NotNull List<d> r6) {
        Intrinsics.checkNotNullParameter(r2, "openParam");
        Intrinsics.checkNotNullParameter(r4, "taskQueue");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r6, "otherDialog");
        super(r4, r5);
        this.d = r2;
        this.e = r3;
        this.f = r4;
        this.g = r6;
        this.h = k.b(DressDdlRecommendPresenter$recommendList$2.INSTANCE);
    }

    public static final /* synthetic */ h e(DressDdlRecommendPresenter r0) {
        return r0.e;
    }

    public static final /* synthetic */ List f(DressDdlRecommendPresenter r0) {
        return r0.j();
    }

    public static final /* synthetic */ void g(DressDdlRecommendPresenter r0, List r1, GetDeepLinkRecListRes r2) {
        r0.k(r1, r2);
    }

    public static final /* synthetic */ void h(DressDdlRecommendPresenter r0, GetDeepLinkRecListRes r1) {
        r0.l(r1);
    }

    private final void i() {
        m.l("FTDressDdlRecommendPresenter", "cancelOtherDialog otherDialog: " + this.g, new Object[0]);
        Iterator<T> r0 = this.g.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        this.f.d(((d) r0.next()).d());
        goto L4
    }

    private final List<c> j() {
        return (List) this.h.getValue();
    }

    private final void k(List<CommodityItem> r18, GetDeepLinkRecListRes r19) {
        if (r18 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        b();
        return;
    L12:
        b r3 = (b) ServiceManagerProxy.getService(b.class);
        Iterator<T> r4 = r18.iterator();
    L14:
        if (r4.hasNext() == false) goto L49;
        CommodityItem r6 = (CommodityItem) r4.next();
        GameInfo r5 = this.d.a();
        if (r5 != null) goto L18;
    L20:
        boolean r7 = false;
    L21:
        if (r7 == false) goto L23;
        String r8 = r6.getUnityResourceUrl();
    L25:
        if (r8.length() <= 0) goto L27;
        boolean r9 = true;
    L28:
        if (r9 == true) goto L29;
        m.d("FTDressDdlRecommendPresenter", "loadResource " + r6.getIdKey() + ", unity: " + r6.getUnityResourceUrl() + ", laya: " + r6.getResourceUrl(), new Object[0]);
        goto L14
    L29:
        DressResourceInfo r10 = r3.X7(r8);
        List<MallItem> r11 = r19.list;
        Intrinsics.checkNotNullExpressionValue(r11, "res.list");
        Iterator<T> r12 = r11.iterator();
    L30:
        Object r13 = null;
        if (r12.hasNext() == false) goto L46;
        Object r14 = r12.next();
        MallItem r15 = (MallItem) r14;
        Long r16 = r15.id;
        long r17 = r6.getIdKey().b();
        if (r16 != null) goto L36;
    L43:
        boolean r20 = false;
    L44:
        if (r20 == false) goto L30;
        r13 = r14;
        goto L46
    L36:
        if (r16.longValue() != r17) goto L43;
        Integer r110 = r15.category;
        Commodity r111 = r6.getCommodity();
        if (r111 == null) goto L41;
        r13 = Integer.valueOf(r111.getCommodity_typeValue());
    L41:
        if (Intrinsics.c(r110, r13) == false) goto L43;
        r20 = true;
    L46:
        MallItem r112 = (MallItem) r13;
        List<c> r113 = j();
        Intrinsics.e(r112);
        Long r21 = r112.price;
        Intrinsics.checkNotNullExpressionValue(r21, "rec!!.price");
        r113.add(new c(r6, r10, r21.longValue(), r112));
        goto L14
    L27:
        r9 = false;
        goto L28
    L23:
        r8 = r6.getResourceUrl();
        goto L25
    L18:
        if (r5.isUnityGame() != true) goto L20;
        r7 = true;
        goto L21
    L49:
        if (j().isEmpty() == false) goto L52;
        b();
        return;
    L52:
        n();
        return;
    L5:
        if (r18.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    private final void l(final GetDeepLinkRecListRes r10) {
        if (r10.list.isEmpty() == false) goto L6;
        m.l("FTDressDdlRecommendPresenter", "parseResult list is empty", new Object[0]);
        b();
        return;
    L6:
        List<MallItem> r0 = r10.list;
        Intrinsics.checkNotNullExpressionValue(r0, "res.list");
        ArrayList r3 = new ArrayList(r.w(r0, 10));
        Iterator<T> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        MallItem r2 = (MallItem) r1.next();
        Long r4 = r2.id;
        Intrinsics.checkNotNullExpressionValue(r4, "it.id");
        long r5 = r4.longValue();
        Integer r6 = r2.category;
        Intrinsics.checkNotNullExpressionValue(r6, "it.category");
        CommodityType r7 = CommodityType.fromValue(r6.intValue());
        Intrinsics.checkNotNullExpressionValue(r7, "fromValue(it.category)");
        r3.add(new com.duowan.hiyo.virtualmall.resource.a(r5, r7));
        goto L8
    L10:
        com.duowan.hiyo.virtualmall.resource.b.a.c((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class), r3, false, new DressDdlRecommendPresenter$parseResult$1(this, r10), new DressDdlRecommendPresenter$parseResult$2(this), 2, null);
    }

    private final void m() {
        GetDeepLinkRecListReq r0 = new GetDeepLinkRecListReq.Builder().url(this.d.b()).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.money.api.dressup.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.money.api.dressup.a) ((l) r2)).i(r0).a().a(new DressDdlRecommendPresenter$reqRecommend$1(this)).a(new DressDdlRecommendPresenter$reqRecommend$2(this));
    }

    private final void n() {
        if (this.i == false) goto L6;
        m.l("FTDressDdlRecommendPresenter", "showRecommendDialog isDestroy", new Object[0]);
        return;
    L6:
        h r0 = this.e;
        if (r0 == null) goto L11;
        WeakReference<Context> r1 = r0.b;
        if (r1 == null) goto L11;
        Context r2 = r1.get();
    L12:
        if (r2 != null) goto L16;
        b();
        return;
    L16:
        if (j().isEmpty() == true) goto L30;
        h r3 = this.e;
        boolean r4 = true;
        if (r3 != null) goto L20;
    L22:
        r4 = false;
    L23:
        if (r4 == true) goto L31;
        com.duowan.hiyo.dress.innner.business.page.entrancedialog.recommond.b r5 = new com.duowan.hiyo.dress.innner.business.page.entrancedialog.recommond.b(r2, j(), false);
        r5.c(new DressDdlRecommendPresenter$showRecommendDialog$dialog$1$1(this));
        h r6 = this.e;
        if (r6 == null) goto L28;
        r6.x(r5);
    L28:
        i();
        return;
    L31:
        return;
    L20:
        if (r3.m() != true) goto L22;
    L30:
        return;
    L11:
        r2 = null;
        goto L12
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.entrancedialog.a
    public boolean c() {
        m.l("FTDressDdlRecommendPresenter", "onCheckShowDialog needRecommend: " + this.d.d() + ", ddlUri:  " + this.d.b(), new Object[0]);
        if (this.d.d() == true) goto L5;
    L9:
        return false;
    L5:
        if (TextUtils.isEmpty(this.d.b()) == true) goto L9;
        m();
        return true;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.entrancedialog.a
    public void d() {
        this.i = true;
        a();
    }
}
