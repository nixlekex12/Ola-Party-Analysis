package androidx.databinding.adapters;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethods;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods
@RestrictTo
public class b {
    @BindingAdapter
    public static void a(ImageView r0, Drawable r1) {
        r0.setImageDrawable(r1);
    }
}
