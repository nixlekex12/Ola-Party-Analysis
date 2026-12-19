package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import androidx.lifecycle.n;

/* JADX INFO: loaded from: classes.dex */
class FragmentStateAdapter$5 implements l {
    final /* synthetic */ Handler a;
    final /* synthetic */ Runnable b;

    @Override // androidx.lifecycle.l
    public void onStateChanged(@NonNull n r2, @NonNull Lifecycle.Event r3) {
        if (r3 != Lifecycle.Event.ON_DESTROY) goto L6;
        this.a.removeCallbacks(this.b);
        r2.getLifecycle().c(this);
        return;
    }
}
