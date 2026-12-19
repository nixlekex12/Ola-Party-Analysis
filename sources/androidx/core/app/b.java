package androidx.core.app;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.app.SharedElementCallback$OnSharedElementsReadyListener;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.os.BuildCompat;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class b extends ContextCompat {
    private static f a;

    class a implements Runnable {
        final /* synthetic */ String[] a;
        final /* synthetic */ Activity b;
        final /* synthetic */ int c;

        a(String[] r1, Activity r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] r0 = new int[this.a.length];
            PackageManager r1 = this.b.getPackageManager();
            String r2 = this.b.getPackageName();
            int r3 = this.a.length;
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L5;
            r0[r4] = r1.checkPermission(this.a[r4], r2);
            r4 = r4 + 1;
            goto L3
        L5:
            ((e) this.b).onRequestPermissionsResult(this.c, this.a, r0);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.b$b, reason: collision with other inner class name */
    @RequiresApi
    static class C0035b {
        @DoNotInline
        static void a(Activity r0) {
            r0.finishAffinity();
        }

        @DoNotInline
        static void b(Activity r0, Intent r1, int r2, Bundle r3) {
            r0.startActivityForResult(r1, r2, r3);
        }

        @DoNotInline
        static void c(Activity r0, IntentSender r1, int r2, Intent r3, int r4, int r5, int r6, Bundle r7) throws IntentSender.SendIntentException {
            r0.startIntentSenderForResult(r1, r2, r3, r4, r5, r6, r7);
        }
    }

    @RequiresApi
    static class c {
        @DoNotInline
        static void a(Activity r0) {
            r0.finishAfterTransition();
        }

        @DoNotInline
        static void b(Activity r0) {
            r0.postponeEnterTransition();
        }

        @DoNotInline
        static void c(Activity r0, SharedElementCallback r1) {
            r0.setEnterSharedElementCallback(r1);
        }

        @DoNotInline
        static void d(Activity r0, SharedElementCallback r1) {
            r0.setExitSharedElementCallback(r1);
        }

        @DoNotInline
        static void e(Activity r0) {
            r0.startPostponedEnterTransition();
        }
    }

    @RequiresApi
    static class d {
        @DoNotInline
        static void a(Object r0) {
            androidx.core.app.d.a((SharedElementCallback$OnSharedElementsReadyListener) r0);
        }

        @DoNotInline
        static void b(Activity r0, String[] r1, int r2) {
            androidx.core.app.c.a(r0, r1, r2);
        }

        @DoNotInline
        static boolean c(Activity r0, String r1) {
            return androidx.core.app.e.a(r0, r1);
        }
    }

    public interface e {
        void onRequestPermissionsResult(int r1, @NonNull String[] r2, @NonNull int[] r3);
    }

    public interface f {
        boolean a(@NonNull Activity r1, @NonNull String[] r2, @IntRange int r3);
    }

    @RestrictTo
    public interface g {
        void validateRequestPermissionsRequestCode(int r1);
    }

    public static /* synthetic */ void a(Activity r0) {
        d(r0);
    }

    public static void b(@NonNull Activity r0) {
        C0035b.a(r0);
    }

    public static void c(@NonNull Activity r0) {
        c.a(r0);
    }

    private static /* synthetic */ void d(Activity r1) {
        if (r1.isFinishing() == false) goto L5;
        return;
    L5:
        if (androidx.core.app.g.i(r1) == true) goto L9;
        r1.recreate();
        return;
    }

    public static void e(@NonNull Activity r0) {
        c.b(r0);
    }

    public static void f(@NonNull final Activity r2) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        r2.recreate();
        return;
    L5:
        new Handler(r2.getMainLooper()).post(new androidx.core.app.a(r2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OptIn
    public static void g(@NonNull Activity r6, @NonNull String[] r7, @IntRange int r8) {
        f r0 = a;
        if (r0 != null) goto L5;
    L7:
        HashSet r1 = new HashSet();
        int r2 = 0;
        int r3 = 0;
    L9:
        if (r3 >= r7.length) goto L20;
        if (TextUtils.isEmpty(r7[r3]) == true) goto L19;
        if (BuildCompat.d() == true) goto L17;
        if (TextUtils.equals(r7[r3], "android.permission.POST_NOTIFICATIONS") == false) goto L17;
        r1.add(Integer.valueOf(r3));
    L17:
        r3 = r3 + 1;
        goto L9
    L19:
        throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(r7) + " must not contain null or empty values");
    L20:
        int r4 = r1.size();
        if (r4 <= 0) goto L23;
        String[] r5 = new String[r7.length - r4];
    L24:
        if (r4 <= 0) goto L36;
        if (r4 != r7.length) goto L28;
        return;
    L28:
        int r9 = 0;
    L30:
        if (r2 >= r7.length) goto L36;
        if (r1.contains(Integer.valueOf(r2)) == true) goto L34;
        r5[r9] = r7[r2];
        r9 = r9 + 1;
    L34:
        r2 = r2 + 1;
    L36:
        if (Build.VERSION.SDK_INT < 23) goto L42;
        if ((r6 instanceof g) == false) goto L40;
        ((g) r6).validateRequestPermissionsRequestCode(r8);
    L40:
        d.b(r6, r7, r8);
        return;
    L42:
        if ((r6 instanceof e) == false) goto L54;
        new Handler(Looper.getMainLooper()).post(new a(r5, r6, r8));
        return;
    L54:
        return;
    L23:
        r5 = r7;
        goto L24
    L5:
        if (r0.a(r6, r7, r8) == false) goto L7;
    }

    public static void h(@NonNull Activity r0, @Nullable l1 r1) {
        c.c(r0, null);
    }

    public static void i(@NonNull Activity r0, @Nullable l1 r1) {
        c.d(r0, null);
    }

    @OptIn
    public static boolean j(@NonNull Activity r3, @NonNull String r4) {
        if (BuildCompat.d() == true) goto L8;
        if (TextUtils.equals("android.permission.POST_NOTIFICATIONS", r4) == false) goto L8;
        return false;
    L8:
        if (Build.VERSION.SDK_INT >= 23) goto L10;
        return false;
    L10:
        return d.c(r3, r4);
    }

    public static void k(@NonNull Activity r0, @NonNull Intent r1, int r2, @Nullable Bundle r3) {
        C0035b.b(r0, r1, r2, r3);
    }

    public static void l(@NonNull Activity r0, @NonNull IntentSender r1, int r2, @Nullable Intent r3, int r4, int r5, int r6, @Nullable Bundle r7) throws IntentSender.SendIntentException {
        C0035b.c(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static void m(@NonNull Activity r0) {
        c.e(r0);
    }
}
