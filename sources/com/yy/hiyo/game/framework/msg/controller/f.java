package com.yy.hiyo.game.framework.msg.controller;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class f implements IComGameCallAppCallBack {

    @Nullable
    private String a;
    private long b;

    @NotNull
    private com.yy.hiyo.game.service.c c;
    public CocosProxyType d;

    public f(@Nullable String r2, long r3, @NotNull com.yy.hiyo.game.service.c r5) {
        Intrinsics.checkNotNullParameter(r5, "cocosService");
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    @NotNull
    public final CocosProxyType a() {
        CocosProxyType r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("event");
        return null;
    }

    public final void b(@NotNull CocosProxyType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack
    public <T> void callGame(T r14) {
        if ((r14 instanceof String) == false) goto L5;
        this.c.y8(this.a, this.b, a(), (String) r14);
        return;
    L5:
        if (r14 == 0) goto L9;
        this.c.Pf(this.a, this.b, a(), r14);
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack
    public long getId() {
        return IComGameCallAppCallBack.DefaultImpls.getId(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack
    public <T> void notifyGame(T r3, @NotNull AppNotifyGameDefine r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "baseGameNotify");
        CocosProxyType r6 = r4.getEvent();
        if (r6 == null) goto L6;
        int r7 = r6.getEvent();
        this.c.dv(this.a, r7, r3, Long.valueOf(r5));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack
    public <T> void notifyGameWithOutReg(T r9, @NotNull AppNotifyGameDefine r10, long r11) {
        Intrinsics.checkNotNullParameter(r10, "baseGameNotify");
        if ((r9 instanceof String) == false) goto L7;
        CocosProxyType r0 = r10.getEvent();
        if (r0 == null) goto L11;
        r0.getEvent();
        this.c.St(this.a, this.b, r10.getEvent(), (String) r9, Long.valueOf(r11));
        return;
    L11:
        return;
    L7:
        CocosProxyType r1 = r10.getEvent();
        if (r1 == null) goto L13;
        r1.getEvent();
        this.c.ym(this.a, this.b, r10.getEvent(), r9, Long.valueOf(r11));
        return;
    }
}
