package com.yy.hiyo.newchannellist.v5.listui.eventtab.holder;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class EventBannerWrapper extends YYLinearLayout {
    @JvmOverloads
    public EventBannerWrapper(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int r1) {
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
