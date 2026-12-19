package com.yy.hiyo.wallet.floatplay.handler;

import com.yy.hiyo.wallet.base.floatplay.FloatPlayType;
import com.yy.hiyo.wallet.base.floatplay.FromSource;
import com.yy.hiyo.wallet.base.floatplay.PlayState;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface f {
    void a();

    void b();

    @NotNull
    String c();

    @NotNull
    PlayState d();

    void destroy();

    boolean e();

    @NotNull
    FromSource f();

    void g();

    @NotNull
    FloatPlayType getType();
}
