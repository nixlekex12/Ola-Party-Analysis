package com.yy.base.ani;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    public static <T> ObjectAnimator a(T r0, Property<T, Float> r1, float... r2) {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(r0, r1, r2);
        b.e(r3);
        a.b(r3, r0, "");
        return r3;
    }

    public static ObjectAnimator b(Object r0, String r1, float... r2) {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(r0, r1, r2);
        b.e(r3);
        a.b(r3, r0, "");
        return r3;
    }

    public static ObjectAnimator c(Object r0, String r1, int... r2) {
        ObjectAnimator r3 = ObjectAnimator.ofInt(r0, r1, r2);
        b.e(r3);
        a.b(r3, r0, "");
        return r3;
    }

    @NonNull
    public static ObjectAnimator d(Object r1, PropertyValuesHolder... r2) {
        ObjectAnimator r3 = ObjectAnimator.ofPropertyValuesHolder(r1, r2);
        b.e(r3);
        a.b(r3, r1, "");
        return r3;
    }
}
