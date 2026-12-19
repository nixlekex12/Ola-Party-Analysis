package androidx.appcompat.graphics.drawable;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
@RestrictTo
class d extends b {
    private a n;
    private boolean o;

    static class a extends b.d {

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        int[][] f804J;

        a(a r1, d r2, Resources r3) {
            super(r1, r2, r3);
            if (r1 == null) goto L5;
            this.f804J = r1.f804J;
            return;
        L5:
            this.f804J = new int[f()][];
        }

        int A(int[] r5) {
            int[][] r0 = this.f804J;
            int r1 = h();
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L8;
            if (StateSet.stateSetMatches(r0[r2], r5) == true) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r2;
        L8:
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new d(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources r2) {
            return new d(this, r2);
        }

        @Override // androidx.appcompat.graphics.drawable.b.d
        public void o(int r3, int r4) {
            super.o(r3, r4);
            int[][] r5 = new int[r4][];
            System.arraycopy(this.f804J, 0, r5, 0, r3);
            this.f804J = r5;
        }

        @Override // androidx.appcompat.graphics.drawable.b.d
        void r() {
            int[][] r0 = this.f804J;
            int[][] r1 = new int[r0.length][];
            int r2 = r0.length - 1;
        L3:
            if (r2 < 0) goto L9;
            int[] r3 = this.f804J[r2];
            if (r3 == null) goto L7;
            int[] r4 = (int[]) r3.clone();
        L8:
            r1[r2] = r4;
            r2 = r2 - 1;
            goto L3
        L7:
            r4 = null;
            goto L8
        L9:
            this.f804J = r1;
        }

        int z(int[] r2, Drawable r3) {
            int r4 = a(r3);
            this.f804J[r4] = r2;
            return r4;
        }
    }

    d(@Nullable a r1) {
        if (r1 == null) goto L6;
        h(r1);
        return;
    }

    d(a r2, Resources r3) {
        h(new a(r2, this, r3));
        onStateChange(getState());
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    @RequiresApi
    public void applyTheme(@NonNull Resources.Theme r1) {
        super.applyTheme(r1);
        onStateChange(getState());
    }

    @Override // androidx.appcompat.graphics.drawable.b
    /* bridge */ /* synthetic */ b.d b() {
        return j();
    }

    @Override // androidx.appcompat.graphics.drawable.b
    void h(@NonNull b.d r2) {
        super.h(r2);
        if ((r2 instanceof a) == false) goto L6;
        this.n = (a) r2;
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    a j() {
        return new a(this.n, this, null);
    }

    int[] k(AttributeSet r9) {
        int r0 = r9.getAttributeCount();
        int[] r1 = new int[r0];
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r0) goto L17;
        int r5 = r9.getAttributeNameResource(r3);
        if (r5 == 0) goto L15;
        if (r5 == 16842960) goto L15;
        if (r5 == 16843161) goto L15;
        int r6 = r4 + 1;
        if (r9.getAttributeBooleanValue(r3, false) == true) goto L14;
        r5 = -r5;
    L14:
        r1[r4] = r5;
        r4 = r6;
    L15:
        r3 = r3 + 1;
        goto L3
    L17:
        return StateSet.trimStateSet(r1, r4);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (this.o == false) goto L5;
    L7:
        return this;
    L5:
        if (super.mutate() != this) goto L7;
        this.n.r();
        this.o = true;
        goto L7
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r3) {
        boolean r0 = super.onStateChange(r3);
        int r4 = this.n.A(r3);
        if (r4 >= 0) goto L6;
        r4 = this.n.A(StateSet.WILD_CARD);
    L6:
        if (g(r4) == true) goto L10;
        if (r0 == true) goto L10;
        return false;
    L10:
        return true;
    }
}
