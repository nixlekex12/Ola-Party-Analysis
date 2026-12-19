package androidx.databinding.adapters;

import android.widget.CompoundButton;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethods;
import androidx.databinding.InverseBindingMethods;

/* JADX INFO: loaded from: classes.dex */
@BindingMethods
@InverseBindingMethods
@RestrictTo
public class a {
    @BindingAdapter
    public static void a(CompoundButton r1, boolean r2) {
        if (r1.isChecked() == r2) goto L6;
        r1.setChecked(r2);
        return;
    }
}
