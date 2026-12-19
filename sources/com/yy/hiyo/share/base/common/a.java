package com.yy.hiyo.share.base.common;

import com.yy.base.taskexecutor.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    public static void a(@NotNull Runnable r1) {
        if (u.O() == false) goto L5;
        r1.run();
        return;
    L5:
        u.W(r1);
    }
}
