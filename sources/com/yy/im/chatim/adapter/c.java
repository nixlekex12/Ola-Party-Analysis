package com.yy.im.chatim.adapter;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.q;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends AbsMsgAdapter {
    public c(@NotNull com.yy.im.chatim.e r2, @NotNull List<com.yy.hiyo.im.base.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "msgModel");
        Intrinsics.checkNotNullParameter(r3, "listeners");
        super(r2, r3);
    }

    @Override // com.yy.im.chatim.adapter.AbsMsgAdapter, com.yy.im.chatim.inter.a
    public void b(@Nullable ImMessageDBBean r3) {
        super.b(r3);
        z.i().l(y.b(q.a, r3));
    }
}
