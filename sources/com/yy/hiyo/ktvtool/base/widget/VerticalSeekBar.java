package com.yy.hiyo.ktvtool.base.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class VerticalSeekBar extends AppCompatSeekBar {

    private static final class a implements SeekBar.OnSeekBarChangeListener {

        @NotNull
        private final b a;

        public a(@NotNull b r2) {
            Intrinsics.checkNotNullParameter(r2, "onSeekBarChangeListener");
            this.a = r2;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@NotNull SeekBar r2, int r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "seekBar");
            this.a.a(r3, r4);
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

    public interface b {
        void a(int r1, boolean r2);
    }

    @JvmOverloads
    public VerticalSeekBar(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public VerticalSeekBar(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
    }

    public /* synthetic */ VerticalSeekBar(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onDraw(@NotNull Canvas r3) {
        Intrinsics.checkNotNullParameter(r3, "c");
        r3.rotate(-90.0f);
        r3.translate(-getHeight(), 0.0f);
        super.onDraw(r3);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r2, r1);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r2, r1, r4, r3);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (isEnabled() == true) goto L6;
        return false;
    L6:
        int r0 = r4.getAction();
        if (r0 == 0) goto L12;
        if (r0 == 1) goto L12;
        if (r0 == 2) goto L12;
    L13:
        return true;
    L12:
        setProgress(getMax() - ((int) ((getMax() * r4.getY()) / getHeight())));
        goto L13
    }

    public final void setOnSeekBarChangeListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "onSeekBarChangeListener");
        super.setOnSeekBarChangeListener(new a(r2));
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int r3) {
        monitor-enter(this);
        super.setProgress(r3);     // Catch: Throwable -> L6
        onSizeChanged(getWidth(), getHeight(), 0, 0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
