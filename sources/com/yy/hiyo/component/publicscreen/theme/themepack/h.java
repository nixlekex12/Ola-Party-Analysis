package com.yy.hiyo.component.publicscreen.theme.themepack;

import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x0;
import com.yy.hiyo.component.publicscreen.r0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class h extends r0 {
    public h(int r3, @NotNull com.yy.hiyo.component.publicscreen.theme.c r4) {
        Intrinsics.checkNotNullParameter(r4, "delegate");
        super(r3, true, false, r4);
    }

    @Override // com.yy.hiyo.component.publicscreen.r0, com.yy.hiyo.component.publicscreen.theme.d
    public boolean b() {
        return false;
    }

    @Override // com.yy.hiyo.component.publicscreen.r0, com.yy.hiyo.component.publicscreen.q0, com.yy.hiyo.component.publicscreen.theme.a, com.yy.hiyo.component.publicscreen.theme.c
    @Nullable
    public com.yy.hiyo.component.publicscreen.theme.h d(@Nullable String r5) {
        if (r5 == null) goto L24;
        switch(r5.hashCode()) {
            case -1987905805: goto L19;
            case -1283575455: goto L15;
            case -1283399893: goto L11;
            case 154592495: goto L7;
            default: goto L24;
        };
    L7:
        if (r5.equals("msg_btn_join_channel") == false) goto L24;
        return new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_ffef16_5dp), Integer.valueOf(R.color.black));
    L11:
        if (r5.equals("msg_text") == false) goto L24;
        com.yy.hiyo.component.publicscreen.theme.h r6 = new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.white));
        r6.k(x0.b(R.color.color_33eaff));
        r6.l(12);
        r6.h(CommonExtensionsKt.d(2).intValue());
        return r6;
    L15:
        if (r5.equals("msg_nick") == false) goto L24;
        com.yy.hiyo.component.publicscreen.theme.h r7 = new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.color_80ffffff));
    L22:
        r7.l(12);
        return r7;
    L19:
        if (r5.equals("msg_distance") == false) goto L24;
        r7 = new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.color_80ffffff));
    L24:
        return super.d(r5);
    }
}
