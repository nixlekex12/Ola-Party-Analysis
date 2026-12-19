package com.duowan.hiyo.dress.innner.business.diy.service;

import com.duowan.hiyo.dress.base.diy.bean.DiyModuleData;
import com.duowan.hiyo.dress.base.diy.bean.c;
import com.duowan.hiyo.dress.base.diy.bean.i;
import com.duowan.hiyo.dress.innner.business.diy.util.DiyResourceUploader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.n;
import com.yy.base.logger.m;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.proto.r;
import commodity.CommodityReward;
import commodity.CommodityType;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.diyshirt.GetMaterialReq;
import net.ihago.money.api.diyshirt.UploadConfigReq;
import net.ihago.money.api.diyshirt.UploadReq;
import net.ihago.money.api.globalmetadata.CreateUGCCommodityReq;
import net.ihago.money.api.globalmetadata.Resource;
import net.ihago.money.api.globalmetadata.ResourceType;
import net.ihago.money.api.globalmetadata.UGCInfo;
import net.ihago.money.api.globalmetadata.UGCResource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DiyDataService implements com.duowan.hiyo.dress.base.diy.b, t {

    @NotNull
    public static final a g = null;

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @Nullable
    private com.duowan.hiyo.virtualmall.resource.a d;

    @NotNull
    private final DiyModuleData f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends DiyResourceUploader.b {
        final /* synthetic */ com.yy.appbase.callback.b<i> c;

        b(com.yy.appbase.callback.b<i> r1) {
            this.c = r1;
        }

        @Override // com.duowan.hiyo.dress.innner.business.diy.util.DiyResourceUploader.b
        public void c(@NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r5, "picUrl");
            Intrinsics.checkNotNullParameter(r6, "gameUrl");
            m.l("DiyDataService", "onSuccess picUrl " + r5 + " gameUrl " + r6, new Object[0]);
            this.c.O1(new i(r5, r6), new Object[0]);
        }

        @Override // com.duowan.hiyo.dress.innner.business.diy.util.DiyResourceUploader.b
        public void d() {
            this.c.W8(-2, "onUploadFailc", new Object[0]);
            m.l("DiyDataService", "onUploadFail", new Object[0]);
        }
    }

    static {
        g = new a(null);
    }

    public DiyDataService() {
        this.a = k.b(DiyDataService$rpcService$2.INSTANCE);
        this.b = k.b(DiyDataService$page$2.INSTANCE);
        this.c = k.b(DiyDataService$diyResourceUploader$2.INSTANCE);
        this.f = new DiyModuleData();
        z.i().p(e.s, this);
    }

    public static final /* synthetic */ com.duowan.hiyo.virtualmall.resource.a b(DiyDataService r0) {
        return r0.d;
    }

    public static final /* synthetic */ DiyModuleData c(DiyDataService r0) {
        return r0.f;
    }

    public static final /* synthetic */ r.d d(DiyDataService r0) {
        return r0.i();
    }

    public static final /* synthetic */ void e(DiyDataService r0, r.d r1, Page r2) {
        r0.n(r1, r2);
    }

    public static final /* synthetic */ List f(DiyDataService r0, List r1) {
        return r0.s(r1);
    }

    private final DiyResourceUploader h() {
        return (DiyResourceUploader) this.c.getValue();
    }

    private final r.d i() {
        return (r.d) this.b.getValue();
    }

    private final net.ihago.money.api.diyshirt.a l() {
        return (net.ihago.money.api.diyshirt.a) this.a.getValue();
    }

    private final void n(r.d r5, Page r6) {
        if (r6 != null) goto L4;
        long r0 = 0;
        r5.a = 0;
        r5.b = 0;
        r5.c = 20;
    L5:
        r5.d = r0;
        return;
    L4:
        Long r1 = r6.snap;
        Intrinsics.checkNotNullExpressionValue(r1, "serverPage.snap");
        r5.a = r1.longValue();
        Long r2 = r6.offset;
        Intrinsics.checkNotNullExpressionValue(r2, "serverPage.offset");
        r5.b = r2.longValue();
        Long r3 = r6.limit;
        Intrinsics.checkNotNullExpressionValue(r3, "serverPage.limit");
        r5.c = r3.longValue();
        Long r7 = r6.total;
        Intrinsics.checkNotNullExpressionValue(r7, "serverPage.total");
        r0 = r7.longValue();
        goto L5
    }

    static /* synthetic */ void p(DiyDataService r0, r.d r1, Page r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r2 = null;
    L5:
        r0.n(r1, r2);
    }

    private final com.duowan.hiyo.virtualmall.resource.a q(CommodityReward r5) {
        Long r1 = r5.commodity_id;
        Intrinsics.checkNotNullExpressionValue(r1, "commodity_id");
        long r2 = r1.longValue();
        CommodityType r6 = r5.commodity_type;
        Intrinsics.checkNotNullExpressionValue(r6, "commodity_type");
        return new com.duowan.hiyo.virtualmall.resource.a(r2, r6);
    }

    private final List<com.duowan.hiyo.virtualmall.resource.a> s(List<CommodityReward> r3) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(q((CommodityReward) r4.next()));
        goto L4
    L6:
        return r0;
    }

    @Override // com.duowan.hiyo.dress.base.diy.b
    public void Je(final boolean r4, @Nullable final com.yy.base.callback.a<n<String>> r5) {
        if (r4 == true) goto L4;
        p(this, i(), null, 1, null);
    L4:
        l().a(new GetMaterialReq(r.z(i()))).a().a(new DiyDataService$reqMaterial$1(this, r4, r5));
    }

    @Override // com.duowan.hiyo.dress.base.diy.b
    public void Ly(boolean r2) {
        if (r2 == false) goto L4;
    L6:
        l().c(new UploadConfigReq()).a().a(new DiyDataService$getConfig$1(this)).a(DiyDataService$getConfig$2.INSTANCE);
        return;
    L4:
        if (this.f.getColorList().isEmpty() == true) goto L6;
    }

    @Override // com.duowan.hiyo.dress.base.diy.b
    public void VJ(@NotNull com.duowan.hiyo.virtualmall.resource.a r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        this.d = r2;
    }

    @Override // com.duowan.hiyo.dress.base.diy.b
    public void ZE(final boolean r17, @NotNull final String r18, @NotNull final String r19, @Nullable final com.yy.appbase.callback.b<com.duowan.hiyo.virtualmall.resource.a> r20) {
        Intrinsics.checkNotNullParameter(r18, "picResourceUrl");
        Intrinsics.checkNotNullParameter(r19, "gameResourceUrl");
        if (this.d != null) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        ResourceType r2 = ResourceType.ResourceTypeZip;
        r0.add(new UGCResource(new Resource(r19, r2, r2.getValue(), ""), ""));
        com.duowan.hiyo.virtualmall.resource.a r3 = this.d;
        Intrinsics.e(r3);
        CommodityType r9 = CommodityType.fromValue(r3.a());
        com.duowan.hiyo.virtualmall.resource.a r4 = this.d;
        Intrinsics.e(r4);
        int r10 = r4.a();
        com.duowan.hiyo.virtualmall.resource.a r5 = this.d;
        Intrinsics.e(r5);
        Long r11 = Long.valueOf(r5.b());
        ResourceType r6 = ResourceType.ResourceTypePng;
        Resource r14 = new Resource(r18, r6, r6.getValue(), "");
        com.duowan.hiyo.virtualmall.resource.a r7 = this.d;
        Intrinsics.e(r7);
        CreateUGCCommodityReq r1 = new CreateUGCCommodityReq(r9, r10, r11, 0L, 0L, r14, new UGCInfo(Long.valueOf(r7.b()), this.f.getSelectColor(), r0));
        l().b(new UploadReq(r1, Boolean.valueOf(r17))).a().a(new DiyDataService$publishDiyDress$1(r20, this, r17, r18, r19)).a(new DiyDataService$publishDiyDress$2(r20));
    }

    @Override // com.duowan.hiyo.dress.base.diy.b
    @Nullable
    public com.duowan.hiyo.virtualmall.resource.a fK() {
        return this.d;
    }

    @Override // com.duowan.hiyo.dress.base.diy.b
    public void fM(@NotNull c r4, @NotNull com.yy.appbase.callback.b<i> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r5, "callback");
        String r0 = r4.a();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L20;
        String r3 = r4.b();
        if (r3 != null) goto L13;
    L16:
        if (r1 == true) goto L20;
        h().j(r4, new b(r5));
        return;
    L13:
        if (r3.length() == 0) goto L16;
        r1 = false;
    L20:
        r5.W8(-1, "error path is empty", new Object[0]);
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @Override // com.duowan.hiyo.dress.base.diy.b
    @NotNull
    public DiyModuleData getData() {
        return this.f;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r7) {
        if (r7 != null) goto L5;
    L7:
        boolean r8 = false;
    L8:
        if (r8 == true) goto L10;
        return;
    L10:
        if (com.yy.appbase.account.b.n() <= 0) goto L14;
        m.l("DiyDataService", "N_LOGIN_ACCOUNT_CHANGED getConfig", new Object[0]);
        Ly(true);
        return;
    L14:
        return;
    L5:
        if (r7.a != e.s) goto L7;
        r8 = true;
        goto L8
    }

    @Override // com.duowan.hiyo.dress.base.diy.b
    public void r() {
        this.d = null;
    }
}
