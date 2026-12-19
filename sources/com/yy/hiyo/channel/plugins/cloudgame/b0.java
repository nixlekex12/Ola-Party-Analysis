package com.yy.hiyo.channel.plugins.cloudgame;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.widget.SeekBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class b0 extends YYLinearLayout {

    @NotNull
    public static final c g = null;

    @NotNull
    private final d0.a a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.cloudgame.databinding.a b;
    private final CloudGamePresenter c;
    private boolean d;
    private boolean f;

    public static final class a implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ b0 a;

        a(b0 r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@NotNull SeekBar r1, int r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r1, "seekBar");
            b0.u(this.a).a();
            b0.A(this.a);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@NotNull SeekBar r2) {
            Intrinsics.checkNotNullParameter(r2, "seekBar");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@NotNull SeekBar r2) {
            Intrinsics.checkNotNullParameter(r2, "seekBar");
        }
    }

    public static final class b implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ b0 a;

        b(b0 r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@NotNull SeekBar r1, int r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r1, "seekBar");
            b0.u(this.a).a();
            b0.z(this.a);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@NotNull SeekBar r2) {
            Intrinsics.checkNotNullParameter(r2, "seekBar");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@NotNull SeekBar r2) {
            Intrinsics.checkNotNullParameter(r2, "seekBar");
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new c(null);
    }

    public b0(@NotNull Context r4, @NotNull CloudGameOperationPresenter r5, @NotNull d0.a r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "cloudGameOperationPresenter");
        Intrinsics.checkNotNullParameter(r6, "mCallback");
        super(r4);
        this.a = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.cloudgame.databinding.a r8 = com.yy.hiyo.channel.plugins.cloudgame.databinding.a.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…meVolumeBinding::inflate)");
        this.b = r8;
        CloudGamePresenter r9 = (CloudGamePresenter) r5.getPresenter(CloudGamePresenter.class);
        this.c = r9;
        setClickable(true);
        r8.b.setProgress(r9.Gf());
        r8.c.setProgress(r9.Hf());
        r8.c.setOnSeekBarChangeListener(new a(this));
        r8.b.setOnSeekBarChangeListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.cloudgame.databinding.a.c(r10, this, true);
        goto L7
    }

    public static final /* synthetic */ void A(b0 r0) {
        r0.D();
    }

    private final void B() {
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        com.yy.base.thread.c.f(1, new a0(this), 1200);
    }

    private static final void C(b0 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.isAttachToWindow() == true) goto L5;
        return;
    L5:
        r3.d = false;
        r3.c.Ff(0, kotlin.ranges.l.f(100, kotlin.ranges.l.c(0, r3.b.b.getProgress())));
    }

    private final void D() {
        if (this.f == false) goto L5;
        return;
    L5:
        this.f = true;
        com.yy.base.thread.c.f(1, new z(this), 1200);
    }

    private static final void E(b0 r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.isAttachToWindow() == true) goto L5;
        return;
    L5:
        r4.f = false;
        r4.c.Ff(1, kotlin.ranges.l.f(100, kotlin.ranges.l.c(0, r4.b.c.getProgress())));
    }

    public static /* synthetic */ void r(b0 r0) {
        E(r0);
    }

    public static /* synthetic */ void s(b0 r0) {
        C(r0);
    }

    public static final /* synthetic */ d0.a u(b0 r0) {
        return r0.a;
    }

    public static final /* synthetic */ void z(b0 r0) {
        r0.B();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d = false;
        this.f = false;
    }
}
