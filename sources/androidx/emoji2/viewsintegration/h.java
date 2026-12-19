package androidx.emoji2.viewsintegration;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
class h implements TransformationMethod {

    @Nullable
    private final TransformationMethod a;

    h(@Nullable TransformationMethod r1) {
        this.a = r1;
    }

    public TransformationMethod a() {
        return this.a;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(@Nullable CharSequence r2, @NonNull View r3) {
        if (r3.isInEditMode() == false) goto L5;
        return r2;
    L5:
        TransformationMethod r0 = this.a;
        if (r0 == null) goto L8;
        r2 = r0.getTransformation(r2, r3);
    L8:
        if (r2 != null) goto L10;
        return r2;
    L10:
        if (EmojiCompat.b().d() == 1) goto L13;
        return r2;
    L13:
        return EmojiCompat.b().o(r2);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View r7, CharSequence r8, boolean r9, int r10, Rect r11) {
        TransformationMethod r0 = this.a;
        if (r0 == null) goto L6;
        r0.onFocusChanged(r7, r8, r9, r10, r11);
        return;
    }
}
