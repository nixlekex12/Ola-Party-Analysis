package com.yy.hiyo.user.profile.label;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ProfileLabelWindow extends DefaultWindow {

    @Nullable
    private n a;

    public ProfileLabelWindow(@NotNull Context r2, @NotNull g0 r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "uiCallBacks");
        Intrinsics.checkNotNullParameter(r4, "name");
        super(r2, r3, r4);
        getBaseLayer().addView(getProfileLabelView());
    }

    @NotNull
    public final n getProfileLabelView() {
        if (this.a != null) goto L5;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        this.a = new n(r1);
    L5:
        n r0 = this.a;
        Intrinsics.e(r0);
        return r0;
    }
}
