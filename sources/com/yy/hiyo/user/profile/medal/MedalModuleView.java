package com.yy.hiyo.user.profile.medal;

import android.content.Context;
import android.util.AttributeSet;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.user.databinding.e;
import com.yy.hiyo.user.profile.base.modulelist.BaseModuleListView;
import com.yy.hiyo.user.profile.k2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.medal.EntranceType;
import net.ihago.money.api.medal.GetMiniCardMedalsReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class MedalModuleView extends BaseModuleListView {
    public MedalModuleView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        String r4 = x0.k(R.string.profile_medal_title);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.profile_medal_title)");
        setTitle(r4);
    }

    public static final /* synthetic */ e pc(MedalModuleView r0) {
        return r0.getBinding();
    }

    public static final /* synthetic */ String qc(MedalModuleView r0, long r1, String r3) {
        return r0.uc(r1, r3);
    }

    private final String uc(long r3, String r5) {
        String r4 = t1.a(r5, "uid", "" + r3);
        Intrinsics.checkNotNullExpressionValue(r4, "addParam(url, \"uid\", \"\" + uid)");
        return r4;
    }

    @Override // com.yy.hiyo.user.profile.base.modulelist.BaseModuleListView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.user.profile.base.modulelist.BaseModuleListView
    protected void jc(@NotNull com.yy.hiyo.user.profile.base.modulelist.a r5) {
        Intrinsics.checkNotNullParameter(r5, "bean");
        super.jc(r5);
        if (com.yy.appbase.account.b.n() != getUid()) goto L5;
        int r6 = 1;
    L6:
        k2.t("profile_achievement_click", r6);
        return;
    L5:
        r6 = 2;
        goto L6
    }

    @Override // com.yy.hiyo.user.profile.base.modulelist.BaseModuleListView
    public void lc() {
        GetMiniCardMedalsReq r0 = new GetMiniCardMedalsReq.Builder().uid(Long.valueOf(getUid())).entrance(Integer.valueOf(EntranceType.EntranceTypeBigCard.getValue())).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.money.api.medal.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.money.api.medal.a) ((l) r2)).a(r0).a().a(new MedalModuleView$requestData$1(this)).a(new MedalModuleView$requestData$2(this));
    }
}
