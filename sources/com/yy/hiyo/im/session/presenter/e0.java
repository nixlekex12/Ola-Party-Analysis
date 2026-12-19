package com.yy.hiyo.im.session.presenter;

import android.view.View;
import com.yy.hiyo.im.session.model.ChatSession;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 extends f {

    @NotNull
    private final com.yy.hiyo.im.session.bean.f d;

    @NotNull
    private final com.yy.hiyo.im.session.bean.e f;

    public e0() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(20, com.yy.hiyo.im.session.model.o.class, com.yy.hiyo.im.session.model.p.class);
    }

    @Override // com.yy.hiyo.im.session.h
    @NotNull
    public com.yy.hiyo.im.session.bean.e c() {
        return this.f;
    }

    @Override // com.yy.hiyo.im.session.h
    public long f(@Nullable ChatSession<?> r3) {
        if ((r3 instanceof com.yy.hiyo.im.session.model.e0) == true) goto L7;
        return 0;
    L7:
        return ((com.yy.hiyo.im.session.model.e0) r3).Q0();
    }

    @Override // com.yy.hiyo.im.session.h
    @NotNull
    public com.yy.hiyo.im.session.bean.f i() {
        return this.d;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void m(@Nullable ChatSession<?> r1, @Nullable View r2, int r3, int r4) {
        super.m(r1, r2, r3, r4);
    }
}
