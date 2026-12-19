package androidx.core.view.accessibility;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {
    private final int a;
    private final j b;
    private final int c;

    @RestrictTo
    public a(int r1, @NonNull j r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View r3) {
        Bundle r4 = new Bundle();
        r4.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.a);
        this.b.S(this.c, r4);
    }
}
