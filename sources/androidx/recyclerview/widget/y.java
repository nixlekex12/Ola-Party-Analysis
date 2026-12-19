package androidx.recyclerview.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class y extends RecyclerView.ItemAnimator {
    boolean mSupportsChangeAnimations;

    public y() {
        this.mSupportsChangeAnimations = true;
    }

    public abstract boolean animateAdd(RecyclerView.a0 r1);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean animateAppearance(@NonNull RecyclerView.a0 r7, @Nullable RecyclerView.ItemAnimator.c r8, @NonNull RecyclerView.ItemAnimator.c r9) {
        if (r8 == null) goto L10;
        int r2 = r8.a;
        int r4 = r9.a;
        if (r2 != r4) goto L8;
        if (r8.b == r9.b) goto L10;
    L8:
        return animateMove(r7, r2, r8.b, r4, r9.b);
    L10:
        return animateAdd(r7);
    }

    public abstract boolean animateChange(RecyclerView.a0 r1, RecyclerView.a0 r2, int r3, int r4, int r5, int r6);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean animateChange(@NonNull RecyclerView.a0 r8, @NonNull RecyclerView.a0 r9, @NonNull RecyclerView.ItemAnimator.c r10, @NonNull RecyclerView.ItemAnimator.c r11) {
        int r3 = r10.a;
        int r4 = r10.b;
        if (r9.shouldIgnore() == false) goto L5;
        int r12 = r10.a;
        int r6 = r10.b;
        int r5 = r12;
    L7:
        return animateChange(r8, r9, r3, r4, r5, r6);
    L5:
        int r13 = r11.a;
        r5 = r13;
        r6 = r11.b;
        goto L7
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean animateDisappearance(@NonNull RecyclerView.a0 r7, @NonNull RecyclerView.ItemAnimator.c r8, @Nullable RecyclerView.ItemAnimator.c r9) {
        int r2 = r8.a;
        int r3 = r8.b;
        View r10 = r7.itemView;
        if (r9 != null) goto L5;
        int r0 = r10.getLeft();
    L6:
        int r4 = r0;
        if (r9 != null) goto L9;
        int r11 = r10.getTop();
    L10:
        int r5 = r11;
        if (r7.isRemoved() == true) goto L17;
        if (r2 != r4) goto L14;
        if (r3 == r5) goto L17;
    L14:
        r10.layout(r4, r5, r10.getWidth() + r4, r10.getHeight() + r5);
        return animateMove(r7, r2, r3, r4, r5);
    L17:
        return animateRemove(r7);
    L9:
        r11 = r9.b;
        goto L10
    L5:
        r0 = r9.a;
        goto L6
    }

    public abstract boolean animateMove(RecyclerView.a0 r1, int r2, int r3, int r4, int r5);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean animatePersistence(@NonNull RecyclerView.a0 r7, @NonNull RecyclerView.ItemAnimator.c r8, @NonNull RecyclerView.ItemAnimator.c r9) {
        int r2 = r8.a;
        int r4 = r9.a;
        if (r2 != r4) goto L10;
        if (r8.b != r9.b) goto L10;
        dispatchMoveFinished(r7);
        return false;
    L10:
        return animateMove(r7, r2, r8.b, r4, r9.b);
    }

    public abstract boolean animateRemove(RecyclerView.a0 r1);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean canReuseUpdatedViewHolder(@NonNull RecyclerView.a0 r2) {
        if (this.mSupportsChangeAnimations == true) goto L5;
    L8:
        return true;
    L5:
        if (r2.isInvalid() == true) goto L8;
        return false;
    }

    public final void dispatchAddFinished(RecyclerView.a0 r1) {
        onAddFinished(r1);
        dispatchAnimationFinished(r1);
    }

    public final void dispatchAddStarting(RecyclerView.a0 r1) {
        onAddStarting(r1);
    }

    public final void dispatchChangeFinished(RecyclerView.a0 r1, boolean r2) {
        onChangeFinished(r1, r2);
        dispatchAnimationFinished(r1);
    }

    public final void dispatchChangeStarting(RecyclerView.a0 r1, boolean r2) {
        onChangeStarting(r1, r2);
    }

    public final void dispatchMoveFinished(RecyclerView.a0 r1) {
        onMoveFinished(r1);
        dispatchAnimationFinished(r1);
    }

    public final void dispatchMoveStarting(RecyclerView.a0 r1) {
        onMoveStarting(r1);
    }

    public final void dispatchRemoveFinished(RecyclerView.a0 r1) {
        onRemoveFinished(r1);
        dispatchAnimationFinished(r1);
    }

    public final void dispatchRemoveStarting(RecyclerView.a0 r1) {
        onRemoveStarting(r1);
    }

    public boolean getSupportsChangeAnimations() {
        return this.mSupportsChangeAnimations;
    }

    public void onAddFinished(RecyclerView.a0 r1) {
    }

    public void onAddStarting(RecyclerView.a0 r1) {
    }

    public void onChangeFinished(RecyclerView.a0 r1, boolean r2) {
    }

    public void onChangeStarting(RecyclerView.a0 r1, boolean r2) {
    }

    public void onMoveFinished(RecyclerView.a0 r1) {
    }

    public void onMoveStarting(RecyclerView.a0 r1) {
    }

    public void onRemoveFinished(RecyclerView.a0 r1) {
    }

    public void onRemoveStarting(RecyclerView.a0 r1) {
    }

    public void setSupportsChangeAnimations(boolean r1) {
        this.mSupportsChangeAnimations = r1;
    }
}
