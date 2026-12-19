package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @RequiresApi
    private static class a {
        @Nullable
        static Drawable a(@NonNull CheckedTextView r0) {
            return r0.getCheckMarkDrawable();
        }
    }

    @RequiresApi
    private static class b {
        static void a(@NonNull CheckedTextView r0, @Nullable ColorStateList r1) {
            r0.setCheckMarkTintList(r1);
        }

        static void b(@NonNull CheckedTextView r0, @Nullable PorterDuff.Mode r1) {
            r0.setCheckMarkTintMode(r1);
        }
    }

    @Nullable
    public static Drawable a(@NonNull CheckedTextView r0) {
        return a.a(r0);
    }

    public static void b(@NonNull CheckedTextView r0, @Nullable ColorStateList r1) {
        b.a(r0, r1);
    }

    public static void c(@NonNull CheckedTextView r0, @Nullable PorterDuff.Mode r1) {
        b.b(r0, r1);
    }
}
