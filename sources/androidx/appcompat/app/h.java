package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public class h extends androidx.fragment.app.c {
    public h() {
    }

    public h(@LayoutRes int r1) {
        super(r1);
    }

    @Override // androidx.fragment.app.c
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle r3) {
        return new g(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.c
    @RestrictTo
    public void setupDialog(@NonNull Dialog r4, int r5) {
        if ((r4 instanceof g) == false) goto L13;
        g r0 = (g) r4;
        if (r5 != 1) goto L7;
    L12:
        r0.supportRequestWindowFeature(1);
        return;
    L7:
        if (r5 == 2) goto L12;
        if (r5 != 3) goto L16;
        r4.getWindow().addFlags(24);
        goto L12
    L16:
        return;
    L13:
        super.setupDialog(r4, r5);
    }
}
