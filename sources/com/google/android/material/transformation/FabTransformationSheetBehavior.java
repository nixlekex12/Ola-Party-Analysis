package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.animation.Positioning;
import com.live.party.R;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    @Nullable
    private Map<View, Integer> importantForAccessibilityMap;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    private void updateImportantForAccessibility(@NonNull View r8, boolean r9) {
        ViewParent r0 = r8.getParent();
        if ((r0 instanceof CoordinatorLayout) == true) goto L5;
        return;
    L5:
        CoordinatorLayout r1 = (CoordinatorLayout) r0;
        int r2 = r1.getChildCount();
        if (r9 == false) goto L8;
        this.importantForAccessibilityMap = new HashMap(r2);
    L8:
        int r3 = 0;
    L9:
        if (r3 >= r2) goto L28;
        View r4 = r1.getChildAt(r3);
        if ((r4.getLayoutParams() instanceof CoordinatorLayout.d) == true) goto L13;
    L15:
        boolean r5 = false;
    L16:
        if (r4 == r8) goto L27;
        if (r5 == true) goto L27;
        Map<View, Integer> r6 = this.importantForAccessibilityMap;
        if (r9 == true) goto L25;
        if (r6 == null) goto L27;
        if (r6.containsKey(r4) == false) goto L27;
        int r7 = this.importantForAccessibilityMap.get(r4).intValue();
    L26:
        ViewCompat.J0(r4, r7);
        goto L27
    L25:
        r6.put(r4, Integer.valueOf(r4.getImportantForAccessibility()));
        r7 = 4;
    L27:
        r3 = r3 + 1;
        goto L9
    L13:
        if ((((CoordinatorLayout.d) r4.getLayoutParams()).f() instanceof FabTransformationScrimBehavior) == false) goto L15;
        r5 = true;
        goto L16
    L28:
        if (r9 == true) goto L37;
        this.importantForAccessibilityMap = null;
        return;
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    @NonNull
    protected FabTransformationBehavior.FabTransformationSpec onCreateMotionSpec(Context r3, boolean r4) {
        if (r4 == false) goto L4;
        int r5 = R.animator.mtrl_fab_transformation_sheet_expand_spec;
    L5:
        FabTransformationBehavior.FabTransformationSpec r0 = new FabTransformationBehavior.FabTransformationSpec();
        r0.timings = MotionSpec.createFromResource(r3, r5);
        r0.positioning = new Positioning(17, 0.0f, 0.0f);
        return r0;
    L4:
        r5 = R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        goto L5
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    @CallSuper
    protected boolean onExpandedStateChange(@NonNull View r1, @NonNull View r2, boolean r3, boolean r4) {
        updateImportantForAccessibility(r2, r3);
        return super.onExpandedStateChange(r1, r2, r3, r4);
    }
}
