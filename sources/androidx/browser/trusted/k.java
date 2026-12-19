package androidx.browser.trusted;

import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class k {
    private final android.support.customtabs.trusted.a a;

    private k(@NonNull android.support.customtabs.trusted.a r1) {
        this.a = r1;
    }

    @Nullable
    static k a(@Nullable IBinder r1) {
        if (r1 != null) goto L5;
        android.support.customtabs.trusted.a r2 = null;
    L6:
        if (r2 != null) goto L9;
        return null;
    L9:
        return new k(r2);
    L5:
        r2 = android.support.customtabs.trusted.a.AbstractBinderC0005a.Z(r1);
        goto L6
    }
}
