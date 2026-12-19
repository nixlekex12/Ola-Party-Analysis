package com.yy.hiyo.channel.component.music.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes6.dex */
public class VolumeSeekBar extends AppCompatSeekBar {
    private Paint b;
    private float c;
    private float d;
    private String f;

    public VolumeSeekBar(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.f = "";
        b();
    }

    public VolumeSeekBar(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.f = "";
        b();
    }

    private void a() {
        this.f = getProgress() + "%";
        Paint.FontMetrics r0 = this.b.getFontMetrics();
        this.c = this.b.measureText(this.f);
        this.d = r0.descent - r0.ascent;
    }

    private void b() {
        Paint r0 = new Paint();
        this.b = r0;
        r0.setAntiAlias(true);
        this.b.setTextSize(w0.n(11.0f));
        this.b.setColor(Color.parseColor("#333333"));
        this.b.setTypeface(Typeface.DEFAULT_BOLD);
        setThumbOffset(0);
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas r5) {
        monitor-enter(this);
        super.onDraw(r5);     // Catch: Throwable -> L6
        a();     // Catch: Throwable -> L6
        Rect r0 = getThumb().getBounds();     // Catch: Throwable -> L6
        r5.drawText(this.f, (r0.left + r0.width()) - (this.c / 2.0f), ((r0.height() / 2.0f) + (this.d / 2.0f)) - 5.0f, this.b);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void setText(String r1) {
        this.f = r1;
    }
}
