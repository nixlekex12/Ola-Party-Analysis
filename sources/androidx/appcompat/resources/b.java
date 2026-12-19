package androidx.appcompat.resources;

import android.animation.ObjectAnimator;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public class b {
    @DoNotInline
    public static void a(@NonNull ObjectAnimator r0, boolean r1) {
        r0.setAutoCancel(r1);
    }
}
