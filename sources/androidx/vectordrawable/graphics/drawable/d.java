package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class d {
    public static Interpolator a(Context r0, int r1) throws Resources.NotFoundException {
        return AnimationUtils.loadInterpolator(r0, r1);
    }
}
