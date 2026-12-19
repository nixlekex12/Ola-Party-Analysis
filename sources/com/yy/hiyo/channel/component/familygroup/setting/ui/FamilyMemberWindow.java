package com.yy.hiyo.channel.component.familygroup.setting.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class FamilyMemberWindow extends DefaultWindow {

    @NotNull
    private final FamilyMemberListPage a;

    public FamilyMemberWindow(@NotNull Context r9, @NotNull com.yy.hiyo.channel.component.familygroup.setting.callback.a r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "callback");
        super(r9, r10, AbstractWindow.WindowLayerType.USE_ALL_LAYER, "FamilyMemberWindow");
        FamilyMemberListPage r0 = new FamilyMemberListPage(r9, true, 0, r10, this);
        this.a = r0;
        getBaseLayer().addView(r0);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        return this.a.d4();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    public final boolean uc() {
        return this.a.N3();
    }

    public final void wc() {
        this.a.R3();
    }
}
