package com.facebook.internal;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.util.Log;
import com.facebook.FacebookSdkNotInitializedException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a1 {

    @NotNull
    public static final a1 a = null;
    private static final String b = null;

    static {
        a = new a1();
        b = a1.class.getName();
    }

    private a1() {
    }

    @JvmStatic
    public static final <T> void a(@NotNull Collection<? extends T> r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r3, "name");
        Iterator<? extends T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        if (r4.next() != null) goto L4;
        throw new NullPointerException("Container '" + r3 + "' cannot contain null values");
    }

    @JvmStatic
    @NotNull
    public static final String b() {
        String r0 = com.facebook.w.m();
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("No App ID found, please set the App ID.".toString());
    }

    @JvmStatic
    @NotNull
    public static final String c() {
        String r0 = com.facebook.w.s();
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("No Client Token found, please set the Client Token. Please follow https://developers.facebook.com/docs/android/getting-started/#client-access-token to get the token and fill it in AndroidManifest.xml".toString());
    }

    @JvmStatic
    public static final void d(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        String r0 = b();
        PackageManager r4 = r3.getPackageManager();
        if (r4 == null) goto L9;
        String r1 = Intrinsics.o("com.facebook.app.FacebookContentProvider", r0);
        if (r4.resolveContentProvider(r1, 0) != null) goto L10;
        kotlin.jvm.internal.d0 r5 = kotlin.jvm.internal.d0.a;
        String r6 = String.format("A ContentProvider for this app was not set up in the AndroidManifest.xml, please add %s as a provider to your AndroidManifest.xml file. See https://developers.facebook.com/docs/sharing/android for more info.", Arrays.copyOf(new Object[]{r1}, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "java.lang.String.format(format, *args)");
        throw new IllegalStateException(r6.toString());
    L10:
        return;
    }

    @JvmStatic
    public static final boolean e(@NotNull Context r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "redirectURI");
        PackageManager r0 = r4.getPackageManager();
        if (r0 == null) goto L5;
        Intent r1 = new Intent();
        r1.setAction("android.intent.action.VIEW");
        r1.addCategory("android.intent.category.DEFAULT");
        r1.addCategory("android.intent.category.BROWSABLE");
        r1.setData(Uri.parse(r5));
        List<ResolveInfo> r6 = r0.queryIntentActivities(r1, 64);
    L7:
        if (r6 == null) goto L22;
        Iterator<ResolveInfo> r7 = r6.iterator();
        boolean r2 = false;
    L10:
        if (r7.hasNext() == false) goto L18;
        ActivityInfo r3 = r7.next().activityInfo;
        if (Intrinsics.c(r3.name, "com.facebook.CustomTabActivity") == false) goto L16;
        if (Intrinsics.c(r3.packageName, r4.getPackageName()) == false) goto L16;
        r2 = true;
    L16:
        return false;
    L18:
        return r2;
    L22:
        return false;
    L5:
        r6 = null;
        goto L7
    }

    @JvmStatic
    public static final void f(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "context");
        g(r1, true);
    }

    @JvmStatic
    @SuppressLint({"WrongConstant"})
    public static final void g(@NotNull Context r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        PackageManager r0 = r4.getPackageManager();
        if (r0 != null) goto L16;
    L7:
        ActivityInfo r6 = null;
    L8:
        if (r6 == null) goto L10;
        return;
    L10:
        if ((!r5) == false) goto L13;
        Log.w(b, "FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info.");
        return;
    L13:
        throw new IllegalStateException("FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info.".toString());
    L16:
        r6 = r0.getActivityInfo(new ComponentName(r4, "com.facebook.FacebookActivity"), 1);     // Catch: PackageManager.NameNotFoundException -> L15
        goto L8
    }

    @JvmStatic
    public static final void h(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "context");
        i(r1, true);
    }

    @JvmStatic
    public static final void i(@NotNull Context r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        if (r1.checkCallingOrSelfPermission("android.permission.INTERNET") == (-1)) goto L5;
        return;
    L5:
        if ((!r2) == false) goto L8;
        Log.w(b, "No internet permissions granted for the app, please add <uses-permission android:name=\"android.permission.INTERNET\" /> to your AndroidManifest.xml.");
        return;
    L8:
        throw new IllegalStateException("No internet permissions granted for the app, please add <uses-permission android:name=\"android.permission.INTERNET\" /> to your AndroidManifest.xml.".toString());
    }

    @JvmStatic
    public static final void j(@NotNull String r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "arg");
        Intrinsics.checkNotNullParameter(r2, "name");
        if (r1.length() <= 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L9;
        return;
    L9:
        throw new IllegalArgumentException(("Argument '" + r2 + "' cannot be empty").toString());
    L5:
        r3 = false;
        goto L6
    }

    @JvmStatic
    public static final <T> void k(@NotNull Collection<? extends T> r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r2, "name");
        if ((!r1.isEmpty()) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(("Container '" + r2 + "' cannot be empty").toString());
    }

    @JvmStatic
    public static final <T> void l(@NotNull Collection<? extends T> r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r2, "name");
        a(r1, r2);
        k(r1, r2);
    }

    @JvmStatic
    public static final void m(@Nullable Object r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "name");
        if (r2 == null) goto L6;
        return;
    L6:
        throw new NullPointerException("Argument '" + r3 + "' cannot be null");
    }

    @JvmStatic
    @NotNull
    public static final String n(@Nullable String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "name");
        boolean r0 = true;
        if (r3 != null) goto L5;
    L10:
        r0 = false;
    L11:
        if (r0 == false) goto L14;
        return r3;
    L14:
        throw new IllegalArgumentException(("Argument '" + r4 + "' cannot be null or empty").toString());
    L5:
        if (r3.length() <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == false) goto L10;
    L7:
        r2 = false;
        goto L8
    }

    @JvmStatic
    public static final void o() {
        if (com.facebook.w.H() == false) goto L6;
        return;
    L6:
        throw new FacebookSdkNotInitializedException("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
    }
}
