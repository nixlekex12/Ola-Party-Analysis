package com.yy.hiyo.gamelist.main.h5tab;

import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class e implements View.OnLayoutChangeListener {

    @NotNull
    private final View a;
    private boolean b;

    public e(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "webView");
        this.a = r2;
        r2.addOnLayoutChangeListener(this);
    }

    private final void a() {
        ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().setDividerVisible(this.a.canScrollVertically(-1));
    }

    public final void b() {
        this.b = false;
    }

    public final void c() {
        this.b = true;
        a();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(@Nullable View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        if (this.b == false) goto L6;
        a();
        return;
    }
}
