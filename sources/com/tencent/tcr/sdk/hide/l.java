package com.tencent.tcr.sdk.hide;

import android.graphics.Rect;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.tencent.tcr.sdk.api.view.TcrRenderView;
import java.util.Locale;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes4.dex */
@UiThread
public class l extends Observable {
    public static final /* synthetic */ int h = 0;
    public int a;
    public int b;
    public int c;
    public int d;
    public TcrRenderView.VideoRotation e;
    public TcrRenderView.ScaleType f;

    @Nullable
    public Rect g;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[TcrRenderView.ScaleType.values().length];
            a = r0;
            r0[TcrRenderView.ScaleType.SCALE_ASPECT_FILL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[TcrRenderView.ScaleType.SCALE_ASPECT_FIT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[TcrRenderView.ScaleType.SCALE_ASPECT_CROP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static class b {
        public static final l a = null;

        static {
            a = new l();
        }
    }

    public l() {
        this.e = TcrRenderView.VideoRotation.ROTATION_0;
        this.f = TcrRenderView.ScaleType.SCALE_ASPECT_FIT;
    }

    public static l a() {
        return b.a;
    }

    @Override // java.util.Observable
    public synchronized void addObserver(Observer r1) {
        monitor-enter(this);
        super.addObserver(r1);     // Catch: Throwable -> L6
        d();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public TcrRenderView.ScaleType b() {
        return this.f;
    }

    public TcrRenderView.VideoRotation c() {
        return this.e;
    }

    public final void d() {
        TcrRenderView.VideoRotation r1 = this.e;
        if (r1 != null) goto L7;
        com.tencent.component.utils.d.k("ViewPort", "updateViewPort() mVideoRotation=null");
        return;
    L7:
        if (((r1.getValue() / 90) % 2) != 0) goto L9;
        int r2 = this.a;
    L11:
        if (((this.e.getValue() / 90) % 2) != 0) goto L13;
        int r4 = this.b;
    L15:
        if (r2 < 1) goto L47;
        if (r4 < 1) goto L47;
        int r8 = this.c;
        if (r8 < 1) goto L45;
        int r9 = this.d;
        if (r9 < 1) goto L45;
        TcrRenderView.ScaleType r5 = this.f;
        if (r5 != null) goto L27;
        com.tencent.component.utils.d.k("ViewPort", "updateViewPort() mScaleType=null");
        return;
    L27:
        double r10 = (((double) r2) * 1.0d) / ((double) r4);
        double r14 = r8;
        int r17 = r4;
        double r3 = r9;
        double r12 = (1.0d * r14) / r3;
        Locale r6 = Locale.ENGLISH;
        com.tencent.component.utils.d.a("ViewPort", String.format(r6, "scaleType:%s video[%d,%d]:%3f view[%d,%d]:%3f", new Object[]{r5, Integer.valueOf(r2), Integer.valueOf(r17), Double.valueOf(r10), Integer.valueOf(r8), Integer.valueOf(r9), Double.valueOf(r12)}));
        int r7 = a.a[r5.ordinal()];
        if (r7 != 1) goto L30;
        Rect r11 = new Rect(0, 0, r8, r9);
    L43:
        this.g = r11;
        com.tencent.component.utils.d.k("ViewPort", "updateViewPort() new ViewPort:" + this.g);
        setChanged();
        notifyObservers(this.g);
        clearChanged();
        return;
    L30:
        if (r7 == 2) goto L39;
        if (r7 != 3) goto L37;
        if (r12 <= r10) goto L35;
        int r0 = (int) (r14 / r10);
        r11 = new Rect(0, (r9 - r0) / 2, r8, r0);
        goto L43
    L35:
        int r13 = (int) (r10 * r3);
        r11 = new Rect((r8 - r13) / 2, 0, r13, r9);
        goto L43
    L37:
        throw new IllegalArgumentException(String.format(r6, "unexpected ScaleType:%s", new Object[]{r5}));
    L39:
        if (r12 <= r10) goto L41;
        int r15 = (int) (r10 * r3);
        r11 = new Rect((r8 - r15) / 2, 0, r15, r9);
        goto L43
    L41:
        int r16 = (int) (r14 / r10);
        r11 = new Rect(0, (r17 - r16) / 2, r8, r16);
    L45:
        com.tencent.component.utils.d.k("ViewPort", "updateViewPort() view size < 1 [" + this.c + "," + this.d + "]");
        return;
    L47:
        com.tencent.component.utils.d.k("ViewPort", "updateViewPort() video size < 1 [" + r2 + "," + r4 + "]");
        return;
    L13:
        r4 = this.a;
        goto L15
    L9:
        r2 = this.b;
        goto L11
    }
}
