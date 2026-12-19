package androidx.transition;

import android.view.View;
import android.view.WindowId;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class a1 implements b1 {
    private final WindowId a;

    a1(@NonNull View r1) {
        this.a = r1.getWindowId();
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof a1) == true) goto L5;
    L7:
        return false;
    L5:
        if (((a1) r2).a.equals(this.a) == false) goto L7;
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
