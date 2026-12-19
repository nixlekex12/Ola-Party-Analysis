package com.yy.hiyo.cactivity.base.param;

import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @Nullable
    private final AbstractWindow a;
    private final boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public c(@Nullable AbstractWindow r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ c(AbstractWindow r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = false;
    L8:
        this(r1, r2);
    }

    @Nullable
    public final AbstractWindow a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }
}
