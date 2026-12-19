package com.yy.appbase.service;

import android.annotation.SuppressLint;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public class EmptyWindow extends DefaultWindow {

    @NotNull
    private final com.yy.framework.core.m a;

    public EmptyWindow(@NotNull String r2, @NotNull com.yy.framework.core.m r3, @Nullable Integer r4, @NotNull d r5) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "env");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r3.getContext(), r5, r2);
        this.a = r3;
        if (r4 == null) goto L5;
        r4.intValue();
        setBackgroundColor(r4.intValue());
    L5:
        r5.tO(new AnonymousClass2(this));
    }

    public /* synthetic */ EmptyWindow(String r1, com.yy.framework.core.m r2, Integer r3, d r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = ((h) ServiceManagerProxy.getService(h.class)).mN();
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = -1;
    L9:
        if ((r5 & 8) == 0) goto L11;
        r4 = new d(r2);
    L11:
        this(r1, r2, r3, r4);
    }

    public static /* synthetic */ void Ac(EmptyWindow r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = true;
    L6:
        r0.xc(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popWindow");
    }

    private static final void Bc(EmptyWindow r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isAttachedToWindow() == false) goto L6;
        r1.a.k2().p(r2, r1);
        return;
    }

    public static /* synthetic */ void uc(EmptyWindow r0, boolean r1) {
        Bc(r0, r1);
    }

    @NotNull
    public final com.yy.framework.core.m getEnv() {
        return this.a;
    }

    public boolean wc() {
        Ac(this, false, 1, null);
        return true;
    }

    public final void xc(final boolean r2) {
        com.yy.base.taskexecutor.u.W(new e(this, r2));
    }
}
