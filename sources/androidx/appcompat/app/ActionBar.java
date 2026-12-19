package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActionBar {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface DisplayOptions {
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int a;

        public LayoutParams(int r1, int r2) {
            super(r1, r2);
            this.a = 8388627;
        }

        public LayoutParams(@NonNull Context r4, AttributeSet r5) {
            super(r4, r5);
            TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.layout_gravity});
            this.a = r6.getInt(0, 0);
            r6.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
        }

        public LayoutParams(LayoutParams r1) {
            super(r1);
            this.a = r1.a;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface NavigationMode {
    }

    public interface a {
        void onMenuVisibilityChanged(boolean r1);
    }

    @Deprecated
    public static abstract class b {
        public b() {
        }

        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract CharSequence d();

        public abstract void e();
    }

    public ActionBar() {
    }

    @RestrictTo
    public boolean f() {
        return false;
    }

    @RestrictTo
    public abstract boolean g();

    @RestrictTo
    public abstract void h(boolean r1);

    public abstract int i();

    public abstract Context j();

    @Nullable
    public abstract CharSequence k();

    public abstract void l();

    @RestrictTo
    public boolean m() {
        return false;
    }

    @RestrictTo
    public void n(Configuration r1) {
    }

    void o() {
    }

    @RestrictTo
    public abstract boolean p(int r1, KeyEvent r2);

    @RestrictTo
    public boolean q(KeyEvent r1) {
        return false;
    }

    @RestrictTo
    public boolean r() {
        return false;
    }

    public abstract void s(@Nullable Drawable r1);

    @RestrictTo
    public abstract void t(boolean r1);

    public abstract void u(@Nullable Drawable r1);

    @RestrictTo
    public abstract void v(boolean r1);

    public abstract void w(CharSequence r1);

    @RestrictTo
    public abstract void x(CharSequence r1);

    public abstract void y();

    @RestrictTo
    public androidx.appcompat.view.b z(androidx.appcompat.view.b.a r1) {
        return null;
    }
}
