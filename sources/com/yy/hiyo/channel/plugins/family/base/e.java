package com.yy.hiyo.channel.plugins.family.base;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @Nullable
    private Function0<Unit> a;
    private boolean b;
    private boolean c;
    private boolean d;

    public e() {
        this.b = true;
        this.c = true;
        this.d = true;
    }

    private final void a() {
        boolean r1 = false;
        com.yy.base.logger.m.l("FamilyLevelTaskGuideData", "checkNeedGuide: isTaskGuideShowed=" + this.b + ", isDrawerGuideVisible=" + this.c + ", isChatWithOtherGuideVisible=" + this.d, new Object[0]);
        if (this.b == false) goto L5;
    L9:
        if (r1 == false) goto L14;
        Function0<Unit> r0 = this.a;
        if (r0 == null) goto L15;
        r0.invoke();
        return;
    L15:
        return;
    L14:
        return;
    L5:
        if (this.c == true) goto L9;
        if (this.d == true) goto L9;
        r1 = true;
        goto L9
    }

    public final void b(boolean r1) {
        this.d = r1;
        a();
    }

    public final void c(boolean r1) {
        this.c = r1;
        a();
    }

    public final void d(@Nullable Function0<Unit> r1) {
        this.a = r1;
        a();
    }

    public final void e(boolean r1) {
        this.b = r1;
        a();
    }
}
