package com.hgrouter.yyuri.handler;

import com.hgrouter.yyuri.c;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements a {

    @NotNull
    private final a a;

    @NotNull
    private final String b;

    @NotNull
    private final Regex c;

    @Override // com.hgrouter.yyuri.handler.a
    public void a(@NotNull c r4, boolean r5, @Nullable Object r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.base.a.b("RegexUriHandlerWrapper", "handle: " + r4.d(), new Object[0]);
        this.a.a(r4, r5, r6);
    }

    @Override // com.hgrouter.yyuri.handler.a
    public boolean b() {
        return this.a.b();
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final boolean d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "path");
        return this.c.matches(r2);
    }
}
