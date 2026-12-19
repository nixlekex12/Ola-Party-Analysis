package com.yy.appbase.unifyconfig.config;

import com.hiyo.grace.components.dispatcher.BizScenc;
import com.yy.appbase.unifyconfig.BssCode;
import kotlin.Result;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b5 extends a {
    private boolean a;

    @Nullable
    private com.yy.base.okhttp.duplicator.a.C0816a b;

    public b5() {
    }

    @Nullable
    public final com.yy.base.okhttp.duplicator.a.C0816a a() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GRACE_UNIQUE_REQUEST;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L8
        com.yy.base.okhttp.duplicator.a r3 = (com.yy.base.okhttp.duplicator.a) com.yy.base.utils.json.a.j(r2, com.yy.base.okhttp.duplicator.a.class);     // Catch: Throwable -> L8
        boolean r1 = r3.b();     // Catch: Throwable -> L8
        this.a = r1;     // Catch: Throwable -> L8
        if (r1 == false) goto L5;
        this.b = r3.a(Integer.valueOf(BizScenc.IMAGELOADER.group()));     // Catch: Throwable -> L8
    L6:
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L8
        return;
    L5:
        this.b = null;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        Result.a r4 = Result.Companion;
        Result.m826constructorimpl(kotlin.n.a(th));
    }
}
