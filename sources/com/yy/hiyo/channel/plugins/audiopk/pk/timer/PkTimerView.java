package com.yy.hiyo.channel.plugins.audiopk.pk.timer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.opensource.svgaplayer.z;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.plugins.audiopk.databinding.l;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PkTimerView extends YYRelativeLayout {
    private boolean a;
    private long b;

    @NotNull
    private final l c;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ PkTimerView a;

        a(PkTimerView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r2) {
            if (r2 == null) goto L4;
            r2.printStackTrace();
        L4:
            PkTimerView.S(this.a, false);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            if (r3 == null) goto L5;
            PkTimerView.T(this.a, r3.w(), r3.s());
            return;
        }
    }

    @JvmOverloads
    public PkTimerView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkTimerView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        l r8 = l.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…oPkTimerBinding::inflate)");
        this.c = r8;
        setLayoutParams(new ViewGroup.LayoutParams(-1, w0.d(58.0f)));
        if (e0.i() == false) goto L10;
        setLayoutDirection(0);
    L10:
        r8.d.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = l.b(r9, this);
        goto L7
    }

    public /* synthetic */ PkTimerView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void S(PkTimerView r0, boolean r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void T(PkTimerView r0, int r1, int r2) {
        r0.W(r1, r2);
    }

    private final void U() {
        if (this.c.b.m() == false) goto L5;
        this.c.b.I();
        this.c.b.setVisibility(8);
        setCommonTimerVisible(true);
    L5:
        this.a = false;
    }

    private final void V() {
        if (this.a == false) goto L5;
        return;
    L5:
        this.a = true;
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.c.b;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.plugins.audiopk.b.g;
        Intrinsics.checkNotNullExpressionValue(r2, "audio_pk_last_10s");
        r0.k(r1, r2, new a(this));
    }

    private final void W(int r8, int r9) {
        long r0 = this.b;
        boolean r3 = false;
        if (1 <= r0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L17;
        this.c.b.setVisibility(0);
        setCommonTimerVisible(false);
        this.c.b.setLoops(1);
        long r2 = r8;
        long r10 = r2 - (((long) r9) * this.b);
        if (0 <= r10) goto L12;
    L14:
        if (r3 == false) goto L18;
        this.c.b.G((int) r10, true);
        return;
    L18:
        return;
    L12:
        if (r10 >= r2) goto L14;
        r3 = true;
        goto L14
    L17:
        return;
    L5:
        if (r0 >= 11) goto L7;
        r1 = true;
        goto L8
    }

    private final void setCommonTimerVisible(boolean r2) {
        if (r2 == false) goto L4;
        YYTextView r3 = this.c.d;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        this.c.c.setVisibility(r0);
        return;
    L4:
        r3 = this.c.d;
        r0 = 8;
        goto L5
    }

    @SuppressLint({"SetTextI18n"})
    public final void X(long r6) {
        this.b = r6;
        if (1 <= r6) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L11;
        V();
    L18:
        if (this.c.b.m() == false) goto L20;
        return;
    L20:
        YYTextView r0 = this.c.d;
        StringBuilder r1 = new StringBuilder();
        r1.append(r6);
        r1.append('s');
        r0.setText(r1.toString());
        return;
    L11:
        if (r6 <= 10) goto L18;
        if (this.a == false) goto L15;
    L16:
        this.a = false;
        this.c.b.setVisibility(8);
        setCommonTimerVisible(true);
        goto L18
    L15:
        if (this.c.d.getVisibility() == 0) goto L18;
    L5:
        if (r6 >= 11) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        U();
    }

    public final void setPkTheme(@NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2) {
        Intrinsics.checkNotNullParameter(r2, "builder");
        this.c.c.setThemeBuilder(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 == 0) goto L6;
        U();
        return;
    }
}
