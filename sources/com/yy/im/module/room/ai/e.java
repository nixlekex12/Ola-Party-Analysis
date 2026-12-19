package com.yy.im.module.room.ai;

import com.yy.base.logger.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class e implements com.yy.appbase.analogai.a {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    public e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "subTag");
        this.a = r2;
        this.b = "InnerAiBehaviorCallBack";
    }

    @Override // com.yy.appbase.analogai.a
    public void onError() {
        m.l(this.b + this.a, "onError", new Object[0]);
    }

    @Override // com.yy.appbase.analogai.a
    public void onSuccess() {
        m.l(this.b + this.a, "onSuccess", new Object[0]);
    }
}
