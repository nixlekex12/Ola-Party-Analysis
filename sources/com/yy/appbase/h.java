package com.yy.appbase;

import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.hiyo.proto.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    @NotNull
    public static final h a = null;

    static {
        a = new h();
    }

    private h() {
    }

    public final void a(@Nullable String r3, long r4, boolean r6, long r7) {
        if (c1.d() == false) goto L5;
    L6:
        if (r6 == false) goto L8;
    L13:
        if (r6 == false) goto L15;
        String r8 = "0";
    L12:
        com.yy.yylite.commonbase.hiido.i.I(r3, r4, r8);
        return;
    L15:
        r8 = String.valueOf(r7);
        goto L12
    L8:
        if (r.o().v() == true) goto L10;
    L11:
        r8 = "250";
        goto L12
    L10:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L13;
    L5:
        if (d1.g("groupmetrics", false) == true) goto L6;
    }
}
