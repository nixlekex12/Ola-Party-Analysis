package com.yy.hiyo.user.profile;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements q0 {
    final /* synthetic */ MyJoinChannelsContainer a;

    h(MyJoinChannelsContainer r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.user.profile.q0
    public void a(@NotNull com.yy.hiyo.user.profile.bean.b r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        MyJoinChannelsContainer.a r0 = MyJoinChannelsContainer.t3(this.a);
        if (r0 == null) goto L6;
        r0.d2(r2);
        return;
    }
}
