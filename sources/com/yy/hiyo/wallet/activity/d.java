package com.yy.hiyo.wallet.activity;

import com.yy.base.env.m;
import com.yy.base.utils.d1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d {
    @NotNull
    public static final com.yy.hiyo.wallet.base.e a() {
        if (m.e == true) goto L11;
        if (d1.g(com.yy.appbase.d.g, false) == true) goto L11;
        if (d1.g("close_channel_bottom_activity", false) == true) goto L11;
        return new a();
    L11:
        return new e();
    }
}
