package com.yy.hiyo.component.publicscreen.theme.themepack;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends com.yy.hiyo.component.publicscreen.theme.a {
    public d(int r2, @NotNull com.yy.hiyo.component.publicscreen.theme.c r3) {
        Intrinsics.checkNotNullParameter(r3, "delegate");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.a, com.yy.hiyo.component.publicscreen.theme.c
    @Nullable
    public com.yy.hiyo.component.publicscreen.theme.h d(@Nullable String r4) {
        if (r4 == null) goto L26;
        switch(r4.hashCode()) {
            case -1283575455: goto L22;
            case -319233443: goto L17;
            case 277395517: goto L12;
            case 289657637: goto L7;
            default: goto L26;
        };
    L7:
        if (r4.equals("msg_text_image_text") == false) goto L26;
        com.yy.hiyo.component.publicscreen.theme.h r5 = new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.color_222222));
        r5.k(x0.b(R.color.color_335aff));
        return r5;
    L12:
        if (r4.equals("msg_text_image_bg") == false) goto L26;
        return new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_basic_msg), null, 2, null);
    L17:
        if (r4.equals("msg_sys_text") == false) goto L26;
        return new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_crawler_sys_text), Integer.valueOf(R.color.color_666666));
    L22:
        if (r4.equals("msg_nick") == false) goto L26;
        return new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.white));
    L26:
        return super.d(r4);
    }
}
