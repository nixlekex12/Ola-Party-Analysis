package com.yy.hiyo.im.session.ui.window.chattab.view;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.yy.base.logger.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends l.e {
    private boolean a;

    @Nullable
    private InterfaceC1973a b;

    /* JADX INFO: renamed from: com.yy.hiyo.im.session.ui.window.chattab.view.a$a, reason: collision with other inner class name */
    public interface InterfaceC1973a {
        void a(int r1, int r2);
    }

    public a() {
    }

    public final void a(boolean r1) {
        this.a = r1;
    }

    public final void b(@Nullable InterfaceC1973a r1) {
        this.b = r1;
    }

    @Override // androidx.recyclerview.widget.l.e
    public void clearView(@NotNull RecyclerView r2, @NotNull RecyclerView.a0 r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        Intrinsics.checkNotNullParameter(r3, "viewHolder");
        super.clearView(r2, r3);
    }

    @Override // androidx.recyclerview.widget.l.e
    public int getMovementFlags(@NotNull RecyclerView r2, @NotNull RecyclerView.a0 r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        Intrinsics.checkNotNullParameter(r3, "viewHolder");
        return l.e.makeMovementFlags(15, 0);
    }

    @Override // androidx.recyclerview.widget.l.e
    public boolean isLongPressDragEnabled() {
        return this.a;
    }

    @Override // androidx.recyclerview.widget.l.e
    public boolean onMove(@NotNull RecyclerView r3, @NotNull RecyclerView.a0 r4, @NotNull RecyclerView.a0 r5) {
        Intrinsics.checkNotNullParameter(r3, "recyclerView");
        Intrinsics.checkNotNullParameter(r4, "viewHolder");
        Intrinsics.checkNotNullParameter(r5, "target");
        int r6 = r4.getAdapterPosition();
        int r7 = r5.getAdapterPosition();
        m.l(com.yy.appbase.extensions.b.a(this), "onMove fromPos = " + r6 + ", toPos = " + r7, new Object[0]);
        InterfaceC1973a r8 = this.b;
        if (r8 == null) goto L7;
        r8.a(r6, r7);
        return true;
    L7:
        return true;
    }

    @Override // androidx.recyclerview.widget.l.e
    public void onSelectedChanged(@Nullable RecyclerView.a0 r1, int r2) {
        super.onSelectedChanged(r1, r2);
    }

    @Override // androidx.recyclerview.widget.l.e
    public void onSwiped(@NotNull RecyclerView.a0 r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "viewHolder");
    }
}
