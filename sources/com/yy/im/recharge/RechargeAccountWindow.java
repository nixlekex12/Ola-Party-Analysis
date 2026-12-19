package com.yy.im.recharge;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.im.chatim.OfficialContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class RechargeAccountWindow extends DefaultWindow {

    @NotNull
    private RechargeAccountPage a;

    public RechargeAccountWindow(@NotNull Context r8, @NotNull g0 r9, @NotNull com.yy.im.module.room.callback.c r10, long r11, @NotNull OfficialContext r13) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "callback");
        Intrinsics.checkNotNullParameter(r10, "officialMsgUiCallback");
        Intrinsics.checkNotNullParameter(r13, "officialContext");
        super(r8, r9, "RechargeAccount");
        this.a = new RechargeAccountPage(r8, r10, r11, r13);
        getBaseLayer().addView(this.a);
    }

    @NotNull
    public final RechargeAccountPage getPager() {
        return this.a;
    }
}
