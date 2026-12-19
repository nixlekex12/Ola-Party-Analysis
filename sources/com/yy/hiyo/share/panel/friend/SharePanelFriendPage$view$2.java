package com.yy.hiyo.share.panel.friend;

import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import me.drakeet.multitype.f;

/* JADX INFO: loaded from: classes9.dex */
final class SharePanelFriendPage$view$2 extends Lambda implements Function0<View> {
    final /* synthetic */ SharePanelFriendPage this$0;

    SharePanelFriendPage$view$2(SharePanelFriendPage r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(SharePanelFriendPage r0, int r1) {
        invoke$lambda$4$lambda$1$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$4$lambda$1$lambda$0(SharePanelFriendPage r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != 1) goto L6;
        SharePanelFriendPage.c(r1).e();
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final View invoke() {
        f r2 = null;
        View r0 = LayoutInflater.from(SharePanelFriendPage.a(this.this$0)).inflate(R.layout.share_panel_friend_page, null, false);
        final SharePanelFriendPage r1 = this.this$0;
        View r3 = r0.findViewById(R.id.status_layout);
        CommonStatusLayout r4 = (CommonStatusLayout) r3;
        r4.setRequestCallback(new e(r1));
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById<CommonStatu…          }\n            }");
        SharePanelFriendPage.e(r1, r4);
        RecyclerView r5 = (RecyclerView) r0.findViewById(R.id.rv_list);
        r5.setItemAnimator(null);
        r5.setLayoutManager(new LinearLayoutManager(r5.getContext()));
        f r6 = new f();
        r6.w(a.class, d.h.a(new SharePanelFriendPage$view$2$1$2$1$1(r1), null));
        SharePanelFriendPage.d(r1, r6);
        f r7 = SharePanelFriendPage.b(r1);
        if (r7 != null) goto L5;
        Intrinsics.x("listAdapter");
    L6:
        r5.setAdapter(r2);
        return r0;
    L5:
        r2 = r7;
        goto L6
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ View invoke() {
        return invoke();
    }
}
