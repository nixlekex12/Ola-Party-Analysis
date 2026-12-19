package com.yy.im.pushnotify;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.comnotify.OutSideMsg;
import net.ihago.money.api.comnotify.OutSideMsgStyle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class i {

    @NotNull
    public static final i a = null;

    static {
        a = new i();
    }

    private i() {
    }

    @Nullable
    public final View a(@NotNull Context r5, @NotNull OutSideMsg r6, @NotNull com.yy.appbase.notify.c r7, @NotNull MessageToastView.c r8) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "info");
        Intrinsics.checkNotNullParameter(r7, "pushLayoutAnimateListener");
        Intrinsics.checkNotNullParameter(r8, "callback");
        Integer r0 = r6.style;
        int r1 = OutSideMsgStyle.kOutSideStyleNone.getValue();
        boolean r2 = true;
        if (r0 != null) goto L6;
    L8:
        int r3 = OutSideMsgStyle.kOutSideStyleNormal.getValue();
        if (r0 != null) goto L12;
    L14:
        r2 = false;
    L15:
        if (r2 == false) goto L18;
        h r4 = new h(r5, r6, r8);
        r4.setMPushLayoutAnimateListener(r7);
        return r4;
    L18:
        return null;
    L12:
        if (r0.intValue() != r3) goto L14;
    L6:
        if (r0.intValue() != r1) goto L8;
        goto L8
    }
}
