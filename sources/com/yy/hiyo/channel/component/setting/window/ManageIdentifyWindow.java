package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.setting.controller.l0;
import com.yy.hiyo.channel.component.setting.page.h2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ManageIdentifyWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final h2 a;

    public ManageIdentifyWindow(@NotNull Context r2, @NotNull l0 r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "controller");
        super(r2, r3, "ManageIdentifyWindow");
        h2 r0 = new h2(r2, r3);
        this.a = r0;
        getBaseLayer().addView(r0);
    }

    @NotNull
    public final h2 getPage() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.uc();
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
