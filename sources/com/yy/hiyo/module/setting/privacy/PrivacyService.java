package com.yy.hiyo.module.setting.privacy;

import android.content.Context;
import biz.UserInfo;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.u;
import com.yy.appbase.service.callback.v;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.privacy.PrivacyModuleData;
import com.yy.base.utils.d1;
import com.yy.hiyo.proto.p0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.GetPersonalizedRecomInfoReq;
import net.ihago.room.api.rrec.UpdatePersonalizedRecomInfoReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PrivacyService extends com.yy.appbase.service.b implements com.yy.appbase.service.privacy.a {

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final PrivacyModuleData c;

    public static final class a implements v {
        final /* synthetic */ boolean a;

        a(boolean r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(@Nullable String r3, long r4) {
            u.a(this, r3, r4);
            com.yy.base.logger.m.d("PrivacyService", "updateLinkHagoApps error: " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NotNull UserInfoKS r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            u.b(this, r4);
            com.yy.base.logger.m.l("PrivacyService", "updateLinkHagoApps success isNoLinkHagoAppsOn: " + com.yy.appbase.extensions.f.e(r4) + ", flatBit: " + r4.flatBit, new Object[0]);
            if (this.a == false) goto L6;
            d1.x("key_disable_link_hago_apps_time", System.currentTimeMillis());
            return;
        }
    }

    public PrivacyService(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = kotlin.k.a(LazyThreadSafetyMode.NONE, PrivacyService$keyShowRecommendClosedTip$2.INSTANCE);
        this.c = new PrivacyModuleData();
    }

    public static final /* synthetic */ String BO(PrivacyService r0) {
        return r0.tO();
    }

    private final String CO() {
        return (String) this.b.getValue();
    }

    @Override // com.yy.appbase.service.b
    protected void AO() {
        com.yy.base.logger.m.l(tO(), "reset module data.", new Object[0]);
        DO().setShowRecommendSwitch(false);
        DO().setRecommendStatus(false);
        DO().setForceRefreshHomeList(false);
    }

    @NotNull
    public PrivacyModuleData DO() {
        return this.c;
    }

    public void EO(boolean r13) {
        com.yy.base.logger.m.l(tO(), "updateLinkHagoApps isOn: " + r13, new Object[0]);
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r1, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        if (r13 == false) goto L5;
        long r6 = 1;
    L6:
        long r7 = (r6 << 15) | (r1.flatBit & (-32769));
        com.yy.base.logger.m.l("PrivacyService", "updateLinkHagoApps: " + r13 + ", from " + r1.flatBit + ", to " + r7, new Object[0]);
        ((g0) ServiceManagerProxy.getService(g0.class)).ar(new UserInfo.Builder().flag_bit(1L).build(), new UserInfo.Builder().flag_bit(Long.valueOf(r7)).build(), new a(r13));
        return;
    L5:
        r6 = 0;
        goto L6
    }

    @Override // com.yy.appbase.service.privacy.a
    public void G3() {
        com.yy.appbase.service.privacy.a.C0768a.a(this);
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return DO();
    }

    @Override // com.yy.appbase.service.privacy.a
    public boolean RJ() {
        return d1.g(CO(), false);
    }

    @Override // com.yy.appbase.service.privacy.a
    public void b5() {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        com.yy.base.logger.m.d(tO(), "user not logged in.", new Object[0]);
        return;
    L6:
        GetPersonalizedRecomInfoReq r0 = new GetPersonalizedRecomInfoReq.Builder().build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.room.api.rrec.b.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.room.api.rrec.b) ((com.yy.hiyo.proto.l) r2)).f(r0).a().a(new PrivacyService$requestRecommendInfo$1(this)).a(new PrivacyService$requestRecommendInfo$2(this));
    }

    @Override // com.yy.appbase.service.privacy.a
    public void go(final boolean r4) {
        UpdatePersonalizedRecomInfoReq r0 = new UpdatePersonalizedRecomInfoReq.Builder().recom_status(Boolean.valueOf(r4)).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.room.api.rrec.b.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.room.api.rrec.b) ((com.yy.hiyo.proto.l) r2)).o(r0).a().a(new PrivacyService$requestUpdateRecommendStatus$1(this, r4)).a(new PrivacyService$requestUpdateRecommendStatus$2(this, r4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.appbase.service.privacy.a
    public void hH() {
        Context r1 = getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "environment.context");
        PrivacyReadAgainView r0 = new PrivacyReadAgainView(r1, null, 2, 0 == true ? 1 : 0);
        r0.setOnOkClick(new PrivacyService$showReadAgainView$1(this));
        r0.show();
    }

    @Override // com.yy.appbase.service.privacy.a
    public void mC() {
        com.yy.appbase.service.privacy.a.C0768a.b(this);
    }

    @Override // com.yy.appbase.service.privacy.a
    public void zF(boolean r2) {
        d1.u(CO(), r2);
    }
}
