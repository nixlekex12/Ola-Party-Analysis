package com.yy.hiyo.channel.module.follow.recommend;

import android.content.Context;
import android.widget.RelativeLayout;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FollowRecommendPanel extends com.yy.appbase.ui.panel.a {

    @Nullable
    private DefaultWindow a;

    public FollowRecommendPanel(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    public static final /* synthetic */ void U(FollowRecommendPanel r0) {
        r0.V();
    }

    private final void V() {
        DefaultWindow r0 = this.a;
        if (r0 == null) goto L8;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(this, true);
        return;
    L9:
        return;
    }

    public static /* synthetic */ void X(FollowRecommendPanel r0, DefaultWindow r1, List r2, boolean r3, String r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = true;
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = "";
    L8:
        r0.W(r1, r2, r3, r4);
    }

    public final void W(@NotNull DefaultWindow r6, @NotNull final List<a> r7, final boolean r8, @NotNull final String r9) {
        Intrinsics.checkNotNullParameter(r6, "window");
        Intrinsics.checkNotNullParameter(r7, "unFollowUsers");
        Intrinsics.checkNotNullParameter(r9, "gid");
        if (r7.size() >= 4) goto L5;
        int r0 = CommonExtensionsKt.d(70).intValue() * r7.size();
    L6:
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, r0 + CommonExtensionsKt.d(78).intValue());
        r1.addRule(12);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        FollowRecommendView r3 = new FollowRecommendView(r2, null, 2, null);
        setContent(r3, r1);
        r3.setData(r7);
        r3.setDismissListener(new FollowRecommendPanel$showPanel$1(this, r8, r9));
        r3.setFollowClickListener(new FollowRecommendPanel$showPanel$2(r8, r9));
        r3.setFollowAllClickListener(new FollowRecommendPanel$showPanel$3(r8, r9, r7));
        this.a = r6;
        e0 r10 = r6.getPanelLayer();
        if (r10 == null) goto L10;
        r10.xc(this, true);
        return;
    L10:
        return;
    L5:
        r0 = CommonExtensionsKt.d(256).intValue();
        goto L6
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
