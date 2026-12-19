package com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SearchTabPage extends YYConstraintLayout {
    public SearchTabPage(@Nullable Context r1) {
        super(r1);
    }

    public SearchTabPage(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public SearchTabPage(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @NotNull
    public abstract String getTabName();

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public abstract void r3(@NotNull String r1);

    public abstract void search(@NotNull String r1);
}
