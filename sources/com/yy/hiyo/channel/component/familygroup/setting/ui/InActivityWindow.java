package com.yy.hiyo.channel.component.familygroup.setting.ui;

import android.content.Context;
import android.view.View;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class InActivityWindow extends DefaultWindow {

    @NotNull
    private final FamilyMemberListPage a;

    public InActivityWindow(@NotNull Context r8, @NotNull com.yy.hiyo.channel.component.familygroup.setting.callback.a r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "callback");
        super(r8, r9, "FamilyInActivityWindow");
        FamilyMemberListPage r0 = new FamilyMemberListPage(r8, false, 2, r9, this);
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
}
