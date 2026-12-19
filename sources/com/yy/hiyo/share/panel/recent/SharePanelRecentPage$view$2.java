package com.yy.hiyo.share.panel.recent;

import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class SharePanelRecentPage$view$2 extends Lambda implements Function0<View> {
    final /* synthetic */ SharePanelRecentPage this$0;

    SharePanelRecentPage$view$2(SharePanelRecentPage r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(SharePanelRecentPage r0, int r1) {
        invoke$lambda$6$lambda$1$lambda$0(r0, r1);
    }

    public static /* synthetic */ void b(SharePanelRecentPage r0, i r1) {
        invoke$lambda$6$lambda$3$lambda$2(r0, r1);
    }

    private static final void invoke$lambda$6$lambda$1$lambda$0(SharePanelRecentPage r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != 1) goto L6;
        SharePanelRecentPage.c(r1).k();
        return;
    }

    private static final void invoke$lambda$6$lambda$3$lambda$2(SharePanelRecentPage r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        SharePanelRecentPage.c(r1).f();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final View invoke() {
        me.drakeet.multitype.f r2 = null;
        View r0 = LayoutInflater.from(SharePanelRecentPage.a(this.this$0)).inflate(R.layout.share_panel_recent_page, null, false);
        final SharePanelRecentPage r1 = this.this$0;
        View r4 = r0.findViewById(R.id.status_layout);
        CommonStatusLayout r5 = (CommonStatusLayout) r4;
        r5.setRequestCallback(new e(r1));
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById<CommonStatu…          }\n            }");
        SharePanelRecentPage.f(r1, r5);
        View r6 = r0.findViewById(R.id.refresh_layout);
        SmartRefreshLayout r7 = (SmartRefreshLayout) r6;
        r7.L(false);
        r7.R(new f(r1));
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById<SmartRefres…          }\n            }");
        SharePanelRecentPage.e(r1, r7);
        RecyclerView r3 = (RecyclerView) r0.findViewById(R.id.rv_list);
        r3.setItemAnimator(null);
        r3.setLayoutManager(new LinearLayoutManager(r3.getContext()));
        me.drakeet.multitype.f r8 = new me.drakeet.multitype.f();
        r8.w(a.class, d.h.a(new SharePanelRecentPage$view$2$1$3$1$1(r1), null));
        SharePanelRecentPage.d(r1, r8);
        me.drakeet.multitype.f r9 = SharePanelRecentPage.b(r1);
        if (r9 != null) goto L5;
        Intrinsics.x("listAdapter");
    L6:
        r3.setAdapter(r2);
        return r0;
    L5:
        r2 = r9;
        goto L6
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ View invoke() {
        return invoke();
    }
}
