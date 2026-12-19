package com.yy.hiyo.search.ui.newui;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class NSearchTabPage extends YYLinearLayout {
    private boolean a;

    public NSearchTabPage(@Nullable Context r1) {
        super(r1);
    }

    public NSearchTabPage(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public NSearchTabPage(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @NotNull
    public abstract String getTabName();

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final boolean r() {
        return this.a;
    }

    public abstract void s();

    public final void setCurrentTab(boolean r1) {
        this.a = r1;
    }

    public abstract void u(@NotNull String r1);
}
