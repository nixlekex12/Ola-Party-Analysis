package com.yy.game.gamerecom.ui.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DownloadingView extends YYFrameLayout {

    @Nullable
    private final AttributeSet a;
    private EatBeansLoadingView b;

    @JvmOverloads
    public DownloadingView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public DownloadingView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = r3;
        gc();
    }

    public /* synthetic */ DownloadingView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void gc() {
        setBackgroundResource(R.drawable.shape_loading_view);
        EatBeansLoadingView r0 = new EatBeansLoadingView(getContext());
        r0.setViewColor(-1);
        r0.setEyeColor(-16776961);
        this.b = r0;
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, w0.d(20.0f), 17);
        r1.leftMargin = w0.d(10.0f);
        r1.rightMargin = w0.d(10.0f);
        View r2 = this.b;
        if (r2 != null) goto L5;
        Intrinsics.x("loadingView");
        r2 = null;
    L5:
        addView(r2, r1);
    }

    @Nullable
    public final AttributeSet getAttrs() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
