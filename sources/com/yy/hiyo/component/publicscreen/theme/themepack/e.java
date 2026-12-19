package com.yy.hiyo.component.publicscreen.theme.themepack;

import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends com.yy.hiyo.component.publicscreen.theme.a {
    public e(int r2, @NotNull com.yy.hiyo.component.publicscreen.theme.c r3) {
        Intrinsics.checkNotNullParameter(r3, "delegate");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.a, com.yy.hiyo.component.publicscreen.theme.c
    @Nullable
    public com.yy.hiyo.component.publicscreen.theme.h d(@Nullable String r3) {
        if (Intrinsics.c(r3, "msg_nick") == false) goto L7;
        return new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.white));
    L7:
        return super.d(r3);
    }
}
