package com.yy.hiyo.component.publicscreen;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class q0 extends com.yy.hiyo.component.publicscreen.theme.a {
    private boolean c;
    private boolean d;

    public q0(int r2, boolean r3, boolean r4, @NotNull com.yy.hiyo.component.publicscreen.theme.c r5) {
        Intrinsics.checkNotNullParameter(r5, "delegate");
        super(r2, r5);
        this.c = r3;
        this.d = r4;
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.a, com.yy.hiyo.component.publicscreen.theme.c
    @Nullable
    public com.yy.hiyo.component.publicscreen.theme.h d(@Nullable String r4) {
        if (e() == false) goto L9;
        if (Intrinsics.c("msg_background", r4) == false) goto L9;
        return new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_text_msg_4d000000), null, 2, null);
    L9:
        return super.d(r4);
    }

    public boolean e() {
        throw null;
    }
}
