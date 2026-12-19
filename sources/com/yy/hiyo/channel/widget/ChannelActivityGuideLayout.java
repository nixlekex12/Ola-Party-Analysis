package com.yy.hiyo.channel.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelActivityGuideLayout extends YYFrameLayout implements View.OnClickListener {

    @Nullable
    private View.OnClickListener a;

    public ChannelActivityGuideLayout(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public ChannelActivityGuideLayout(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public ChannelActivityGuideLayout(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        LayoutInflater.from(getContext()).inflate(R.layout.layout_channel_activity_guide, this);
        setOnClickListener(this);
    }

    @Nullable
    public final View.OnClickListener getClickListener() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r2) {
        View.OnClickListener r0 = this.a;
        if (r0 == null) goto L6;
        r0.onClick(r2);
        return;
    }

    public final void setClickListener(@Nullable View.OnClickListener r1) {
        this.a = r1;
    }
}
