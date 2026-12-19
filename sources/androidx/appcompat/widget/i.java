package androidx.appcompat.widget;

import android.R;
import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
class i {

    @NonNull
    private final TextView a;

    @NonNull
    private final androidx.emoji2.viewsintegration.f b;

    i(@NonNull TextView r3) {
        this.a = r3;
        this.b = new androidx.emoji2.viewsintegration.f(r3, false);
    }

    @NonNull
    InputFilter[] a(@NonNull InputFilter[] r2) {
        return this.b.a(r2);
    }

    public boolean b() {
        return this.b.b();
    }

    void c(@Nullable AttributeSet r4, int r5) {
        TypedArray r6 = this.a.getContext().obtainStyledAttributes(r4, new int[]{R.attr.textAppearance, com.live.party.R.attr.autoSizeMaxTextSize, com.live.party.R.attr.autoSizeMinTextSize, com.live.party.R.attr.autoSizePresetSizes, com.live.party.R.attr.autoSizeStepGranularity, com.live.party.R.attr.autoSizeTextType, com.live.party.R.attr.drawableBottomCompat, com.live.party.R.attr.drawableEndCompat, com.live.party.R.attr.drawableLeftCompat, com.live.party.R.attr.drawableRightCompat, com.live.party.R.attr.drawableStartCompat, com.live.party.R.attr.drawableTint, com.live.party.R.attr.drawableTintMode, com.live.party.R.attr.drawableTopCompat, com.live.party.R.attr.emojiCompatEnabled, com.live.party.R.attr.firstBaselineToTopHeight, com.live.party.R.attr.fontFamily, com.live.party.R.attr.fontVariationSettings, com.live.party.R.attr.lastBaselineToBottomHeight, com.live.party.R.attr.lineHeight, com.live.party.R.attr.textAllCaps, com.live.party.R.attr.textLocale}, r5, 0);
        boolean r1 = true;
        if (r6.hasValue(14) == false) goto L6;
        r1 = r6.getBoolean(14, true);     // Catch: Throwable -> L8
    L6:
        r6.recycle();
        e(r1);
        return;
    L8:
        th = move-exception;
        r6.recycle();
        throw th;
    }

    void d(boolean r2) {
        this.b.c(r2);
    }

    void e(boolean r2) {
        this.b.d(r2);
    }

    @Nullable
    public TransformationMethod f(@Nullable TransformationMethod r2) {
        return this.b.e(r2);
    }
}
