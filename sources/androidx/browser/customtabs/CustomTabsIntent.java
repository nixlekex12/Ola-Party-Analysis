package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.AnimRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CustomTabsIntent {

    @NonNull
    public final Intent a;

    @Nullable
    public final Bundle b;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ActivityHeightResizeBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface CloseButtonPosition {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ColorScheme {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ShareState {
    }

    @RequiresApi
    private static class a {
        @Nullable
        @DoNotInline
        static String a() {
            LocaleList r0 = e.a();
            if (f.a(r0) > 0) goto L7;
            return null;
        L7:
            return g.a(r0, 0).toLanguageTag();
        }
    }

    public static final class b {
        private final Intent a;
        private final androidx.browser.customtabs.b.a b;

        @Nullable
        private ArrayList<Bundle> c;

        @Nullable
        private Bundle d;

        @Nullable
        private ArrayList<Bundle> e;

        @Nullable
        private SparseArray<Bundle> f;

        @Nullable
        private Bundle g;
        private int h;
        private boolean i;

        public b() {
            this.a = new Intent("android.intent.action.VIEW");
            this.b = new androidx.browser.customtabs.b.a();
            this.h = 0;
            this.i = true;
        }

        public b(@Nullable m r3) {
            this.a = new Intent("android.intent.action.VIEW");
            this.b = new androidx.browser.customtabs.b.a();
            this.h = 0;
            this.i = true;
            if (r3 == null) goto L6;
            h(r3);
            return;
        }

        @RequiresApi
        private void d() {
            String r0 = a.a();
            if (TextUtils.isEmpty(r0) == false) goto L5;
            return;
        L5:
            if (this.a.hasExtra("com.android.browser.headers") == false) goto L7;
            Bundle r1 = this.a.getBundleExtra("com.android.browser.headers");
        L9:
            if (r1.containsKey("Accept-Language") == true) goto L13;
            r1.putString("Accept-Language", r0);
            this.a.putExtra("com.android.browser.headers", r1);
            return;
        L13:
            return;
        L7:
            r1 = new Bundle();
            goto L9
        }

        private void i(@Nullable IBinder r3, @Nullable PendingIntent r4) {
            Bundle r0 = new Bundle();
            androidx.core.app.m.b(r0, "android.support.customtabs.extra.SESSION", r3);
            if (r4 == null) goto L5;
            r0.putParcelable("android.support.customtabs.extra.SESSION_ID", r4);
        L5:
            this.a.putExtras(r0);
        }

        @NonNull
        public CustomTabsIntent a() {
            if (this.a.hasExtra("android.support.customtabs.extra.SESSION") == true) goto L5;
            i(null, null);
        L5:
            ArrayList<Bundle> r0 = this.c;
            if (r0 == null) goto L8;
            this.a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", r0);
        L8:
            ArrayList<Bundle> r1 = this.e;
            if (r1 == null) goto L11;
            this.a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", r1);
        L11:
            this.a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.i);
            this.a.putExtras(this.b.a().a());
            Bundle r2 = this.g;
            if (r2 == null) goto L15;
            this.a.putExtras(r2);
        L15:
            if (this.f == null) goto L17;
            Bundle r3 = new Bundle();
            r3.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f);
            this.a.putExtras(r3);
        L17:
            this.a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.h);
            if (Build.VERSION.SDK_INT < 24) goto L21;
            d();
        L21:
            return new CustomTabsIntent(this.a, this.d);
        }

        @NonNull
        @Deprecated
        public b b() {
            this.a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", true);
            return this;
        }

        @NonNull
        public b c(int r3, @NonNull androidx.browser.customtabs.b r4) {
            if (r3 < 0) goto L12;
            if (r3 > 2) goto L12;
            if (r3 == 0) goto L12;
            if (this.f != null) goto L9;
            this.f = new SparseArray();
        L9:
            this.f.put(r3, r4.a());
            return this;
        L12:
            throw new IllegalArgumentException("Invalid colorScheme: " + r3);
        }

        @NonNull
        public b e(@NonNull androidx.browser.customtabs.b r1) {
            this.g = r1.a();
            return this;
        }

        @NonNull
        public b f(@NonNull Context r1, @AnimRes int r2, @AnimRes int r3) {
            Bundle r4 = androidx.core.app.f.a(r1, r2, r3).b();
            this.a.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", r4);
            return this;
        }

        @NonNull
        public b g(boolean r1) {
            this.i = r1;
            return this;
        }

        @NonNull
        public b h(@NonNull m r3) {
            this.a.setPackage(r3.f().getPackageName());
            i(r3.e(), r3.g());
            return this;
        }

        @NonNull
        public b j(int r4) {
            if (r4 < 0) goto L13;
            if (r4 > 2) goto L13;
            this.h = r4;
            if (r4 != 1) goto L8;
            this.a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
        L11:
            return this;
        L8:
            if (r4 != 2) goto L10;
            this.a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
            goto L11
        L10:
            this.a.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
        L13:
            throw new IllegalArgumentException("Invalid value for the shareState argument");
        }

        @NonNull
        public b k(boolean r3) {
            this.a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", r3 ? 1 : 0);
            return this;
        }

        @NonNull
        public b l(@NonNull Context r1, @AnimRes int r2, @AnimRes int r3) {
            this.d = androidx.core.app.f.a(r1, r2, r3).b();
            return this;
        }

        @NonNull
        @Deprecated
        public b m(@ColorInt int r2) {
            this.b.b(r2);
            return this;
        }

        @NonNull
        public b n(boolean r3) {
            this.a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", r3);
            return this;
        }
    }

    CustomTabsIntent(@NonNull Intent r1, @Nullable Bundle r2) {
        this.a = r1;
        this.b = r2;
    }

    public void a(@NonNull Context r2, @NonNull Uri r3) {
        this.a.setData(r3);
        ContextCompat.startActivity(r2, this.a, this.b);
    }
}
