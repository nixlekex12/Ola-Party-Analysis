package com.google.android.material.slider;

import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class BasicLabelFormatter implements LabelFormatter {
    public BasicLabelFormatter() {
    }

    @Override // com.google.android.material.slider.LabelFormatter
    @NonNull
    public String getFormattedValue(float r5) {
        if (r5 < 1.0E12f) goto L7;
        return String.format(Locale.US, "%.1fT", new Object[]{Float.valueOf(r5 / 1.0E12f)});
    L7:
        if (r5 < 1.0E9f) goto L11;
        return String.format(Locale.US, "%.1fB", new Object[]{Float.valueOf(r5 / 1.0E9f)});
    L11:
        if (r5 < 1000000.0f) goto L15;
        return String.format(Locale.US, "%.1fM", new Object[]{Float.valueOf(r5 / 1000000.0f)});
    L15:
        if (r5 < 1000.0f) goto L19;
        return String.format(Locale.US, "%.1fK", new Object[]{Float.valueOf(r5 / 1000.0f)});
    L19:
        return String.format(Locale.US, "%.0f", new Object[]{Float.valueOf(r5)});
    }
}
