package com.yy.hiyo.module.homepage.noactionuser.strategy.voiceroom;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.module.homepage.noactionuser.i;
import com.yy.weight.image.CircleImageView;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import kotlin.text.h;
import net.ihago.act.api.lowactive.VoiceRoom;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout implements com.yy.hiyo.module.homepage.noactionuser.d {

    @NotNull
    private final com.yy.hiyo.module.homepage.noactionuser.c d;

    @NotNull
    private final com.yy.hiyo.home.databinding.e f;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ YYImageView a;
        final /* synthetic */ d b;
        final /* synthetic */ YYImageView c;
        final /* synthetic */ Bitmap d;
        final /* synthetic */ Bitmap f;

        public a(YYImageView r1, d r2, YYImageView r3, Bitmap r4, Bitmap r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            YYImageView r0 = this.a;
            if (r0 == null) goto L5;
            r0.setVisibility(this.b.getVisibility());
        L5:
            YYImageView r1 = this.c;
            Bitmap r2 = this.d;
            if (r2 != null) goto L8;
            Bitmap r3 = this.f;
        L9:
            r1.setImageBitmap(r3);
            return;
        L8:
            Intrinsics.checkNotNullExpressionValue(r2, "blurBitmap ?: bitmap");
            r3 = this.d;
            goto L9
        }
    }

    public static final class b implements g.d {
        final /* synthetic */ boolean a;
        final /* synthetic */ d b;
        final /* synthetic */ YYImageView c;
        final /* synthetic */ YYImageView d;

        b(boolean r1, d r2, YYImageView r3, YYImageView r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r5) {
            if (r5 == null) goto L8;
            boolean r0 = this.a;
            d r1 = this.b;
            YYImageView r2 = this.c;
            YYImageView r3 = this.d;
            if (r0 == false) goto L6;
            r1.w3(r5, r2, r3);
            return;
        L6:
            r2.setImageBitmap(r5);
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    @JvmOverloads
    public d(@NotNull i r8, @NotNull com.yy.hiyo.module.homepage.noactionuser.c r9, @NotNull Context r10, @Nullable AttributeSet r11, int r12) {
        Intrinsics.checkNotNullParameter(r8, "info");
        Intrinsics.checkNotNullParameter(r9, "callback");
        Intrinsics.checkNotNullParameter(r10, "context");
        super(r10, r11, r12);
        this.d = r9;
        Context r13 = getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "context");
        LayoutInflater r14 = LayoutInflater.from(r13);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.home.databinding.e r15 = com.yy.hiyo.home.databinding.e.b(r14, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r15, "bindingInflate(this, Lay…oiceRoomBinding::inflate)");
        this.f = r15;
        if ((!r8.a().isEmpty()) == false) goto L10;
        List<String> r16 = r8.a();
        CircleImageView r1 = r15.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.ivAvatarOne");
        B3(this, r1, null, (String) r.h0(r16), false, 2, null);
        CircleImageView r17 = r15.g;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.ivAvatarTwo");
        z3(r17, r15.k, r16.get(1), true);
        CircleImageView r18 = r15.f;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.ivAvatarThree");
        z3(r18, r15.j, r16.get(2), true);
    L10:
        String r19 = x0.k(R.string.tips_no_action_user_active_voice_room_desc);
        d0 r110 = d0.a;
        Intrinsics.checkNotNullExpressionValue(r19, "string");
        String r111 = String.format(r19, Arrays.copyOf(new Object[]{Integer.valueOf(r8.c())}, 1));
        Intrinsics.checkNotNullExpressionValue(r111, "format(format, *args)");
        int r112 = h.h0(r111, String.valueOf(r8.c()), 0, false, 6, null);
        SpannableString r0 = new SpannableString(r111);
        r0.setSpan(new AbsoluteSizeSpan(26, true), r112, r112 + 1, 34);
        r15.l.setText(r0);
        r15.c.setOnClickListener(new com.yy.hiyo.module.homepage.noactionuser.strategy.voiceroom.a(this));
        r15.i.setOnClickListener(new com.yy.hiyo.module.homepage.noactionuser.strategy.voiceroom.b(this));
        z.i().l(y.b(com.yy.appbase.notify.a.y0, new VoiceRoom(r8.a(), Integer.valueOf(r8.c()), Long.valueOf(r8.d()), Long.valueOf(r8.b()), r8.e())));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r13, e);
        LayoutInflater r20 = LayoutInflater.from(r13);
        Intrinsics.checkNotNullExpressionValue(r20, "from(context)");
        r15 = com.yy.hiyo.home.databinding.e.b(r20, this);
        goto L7
    }

    public /* synthetic */ d(i r7, com.yy.hiyo.module.homepage.noactionuser.c r8, Context r9, AttributeSet r10, int r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 8) == 0) goto L5;
        r10 = null;
    L5:
        AttributeSet r4 = r10;
        if ((r12 & 16) == 0) goto L8;
        int r5 = 0;
    L9:
        this(r7, r8, r9, r4, r5);
        return;
    L8:
        r5 = r11;
        goto L9
    }

    static /* synthetic */ void B3(d r0, YYImageView r1, YYImageView r2, String r3, boolean r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.z3(r1, r2, r3, r4);
    }

    public static /* synthetic */ void r3(Bitmap r0, YYImageView r1, d r2, YYImageView r3) {
        y3(r0, r1, r2, r3);
    }

    public static /* synthetic */ void s3(d r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void t3(d r0, View r1) {
        u3(r0, r1);
    }

    private static final void u3(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.b();
    }

    private static final void v3(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.u1();
    }

    private static final void y3(Bitmap r8, YYImageView r9, d r10, YYImageView r11) {
        Intrinsics.checkNotNullParameter(r8, "$bitmap");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$view");
        u.X(new a(r9, r10, r11, com.yy.base.utils.blur.a.a(r8, 40, false), r8), 0);
    }

    private final void z3(YYImageView r3, YYImageView r4, String r5, boolean r6) {
        g.H(getContext(), r5 + x1.s(75), new b(r6, this, r3, r4));
    }

    @Override // com.yy.hiyo.module.homepage.noactionuser.d
    public void M0() {
        this.d.u1();
    }

    @NotNull
    public final com.yy.hiyo.module.homepage.noactionuser.c getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void w3(@NotNull final Bitmap r2, @NotNull final YYImageView r3, @Nullable final YYImageView r4) {
        Intrinsics.checkNotNullParameter(r2, "bitmap");
        Intrinsics.checkNotNullParameter(r3, "view");
        u.q(new c(r2, r4, this, r3));
    }
}
