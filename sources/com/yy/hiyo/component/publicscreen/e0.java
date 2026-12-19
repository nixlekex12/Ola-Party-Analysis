package com.yy.hiyo.component.publicscreen;

import com.live.party.R;
import com.yy.base.utils.x0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 {

    @NotNull
    public static final e0 a = null;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;
    private static int f;

    static {
        a = new e0();
        b = x0.b(R.color.channel_chat_text_link);
        c = x0.b(R.color.color_ea7f07);
        d = x0.b(R.color.color_fed77a);
        e = x0.b(R.color.basic_pc_sys_highlight_text_color);
        f = 1;
    }

    private e0() {
    }

    public final int a() {
        if (f != 1) goto L7;
        return c;
    L7:
        return b;
    }

    public final int b() {
        if (f != 1) goto L7;
        return e;
    L7:
        return d;
    }

    public final void c(int r1) {
        f = r1;
    }
}
