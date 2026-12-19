package androidx.appcompat.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.android.HwBuildEx;

/* JADX INFO: loaded from: classes.dex */
class d0 {
    private static final int[] c = null;
    private final ProgressBar a;
    private Bitmap b;

    @RequiresApi
    private static class a {
        public static void a(LayerDrawable r1, LayerDrawable r2, int r3) {
            c0.a(r2, r3, l.a(r1, r3));
            n.a(r2, r3, m.a(r1, r3));
            p.a(r2, r3, o.a(r1, r3));
            r.a(r2, r3, q.a(r1, r3));
            t.a(r2, r3, s.a(r1, r3));
            v.a(r2, r3, u.a(r1, r3));
            x.a(r2, r3, w.a(r1, r3));
            z.a(r2, r3, y.a(r1, r3));
            b0.a(r2, r3, a0.a(r1, r3));
        }
    }

    static {
        c = new int[]{R.attr.indeterminateDrawable, R.attr.progressDrawable};
    }

    d0(ProgressBar r1) {
        this.a = r1;
    }

    private Shape a() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    private Drawable e(Drawable r7) {
        if ((r7 instanceof AnimationDrawable) == false) goto L11;
        AnimationDrawable r8 = (AnimationDrawable) r7;
        int r0 = r8.getNumberOfFrames();
        AnimationDrawable r1 = new AnimationDrawable();
        r1.setOneShot(r8.isOneShot());
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L8;
        Drawable r4 = d(r8.getFrame(r2), true);
        r4.setLevel(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r1.addFrame(r4, r8.getDuration(r2));
        r2 = r2 + 1;
        goto L6
    L8:
        r1.setLevel(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        return r1;
    L11:
        return r7;
    }

    Bitmap b() {
        return this.b;
    }

    void c(AttributeSet r4, int r5) {
        h2 r6 = h2.v(this.a.getContext(), r4, c, r5, 0);
        Drawable r7 = r6.h(0);
        if (r7 == null) goto L5;
        this.a.setIndeterminateDrawable(e(r7));
    L5:
        Drawable r8 = r6.h(1);
        if (r8 == null) goto L8;
        this.a.setProgressDrawable(d(r8, false));
    L8:
        r6.w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting
    Drawable d(Drawable r8, boolean r9) {
        if ((r8 instanceof androidx.core.graphics.drawable.r) == false) goto L8;
        androidx.core.graphics.drawable.r r0 = (androidx.core.graphics.drawable.r) r8;
        Drawable r1 = r0.b();
        if (r1 == null) goto L35;
        r0.a(d(r1, r9));
    L35:
        return r8;
    L8:
        if ((r8 instanceof LayerDrawable) == false) goto L27;
        LayerDrawable r10 = (LayerDrawable) r8;
        int r11 = r10.getNumberOfLayers();
        Drawable[] r2 = new Drawable[r11];
        int r3 = 0;
        int r4 = 0;
    L10:
        if (r4 >= r11) goto L19;
        int r5 = r10.getId(r4);
        Drawable r6 = r10.getDrawable(r4);
        if (r5 != 16908301) goto L14;
    L17:
        boolean r7 = true;
    L18:
        r2[r4] = d(r6, r7);
        r4 = r4 + 1;
        goto L10
    L14:
        if (r5 == 16908303) goto L17;
        r7 = false;
        goto L18
    L19:
        LayerDrawable r12 = new LayerDrawable(r2);
    L20:
        if (r3 >= r11) goto L25;
        r12.setId(r3, r10.getId(r3));
        if (Build.VERSION.SDK_INT < 23) goto L24;
        a.a(r10, r12, r3);
    L24:
        r3 = r3 + 1;
        goto L20
    L25:
        return r12;
    L27:
        if ((r8 instanceof BitmapDrawable) == false) goto L35;
        BitmapDrawable r13 = (BitmapDrawable) r8;
        Bitmap r14 = r13.getBitmap();
        if (this.b != null) goto L31;
        this.b = r14;
    L31:
        ShapeDrawable r15 = new ShapeDrawable(a());
        BitmapShader r16 = new BitmapShader(r14, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP);
        r15.getPaint().setShader(r16);
        r15.getPaint().setColorFilter(r13.getPaint().getColorFilter());
        if (r9 == true) goto L34;
        return r15;
    L34:
        return new ClipDrawable(r15, 3, 1);
    }
}
