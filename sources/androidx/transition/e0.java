package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class e0 implements f0 {
    private final ViewGroupOverlay a;

    e0(@NonNull ViewGroup r1) {
        this.a = r1.getOverlay();
    }

    @Override // androidx.transition.k0
    public void add(@NonNull Drawable r2) {
        this.a.add(r2);
    }

    @Override // androidx.transition.f0
    public void add(@NonNull View r2) {
        this.a.add(r2);
    }

    @Override // androidx.transition.k0
    public void remove(@NonNull Drawable r2) {
        this.a.remove(r2);
    }

    @Override // androidx.transition.f0
    public void remove(@NonNull View r2) {
        this.a.remove(r2);
    }
}
