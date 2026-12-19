package com.yy.hiyo.component.publicscreen;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class InterceptPublicScreenPresenter extends PublicScreenPresenter {

    @Nullable
    private com.yy.hiyo.channel.cbase.publicscreen.callback.f A;

    public InterceptPublicScreenPresenter() {
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    protected boolean Bg(@NotNull BaseImMsg r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "section");
        com.yy.hiyo.channel.cbase.publicscreen.callback.f r0 = this.A;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == false) goto L10;
        return true;
    L10:
        return super.Bg(r4, r5);
    L5:
        if (r0.a(r4, r5) != true) goto L7;
        r1 = true;
        goto L7
    }

    public final void oh(@Nullable com.yy.hiyo.channel.cbase.publicscreen.callback.f r1) {
        this.A = r1;
    }
}
