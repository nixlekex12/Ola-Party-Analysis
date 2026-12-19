package com.yy.appbase.ui.widget.bubble;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.bubble.RelativePos;
import com.yy.weight.bubble.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    public static final void a(@NotNull View r17, @NotNull Context r18, @NotNull String r19) {
        Intrinsics.checkNotNullParameter(r17, "targetView");
        Intrinsics.checkNotNullParameter(r18, "context");
        Intrinsics.checkNotNullParameter(r19, "text");
        d(r17, r18, r19, i.e("#59cb31"), 5000, 0, w0.d(5.0f), 0, 0, 0, 0, 0, null, 8096, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void b(@NotNull View r17, @NotNull Context r18, @NotNull String r19, int r20, long r21, int r23, int r24, int r25, int r26) {
        Intrinsics.checkNotNullParameter(r17, "targetView");
        Intrinsics.checkNotNullParameter(r18, "context");
        Intrinsics.checkNotNullParameter(r19, "text");
        d(r17, r18, r19, r20, r21, r23, r24, r25, r26, 0, 0, 0, null, 7680, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void c(@NotNull View r2, @NotNull Context r3, @NotNull String r4, int r5, long r6, int r8, int r9, int r10, int r11, int r12, int r13, int r14, @Nullable BubbleStyle.ArrowPosPolicy r15) {
        Intrinsics.checkNotNullParameter(r2, "targetView");
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "text");
        View r7 = View.inflate(r3, R.layout.layout_bubble_text, null);
        BubbleTextView r0 = (BubbleTextView) r7.findViewById(R.id.bubble_tv);
        r0.setTextAlignment(r10);
        r0.setText(r4);
        r0.setTextColor(r13);
        r0.setFillColor(r5);
        r0.setCornerRadius(r14);
        g r16 = new g(r7, r0);
        RelativePos r17 = new RelativePos(0, 0);
        r17.g(r12);
        r17.i(r11);
        r17.h(r15);
        r16.k(r6);
        r16.s(r2, r17, r8, r9);
    }

    public static /* synthetic */ void d(View r17, Context r18, String r19, int r20, long r21, int r23, int r24, int r25, int r26, int r27, int r28, int r29, BubbleStyle.ArrowPosPolicy r30, int r31, Object r32) {
        if ((r31 & 32) == 0) goto L5;
        int r9 = 0;
    L7:
        if ((r31 & 64) == 0) goto L9;
        int r10 = 0;
    L11:
        if ((r31 & TJ.FLAG_FORCESSE3) == 0) goto L13;
        int r11 = 4;
    L15:
        if ((r31 & 256) == 0) goto L17;
        int r12 = 1;
    L19:
        if ((r31 & 512) == 0) goto L21;
        int r13 = 0;
    L23:
        if ((r31 & Segment.SHARE_MINIMUM) == 0) goto L25;
        int r14 = -1;
    L27:
        if ((r31 & 2048) == 0) goto L29;
        int r15 = CommonExtensionsKt.d(3).intValue();
    L31:
        if ((r31 & 4096) == 0) goto L33;
        BubbleStyle.ArrowPosPolicy r16 = null;
    L34:
        c(r17, r18, r19, r20, r21, r9, r10, r11, r12, r13, r14, r15, r16);
        return;
    L33:
        r16 = r30;
        goto L34
    L29:
        r15 = r29;
        goto L31
    L25:
        r14 = r28;
        goto L27
    L21:
        r13 = r27;
        goto L23
    L17:
        r12 = r26;
        goto L19
    L13:
        r11 = r25;
        goto L15
    L9:
        r10 = r24;
        goto L11
    L5:
        r9 = r23;
        goto L7
    }
}
