package com.yy.hiyo.component.publicscreen;

import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class r0 extends q0 implements com.yy.hiyo.component.publicscreen.theme.d {
    private boolean e;
    private boolean f;

    public r0(int r2, boolean r3, boolean r4, @NotNull com.yy.hiyo.component.publicscreen.theme.c r5) {
        Intrinsics.checkNotNullParameter(r5, "delegate");
        super(r2, r3, r4, r5);
        this.e = r3;
        this.f = r4;
    }

    @Override // com.yy.hiyo.component.publicscreen.theme.d
    public boolean b() {
        return true;
    }

    @Override // com.yy.hiyo.component.publicscreen.q0, com.yy.hiyo.component.publicscreen.theme.a, com.yy.hiyo.component.publicscreen.theme.c
    @Nullable
    public com.yy.hiyo.component.publicscreen.theme.h d(@Nullable String r4) {
        if (r4 == null) goto L31;
        switch(r4.hashCode()) {
            case -702007947: goto L24;
            case -319233443: goto L17;
            case 1058039051: goto L12;
            case 1274842019: goto L7;
            default: goto L31;
        };
    L7:
        if (r4.equals("msg_share_bg") == false) goto L31;
        return new com.yy.hiyo.component.publicscreen.theme.h(null, null, 3, null);
    L12:
        if (r4.equals("msg_share_text") == false) goto L31;
        return new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.channel_chat_text_yellow));
    L17:
        if (r4.equals("msg_sys_text") == false) goto L31;
        if (e() == false) goto L31;
        return new com.yy.hiyo.component.publicscreen.theme.h(null, Integer.valueOf(R.color.white));
    L24:
        if (r4.equals("msg_sys_bg") == false) goto L31;
        if (e() == false) goto L31;
        return new com.yy.hiyo.component.publicscreen.theme.h(null, null, 3, null);
    L31:
        return super.d(r4);
    }

    @Override // com.yy.hiyo.component.publicscreen.q0
    public boolean e() {
        return this.e;
    }
}
