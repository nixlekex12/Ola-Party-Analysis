package com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite;

import android.view.View;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class PkGamePanelContext extends PageMvpContext {

    @NotNull
    private final View l;

    public PkGamePanelContext(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "panel");
        super(r2, true);
        this.l = r2;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof PkGamePanelContext) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.l, ((PkGamePanelContext) r4).l) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.l.hashCode();
    }

    @Override // com.yy.hiyo.mvp.base.PageMvpContext
    @NotNull
    public String toString() {
        return "PkGamePanelContext(panel=" + this.l + ')';
    }
}
