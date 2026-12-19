package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class t0 {
    private int a;
    private int b;

    public t0(@NonNull ViewGroup r1) {
    }

    public int a() {
        return this.a | this.b;
    }

    public void b(@NonNull View r2, @NonNull View r3, int r4) {
        c(r2, r3, r4, 0);
    }

    public void c(@NonNull View r1, @NonNull View r2, int r3, int r4) {
        if (r4 != 1) goto L5;
        this.b = r3;
        return;
    L5:
        this.a = r3;
    }

    public void d(@NonNull View r2) {
        e(r2, 0);
    }

    public void e(@NonNull View r2, int r3) {
        if (r3 != 1) goto L5;
        this.b = 0;
        return;
    L5:
        this.a = 0;
    }
}
