package com.hgrouter.lifecycle.flow;

import androidx.annotation.CallSuper;
import com.hgrouter.HgRouter;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class f extends e {
    private volatile boolean f;

    public f(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "taskName");
        Intrinsics.checkNotNullParameter(r4, "dependsOn");
        super(true, r3, r4, null);
    }

    public /* synthetic */ f(String r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        this(r1, r2);
    }

    private final boolean m() {
        Iterator<T> r0 = d().iterator();
    L3:
        boolean r2 = true;
    L5:
        if (r0.hasNext() == false) goto L12;
        String r3 = (String) r0.next();
        if (r2 == false) goto L11;
        if (a.i(HgRouter.e(), r3, false, 2, null).g() == true) goto L3;
    L11:
        r2 = false;
        goto L5
    L12:
        return r2;
    }

    @Override // com.hgrouter.lifecycle.flow.e
    @CallSuper
    public void k() {
        this.f = true;
        if (e() != 2) goto L5;
        return;
    L5:
        if (m() == false) goto L9;
        com.yy.base.a.l("FlowTask", "Virtual Flow Task " + f() + " done", new Object[0]);
        l(2);
        HgRouter.e().p();
        HgRouter.e().n(f());
        return;
    }

    public final void n() {
        if (this.f == false) goto L6;
        k();
        return;
    }
}
