package com.yy.hiyo.component.publicscreen.theme;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends a implements b {
    public f(int r2, @NotNull c r3) {
        Intrinsics.checkNotNullParameter(r3, "delegate");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.a, com.yy.hiyo.component.publicscreen.theme.c
    @Nullable
    public h d(@Nullable String r4) {
        if (Intrinsics.c("msg_background", r4) == false) goto L7;
        return new h(x0.e(R.drawable.bg_c_text_msg_4d000000), null, 2, null);
    L7:
        return super.d(r4);
    }
}
