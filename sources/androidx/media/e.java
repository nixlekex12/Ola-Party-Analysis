package androidx.media;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    f a;

    public e(@NonNull String r3, int r4, int r5) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        f r0 = new h(r3, r4, r5);
    L6:
        this.a = r0;
        return;
    L5:
        r0 = new i(r3, r4, r5);
        goto L6
    }

    public boolean equals(@Nullable Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof e) == true) goto L10;
        return false;
    L10:
        return this.a.equals(((e) r2).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
