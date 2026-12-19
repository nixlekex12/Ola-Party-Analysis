package com.yy.hiyo.channel.component.familygroup.setting.ui.edit;

import android.content.Context;
import android.view.View;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.familygroup.setting.callback.a;
import com.yy.hiyo.channel.component.familygroup.setting.ui.FamilyMemberListPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyEditMemberWindow extends DefaultWindow {

    @NotNull
    private final FamilyMemberListPage a;

    public FamilyEditMemberWindow(@NotNull Context r8, int r9, @NotNull a r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r10, "callback");
        super(r8, r10, "FamilyEditWindow");
        FamilyMemberListPage r0 = new FamilyMemberListPage(r8, true, r9, r10, this);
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
