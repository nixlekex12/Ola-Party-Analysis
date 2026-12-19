package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.yy.hiyo.bbs.bussiness.common.RoomCardView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class ShareChannelSectionView$normalRoomView$2 extends Lambda implements Function0<RoomCardView> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ShareChannelSectionView this$0;

    ShareChannelSectionView$normalRoomView$2(Context r1, ShareChannelSectionView r2) {
        this.$context = r1;
        this.this$0 = r2;
        super(0);
    }

    public static /* synthetic */ void a(ShareChannelSectionView r0, View r1) {
        invoke$lambda$1$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$1$lambda$0(ShareChannelSectionView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r2 = ShareChannelSectionView.s(r0);
        if (r2 == null) goto L6;
        r2.Fe();
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final RoomCardView invoke() {
        RoomCardView r6 = new RoomCardView(this.$context, null, 0, 6, null);
        final ShareChannelSectionView r0 = this.this$0;
        r6.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        r6.setOnClickListener(new r(r0));
        return r6;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ RoomCardView invoke() {
        return invoke();
    }
}
