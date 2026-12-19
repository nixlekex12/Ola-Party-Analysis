package com.yy.hiyo.camera.audio.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.utils.w0;
import kotlin.internal.c;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class AudioProgressWidget extends View {

    @NotNull
    public static final a c = null;

    @NotNull
    private final Paint a;
    private float b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    @JvmOverloads
    public AudioProgressWidget(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public AudioProgressWidget(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = new Paint();
    }

    public /* synthetic */ AudioProgressWidget(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r25) {
        Intrinsics.checkNotNullParameter(r25, "canvas");
        super.onDraw(r25);
        int r1 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        getHeight();
        getPaddingTop();
        getPaddingBottom();
        float r2 = r1;
        float r9 = r2 - ((1 - this.b) * r2);
        r25.drawColor(0);
        this.a.setColor(-7829368);
        this.a.setStrokeWidth(w0.d(2.0f));
        int r3 = w0.d(5.0f);
        int r12 = getHeight() / 2;
        int r4 = getPaddingLeft();
        int r5 = getWidth() - getPaddingRight();
        int r14 = w0.d(3.0f);
        String r6 = "Step must be positive, was: ";
        if (r14 <= 0) goto L41;
        int r7 = c.c(r4, r5, r14);
        if (r4 > r7) goto L19;
        int r18 = r3;
        int r8 = r4;
        boolean r19 = true;
    L7:
        float r10 = r8;
        int r11 = r8;
        int r15 = r7;
        String r23 = r6;
        r25.drawLine(r10, r12 - r18, r10, r12 + r18, this.a);
        int r13 = w0.d(5.0f);
        if (r19 == false) goto L10;
        r18 = r18 + r13;
    L11:
        int r16 = r18 + r12;
        if (r16 > w0.d(10.0f)) goto L15;
        r18 = w0.d(10.0f) / 2;
        r19 = true;
    L17:
        if (r11 == r15) goto L20;
        r8 = r11 + r14;
        r7 = r15;
        r6 = r23;
    L20:
        this.a.setColor(-1);
        int r17 = w0.d(5.0f);
        int r20 = getPaddingLeft();
        int r21 = (int) (r20 + r9);
        int r22 = w0.d(3.0f);
        if (r22 <= 0) goto L39;
        int r24 = c.c(r20, r21, r22);
        if (r20 > r24) goto L37;
        int r110 = r17;
        int r111 = r20;
        boolean r112 = true;
    L25:
        float r26 = r111;
        r25.drawLine(r26, r12 - r110, r26, r12 + r110, this.a);
        int r27 = w0.d(5.0f);
        if (r112 == false) goto L28;
        r110 = r110 + r27;
    L29:
        int r28 = r110 + r12;
        if (r28 > w0.d(10.0f)) goto L33;
        r110 = w0.d(10.0f) / 2;
        r112 = true;
    L35:
        if (r111 == r24) goto L44;
        r111 = r111 + r22;
        goto L25
    L44:
        return;
    L33:
        if (r28 < w0.d(30.0f)) goto L35;
        r110 = w0.d(30.0f) / 2;
        r112 = false;
        goto L35
    L28:
        r110 = r110 - r27;
        goto L29
    L37:
        return;
    L39:
        throw new IllegalArgumentException(r23 + r22 + '.');
    L15:
        if (r16 < w0.d(30.0f)) goto L17;
        r18 = w0.d(30.0f) / 2;
        r19 = false;
        goto L17
    L10:
        r18 = r18 - r13;
        goto L11
    L19:
        r23 = "Step must be positive, was: ";
        goto L20
    L41:
        throw new IllegalArgumentException("Step must be positive, was: " + r14 + '.');
    }

    public final void setProgress(float r1) {
        this.b = r1;
        invalidate();
    }
}
