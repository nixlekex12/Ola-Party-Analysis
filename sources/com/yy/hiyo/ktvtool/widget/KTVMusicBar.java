package com.yy.hiyo.ktvtool.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathDashPathEffect;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes8.dex */
public class KTVMusicBar extends YYView {
    private Paint f;
    private byte[] g;

    class a implements Runnable {
        final /* synthetic */ KTVMusicBar a;

        a(KTVMusicBar r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            KTVMusicBar.b(this.a, null);
            this.a.invalidate();
        }
    }

    public KTVMusicBar(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public KTVMusicBar(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f = new Paint(1);
        setLayerType(1, null);
        Path r6 = new Path();
        r6.addCircle(0.0f, 0.0f, d(1.65f), Path.Direction.CW);
        PathDashPathEffect r7 = new PathDashPathEffect(r6, d(9.9f), d(6.6f), PathDashPathEffect.Style.ROTATE);
        this.f.setPathEffect(r7);
        this.f.setColor(Color.parseColor("#5500ffde"));
    }

    static /* synthetic */ byte[] b(KTVMusicBar r0, byte[] r1) {
        r0.g = r1;
        return r1;
    }

    private float d(float r1) {
        return w0.d(r1);
    }

    public void c() {
        u.X(new a(this), 100);
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r17) {
        float r1 = (getWidth() * 1.0f) / 31;
        byte[] r3 = this.g;
        int r5 = 0;
        if (r3 == null) goto L7;
        int r4 = (r3.length - 50) / 31;
        int r6 = getHeight();
    L5:
        if (r5 >= 31) goto L9;
        float r13 = (r5 * r1) + (r1 / 2.0f);
        r17.drawLine(r13, getHeight(), r13, (int) (r6 - (((Math.abs(this.g[Math.min((int) Math.ceil(r5 * r4), this.g.length) + r5]) * r6) / TJ.FLAG_FORCESSE3) * 1.5f)), this.f);
        r5 = r5 + 1;
    L9:
        super.onDraw(r17);
        return;
    L7:
        if (r5 >= 31) goto L9;
        float r10 = (r5 * r1) + (r1 / 2.0f);
        r17.drawLine(r10, getHeight(), r10, getHeight(), this.f);
        r5 = r5 + 1;
        goto L7
    }

    public void setBarData(byte[] r1) {
        this.g = r1;
        invalidate();
    }

    public void setColor(int r2) {
        this.f.setColor(r2);
    }
}
