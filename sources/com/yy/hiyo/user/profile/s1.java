package com.yy.hiyo.user.profile;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class s1 {

    @NotNull
    public static final s1 a = null;

    static {
        a = new s1();
    }

    private s1() {
    }

    public final void a(@NotNull me.drakeet.multitype.f r3, @NotNull q0 r4) {
        Intrinsics.checkNotNullParameter(r3, "adapter");
        Intrinsics.checkNotNullParameter(r4, "callback");
        r3.w(com.yy.hiyo.user.profile.bean.b.class, new p1(r4));
        r3.w(a.class, new q1());
    }
}
