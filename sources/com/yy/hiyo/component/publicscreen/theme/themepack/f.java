package com.yy.hiyo.component.publicscreen.theme.themepack;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends com.yy.hiyo.component.publicscreen.theme.a {
    public f(int r2, @NotNull com.yy.hiyo.component.publicscreen.theme.c r3) {
        Intrinsics.checkNotNullParameter(r3, "delegate");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.a, com.yy.hiyo.component.publicscreen.theme.c
    @Nullable
    public com.yy.hiyo.component.publicscreen.theme.h d(@Nullable String r5) {
        if (r5 == null) goto L26;
        switch(r5.hashCode()) {
            case -1918988518: goto L21;
            case -1361616986: goto L16;
            case -1283399893: goto L12;
            case -58537885: goto L7;
            default: goto L26;
        };
    L7:
        if (r5.equals("msg_ticket_self_bg") == false) goto L26;
        return new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_basic_plan_self), null, 2, null);
    L12:
        if (r5.equals("msg_text") == false) goto L26;
        com.yy.hiyo.component.publicscreen.theme.h r6 = new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_basic_msg_family), Integer.valueOf(R.color.color_222222));
        r6.k(x0.b(R.color.color_335aff));
        r6.j(x0.e(R.drawable.bg_c_basic_self_msg));
        r6.i(Integer.valueOf(R.color.white));
        return r6;
    L16:
        if (r5.equals("msg_ticket_text_color") == false) goto L26;
        return new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.white));
    L21:
        if (r5.equals("msg_ticket_bg") == false) goto L26;
        return new com.yy.hiyo.component.publicscreen.theme.h(x0.e(R.drawable.bg_c_basic_plan_others), null, 2, null);
    L26:
        return super.d(r5);
    }
}
