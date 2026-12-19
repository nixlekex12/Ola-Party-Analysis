package com.yy.hiyo.share.ui;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.socialplatformbase.callback.l;
import com.yy.socialplatformbase.data.ShareData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ClassComment"})
public final class ShareDialogWithRecentChat extends j {

    @NotNull
    private final com.yy.hiyo.share.base.f h;

    @NotNull
    private final com.yy.hiyo.share.base.c i;

    @NotNull
    private final l j;

    @Nullable
    private final com.yy.hiyo.share.base.g k;

    public ShareDialogWithRecentChat(@NotNull com.yy.hiyo.share.base.f r2, @Nullable List<com.yy.hiyo.share.base.a> r3, @NotNull com.yy.hiyo.share.base.c r4, @NotNull l r5, @Nullable com.yy.hiyo.share.base.g r6) {
        Intrinsics.checkNotNullParameter(r2, "sharePage");
        Intrinsics.checkNotNullParameter(r4, "shareService");
        Intrinsics.checkNotNullParameter(r5, "dataBuilder");
        super(r3);
        this.h = r2;
        this.i = r4;
        this.j = r5;
        this.k = r6;
    }

    public static /* synthetic */ void g(ShareDialogWithRecentChat r0, int r1) {
        l(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.share.base.g h(ShareDialogWithRecentChat r0) {
        return r0.k;
    }

    public static final /* synthetic */ l i(ShareDialogWithRecentChat r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.yy.hiyo.share.base.c j(ShareDialogWithRecentChat r0) {
        return r0.i;
    }

    private final void k() {
        final h r0 = new h();
        RecentChatView r1 = (RecentChatView) c().findViewById(R.id.recentChatView);
        r1.setData(r0.d());
        r1.setOnUserClick(new ShareDialogWithRecentChat$initViewModel$1(this, r0));
        e(new k(this));
    }

    private static final void l(final ShareDialogWithRecentChat r3, final int r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        l r0 = r3.j;
        ShareData.b r1 = ShareData.builder();
        Intrinsics.checkNotNullExpressionValue(r1, "builder()");
        r0.a(r4, r1, new ShareDialogWithRecentChat$initViewModel$2$1(r3, r4));
    }

    private final void m() {
        if (Intrinsics.c(this.h.cE(), "bbs") == false) goto L14;
        int r0 = (w0.i() / 5) - w0.d(5.0f);
        LinearLayout r1 = this.b;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.getChildCount() <= 0) goto L19;
        int r2 = 0;
        int r3 = this.b.getChildCount();
    L9:
        if (r2 >= r3) goto L20;
        View r4 = this.b.getChildAt(r2);
        if (r4 == null) goto L13;
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        r5.width = r0;
        r4.setLayoutParams(r5);
    L13:
        r2 = r2 + 1;
        goto L9
    L20:
        return;
    L19:
        return;
    }

    @Override // com.yy.hiyo.share.ui.j
    protected int b() {
        return R.layout.dialog_share_recent_chat;
    }

    @Override // com.yy.hiyo.share.ui.j, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r1) {
        super.init(r1);
        k();
        m();
    }
}
