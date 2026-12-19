package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class FitWindowsLinearLayout extends LinearLayout {
    private n1 a;

    public FitWindowsLinearLayout(@NonNull Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect r2) {
        n1 r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r2);
    L6:
        return super.fitSystemWindows(r2);
    }

    public void setOnFitSystemWindowsListener(n1 r1) {
        this.a = r1;
    }
}
