package com.yy.hiyo.channel.plugins.radio.cloudgame;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.SeekBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class p extends YYLinearLayout {

    @NotNull
    public static final c g = null;

    @NotNull
    private final r.a a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.databinding.m b;
    private final RadioCloudGamePresenter c;
    private boolean d;
    private boolean f;

    public static final class a implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ p a;

        a(p r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@NotNull SeekBar r1, int r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r1, "seekBar");
            p.u(this.a).a();
            p.A(this.a);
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
        final /* synthetic */ p a;

        b(p r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@NotNull SeekBar r1, int r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r1, "seekBar");
            p.u(this.a).a();
            p.z(this.a);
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

    public p(@NotNull Context r4, @NotNull RadioCloudGameOperationPresenter r5, @NotNull r.a r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "cloudGameOperationPresenter");
        Intrinsics.checkNotNullParameter(r6, "mCallback");
        super(r4);
        this.a = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.radio.databinding.m r8 = com.yy.hiyo.channel.plugins.radio.databinding.m.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…meVolumeBinding::inflate)");
        this.b = r8;
        RadioCloudGamePresenter r9 = (RadioCloudGamePresenter) r5.getPresenter(RadioCloudGamePresenter.class);
        this.c = r9;
        setClickable(true);
        r8.b.setProgress(r9.sf());
        r8.c.setProgress(r9.tf());
        r8.c.setOnSeekBarChangeListener(new a(this));
        r8.b.setOnSeekBarChangeListener(new b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.radio.databinding.m.c(r10, this, true);
        goto L7
    }

    public static final /* synthetic */ void A(p r0) {
        r0.D();
    }

    private final void B() {
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        com.yy.base.thread.c.f(1, new o(this), 1200);
    }

    private static final void C(p r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.isAttachToWindow() == true) goto L5;
        return;
    L5:
        r3.d = false;
        r3.c.rf(0, kotlin.ranges.l.f(100, kotlin.ranges.l.c(0, r3.b.b.getProgress())));
    }

    private final void D() {
        if (this.f == false) goto L5;
        return;
    L5:
        this.f = true;
        com.yy.base.thread.c.f(1, new n(this), 1200);
    }

    private static final void E(p r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.isAttachToWindow() == true) goto L5;
        return;
    L5:
        r4.f = false;
        r4.c.rf(1, kotlin.ranges.l.f(100, kotlin.ranges.l.c(0, r4.b.c.getProgress())));
    }

    public static /* synthetic */ void r(p r0) {
        E(r0);
    }

    public static /* synthetic */ void s(p r0) {
        C(r0);
    }

    public static final /* synthetic */ r.a u(p r0) {
        return r0.a;
    }

    public static final /* synthetic */ void z(p r0) {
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
