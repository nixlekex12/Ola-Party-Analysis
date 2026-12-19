package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public class k {

    @RequiresApi
    static class a {
        @DoNotInline
        static ColorStateList a(ImageView r0) {
            return r0.getImageTintList();
        }

        @DoNotInline
        static PorterDuff.Mode b(ImageView r0) {
            return r0.getImageTintMode();
        }

        @DoNotInline
        static void c(ImageView r0, ColorStateList r1) {
            r0.setImageTintList(r1);
        }

        @DoNotInline
        static void d(ImageView r0, PorterDuff.Mode r1) {
            r0.setImageTintMode(r1);
        }
    }

    @Nullable
    public static ColorStateList a(@NonNull ImageView r0) {
        return a.a(r0);
    }

    @Nullable
    public static PorterDuff.Mode b(@NonNull ImageView r0) {
        return a.b(r0);
    }

    public static void c(@NonNull ImageView r1, @Nullable ColorStateList r2) {
        int r0 = Build.VERSION.SDK_INT;
        a.c(r1, r2);
        if (r0 != 21) goto L13;
        Drawable r3 = r1.getDrawable();
        if (r3 != null) goto L7;
        return;
    L7:
        if (a.a(r1) != null) goto L9;
        return;
    L9:
        if (r3.isStateful() == false) goto L11;
        r3.setState(r1.getDrawableState());
    L11:
        r1.setImageDrawable(r3);
        return;
    }

    public static void d(@NonNull ImageView r1, @Nullable PorterDuff.Mode r2) {
        int r0 = Build.VERSION.SDK_INT;
        a.d(r1, r2);
        if (r0 != 21) goto L13;
        Drawable r3 = r1.getDrawable();
        if (r3 != null) goto L7;
        return;
    L7:
        if (a.a(r1) != null) goto L9;
        return;
    L9:
        if (r3.isStateful() == false) goto L11;
        r3.setState(r1.getDrawableState());
    L11:
        r1.setImageDrawable(r3);
        return;
    }
}
