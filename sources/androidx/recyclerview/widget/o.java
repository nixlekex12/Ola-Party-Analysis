package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class o {
    boolean a;
    int b;
    int c;
    int d;
    int e;
    int f;
    int g;
    boolean h;
    boolean i;

    o() {
        this.a = true;
    }

    boolean a(RecyclerView.x r2) {
        int r0 = this.c;
        if (r0 >= 0) goto L5;
    L7:
        return false;
    L5:
        if (r0 >= r2.c()) goto L7;
        return true;
    }

    View b(RecyclerView.s r3) {
        View r4 = r3.o(this.c);
        this.c += this.d;
        return r4;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.b + ", mCurrentPosition=" + this.c + ", mItemDirection=" + this.d + ", mLayoutDirection=" + this.e + ", mStartLine=" + this.f + ", mEndLine=" + this.g + '}';
    }
}
