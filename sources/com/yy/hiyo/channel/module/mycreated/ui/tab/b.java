package com.yy.hiyo.channel.module.mycreated.ui.tab;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface b {

    public static final class a {
        public static /* synthetic */ void a(b r0, com.yy.hiyo.channel.module.mycreated.data.a r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.V8(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: gotoParty");
        }
    }

    void J1(@NotNull com.yy.hiyo.channel.module.mycreated.data.a r1);

    void K1(@Nullable com.yy.hiyo.channel.module.mycreated.data.a r1);

    void V8(@Nullable com.yy.hiyo.channel.module.mycreated.data.a r1);

    void X2(int r1);
}
