package com.yy.framework.service;

import com.hgrouter.HgRouter;
import com.yy.framework.core.p;
import com.yy.framework.core.r;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements d, r.a {
    public a() {
    }

    @Override // com.yy.framework.service.d
    public <T extends com.yy.framework.core.b> void I(@NotNull List<Class<T>> r2) {
        Intrinsics.checkNotNullParameter(r2, "controllerClassList");
        e r0 = (e) HgRouter.g(e.class);
        if (r0 == null) goto L6;
        r0.I(r2);
        return;
    }

    @Override // com.yy.framework.service.d
    public <T extends com.yy.framework.core.b> void a0(@Nullable int[] r2, @Nullable int[] r3, @NotNull Class<T> r4, @Nullable p<T> r5) {
        Intrinsics.checkNotNullParameter(r4, "controllerClass");
        e r0 = (e) HgRouter.g(e.class);
        if (r0 == null) goto L6;
        r0.a0(r2, r3, r4, r5);
        return;
    }

    @Override // com.yy.framework.core.r.a
    public void onMsgHanderNotFind(int r2) {
        e r0 = (e) HgRouter.g(e.class);
        if (r0 == null) goto L6;
        r0.cg(r2);
        return;
    }

    @Override // com.yy.framework.service.d
    public boolean r2(int r4) {
        e r0 = (e) HgRouter.g(e.class);
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.r2(r4) != true) goto L7;
        return true;
    }
}
