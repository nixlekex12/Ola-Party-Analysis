package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public abstract class f extends ReplacementSpan {
    private final Paint.FontMetricsInt a;

    @NonNull
    private final EmojiMetadata b;
    private short c;
    private short d;
    private float f;

    @RestrictTo
    f(@NonNull EmojiMetadata r2) {
        this.a = new Paint.FontMetricsInt();
        this.c = -1;
        this.d = -1;
        this.f = 1.0f;
        androidx.core.util.h.h(r2, "metadata cannot be null");
        this.b = r2;
    }

    @NonNull
    @RestrictTo
    public final EmojiMetadata a() {
        return this.b;
    }

    @RestrictTo
    final int b() {
        return this.c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint r1, @SuppressLint({"UnknownNullness"}) CharSequence r2, int r3, int r4, @Nullable Paint.FontMetricsInt r5) {
        r1.getFontMetricsInt(this.a);
        Paint.FontMetricsInt r6 = this.a;
        this.f = (Math.abs(r6.descent - r6.ascent) * 1.0f) / this.b.e();
        this.d = (short) (this.b.e() * this.f);
        short r7 = (short) (this.b.i() * this.f);
        this.c = r7;
        if (r5 == null) goto L5;
        Paint.FontMetricsInt r8 = this.a;
        r5.ascent = r8.ascent;
        r5.descent = r8.descent;
        r5.top = r8.top;
        r5.bottom = r8.bottom;
    L5:
        return r7;
    }
}
