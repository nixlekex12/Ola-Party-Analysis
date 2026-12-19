package com.yy.hiyo.bbs.bussiness.post.channelpost.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.BaseStatusLayout;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class NoDataView extends BaseStatusLayout {
    public NoDataView(@Nullable Context r1) {
        super(r1);
    }

    public NoDataView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public NoDataView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    public NoDataView(@Nullable Context r2, @NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "btnView");
        super(r2);
        setStatusTextVisibility(false);
        gc(r3);
    }

    @Override // com.yy.appbase.ui.widget.status.BaseStatusLayout
    protected int getStatusIcon() {
        return R.drawable.ic_post_publish_guide;
    }

    @Override // com.yy.appbase.ui.widget.status.BaseStatusLayout
    @NotNull
    protected String getStatusText() {
        String r0 = x0.k(R.string.channel_post_empty_text);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.channel_post_empty_text)");
        return r0;
    }

    @Override // com.yy.appbase.ui.widget.status.BaseStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setStatusDesc(@Nullable String r1) {
        setStatusText(r1);
    }
}
