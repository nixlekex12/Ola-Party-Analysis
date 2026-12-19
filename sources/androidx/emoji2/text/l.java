package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public final class l extends f {

    @Nullable
    private static Paint g;

    public l(@NonNull EmojiMetadata r1) {
        super(r1);
    }

    @NonNull
    private static Paint c() {
        if (g != null) goto L6;
        TextPaint r0 = new TextPaint();
        g = r0;
        r0.setColor(EmojiCompat.b().c());
        g.setStyle(Paint.Style.FILL);
    L6:
        return g;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas r7, @SuppressLint({"UnknownNullness"}) CharSequence r8, @IntRange int r9, @IntRange int r10, float r11, int r12, int r13, int r14, @NonNull Paint r15) {
        if (EmojiCompat.b().i() == false) goto L5;
        r7.drawRect(r11, r12, r11 + b(), r14, c());
    L5:
        a().a(r7, r11, r13, r15);
    }
}
