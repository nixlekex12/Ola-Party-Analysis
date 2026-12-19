package com.yy.hiyo.home.base.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.f;
import com.yy.appbase.widget.d;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.pushsvc.BuildConfig;
import com.yy.weight.extensions.k;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.money.api.appconfigcenter.PictureType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class OptionActivityLayout extends YYLinearLayout {

    @NotNull
    private static final a c = null;

    @Nullable
    private d a;

    @NotNull
    private final com.yy.hiyo.home.base.databinding.a b;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements d.b {
        final /* synthetic */ OptionActivityLayout a;
        final /* synthetic */ com.yy.appbase.common.c b;

        b(OptionActivityLayout r1, com.yy.appbase.common.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.widget.d.b
        public void a() {
            YYTextView r0 = OptionActivityLayout.s(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.mTvCountdownTime");
            k.E(r0);
            YYSvgaImageView r1 = OptionActivityLayout.s(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r1, "binding.mSvgaActivity");
            k.E(r1);
            RecycleImageView r2 = OptionActivityLayout.s(this.a).b;
            Intrinsics.checkNotNullExpressionValue(r2, "binding.mIvActivity");
            k.E(r2);
            com.yy.appbase.common.c r3 = this.b;
            if (r3 == null) goto L6;
            r3.onFinish();
            return;
        }

        @Override // com.yy.appbase.widget.d.b
        public void b(int r2) {
            String r3 = OptionActivityLayout.r(this.a, r2);
            OptionActivityLayout.s(this.a).f.setText(r3);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ OptionActivityLayout a;

        c(OptionActivityLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r2) {
            YYSvgaImageView r3 = OptionActivityLayout.s(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.mSvgaActivity");
            k.E(r3);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            if (r3 == null) goto L11;
            RecycleImageView r0 = OptionActivityLayout.s(this.a).b;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.mIvActivity");
            if (r0.getVisibility() != 0) goto L6;
            boolean r1 = true;
        L7:
            if (r1 == true) goto L12;
            YYSvgaImageView r2 = OptionActivityLayout.s(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r2, "binding.mSvgaActivity");
            k.Y(r2);
            OptionActivityLayout.s(this.a).c.setVideoItem(r3);
            OptionActivityLayout.s(this.a).c.A();
            return;
        L12:
            return;
        L6:
            r1 = false;
            goto L7
        }
    }

    static {
        c = new a(null);
    }

    public OptionActivityLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.home.base.databinding.a r7 = com.yy.hiyo.home.base.databinding.a.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ActivityBinding::inflate)");
        this.b = r7;
        setOrientation(0);
        setGravity(16);
        YYTextView r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.mTvCountdownTime");
        k.D(r8, FontUtils.FontType.HagoNumber);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = com.yy.hiyo.home.base.databinding.a.b(r9, this);
        goto L7
    }

    public OptionActivityLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.home.base.databinding.a r7 = com.yy.hiyo.home.base.databinding.a.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ActivityBinding::inflate)");
        this.b = r7;
        setOrientation(0);
        setGravity(16);
        YYTextView r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.mTvCountdownTime");
        k.D(r8, FontUtils.FontType.HagoNumber);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = com.yy.hiyo.home.base.databinding.a.b(r9, this);
        goto L7
    }

    private final void C(int r3, int r4, String r5) {
        YYSvgaImageView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mSvgaActivity");
        k.E(r0);
        this.b.c.I();
        this.b.b.getLayoutParams().width = r3;
        this.b.b.getLayoutParams().height = r4;
        RecycleImageView r6 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mIvActivity");
        k.Y(r6);
        g.Q(this.b.b, r5);
    }

    public static final /* synthetic */ String r(OptionActivityLayout r0, int r1) {
        return r0.u(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.home.base.databinding.a s(OptionActivityLayout r0) {
        return r0.b;
    }

    private final String u(int r9) {
        if (r9 <= 3600) goto L5;
        int r5 = r9 / BuildConfig.VERSION_CODE;
        StringBuilder r6 = new StringBuilder();
        d0 r7 = d0.a;
        String r8 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r5)}, 1));
        Intrinsics.checkNotNullExpressionValue(r8, "format(format, *args)");
        r6.append(r8);
        r6.append(':');
        String r10 = r6.toString();
    L6:
        int r11 = (r9 % BuildConfig.VERSION_CODE) / 60;
        StringBuilder r12 = new StringBuilder();
        r12.append(r10);
        d0 r13 = d0.a;
        String r14 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r11)}, 1));
        Intrinsics.checkNotNullExpressionValue(r14, "format(format, *args)");
        r12.append(r14);
        r12.append(':');
        String r15 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r9 % 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(r15, "format(format, *args)");
        r12.append(r15);
        return r12.toString();
    L5:
        r10 = "00:";
        goto L6
    }

    public final void A() {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    public final void B(int r2, @Nullable com.yy.appbase.common.c r3) {
        d r0 = this.a;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.a = new d(r2);
        this.b.f.setText("");
        YYTextView r4 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.mTvActivityTitle");
        k.E(r4);
        YYTextView r5 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.mTvCountdownTime");
        k.Y(r5);
        d r6 = this.a;
        if (r6 == null) goto L9;
        r6.d(new b(this, r3));
    L9:
        d r7 = this.a;
        if (r7 == null) goto L13;
        r7.e();
        return;
    }

    public final void D() {
        YYSvgaImageView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mSvgaActivity");
        k.E(r0);
        this.b.c.I();
        RecycleImageView r1 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mIvActivity");
        k.E(r1);
        YYTextView r2 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mTvActivityTitle");
        k.E(r2);
    }

    public final void E(int r4, @Nullable String r5, int r6, int r7) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L10:
        r0 = false;
    L11:
        if (r0 == true) goto L13;
        return;
    L13:
        int r1 = CommonExtensionsKt.d(40).intValue();
        if (CommonExtensionsKt.d(Integer.valueOf(r7)).intValue() > r1) goto L18;
        if (r7 == 0) goto L18;
        int r8 = CommonExtensionsKt.d(Integer.valueOf(r7)).intValue();
    L20:
        if (CommonExtensionsKt.d(Integer.valueOf(r6)).intValue() > r1) goto L25;
        if (r6 == 0) goto L25;
        r1 = CommonExtensionsKt.d(Integer.valueOf(r6)).intValue();
    L25:
        if (r4 != PictureType.StaticPic.getValue()) goto L28;
        C(r1, r8, r5);
        return;
    L28:
        if (r4 != PictureType.DynamicPic.getValue()) goto L32;
        RecycleImageView r9 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.mIvActivity");
        k.E(r9);
        this.b.c.getLayoutParams().width = r1;
        this.b.c.getLayoutParams().height = r8;
        i.l(this.b.c, r5, new c(this));
        return;
    L32:
        return;
    L18:
        r8 = r1;
        goto L20
    L5:
        if (r5.length() <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 != true) goto L10;
    L7:
        r2 = false;
        goto L8
    }

    public final void F(@Nullable String r3, int r4) {
        this.b.b.getLayoutParams().width = -2;
        ViewGroup.LayoutParams r0 = this.b.b.getLayoutParams();
        r0.height = f.c;
        YYSvgaImageView r1 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mSvgaActivity");
        k.E(r1);
        this.b.c.I();
        RecycleImageView r2 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mIvActivity");
        k.Y(r2);
        g.R(this.b.b, r3, r4);
    }

    public final void H(@Nullable String r2, @EntranceActStyle$Style int r3) {
        this.b.d.setText(r2);
        YYTextView r4 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.mTvActivityTitle");
        k.Y(r4);
        YYTextView r5 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.mTvCountdownTime");
        k.E(r5);
        if (r3 != 1) goto L6;
        this.b.d.setTextColor(x0.b(R.color.color_999999));
        this.b.d.setTypeface(Typeface.defaultFromStyle(0));
        this.b.d.setTextSize(14.0f);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setRightActPic(@Nullable String r3) {
        C(-2, f.c, r3);
    }

    public final void setRightActivityIcon(@DrawableRes int r3) {
        this.b.b.getLayoutParams().width = -2;
        this.b.b.getLayoutParams().height = -2;
        YYSvgaImageView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mSvgaActivity");
        k.E(r0);
        this.b.c.I();
        RecycleImageView r1 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mIvActivity");
        k.Y(r1);
        g.P(this.b.b, r3);
    }

    public final void z() {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }
}
