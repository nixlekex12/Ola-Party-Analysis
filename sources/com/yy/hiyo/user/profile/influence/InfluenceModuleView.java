package com.yy.hiyo.user.profile.influence;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.appbase.account.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.user.base.service.c;
import com.yy.hiyo.user.profile.base.modulelist.BaseModuleListView;
import com.yy.hiyo.user.profile.k2;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.growth.srv.influence.CAchieveInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class InfluenceModuleView extends BaseModuleListView {
    public InfluenceModuleView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        String r4 = x0.k(R.string.profile_influence_title);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.profile_influence_title)");
        setTitle(r4);
    }

    public static /* synthetic */ void pc(InfluenceModuleView r0, List r1) {
        qc(r0, r1);
    }

    private static final void qc(final InfluenceModuleView r7, List r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullExpressionValue(r8, "it");
        final ArrayList r0 = new ArrayList();
        Iterator r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L14;
        CAchieveInfo r1 = (CAchieveInfo) r9.next();
        if (b.n() == r7.getUid()) goto L11;
        Long r2 = r1.actual_level;
        Intrinsics.checkNotNullExpressionValue(r2, "info.actual_level");
        if (r2.longValue() > 0) goto L11;
        com.yy.hiyo.user.profile.base.modulelist.a r3 = null;
    L12:
        if (r3 == null) goto L4;
        r0.add(r3);
    L11:
        String r4 = r1.medal_url;
        Intrinsics.checkNotNullExpressionValue(r4, "info.medal_url");
        String r5 = r1.jump_url;
        Intrinsics.checkNotNullExpressionValue(r5, "info.jump_url");
        r3 = new com.yy.hiyo.user.profile.base.modulelist.a(r4, r5);
        goto L12
    L14:
        int r6 = 1;
        if ((!r0.isEmpty()) == false) goto L21;
        k.Y(r7);
        r7.setData(r0);
        r7.setTitleClickListener(new InfluenceModuleView$requestData$1$1(r0, r7));
        if (b.n() == r7.getUid()) goto L20;
        r6 = 2;
    L20:
        k2.t("profile_influence_show", r6);
        return;
    L21:
        k.E(r7);
    }

    @Override // com.yy.hiyo.user.profile.base.modulelist.BaseModuleListView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.user.profile.base.modulelist.BaseModuleListView
    protected void jc(@NotNull com.yy.hiyo.user.profile.base.modulelist.a r5) {
        Intrinsics.checkNotNullParameter(r5, "bean");
        super.jc(r5);
        if (b.n() != getUid()) goto L5;
        int r6 = 1;
    L6:
        k2.t("profile_influence_click", r6);
        return;
    L5:
        r6 = 2;
        goto L6
    }

    @Override // com.yy.hiyo.user.profile.base.modulelist.BaseModuleListView
    public void lc() {
        if (getUid() > 0) goto L5;
        return;
    L5:
        ((c) ServiceManagerProxy.getService(c.class)).ur(getUid(), new a(this));
    }
}
