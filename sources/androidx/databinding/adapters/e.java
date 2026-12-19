package androidx.databinding.adapters;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethods;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods
@RestrictTo
public class e {
    @BindingAdapter
    public static void a(View r0, Drawable r1) {
        r0.setBackground(r1);
    }
}
