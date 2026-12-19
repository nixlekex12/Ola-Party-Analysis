package pl.droidsonroids.gif;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.RawRes;
import com.live.party.R;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
final class h {
    static final List<String> a = null;

    static class a extends b {
        final int c;
        final int d;

        a() {
        }

        a(ImageView r1, AttributeSet r2, int r3, int r4) {
            super(r1, r2, r3, r4);
            this.c = a(r1, r2, true);
            this.d = a(r1, r2, false);
        }

        private static int a(ImageView r3, AttributeSet r4, boolean r5) {
            if (r5 == false) goto L4;
            String r0 = "src";
        L5:
            int r6 = r4.getAttributeResourceValue("http://schemas.android.com/apk/res/android", r0, 0);
            if (r6 <= 0) goto L12;
            String r1 = r3.getResources().getResourceTypeName(r6);
            if (h.a.contains(r1) == false) goto L12;
            if (h.e(r3, r5, r6) == true) goto L12;
            return r6;
        L12:
            return 0;
        L4:
            r0 = "background";
            goto L5
        }
    }

    static class b {
        boolean a;
        final int b;

        b() {
            this.b = -1;
        }

        b(View r2, AttributeSet r3, int r4, int r5) {
            TypedArray r6 = r2.getContext().obtainStyledAttributes(r3, new int[]{R.attr.freezesAnimation, R.attr.loopCount}, r4, r5);
            this.a = r6.getBoolean(0, false);
            this.b = r6.getInt(1, -1);
            r6.recycle();
        }
    }

    static {
        a = Arrays.asList(new String[]{"raw", "drawable", "mipmap"});
    }

    static void a(int r1, Drawable r2) {
        if ((r2 instanceof c) == false) goto L6;
        ((c) r2).m(r1);
        return;
    }

    static float b(@NonNull Resources r2, @DrawableRes @RawRes int r3) {
        TypedValue r0 = new TypedValue();
        r2.getValue(r3, r0, true);
        int r4 = r0.density;
        if (r4 != 0) goto L6;
        r4 = 160;
    L9:
        int r5 = r2.getDisplayMetrics().densityDpi;
        if (r4 <= 0) goto L14;
        if (r5 > 0) goto L13;
        return 1.0f;
    L13:
        return r5 / r4;
    L14:
        return 1.0f;
    L6:
        if (r4 != 65535) goto L9;
        r4 = 0;
        goto L9
    }

    static a c(ImageView r1, AttributeSet r2, int r3, int r4) {
        if (r2 == null) goto L10;
        if (r1.isInEditMode() == true) goto L10;
        a r0 = new a(r1, r2, r3, r4);
        int r5 = r0.b;
        if (r5 < 0) goto L8;
        a(r5, r1.getDrawable());
        a(r5, r1.getBackground());
    L8:
        return r0;
    L10:
        return new a();
    }

    static boolean d(ImageView r2, Uri r3) {
        if (r3 != null) goto L9;
        return false;
    L9:
        r2.setImageDrawable(new c(r2.getContext().getContentResolver(), r3));     // Catch: IOException -> L8
        return true;
    L11:
        return false;
    }

    static boolean e(ImageView r4, boolean r5, int r6) {
        Resources r0 = r4.getResources();
        if (r0 != null) goto L15;
    L13:
        return false;
    L15:
        String r2 = r0.getResourceTypeName(r6);     // Catch: Throwable -> L14
        if (a.contains(r2) == true) goto L7;
        return false;
    L7:
        c r3 = new c(r0, r6);     // Catch: Throwable -> L14
        if (r5 == false) goto L10;
        r4.setImageDrawable(r3);     // Catch: Throwable -> L14
        return true;
    L10:
        r4.setBackground(r3);     // Catch: Throwable -> L14
        return true;
    }
}
