package com.hago.android.discover.modules.match;

import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends YYConstraintLayout {

    @Nullable
    private com.hago.android.discover.modules.match.callback.a d;

    @Nullable
    protected final com.hago.android.discover.modules.match.callback.a getMViewCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setCallback(@NotNull com.hago.android.discover.modules.match.callback.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.d = r2;
    }

    protected final void setMViewCallback(@Nullable com.hago.android.discover.modules.match.callback.a r1) {
        this.d = r1;
    }
}
