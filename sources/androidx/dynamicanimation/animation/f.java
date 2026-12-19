package androidx.dynamicanimation.animation;

import android.util.FloatProperty;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public abstract class f<T> {
    final String mPropertyName;

    static class a extends f<T> {
        final /* synthetic */ FloatProperty a;

        a(String r1, FloatProperty r2) {
            this.a = r2;
            super(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public float getValue(T r2) {
            return ((Float) d.a(this.a, r2)).floatValue();
        }

        @Override // androidx.dynamicanimation.animation.f
        public void setValue(T r2, float r3) {
            e.a(this.a, r2, r3);
        }
    }

    public f(String r1) {
        this.mPropertyName = r1;
    }

    @RequiresApi
    public static <T> f<T> createFloatPropertyCompat(FloatProperty r2) {
        return new a(c.a(r2), r2);
    }

    public abstract float getValue(T r1);

    public abstract void setValue(T r1, float r2);
}
