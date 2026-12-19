package com.yy.base.memoryrecycle.views;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class m extends androidx.recyclerview.widget.g {

    @Nullable
    private final String a;

    @Nullable
    private c b;

    public m(@Nullable String r1) {
        this.a = r1;
    }

    @Nullable
    public final String a() {
        return this.a;
    }

    public final void b(@Nullable c r1) {
        this.b = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void onAnimationFinished(@NotNull RecyclerView.a0 r2) {
        Intrinsics.checkNotNullParameter(r2, "viewHolder");
        super.onAnimationFinished(r2);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void runPendingAnimations() {
        super.runPendingAnimations();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        boolean r3 = true;
        com.yy.base.a.c("DefaultItemAnimator", this.a + " runPendingAnimations", new Object[]{e});
        Log.e("DefaultItemAnimator", this.a + " runPendingAnimations", e);
        if (this.b == null) goto L16;
        c r1 = this.b;
        if (r1 != null) goto L10;
    L12:
        r3 = false;
    L13:
        if (r3 == false) goto L16;
        com.yy.base.a.c("DefaultItemAnimator", "runPendingAnimations crash has handle!!!", new Object[0]);
        return;
    L10:
        if (r1.a() != true) goto L12;
    L16:
        throw e;
    }
}
