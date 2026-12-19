package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Property;
import androidx.annotation.AnimatorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleableRes;
import androidx.collection.h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MotionSpec {
    private final h<String, PropertyValuesHolder[]> propertyValues;
    private final h<String, MotionTiming> timings;

    public MotionSpec() {
        this.timings = new h();
        this.propertyValues = new h();
    }

    private static void addInfoFromAnimator(@NonNull MotionSpec r2, Animator r3) {
        if ((r3 instanceof ObjectAnimator) == false) goto L7;
        ObjectAnimator r4 = (ObjectAnimator) r3;
        r2.setPropertyValues(r4.getPropertyName(), r4.getValues());
        r2.setTiming(r4.getPropertyName(), MotionTiming.createFromAnimator(r4));
        return;
    L7:
        throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + r3);
    }

    @NonNull
    private PropertyValuesHolder[] clonePropertyValuesHolder(@NonNull PropertyValuesHolder[] r4) {
        PropertyValuesHolder[] r0 = new PropertyValuesHolder[r4.length];
        int r1 = 0;
    L4:
        if (r1 >= r4.length) goto L6;
        r0[r1] = r4[r1].clone();
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @Nullable
    public static MotionSpec createFromAttribute(@NonNull Context r1, @NonNull TypedArray r2, @StyleableRes int r3) {
        if (r2.hasValue(r3) == false) goto L8;
        int r4 = r2.getResourceId(r3, 0);
        if (r4 != 0) goto L7;
        return null;
    L7:
        return createFromResource(r1, r4);
    L8:
        return null;
    }

    @Nullable
    public static MotionSpec createFromResource(@NonNull Context r3, @AnimatorRes int r4) {
        Animator r5 = AnimatorInflater.loadAnimator(r3, r4);     // Catch: Exception -> L11
        if ((r5 instanceof AnimatorSet) == true) goto L6;
        if (r5 == null) goto L10;
        ArrayList r1 = new ArrayList();     // Catch: Exception -> L11
        r1.add(r5);     // Catch: Exception -> L11
        return createSpecFromAnimators(r1);
    L10:
        return null;
    L6:
        return createSpecFromAnimators(((AnimatorSet) r5).getChildAnimations());
    L11:
        e = move-exception;
        Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(r4), e);
        return null;
    }

    @NonNull
    private static MotionSpec createSpecFromAnimators(@NonNull List<Animator> r4) {
        MotionSpec r0 = new MotionSpec();
        int r1 = r4.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        addInfoFromAnimator(r0, r4.get(r2));
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    public boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof MotionSpec) == true) goto L10;
        return false;
    L10:
        return this.timings.equals(((MotionSpec) r2).timings);
    }

    @NonNull
    public <T> ObjectAnimator getAnimator(@NonNull String r2, @NonNull T r3, @NonNull Property<T, ?> r4) {
        ObjectAnimator r5 = ObjectAnimator.ofPropertyValuesHolder(r3, getPropertyValues(r2));
        r5.setProperty(r4);
        getTiming(r2).apply(r5);
        return r5;
    }

    @NonNull
    public PropertyValuesHolder[] getPropertyValues(String r2) {
        if (hasPropertyValues(r2) == false) goto L7;
        return clonePropertyValuesHolder(this.propertyValues.get(r2));
    L7:
        throw new IllegalArgumentException();
    }

    public MotionTiming getTiming(String r2) {
        if (hasTiming(r2) == false) goto L7;
        return this.timings.get(r2);
    L7:
        throw new IllegalArgumentException();
    }

    public long getTotalDuration() {
        int r0 = this.timings.size();
        long r1 = 0;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L5;
        MotionTiming r4 = this.timings.p(r3);
        r1 = Math.max(r1, r4.getDelay() + r4.getDuration());
        r3 = r3 + 1;
        goto L3
    L5:
        return r1;
    }

    public boolean hasPropertyValues(String r2) {
        if (this.propertyValues.get(r2) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean hasTiming(String r2) {
        if (this.timings.get(r2) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return this.timings.hashCode();
    }

    public void setPropertyValues(String r2, PropertyValuesHolder[] r3) {
        this.propertyValues.put(r2, r3);
    }

    public void setTiming(String r2, @Nullable MotionTiming r3) {
        this.timings.put(r2, r3);
    }

    @NonNull
    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.timings + "}\n";
    }
}
