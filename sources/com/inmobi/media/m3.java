package com.inmobi.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import com.live.party.R;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class m3 extends ImageView {
    public final byte a;

    @Nullable
    public final l5 b;

    public m3(@NotNull Context r9, byte r10, @Nullable l5 r11) {
        Intrinsics.checkNotNullParameter(r9, "context");
        super(r9);
        this.a = r10;
        this.b = r11;
        int r7 = b(r10);     // Catch: Exception -> L15
        Integer r12 = a(r10);     // Catch: Exception -> L15
        if (r12 != null) goto L6;
        r12 = null;
    L10:
        if (r12 != null) goto L24;
        if (r11 == null) goto L25;
        r11.b("CustomView", Intrinsics.o("null drawable id while creating button - ", Byte.valueOf(r10)));     // Catch: Exception -> L15
        return;
    L25:
        return;
    L24:
        return;
    L6:
        a(r12.intValue(), r7, r7, r7, r7);     // Catch: Exception -> L15
        if (r11 == null) goto L10;
        r11.a("CustomView", "new customView - " + r10 + " created");     // Catch: Exception -> L15
    L15:
        e = move-exception;
        l5 r13 = this.b;
        if (r13 == null) goto L20;
        r13.a("CustomView", "exception while building customView", e);
    L20:
        w5.a.a(new g2(e));
    }

    public /* synthetic */ m3(Context r1, byte r2, l5 r3, int r4) {
        this(r1, r2, null);
    }

    public static final void a(m3 r7, int r8, int r9, int r10, int r11, int r12) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Drawable r2 = ContextCompat.getDrawable(r7.getContext(), r8);
        if (r2 != null) goto L9;
        l5 r13 = r7.b;
        if (r13 == null) goto L11;
        r13.b("CustomView", "CustomView drawable for " + r7.a + " cannot be created");
        return;
    L11:
        return;
    L9:
        r7.a(r2, r9, r10, r11, r12);
    }

    public static final void a(m3 r1, int r2, int r3, int r4, int r5, Drawable r6) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r6 != null) goto L9;
        l5 r7 = r1.b;
        if (r7 == null) goto L11;
        r7.b("CustomView", "drawable for " + r1.a + " is null");
        return;
    L11:
        return;
    L9:
        r1.setImageDrawable(r6);
        r1.setPadding(r2, r3, r4, r5);
    }

    public static final void a(m3 r1, Drawable r2, int r3, int r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$drawable");
        r1.setImageDrawable(r2);
        r1.setPadding(r3, r4, r5, r6);
    }

    @VisibleForTesting
    @Nullable
    public final Integer a(byte r2) {
        if (r2 != 0) goto L6;
        int r3 = R.drawable.im_close_button;
    L37:
        return Integer.valueOf(r3);
    L6:
        if (r2 != 1) goto L9;
        r3 = R.drawable.im_close_transparent;
        goto L37
    L9:
        if (r2 != 2) goto L12;
        r3 = R.drawable.im_close_icon;
        goto L37
    L12:
        if (r2 != 3) goto L15;
        r3 = R.drawable.im_refresh;
        goto L37
    L15:
        if (r2 != 4) goto L18;
        r3 = R.drawable.im_back;
        goto L37
    L18:
        if (r2 != 5) goto L21;
        r3 = R.drawable.im_forward_active;
        goto L37
    L21:
        if (r2 != 6) goto L24;
        r3 = R.drawable.im_forward_inactive;
        goto L37
    L24:
        if (r2 != 9) goto L27;
        r3 = R.drawable.im_mute;
        goto L37
    L27:
        if (r2 != 10) goto L30;
        r3 = R.drawable.im_unmute;
        goto L37
    L30:
        if (r2 != 7) goto L33;
        r3 = R.drawable.im_play;
        goto L37
    L33:
        if (r2 != 8) goto L35;
        r3 = R.drawable.im_pause;
        goto L37
    L35:
        return null;
    }

    public final void a(final int r10, final int r11, final int r12, final int r13, final int r14) {
        if (u3.z() == false) goto L5;
        xh.a(wh.a(getContext(), r10), getContext(), new zh(this, r11, r12, r13, r14), n4.a.a().a);
        return;
    L5:
        ((ScheduledThreadPoolExecutor) n4.d.getValue()).execute(new ai(this, r10, r11, r12, r13, r14));
    }

    public final void a(final Drawable r9, final int r10, final int r11, final int r12, final int r13) {
        post(new yh(this, r9, r10, r11, r12, r13));
    }

    @VisibleForTesting
    public final int b(byte r2) {
        if (r2 != 0) goto L5;
    L33:
        return 15;
    L5:
        if (r2 != 1) goto L8;
    L34:
        return 0;
    L8:
        if (r2 != 2) goto L11;
    L21:
        return 30;
    L11:
        if (r2 == 3) goto L21;
        if (r2 == 4) goto L21;
        if (r2 == 5) goto L21;
        if (r2 == 6) goto L21;
        if (r2 == 9) goto L33;
        if (r2 == 10) goto L33;
        if (r2 == 7) goto L33;
        if (r2 != 8) goto L34;
        goto L33
    }
}
