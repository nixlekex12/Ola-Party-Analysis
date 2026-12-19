package com.yy.hiyo.channel.module.recommend.videoguide;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.appbase.ui.widget.RadiusCardView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class GuideContainerView extends RadiusCardView {

    @Nullable
    private c j;

    @JvmOverloads
    public GuideContainerView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public GuideContainerView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
    }

    public /* synthetic */ GuideContainerView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final void c() {
        this.j = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c r0 = this.j;
        if (r0 == null) goto L6;
        r0.a(8);
        return;
    }

    public final void setVisibilityChangeListener(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.j = r2;
    }
}
