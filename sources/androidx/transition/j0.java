package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class j0 implements k0 {
    private final ViewOverlay a;

    j0(@NonNull View r1) {
        this.a = r1.getOverlay();
    }

    @Override // androidx.transition.k0
    public void add(@NonNull Drawable r2) {
        this.a.add(r2);
    }

    @Override // androidx.transition.k0
    public void remove(@NonNull Drawable r2) {
        this.a.remove(r2);
    }
}
