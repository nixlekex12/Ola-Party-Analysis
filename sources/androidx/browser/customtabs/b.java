package androidx.browser.customtabs;

import android.os.Bundle;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    @Nullable
    @ColorInt
    public final Integer a;

    @Nullable
    @ColorInt
    public final Integer b;

    @Nullable
    @ColorInt
    public final Integer c;

    @Nullable
    @ColorInt
    public final Integer d;

    public static final class a {

        @Nullable
        @ColorInt
        private Integer a;

        @Nullable
        @ColorInt
        private Integer b;

        @Nullable
        @ColorInt
        private Integer c;

        @Nullable
        @ColorInt
        private Integer d;

        public a() {
        }

        @NonNull
        public b a() {
            return new b(this.a, this.b, this.c, this.d);
        }

        @NonNull
        public a b(@ColorInt int r2) {
            this.a = Integer.valueOf(r2 | (-16777216));
            return this;
        }
    }

    b(@Nullable @ColorInt Integer r1, @Nullable @ColorInt Integer r2, @Nullable @ColorInt Integer r3, @Nullable @ColorInt Integer r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    Bundle a() {
        Bundle r0 = new Bundle();
        Integer r1 = this.a;
        if (r1 == null) goto L5;
        r0.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", r1.intValue());
    L5:
        Integer r2 = this.b;
        if (r2 == null) goto L8;
        r0.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", r2.intValue());
    L8:
        Integer r3 = this.c;
        if (r3 == null) goto L11;
        r0.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", r3.intValue());
    L11:
        Integer r4 = this.d;
        if (r4 == null) goto L14;
        r0.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", r4.intValue());
    L14:
        return r0;
    }
}
