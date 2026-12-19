package com.google.android.material.animation;

import android.util.Property;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
public class ChildrenAlphaProperty extends Property<ViewGroup, Float> {
    public static final Property<ViewGroup, Float> CHILDREN_ALPHA = null;

    static {
        CHILDREN_ALPHA = new ChildrenAlphaProperty("childrenAlpha");
    }

    private ChildrenAlphaProperty(String r2) {
        super(Float.class, r2);
    }

    @NonNull
    /* JADX INFO: renamed from: get, reason: avoid collision after fix types in other method */
    public Float get2(@NonNull ViewGroup r2) {
        Float r3 = (Float) r2.getTag(R.id.mtrl_internal_children_alpha_tag);
        if (r3 == null) goto L6;
        return r3;
    L6:
        return Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    @NonNull
    public /* bridge */ /* synthetic */ Float get(@NonNull ViewGroup r1) {
        return get2(r1);
    }

    /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
    public void set2(@NonNull ViewGroup r4, @NonNull Float r5) {
        float r6 = r5.floatValue();
        r4.setTag(R.id.mtrl_internal_children_alpha_tag, Float.valueOf(r6));
        int r0 = r4.getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r4.getChildAt(r1).setAlpha(r6);
        r1 = r1 + 1;
        goto L3
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(@NonNull ViewGroup r1, @NonNull Float r2) {
        set2(r1, r2);
    }
}
