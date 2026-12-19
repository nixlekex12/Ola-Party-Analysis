package com.yy.hiyo.channel.plugins.radio.seat.view;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import androidx.annotation.Px;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.widget.NinePatchImageView;
import java.nio.IntBuffer;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.g0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c {

    @Nullable
    private View.OnLayoutChangeListener a;

    @SourceDebugExtension
    public static final class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ NinePatchImageView a;
        final /* synthetic */ String b;
        final /* synthetic */ c c;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.seat.view.c$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1640a implements Runnable {
            final /* synthetic */ a a;
            final /* synthetic */ Bitmap b;

            public RunnableC1640a(a r1, Bitmap r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.c(this.a, this.b);
            }
        }

        a(NinePatchImageView r1, String r2, c r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(NinePatchImageView r0, Bitmap r1) {
            g(r0, r1);
        }

        public static /* synthetic */ void b(Ref$IntRef r0, a r1, Bitmap r2, View r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
            e(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
        }

        public static final /* synthetic */ Object c(a r0, Bitmap r1) {
            return r0.f(r1);
        }

        private final void d(final Bitmap r4) {
            if (c.a(this.c) == null) goto L5;
            this.a.removeOnLayoutChangeListener(c.a(this.c));
        L5:
            final Ref$IntRef r0 = new Ref$IntRef();
            r0.element = this.a.getRight() - this.a.getLeft();
            c.b(this.c, new com.yy.hiyo.channel.plugins.radio.seat.view.a(r0, this, r4));
            this.a.addOnLayoutChangeListener(c.a(this.c));
        }

        private static final void e(Ref$IntRef r0, a r1, Bitmap r2, View r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
            Intrinsics.checkNotNullParameter(r0, "$lastWidth");
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$bitmap");
            int r12 = r6 - r4;
            if (r0.element == r12) goto L6;
            r0.element = r12;
            r1.f(r2);
            return;
        }

        private final Object f(Bitmap r4) {
            System.currentTimeMillis();     // Catch: Exception -> L4
            final Bitmap r5 = c.c(new c(), r4, this.a.getMeasuredWidth(), this.a.getMeasuredHeight());     // Catch: Exception -> L4
            final NinePatchImageView r0 = this.a;     // Catch: Exception -> L4
            return Boolean.valueOf(r0.post(new b(r0, r5)));
        L4:
            e = move-exception;
            com.yy.base.logger.m.c("BitmapStretch", "stretchBitmap", e, new Object[0]);
            this.a.q(this.b, R.drawable.bg_4d000000_20dp);
            return Unit.a;
        }

        private static final void g(NinePatchImageView r2, Bitmap r3) {
            Intrinsics.checkNotNullParameter(r2, "$bgView");
            Intrinsics.checkNotNullParameter(r3, "$stretch");
            r2.setBackground(new BitmapDrawable(r2.getResources(), r3));
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            this.a.setBackgroundResource(R.drawable.bg_4d000000_20dp);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r5) {
            Intrinsics.checkNotNullParameter(r5, "bitmap");
            com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
            u.T(new RunnableC1640a(this, r5), 0, r0.a());
            d(r5);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public c() {
    }

    public static final /* synthetic */ View.OnLayoutChangeListener a(c r0) {
        return r0.a;
    }

    public static final /* synthetic */ void b(c r0, View.OnLayoutChangeListener r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ Bitmap c(c r0, Bitmap r1, int r2, int r3) {
        return r0.f(r1, r2, r3);
    }

    private final Bitmap f(Bitmap r17, @Px int r18, @Px int r19) {
        float r2 = (r19 * 1.0f) / r17.getHeight();
        int r3 = kotlin.math.a.b(r17.getWidth() * r2);
        Bitmap r4 = Bitmap.createScaledBitmap(r17, r3, kotlin.math.a.b(r17.getHeight() * r2), true);
        Intrinsics.checkNotNullExpressionValue(r4, "createScaledBitmap(\n    …ndToInt(), true\n        )");
        IntBuffer r6 = IntBuffer.allocate(r4.getWidth() * r4.getHeight());
        r4.setHasAlpha(true);
        r4.copyPixelsToBuffer(r6);
        int r7 = r19 * 2;
        int r8 = r18 - r7;
        Bitmap r9 = Bitmap.createBitmap(r4, r19, 0, r3 - r7, r19);
        Intrinsics.checkNotNullExpressionValue(r9, "createBitmap(aspectBitma…* toHeightPx, toHeightPx)");
        Bitmap r5 = Bitmap.createScaledBitmap(r9, r8, r19, true);
        Intrinsics.checkNotNullExpressionValue(r5, "createScaledBitmap(temp,…rWidth, toHeightPx, true)");
        IntBuffer r10 = IntBuffer.allocate(r5.getWidth() * r5.getHeight());
        r5.copyPixelsToBuffer(r10);
        r4.recycle();
        r9.recycle();
        r5.recycle();
        IntBuffer r11 = IntBuffer.allocate(r18 * r19);
        Iterator<Integer> r12 = kotlin.ranges.l.o(0, r19).iterator();
    L4:
        if (r12.hasNext() == false) goto L9;
        int r13 = ((g0) r12).nextInt();
        int r14 = r13 * r3;
        r11.put(r6.array(), r14, r19);
        int[] r15 = new int[r8];
        int r16 = 0;
    L6:
        if (r16 >= r8) goto L8;
        r15[r16] = r10.array()[(r13 * r8) + r16];
        r16 = r16 + 1;
        goto L6
    L8:
        r11.put(r15);
        r11.put(r6.array(), r14 + (r3 - r19), r19);
        goto L4
    L9:
        r11.position(0);
        Bitmap r0 = Bitmap.createBitmap(r18, r19, r17.getConfig());
        Intrinsics.checkNotNullExpressionValue(r0, "createBitmap(toWidthPx, toHeightPx, bitmap.config)");
        r0.copyPixelsFromBuffer(r11);
        return r0;
    }

    public final void d(@NotNull NinePatchImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "bgView");
        View.OnLayoutChangeListener r0 = this.a;
        if (r0 == null) goto L6;
        r2.removeOnLayoutChangeListener(r0);
        return;
    }

    public final void e(@NotNull NinePatchImageView r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "bgView");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        com.yy.base.logger.m.l("BitmapStretch", "setStretchBgUrl " + r5, new Object[0]);
        d(r4);
        com.yy.base.imageloader.g.H(r4.getContext(), r5, new a(r4, r5, this));
    }
}
