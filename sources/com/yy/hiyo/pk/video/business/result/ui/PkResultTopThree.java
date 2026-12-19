package com.yy.hiyo.pk.video.business.result.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.hiyo.pk.databinding.t;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkResultTopThree extends YYConstraintLayout {

    @Nullable
    private a d;

    @NotNull
    private final t f;
    private long g;

    @NotNull
    private final Runnable h;

    public interface a {
        void a();
    }

    public static final class b implements Runnable {
        final /* synthetic */ PkResultTopThree a;

        b(PkResultTopThree r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = PkResultTopThree.s3(this.a);
            PkResultTopThree r1 = this.a;
            if (r0 <= 0) goto L12;
            PkResultTopThree.t3(r1, PkResultTopThree.s3(r1) - 1);
            YYTextView r2 = PkResultTopThree.r3(this.a).j;
            if (r2 == null) goto L9;
            r2.setText(String.valueOf(PkResultTopThree.s3(this.a)));
        L9:
            if (PkResultTopThree.r3(this.a).j.getVisibility() == 0) goto L11;
            YYTextView r3 = PkResultTopThree.r3(this.a).j;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.tvCountDown");
            k.Y(r3);
        L11:
            u.X(this, 1000);
            return;
        L12:
            a r4 = r1.getICallback();
            if (r4 == null) goto L17;
            r4.a();
            return;
        }
    }

    public PkResultTopThree(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        t r6 = t.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…sultTop3Binding::inflate)");
        this.f = r6;
        this.g = 4;
        this.h = new b(this);
        u3();
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = t.b(r7, this);
        goto L7
    }

    public PkResultTopThree(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        t r7 = t.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…sultTop3Binding::inflate)");
        this.f = r7;
        this.g = 4;
        this.h = new b(this);
        u3();
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = t.b(r8, this);
        goto L7
    }

    public PkResultTopThree(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        t r8 = t.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…sultTop3Binding::inflate)");
        this.f = r8;
        this.g = 4;
        this.h = new b(this);
        u3();
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = t.b(r9, this);
        goto L7
    }

    public static final /* synthetic */ t r3(PkResultTopThree r0) {
        return r0.f;
    }

    public static final /* synthetic */ long s3(PkResultTopThree r2) {
        return r2.g;
    }

    public static final /* synthetic */ void t3(PkResultTopThree r0, long r1) {
        r0.g = r1;
    }

    private final void u3() {
        YYTextView r0 = this.f.j;
        if (r0 == null) goto L5;
        r0.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
    L5:
        YYTextView r1 = this.f.i;
        if (r1 == null) goto L9;
        r1.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        return;
    }

    public final void B3(@NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "number");
        this.f.i.setText(r2);
        this.f.i.setCompoundDrawablesWithIntrinsicBounds(x0.e(r3), null, null, null);
        this.f.i.setTextColor(x0.b(r4));
    }

    @Nullable
    public final a getICallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u.Y(this.h);
    }

    public final void setICallback(@Nullable a r1) {
        this.d = r1;
    }

    public final void v3(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "avatar");
        g.R(this.f.g, r3, R.drawable.icon_avatar_default_male);
    }

    public final void w3(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "avatar");
        g.R(this.f.b, r3, R.drawable.icon_avatar_default_male);
    }

    public final void y3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "avatar");
        g.Q(this.f.d, r2);
    }

    public final void z3(long r3) {
        this.g = r3 - 1;
        u.X(this.h, 1000);
    }
}
