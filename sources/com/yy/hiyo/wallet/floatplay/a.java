package com.yy.hiyo.wallet.floatplay;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements Runnable {

    @NotNull
    private final com.yy.hiyo.wallet.base.floatplay.e a;

    @NotNull
    private final g b;

    @NotNull
    private final InterfaceC2475a c;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.floatplay.a$a, reason: collision with other inner class name */
    public interface InterfaceC2475a {
        void a(@NotNull a r1);
    }

    public a(@NotNull com.yy.hiyo.wallet.base.floatplay.e r2, @NotNull g r3, @NotNull InterfaceC2475a r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "timeoutCallback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final g a() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.wallet.base.floatplay.e b() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public void run() {
        m.l("FloatPlayPlayList", "timeout %s", new Object[]{this.a});
        this.c.a(this);
    }
}
