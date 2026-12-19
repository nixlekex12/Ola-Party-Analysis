package androidx.core.widget;

import android.os.Build;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public interface b {

    @RestrictTo
    @Deprecated
    public static final boolean W7 = false;

    static {
        if (Build.VERSION.SDK_INT < 27) goto L5;
        boolean r0 = true;
    L6:
        W7 = r0;
        return;
    L5:
        r0 = false;
        goto L6
    }

    void setAutoSizeTextTypeUniformWithConfiguration(int r1, int r2, int r3, int r4) throws IllegalArgumentException;
}
