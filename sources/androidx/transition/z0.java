package androidx.transition;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class z0 extends y {
    private static final String[] a = null;

    static {
        a = new String[]{"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};
    }

    public z0() {
    }

    private static int d(b0 r2, int r3) {
        if (r2 != null) goto L5;
        return -1;
    L5:
        int[] r4 = (int[]) r2.a.get("android:visibilityPropagation:center");
        if (r4 != null) goto L9;
        return -1;
    L9:
        return r4[r3];
    }

    @Override // androidx.transition.y
    public void a(b0 r7) {
        View r0 = r7.b;
        Integer r1 = (Integer) r7.a.get("android:visibility:visibility");
        if (r1 != null) goto L5;
        r1 = Integer.valueOf(r0.getVisibility());
    L5:
        r7.a.put("android:visibilityPropagation:visibility", r1);
        int[] r2 = {r4, 0};
        r0.getLocationOnScreen(r2);
        int r4 = r2[0] + Math.round(r0.getTranslationX());
        r2[0] = r4 + (r0.getWidth() / 2);
        int r5 = r2[1] + Math.round(r0.getTranslationY());
        r2[1] = r5;
        r2[1] = r5 + (r0.getHeight() / 2);
        r7.a.put("android:visibilityPropagation:center", r2);
    }

    @Override // androidx.transition.y
    public String[] b() {
        return a;
    }

    public int e(b0 r3) {
        if (r3 != null) goto L5;
        return 8;
    L5:
        Integer r4 = (Integer) r3.a.get("android:visibilityPropagation:visibility");
        if (r4 != null) goto L9;
        return 8;
    L9:
        return r4.intValue();
    }

    public int f(b0 r2) {
        return d(r2, 0);
    }

    public int g(b0 r2) {
        return d(r2, 1);
    }
}
