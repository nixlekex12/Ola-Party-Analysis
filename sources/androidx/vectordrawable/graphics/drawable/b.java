package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    Animatable2.AnimationCallback mPlatformCallback;

    class a extends Animatable2.AnimationCallback {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        public void onAnimationEnd(Drawable r2) {
            this.a.onAnimationEnd(r2);
        }

        public void onAnimationStart(Drawable r2) {
            this.a.onAnimationStart(r2);
        }
    }

    public b() {
    }

    @RequiresApi
    Animatable2.AnimationCallback getPlatformCallback() {
        if (this.mPlatformCallback != null) goto L6;
        this.mPlatformCallback = new a(this);
    L6:
        return this.mPlatformCallback;
    }

    public void onAnimationEnd(Drawable r1) {
    }

    public void onAnimationStart(Drawable r1) {
    }
}
