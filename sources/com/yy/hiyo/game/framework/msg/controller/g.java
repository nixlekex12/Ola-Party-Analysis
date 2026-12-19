package com.yy.hiyo.game.framework.msg.controller;

import com.yy.base.logger.m;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements IComGameCallAppCallBack {
    private final int a;

    @NotNull
    private final com.yy.hiyo.game.service.c b;

    @NotNull
    private final String c;
    public String d;
    private long e;

    public g(int r2, @NotNull com.yy.hiyo.game.service.c r3) {
        Intrinsics.checkNotNullParameter(r3, "callGameService");
        this.a = r2;
        this.b = r3;
        this.c = "CallGameByType";
    }

    @NotNull
    public final String a() {
        String r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("type");
        return null;
    }

    public final void b(long r1) {
        this.e = r1;
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack
    public <T> void callGame(T r6) {
        if ((r6 instanceof Map) == false) goto L13;
        com.yy.hiyo.game.service.c r0 = this.b;     // Catch: Exception -> L10
        String r1 = a();     // Catch: Exception -> L10
        if ((r6 instanceof Map) == false) goto L7;
        Map<String, Object> r7 = (Map) r6;     // Catch: Exception -> L10
    L8:
        r0.dK(r1, r7, this.a);     // Catch: Exception -> L10
        return;
    L7:
        r7 = null;
    L10:
        e = move-exception;
        m.d(this.c, "tag:" + this.a + ", e:" + e, new Object[0]);
        return;
    L13:
        if ((r6 instanceof String) == false) goto L15;
        this.b.Il(a(), (String) r6, this.a, Long.valueOf(getId()));
        return;
    L15:
        this.b.kb(a(), r6, this.a, Long.valueOf(getId()));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack
    public long getId() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack
    public <T> void notifyGame(T r3, @NotNull AppNotifyGameDefine r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "baseGameNotify");
        if ((r3 instanceof String) == false) goto L5;
        this.b.Il(r4.getType(), (String) r3, this.a, Long.valueOf(r5));
        return;
    L5:
        boolean r0 = r3 instanceof Map;
        if (r0 == false) goto L12;
        com.yy.hiyo.game.service.c r6 = this.b;
        String r7 = r4.getType();
        if (r0 == false) goto L10;
        Map<String, Object> r8 = (Map) r3;
    L11:
        r6.dK(r7, r8, this.a);
        return;
    L10:
        r8 = null;
        goto L11
    L12:
        this.b.kb(r4.getType(), r3, this.a, Long.valueOf(r5));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack
    public <T> void notifyGameWithOutReg(T r2, @NotNull AppNotifyGameDefine r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "baseGameNotify");
        notifyGame(r2, r3, r4);
    }
}
