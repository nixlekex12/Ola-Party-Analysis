package com.yy.hiyo.login.privacy;

import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    private final ABConfig<i> a;

    @NotNull
    private final Function0<Unit> b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    public a(@NotNull ABConfig<i> r3, @NotNull Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "abTest");
        Intrinsics.checkNotNullParameter(r4, "onUsable");
        this.a = r3;
        this.b = r4;
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.c = r0;
        if (r3.getTest() == null) goto L5;
        r4.invoke();
        return;
    L5:
        r0.d(r3);
    }

    public final void a() {
        this.c.a();
    }

    @KvoMethodAnnotation(name = "test", sourceClass = ABConfig.class, thread = 1)
    public final void onAbChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (this.a.getTest() == null) goto L6;
        this.b.invoke();
        return;
    }
}
