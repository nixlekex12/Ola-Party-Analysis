package androidx.core.splashscreen;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsets$Builder;
import android.window.SplashScreenView;
import androidx.annotation.RequiresApi;
import com.live.party.R;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
@SuppressLint({"CustomSplashScreen"})
public final class a {

    @NotNull
    public static final C0045a b = null;

    @NotNull
    private final c a;

    /* JADX INFO: renamed from: androidx.core.splashscreen.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0045a {
        private C0045a() {
        }

        public /* synthetic */ C0045a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a(@NotNull Activity r3) {
            Intrinsics.checkNotNullParameter(r3, "<this>");
            a r0 = new a(r3, null);
            a.a(r0);
            return r0;
        }
    }

    @RequiresApi
    @Metadata
    private static final class b extends c {
        private boolean h;

        @NotNull
        private final ViewGroup.OnHierarchyChangeListener i;

        /* JADX INFO: renamed from: androidx.core.splashscreen.a$b$a, reason: collision with other inner class name */
        @Metadata
        public static final class ViewGroupOnHierarchyChangeListenerC0046a implements ViewGroup.OnHierarchyChangeListener {
            final /* synthetic */ b a;
            final /* synthetic */ Activity b;

            ViewGroupOnHierarchyChangeListenerC0046a(b r1, Activity r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(@Nullable View r1, @Nullable View r2) {
                if ((r2 instanceof SplashScreenView) == false) goto L6;
                b r3 = this.a;
                r3.e(r3.d((SplashScreenView) r2));
                ((ViewGroup) this.b.getWindow().getDecorView()).setOnHierarchyChangeListener(null);
                return;
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(@Nullable View r1, @Nullable View r2) {
            }
        }

        public b(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            super(r2);
            this.h = true;
            this.i = new ViewGroupOnHierarchyChangeListenerC0046a(this, r2);
        }

        @Override // androidx.core.splashscreen.a.c
        public void b() {
            Resources.Theme r0 = a().getTheme();
            Intrinsics.checkNotNullExpressionValue(r0, "activity.theme");
            c(r0, new TypedValue());
            ((ViewGroup) a().getWindow().getDecorView()).setOnHierarchyChangeListener(this.i);
        }

        public final boolean d(@NotNull SplashScreenView r5) {
            Intrinsics.checkNotNullParameter(r5, "child");
            WindowInsets r0 = androidx.core.splashscreen.c.a(new WindowInsets$Builder());
            Intrinsics.checkNotNullExpressionValue(r0, "Builder().build()");
            Rect r1 = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
            if (r0 == androidx.core.splashscreen.d.a(r5).computeSystemWindowInsets(r0, r1)) goto L5;
        L8:
            return true;
        L5:
            if (r1.isEmpty() == false) goto L8;
            return false;
        }

        public final void e(boolean r1) {
            this.h = r1;
        }
    }

    @Metadata
    private static class c {

        @NotNull
        private final Activity a;
        private int b;

        @Nullable
        private Integer c;

        @Nullable
        private Integer d;

        @Nullable
        private Drawable e;
        private boolean f;

        @NotNull
        private d g;

        public c(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            this.a = r2;
            this.g = new androidx.core.splashscreen.b();
        }

        @NotNull
        public final Activity a() {
            return this.a;
        }

        public void b() {
            TypedValue r0 = new TypedValue();
            Resources.Theme r1 = this.a.getTheme();
            boolean r3 = true;
            if (r1.resolveAttribute(R.attr.windowSplashScreenBackground, r0, true) == false) goto L6;
            this.c = Integer.valueOf(r0.resourceId);
            this.d = Integer.valueOf(r0.data);
        L6:
            if (r1.resolveAttribute(R.attr.windowSplashScreenAnimatedIcon, r0, true) == false) goto L9;
            this.e = r1.getDrawable(r0.resourceId);
        L9:
            if (r1.resolveAttribute(R.attr.splashScreenIconSize, r0, true) == true) goto L11;
        L15:
            Intrinsics.checkNotNullExpressionValue(r1, "currentTheme");
            c(r1, r0);
            return;
        L11:
            if (r0.resourceId == R.dimen.splashscreen_icon_size_with_background) goto L14;
            r3 = false;
        L14:
            this.f = r3;
            goto L15
        }

        protected final void c(@NotNull Resources.Theme r3, @NotNull TypedValue r4) {
            Intrinsics.checkNotNullParameter(r3, "currentTheme");
            Intrinsics.checkNotNullParameter(r4, "typedValue");
            if (r3.resolveAttribute(R.attr.postSplashScreenTheme, r4, true) == false) goto L8;
            int r5 = r4.resourceId;
            this.b = r5;
            if (r5 == 0) goto L9;
            this.a.setTheme(r5);
            return;
        L9:
            return;
        }
    }

    @Metadata
    public interface d {
    }

    static {
        b = new C0045a(null);
    }

    private a(Activity r3) {
        if (Build.VERSION.SDK_INT < 31) goto L5;
        c r0 = new b(r3);
    L6:
        this.a = r0;
        return;
    L5:
        r0 = new c(r3);
        goto L6
    }

    public /* synthetic */ a(Activity r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ void a(a r0) {
        r0.b();
    }

    private final void b() {
        this.a.b();
    }

    @JvmStatic
    @NotNull
    public static final a c(@NotNull Activity r1) {
        return b.a(r1);
    }
}
