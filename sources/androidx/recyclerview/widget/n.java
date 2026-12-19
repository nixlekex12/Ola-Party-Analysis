package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
class n implements m {
    static final m a = null;

    static {
        a = new n();
    }

    n() {
    }

    private static float e(RecyclerView r5, View r6) {
        int r0 = r5.getChildCount();
        float r1 = 0.0f;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L11;
        View r3 = r5.getChildAt(r2);
        if (r3 == r6) goto L10;
        float r4 = ViewCompat.A(r3);
        if (r4 <= r1) goto L10;
        r1 = r4;
    L10:
        r2 = r2 + 1;
        goto L3
    L11:
        return r1;
    }

    @Override // androidx.recyclerview.widget.m
    public void a(View r1) {
    }

    @Override // androidx.recyclerview.widget.m
    public void b(Canvas r1, RecyclerView r2, View r3, float r4, float r5, int r6, boolean r7) {
        if (r7 == true) goto L4;
    L6:
        r3.setTranslationX(r4);
        r3.setTranslationY(r5);
        return;
    L4:
        if (r3.getTag(R.id.item_touch_helper_previous_elevation) != null) goto L6;
        Float r8 = Float.valueOf(ViewCompat.A(r3));
        ViewCompat.G0(r3, e(r2, r3) + 1.0f);
        r3.setTag(R.id.item_touch_helper_previous_elevation, r8);
        goto L6
    }

    @Override // androidx.recyclerview.widget.m
    public void c(View r4) {
        Object r1 = r4.getTag(R.id.item_touch_helper_previous_elevation);
        if ((r1 instanceof Float) == false) goto L5;
        ViewCompat.G0(r4, ((Float) r1).floatValue());
    L5:
        r4.setTag(R.id.item_touch_helper_previous_elevation, null);
        r4.setTranslationX(0.0f);
        r4.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.m
    public void d(Canvas r1, RecyclerView r2, View r3, float r4, float r5, int r6, boolean r7) {
    }
}
