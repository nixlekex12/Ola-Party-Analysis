package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class a {
    private static final ViewGroup.MarginLayoutParams b = null;
    private LinearLayoutManager a;

    /* JADX INFO: renamed from: androidx.viewpager2.widget.a$a, reason: collision with other inner class name */
    class C0094a implements Comparator<int[]> {
        final /* synthetic */ a a;

        C0094a(a r1) {
            this.a = r1;
        }

        public int a(int[] r2, int[] r3) {
            return r2[0] - r3[0];
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(int[] r1, int[] r2) {
            return a(r1, r2);
        }
    }

    static {
        ViewGroup.MarginLayoutParams r0 = new ViewGroup.MarginLayoutParams(-1, -1);
        b = r0;
        r0.setMargins(0, 0, 0, 0);
    }

    a(@NonNull LinearLayoutManager r1) {
        this.a = r1;
    }

    private boolean a() {
        int r0 = this.a.getChildCount();
        if (r0 != 0) goto L6;
        return true;
    L6:
        if (this.a.getOrientation() != 0) goto L8;
        boolean r2 = true;
    L9:
        int[][] r4 = (int[][]) Array.newInstance(Integer.TYPE, new int[]{r0, 2});
        int r5 = 0;
    L10:
        if (r5 >= r0) goto L28;
        View r6 = this.a.getChildAt(r5);
        if (r6 == null) goto L27;
        ViewGroup.LayoutParams r7 = r6.getLayoutParams();
        if ((r7 instanceof ViewGroup.MarginLayoutParams) == false) goto L16;
        ViewGroup.MarginLayoutParams r8 = (ViewGroup.MarginLayoutParams) r7;
    L17:
        int[] r9 = r4[r5];
        if (r2 == false) goto L20;
        int r10 = r6.getLeft();
        int r11 = r8.leftMargin;
    L21:
        r9[0] = r10 - r11;
        int[] r12 = r4[r5];
        if (r2 == false) goto L24;
        int r13 = r6.getRight();
        int r14 = r8.rightMargin;
    L25:
        r12[1] = r13 + r14;
        r5 = r5 + 1;
        goto L10
    L24:
        r13 = r6.getBottom();
        r14 = r8.bottomMargin;
        goto L25
    L20:
        r10 = r6.getTop();
        r11 = r8.topMargin;
        goto L21
    L16:
        r8 = b;
        goto L17
    L27:
        throw new IllegalStateException("null view contained in the view hierarchy");
    L28:
        Arrays.sort(r4, new C0094a(this));
        int r3 = 1;
    L29:
        if (r3 >= r0) goto L34;
        if (r4[r3 - 1][1] != r4[r3][0]) goto L32;
        r3 = r3 + 1;
        goto L29
    L32:
        return false;
    L34:
        int[] r15 = r4[0];
        int r16 = r15[1];
        int r17 = r15[0];
        int r18 = r16 - r17;
        if (r17 <= 0) goto L37;
    L40:
        return false;
    L37:
        if (r4[r0 - 1][1] < r18) goto L40;
        return true;
    L8:
        r2 = false;
        goto L9
    }

    private boolean b() {
        int r0 = this.a.getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (c(this.a.getChildAt(r2)) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private static boolean c(View r5) {
        if ((r5 instanceof ViewGroup) == false) goto L15;
        ViewGroup r6 = (ViewGroup) r5;
        LayoutTransition r0 = r6.getLayoutTransition();
        if (r0 != null) goto L7;
    L9:
        int r1 = r6.getChildCount();
        int r3 = 0;
    L10:
        if (r3 >= r1) goto L15;
        if (c(r6.getChildAt(r3)) == true) goto L13;
        r3 = r3 + 1;
        goto L10
    L13:
        return true;
    L7:
        if (r0.isChangingLayout() == false) goto L9;
        return true;
    L15:
        return false;
    }

    boolean d() {
        if (a() == false) goto L7;
        if (this.a.getChildCount() <= 1) goto L7;
    L9:
        return false;
    L7:
        if (b() == false) goto L9;
        return true;
    }
}
