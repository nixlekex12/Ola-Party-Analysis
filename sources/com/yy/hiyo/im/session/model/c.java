package com.yy.hiyo.im.session.model;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends ChatSession<com.yy.hiyo.im.session.bean.a> {
    public c(@NotNull com.yy.hiyo.im.session.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, "mLastMessage");
        super(10, r2);
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        com.yy.hiyo.im.session.bean.a r0 = q();
        w0(true);
        T(1);
        v0(x0.k(R.string.title_bbs_active_notice));
        o0("-7");
        t0(r0.c() + r0.b());
        long r3 = (long) 1000;
        u0(r0.d() * r3);
        l0(r0.d() * r3);
        Z(R.drawable.icon_bbs_notice);
    }
}
