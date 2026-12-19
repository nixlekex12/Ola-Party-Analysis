package com.yy.architecture;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.mvp.base.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class a extends CommonStatusLayout {

    @NotNull
    private final x lifecycleOwner;

    public a(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.lifecycleOwner = new x(null, 1, null);
    }

    @NotNull
    public final x getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.lifecycleOwner.E0(Lifecycle.Event.ON_START);
        this.lifecycleOwner.E0(Lifecycle.Event.ON_RESUME);
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.lifecycleOwner.E0(Lifecycle.Event.ON_PAUSE);
        this.lifecycleOwner.E0(Lifecycle.Event.ON_STOP);
    }
}
