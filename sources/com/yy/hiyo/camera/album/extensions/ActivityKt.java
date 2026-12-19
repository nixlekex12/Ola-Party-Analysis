package com.yy.hiyo.camera.album.extensions;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.dialog.o0;
import com.yy.hiyo.camera.album.views.MyTextView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActivityKt {
    @Nullable
    public static final Uri A(@NotNull Activity r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "path");
        Intrinsics.checkNotNullParameter(r5, "applicationId");
        Uri r6 = ContextKt.g(r3, r4, r5);     // Catch: Exception -> L8
        if (r6 != null) goto L7;
        ContextKt.i0(r3, R.string.unknown_error_occurred, 0, 2, null);
        return null;
    L7:
        return r6;
    L8:
        e = move-exception;
        ContextKt.e0(r3, e, 0, 2, null);
        return null;
    }

    public static final void B(@NotNull Activity r1, @NotNull String r2, @NotNull Drawable r3, @NotNull Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "tmb");
        Intrinsics.checkNotNullParameter(r3, "drawable");
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new ActivityKt$getShortcutImage$1(r1, r2, r3, r4));
    }

    public static final void C(@NotNull Activity r1, @NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "callback");
        r2.invoke();
    }

    public static final void D(@NotNull Activity r1, @NotNull String r2, @NotNull Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "callback");
        r3.invoke(Boolean.TRUE);
    }

    public static final void E(@NotNull Activity r1, @NotNull View r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "view");
        Object r3 = r1.getSystemService("input_method");
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) r3).hideSoftInputFromWindow(r2.getWindowToken(), 0);
    }

    public static final void F(@NotNull AppCompatActivity r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 == false) goto L7;
        ActionBar r3 = r1.getSupportActionBar();
        if (r3 == null) goto L7;
        r3.l();
    L7:
        r1.getWindow().getDecorView().setSystemUiVisibility(3847);
    }

    public static final boolean G(@NotNull BaseSimpleActivity r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "path");
        if (Context_storageKt.q(r2, r3) == true) goto L5;
        return false;
    L5:
        if (ContextKt.l(r2).n().length() != 0) goto L7;
        boolean r4 = true;
    L8:
        if (r4 == false) goto L10;
    L11:
        c0(r2);
        return true;
    L10:
        if (Context_storageKt.o(r2, true) == false) goto L11;
        return false;
    L7:
        r4 = false;
        goto L8
    }

    public static final boolean H(@NotNull final BaseSimpleActivity r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "path");
        if (Context_storageKt.r(r2, r3) == true) goto L5;
    L12:
        return false;
    L5:
        if (ContextKt.l(r2).w().length() != 0) goto L7;
        boolean r4 = true;
    L8:
        if (r4 == false) goto L10;
    L11:
        r2.runOnUiThread(new d(r2));
        return true;
    L10:
        if (Context_storageKt.o(r2, false) == true) goto L12;
    L7:
        r4 = false;
        goto L8
    }

    private static final void I(final BaseSimpleActivity r3) {
        Intrinsics.checkNotNullParameter(r3, "$this_isShowingSAFDialog");
        if (r3.isDestroyed() == false) goto L5;
        return;
    L5:
        if (r3.isFinishing() == true) goto L9;
        new o0(r3, false, new ActivityKt$isShowingSAFDialog$1$1(r3));
        return;
    }

    public static final void J(@NotNull final BaseSimpleActivity r1, @NotNull final ArrayList<String> r2, @NotNull final com.yy.hiyo.camera.base.ablum.interfaces.c r3, @Nullable final Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "paths");
        Intrinsics.checkNotNullParameter(r3, "mediumDao");
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new ActivityKt$movePathsInRecycleBin$1(r2, r4, r1, r3));
    }

    public static /* synthetic */ void K(BaseSimpleActivity r0, ArrayList r1, com.yy.hiyo.camera.base.ablum.interfaces.c r2, Function1 r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = ContextKt.u(r0).D();
    L5:
        J(r0, r1, r2, r3);
    }

    public static final void L(@NotNull Activity r1, @NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        N(r1, kotlin.text.h.y0(r2, "file://"), r3, "com.live.party");
    }

    public static /* synthetic */ void M(Activity r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        L(r0, r1, r2);
    }

    public static final void N(@NotNull final Activity r1, @NotNull final String r2, final boolean r3, @NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r4, "applicationId");
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new ActivityKt$openEditorIntent$1(r1, r2, r4, r3));
    }

    public static final void O(@NotNull BaseSimpleActivity r5, @NotNull String r6, @NotNull String r7, @Nullable final Function1<? super Boolean, Unit> r8) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "oldPath");
        Intrinsics.checkNotNullParameter(r7, "newPath");
        if (Context_storageKt.s(r5, r7) == false) goto L6;
        r5.p(r7, new ActivityKt$renameFile$1(r5, r6, r7, r8));
        return;
    L6:
        if (new File(r6).renameTo(new File(r7)) == true) goto L8;
        r5.runOnUiThread(new e(r8));
        return;
    L8:
        if (new File(r7).isDirectory() == false) goto L11;
        Context_storageKt.b(r5, r6);
        Context_storageKt.t(r5, kotlin.collections.r.g(new String[]{r7}), new ActivityKt$renameFile$2(r5, r7, r8));
        return;
    L11:
        if (ContextKt.l(r5).h() == true) goto L13;
        new File(r7).setLastModified(System.currentTimeMillis());
    L13:
        Context_storageKt.b(r5, r6);
        Context_storageKt.A(r5, kotlin.collections.r.g(new String[]{r7}), new ActivityKt$renameFile$3(r5, r8));
    }

    private static final void P(Function1 r1) {
        if (r1 == null) goto L5;
        r1.invoke(Boolean.FALSE);
        return;
    }

    public static final void Q(@NotNull String r8, @NotNull Bitmap r9, @NotNull FileOutputStream r10, int r11) {
        Intrinsics.checkNotNullParameter(r8, "path");
        Intrinsics.checkNotNullParameter(r9, "bitmap");
        Intrinsics.checkNotNullParameter(r10, "out");
        Matrix r6 = new Matrix();
        r6.postRotate(r11);
        com.yy.base.memoryrecycle.b.d(r9, 0, 0, r9.getWidth(), r9.getHeight(), r6, true).compress(c0.e(r8), 90, r10);
    }

    public static final void R(@NotNull final BaseSimpleActivity r23, @NotNull final String r24, @NotNull final String r25, int r26, final boolean r27, @NotNull final Function0<Unit> r28) {
        Intrinsics.checkNotNullParameter(r23, "<this>");
        Intrinsics.checkNotNullParameter(r24, "oldPath");
        Intrinsics.checkNotNullParameter(r25, "newPath");
        Intrinsics.checkNotNullParameter(r28, "callback");
        final Ref$IntRef r6 = new Ref$IntRef();
        r6.element = r26;
        if (r26 >= 0) goto L6;
        r6.element = r26 + 360;
    L6:
        if (Intrinsics.c(r24, r25) == true) goto L8;
    L12:
        final String r5 = ContextKt.L(r23) + "/.tmp_" + c0.o(r25);
        com.yy.hiyo.camera.album.models.b r22 = new com.yy.hiyo.camera.album.models.b(r5, c0.o(r5), false, 0, 0, 0, 60, null);
        x(r23, r22, false, new ActivityKt$saveRotatedImageToFile$1(r27, r23, r24, r5, r6, r25, r28), 2, null);     // Catch: Throwable -> L15 Exception -> L17 OutOfMemoryError -> L20
    L28:
    L26:
        i0(r23, r22, false, true, null, 8, null);
        return;
    L15:
        th = move-exception;
        i0(r23, r22, false, true, null, 8, null);
        throw th;
    L17:
        e = move-exception;
        if (r27 == false) goto L26;
        ContextKt.e0(r23, e, 0, 2, null);     // Catch: Throwable -> L15
    L21:
        if (r27 == false) goto L26;
        ContextKt.i0(r23, R.string.out_of_memory_error, 0, 2, null);     // Catch: Throwable -> L15
        goto L28
    L8:
        if (c0.A(r24) == false) goto L12;
        if (k0(r23, r24, r6.element, r27, r28) == false) goto L12;
    }

    public static final void S(@NotNull Activity r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        T(r1, r2, "com.live.party");
    }

    public static final void T(@NotNull final Activity r1, @NotNull final String r2, @NotNull final String r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "applicationId");
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new ActivityKt$setAsIntent$1(r1, r2, r3));
    }

    public static final void U(@NotNull Activity r7, @NotNull View r8, @NotNull androidx.appcompat.app.b r9, int r10, @NotNull String r11, @Nullable Function0<Unit> r12) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "view");
        Intrinsics.checkNotNullParameter(r9, "dialog");
        Intrinsics.checkNotNullParameter(r11, "titleText");
        if (r7.isDestroyed() == false) goto L5;
        return;
    L5:
        if (r7.isFinishing() == false) goto L8;
        return;
    L8:
        if ((r8 instanceof ViewGroup) == false) goto L11;
        ContextKt.o0(r7, (ViewGroup) r8, 0, 0, 6, null);
    L13:
        MyTextView r0 = null;
        boolean r1 = false;
        if (r10 == 0) goto L16;
    L20:
        com.yy.hiyo.camera.databinding.o r2 = com.yy.hiyo.camera.databinding.o.c(r7.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(layoutInflater)");
        r0 = r2.b;
        if (r11.length() <= 0) goto L23;
        r1 = true;
    L23:
        if (r1 == false) goto L25;
        r0.setText(r11);
    L26:
        r0.setTextColor(ContextKt.l(r7).v());
    L27:
        r9.e(r8);
        r9.requestWindowFeature(1);
        r9.d(r0);
        r9.setCanceledOnTouchOutside(true);
        r9.show();
        r9.a(-1).setTextColor(ContextKt.l(r7).v());
        r9.a(-2).setTextColor(ContextKt.l(r7).v());
        r9.a(-3).setTextColor(ContextKt.l(r7).v());
        Window r13 = r9.getWindow();
        if (r13 == null) goto L30;
        r13.setBackgroundDrawable(new ColorDrawable(ContextKt.l(r7).b()));
    L30:
        if (r12 == null) goto L34;
        r12.invoke();
        return;
    L34:
        return;
    L25:
        r0.setText(r10);
        goto L26
    L16:
        if (r11.length() <= 0) goto L18;
        boolean r3 = true;
    L19:
        if (r3 == false) goto L27;
    L18:
        r3 = false;
        goto L19
    L11:
        if ((r8 instanceof MyTextView) == false) goto L13;
        ((MyTextView) r8).b(ContextKt.l(r7).v(), ContextKt.i(r7), ContextKt.l(r7).b());
        goto L13
    }

    public static /* synthetic */ void V(Activity r6, View r7, androidx.appcompat.app.b r8, int r9, String r10, Function0 r11, int r12, Object r13) {
        if ((r12 & 4) == 0) goto L5;
        int r3 = 0;
    L7:
        if ((r12 & 8) == 0) goto L9;
        r10 = "";
    L9:
        String r4 = r10;
        if ((r12 & 16) == 0) goto L12;
        r11 = null;
    L12:
        U(r6, r7, r8, r3, r4, r11);
        return;
    L5:
        r3 = r9;
        goto L7
    }

    public static final void W(@NotNull Activity r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        X(r1, r2);
    }

    public static final void X(@NotNull Activity r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        Y(r1, r2, "com.live.party");
    }

    public static final void Y(@NotNull final Activity r1, @NotNull final String r2, @NotNull final String r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "applicationId");
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new ActivityKt$sharePathIntent$1(r1, r2, r3));
    }

    public static final void Z(@NotNull BaseSimpleActivity r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "path");
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = r4.getString(R.string.could_not_create_file);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.could_not_create_file)");
        String r6 = String.format(r1, Arrays.copyOf(new Object[]{r5}, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "format(format, *args)");
        ContextKt.l(r4).I("");
        ContextKt.f0(r4, r6, 0, 2, null);
    }

    public static /* synthetic */ void a(com.bumptech.glide.c r0) {
        s(r0);
    }

    @TargetApi(24)
    public static final void a0(@NotNull Activity r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "path");
    L23:
        e = move-exception;
        ContextKt.e0(r7, e, 0, 2, null);
        return;
    L4:
        if (kotlin.text.h.P(r8, "content://", false, 2, null) == true) goto L6;
    L11:
        ExifInterface r3 = new ExifInterface(r8);     // Catch: Exception -> L23
    L12:
        float[] r9 = new float[2];
        if (r3 != null) goto L15;
        return;
    L15:
        if (r3.getLatLong(r9) == false) goto L20;
        Intent r4 = new Intent("android.intent.action.VIEW", Uri.parse(("geo:" + r9[0] + ',' + r9[1]) + "?q=" + Uri.encode(r9[0] + ", " + r9[1]) + "&z=16"));
        if (r4.resolveActivity(r7.getPackageManager()) == null) goto L19;
        r7.startActivity(r4);
        return;
    L19:
        int r10 = R.string.no_app_found;
    L21:
        ContextKt.i0(r7, r10, 0, 2, null);
        return;
    L20:
        r10 = R.string.unknown_location;
        goto L21
    L6:
        if (com.yy.hiyo.camera.base.ablum.helpers.b.j() == false) goto L11;
        InputStream r11 = r7.getContentResolver().openInputStream(Uri.parse(r8));     // Catch: Exception -> L23
        if (r11 == null) goto L10;
        r3 = new ExifInterface(r11);     // Catch: Exception -> L23
        goto L12
    L10:
        r3 = null;
        goto L12
    }

    public static /* synthetic */ void b(Activity r0) {
        d0(r0);
    }

    public static final void b0(@NotNull Activity r1, @NotNull EditText r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "et");
        r2.requestFocus();
        Object r3 = r1.getSystemService("input_method");
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) r3).showSoftInput(r2, 1);
    }

    public static /* synthetic */ void c(Function1 r0) {
        P(r0);
    }

    public static final void c0(@NotNull final Activity r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.runOnUiThread(new b(r1));
    }

    public static /* synthetic */ void d(Function1 r0) {
        p(r0);
    }

    private static final void d0(final Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "$this_showOTGPermissionDialog");
        if (r3.isDestroyed() == false) goto L5;
        return;
    L5:
        if (r3.isFinishing() == true) goto L9;
        new o0(r3, true, new ActivityKt$showOTGPermissionDialog$1$1(r3));
        return;
    }

    public static /* synthetic */ void e(BaseSimpleActivity r0) {
        I(r0);
    }

    public static final void e0(@NotNull AppCompatActivity r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 == false) goto L7;
        ActionBar r3 = r1.getSupportActionBar();
        if (r3 == null) goto L7;
        r3.y();
    L7:
        r1.getWindow().getDecorView().setSystemUiVisibility(1792);
    }

    public static /* synthetic */ void f(Function1 r0) {
        m(r0);
    }

    public static final void f0(@NotNull final BaseSimpleActivity r7, @NotNull final String r8, boolean r9, @Nullable final Function1<? super String, Unit> r10) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "oldPath");
        String r0 = c0.s(r8);
        String r1 = c0.o(r8);
        if (r9 == true) goto L5;
    L6:
        if (r9 == true) goto L13;
        if (kotlin.text.h.O0(r1, '.', false, 2, null) == true) goto L13;
    L9:
        if (r10 == null) goto L18;
        r10.invoke(r8);
        return;
    L18:
        return;
    L13:
        if (r9 == false) goto L15;
        String r11 = '.' + kotlin.text.h.j1(r1, new char[]{'.'});
    L16:
        final String r12 = r0 + '/' + r11;
        O(r7, r8, r12, new ActivityKt$toggleFileVisibility$1(r10, r12, r7, r8));
        return;
    L15:
        r11 = r1.substring(1, r1.length());
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String…ing(startIndex, endIndex)");
        goto L16
    L5:
        if (kotlin.text.h.O0(r1, '.', false, 2, null) == true) goto L9;
        goto L6
    }

    public static final void g(@NotNull BaseSimpleActivity r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "source");
        Intrinsics.checkNotNullParameter(r9, "destination");
        FileInputStream r0 = null;
        OutputStream r10 = z(r7, r9, c0.r(r8), null, 4, null);     // Catch: Throwable -> L14
        FileInputStream r11 = v(r7, r8);     // Catch: Throwable -> L12
        Intrinsics.e(r10);     // Catch: Throwable -> L10
        kotlin.io.a.b(r11, r10, 0, 2, null);     // Catch: Throwable -> L10
        if (r11 == null) goto L8;
        r11.close();
    L8:
        r10.close();
        return;
    L10:
        th = th;
        r0 = r11;
    L16:
        if (r0 == null) goto L18;
        r0.close();
    L18:
        if (r10 == null) goto L20;
        r10.close();
    L20:
        throw th;
    L12:
        th = th;
    L14:
        th = th;
        r10 = null;
        goto L16
    }

    public static final void g0(@NotNull BaseSimpleActivity r1, @NotNull ArrayList<com.yy.hiyo.camera.album.models.b> r2, boolean r3, @NotNull Function1<? super String, Unit> r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "fileDirItems");
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (r2.isEmpty() == false) goto L6;
        ContextKt.i0(r1, R.string.unknown_error_occurred, 0, 2, null);
        return;
    }

    public static final void h(@NotNull Activity r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "text");
        ClipData r5 = ClipData.newPlainText(r3.getString(R.string.simple_commons), r4);
        Object r0 = r3.getSystemService("clipboard");
        Intrinsics.f(r0, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) r0).setPrimaryClip(r5);
        ContextKt.i0(r3, R.string.value_copied_to_clipboard, 0, 2, null);
    }

    public static final void h0(@NotNull final BaseSimpleActivity r1, @NotNull final com.yy.hiyo.camera.album.models.b r2, boolean r3, final boolean r4, @Nullable final Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "fileDirItem");
        j(r1, r2, r3, new ActivityKt$tryDeleteFileDirItem$1(r4, r5, r1, r2));
    }

    public static final boolean i(@NotNull BaseSimpleActivity r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "directory");
        if (new File(r3).exists() == false) goto L6;
        return true;
    L6:
        if (Context_storageKt.s(r2, r3) == false) goto L16;
        androidx.documentfile.provider.a r4 = Context_storageKt.c(r2, c0.s(r3));
        if (r4 != null) goto L11;
        return false;
    L11:
        if (r4.a(c0.o(r3)) != null) goto L17;
        return false;
    L17:
        return true;
    L16:
        return new File(r3).mkdirs();
    }

    public static /* synthetic */ void i0(BaseSimpleActivity r0, com.yy.hiyo.camera.album.models.b r1, boolean r2, boolean r3, Function1 r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = false;
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = null;
    L8:
        h0(r0, r1, r2, r3, r4);
    }

    public static final void j(@NotNull final BaseSimpleActivity r1, @NotNull final com.yy.hiyo.camera.album.models.b r2, final boolean r3, @Nullable final Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "fileDirItem");
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new ActivityKt$deleteFile$1(r1, r2, r3, r4));
    }

    public static final boolean j0(@NotNull Activity r3, @NotNull Intent r4, @NotNull String r5, @NotNull Uri r6) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Intrinsics.checkNotNullParameter(r5, "mimeType");
        Intrinsics.checkNotNullParameter(r6, "uri");
        String r7 = c0.p(r5);
        if (r7.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        r7 = "*/*";
    L8:
        r4.setDataAndType(r6, r7);
        if (r4.resolveActivity(r3.getPackageManager()) == null) goto L11;
        r3.startActivity(r4);
        return true;
    L11:
        return false;
    L5:
        r0 = false;
        goto L6
    }

    public static final void k(@NotNull final BaseSimpleActivity r8, @NotNull final com.yy.hiyo.camera.album.models.b r9, final boolean r10, @Nullable final Function1<? super Boolean, Unit> r11) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "fileDirItem");
        String r0 = r9.q();
        File r1 = new File(r0);
        String r2 = r1.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r2, "file.absolutePath");
        boolean r4 = false;
        if (kotlin.text.h.P(r2, ContextKt.v(r8), false, 2, null) == false) goto L10;
        if (r1.canWrite() == true) goto L10;
        if (r11 == null) goto L29;
        r11.invoke(Boolean.FALSE);
        return;
    L29:
        return;
    L10:
        if (Context_storageKt.q(r8, r0) == false) goto L12;
    L18:
        if (r4 == false) goto L21;
        Context_storageKt.b(r8, r0);
        r8.runOnUiThread(new c(r11));
        return;
    L21:
        if (r1.isDirectory() == false) goto L24;
        if (r10 == false) goto L24;
        r4 = q(r1);
    L24:
        if (r4 == false) goto L26;
        return;
    L26:
        if (Context_storageKt.s(r8, r0) == false) goto L32;
        r8.p(r0, new ActivityKt$deleteFileBg$2(r8, r9, r10, r11));
        return;
    L32:
        return;
    L12:
        if (r1.exists() == true) goto L16;
        if (r1.length() != 0) goto L16;
    L17:
        r4 = true;
    L16:
        if (r1.delete() == false) goto L18;
        goto L17
    }

    @TargetApi(24)
    public static final boolean k0(@NotNull Activity r5, @NotNull String r6, int r7, boolean r8, @NotNull Function0<Unit> r9) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "path");
        Intrinsics.checkNotNullParameter(r9, "callback");
        long r3 = new File(r6).lastModified();     // Catch: Exception -> L9
        if (ContextKt.b0(r5, r6, r7) == false) goto L15;
        r(r5, r6, r3);     // Catch: Exception -> L9
        r9.invoke();     // Catch: Exception -> L9
        if (r8 == false) goto L16;
        ContextKt.i0(r5, R.string.file_saved, 0, 2, null);     // Catch: Exception -> L9
    L16:
        return true;
    L15:
        return false;
    L9:
        e = move-exception;
        if (r8 == false) goto L17;
        ContextKt.e0(r5, e, 0, 2, null);
        return false;
    L17:
        return false;
    }

    public static /* synthetic */ void l(BaseSimpleActivity r0, com.yy.hiyo.camera.album.models.b r1, boolean r2, Function1 r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = null;
    L8:
        k(r0, r1, r2, r3);
    }

    public static final void l0(@NotNull AppCompatActivity r2, @NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "text");
        ActionBar r5 = r2.getSupportActionBar();
        if (r5 == null) goto L7;
        r5.w(Html.fromHtml("<font color='" + z.h(z.c(r4)) + "'>" + r3 + "</font>"));
        return;
    }

    private static final void m(Function1 r1) {
        if (r1 == null) goto L5;
        r1.invoke(Boolean.TRUE);
        return;
    }

    public static final void m0(@NotNull Context r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "oldPath");
        Intrinsics.checkNotNullParameter(r4, "newPath");
        String r0 = c0.o(r4);
        String r1 = c0.s(r4);
        ContextKt.u(r2).D().b(r3, r1, r0, r4);     // Catch: Exception -> L5
        return;
    }

    public static final void n(@NotNull final BaseSimpleActivity r8, @NotNull final ArrayList<com.yy.hiyo.camera.album.models.b> r9, final boolean r10, @Nullable final Function1<? super Boolean, Unit> r11) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "files");
        if (r9.isEmpty() == false) goto L6;
        r8.runOnUiThread(new f(r11));
        return;
    L6:
        final Ref$BooleanRef r4 = new Ref$BooleanRef();
        r8.p(r9.get(0).q(), new ActivityKt$deleteFilesBg$2(r9, r8, r10, r4, r11));
    }

    public static final void n0(@NotNull final BaseSimpleActivity r1, @NotNull final ArrayList<com.yy.hiyo.camera.album.models.b> r2, @NotNull final String r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "fileDirItems");
        Intrinsics.checkNotNullParameter(r3, "destination");
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new ActivityKt$updateFavoritePaths$1(r2, r3, r1));
    }

    public static /* synthetic */ void o(BaseSimpleActivity r0, ArrayList r1, boolean r2, Function1 r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = null;
    L8:
        n(r0, r1, r2, r3);
    }

    private static final void p(Function1 r1) {
        if (r1 == null) goto L5;
        r1.invoke(Boolean.TRUE);
        return;
    }

    private static final boolean q(File r5) {
        if (r5.isDirectory() == false) goto L12;
        File[] r0 = r5.listFiles();
        if (r0 == null) goto L7;
        int r1 = 0;
        int r2 = r0.length;
    L9:
        if (r1 >= r2) goto L12;
        File r3 = r0[r1];
        Intrinsics.checkNotNullExpressionValue(r3, "child");
        q(r3);
        r1 = r1 + 1;
        goto L9
    L7:
        return r5.delete();
    L12:
        return r5.delete();
    }

    public static final void r(@NotNull Activity r1, @NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        if (ContextKt.m(r1).h() == false) goto L5;
        new File(r2).setLastModified(r3);
        Context_storageKt.E(r1, r2, r3);
    L5:
        final com.bumptech.glide.c r4 = com.bumptech.glide.c.d(r1.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(r4, "get(applicationContext)");
        r4.b();
        r1.runOnUiThread(new a(r4));
    }

    private static final void s(com.bumptech.glide.c r1) {
        Intrinsics.checkNotNullParameter(r1, "$glide");
        r1.c();
    }

    public static final void t(@NotNull Activity r15, @NotNull ArrayList<String> r16, boolean r17, @Nullable Function0<Unit> r18) {
        Intrinsics.checkNotNullParameter(r15, "<this>");
        Intrinsics.checkNotNullParameter(r16, "paths");
        if (r17 == false) goto L11;
        ContextKt.i0(r15, R.string.fixing, 0, 2, null);
    L11:
        Ref$BooleanRef r7 = new Ref$BooleanRef();     // Catch: Exception -> L7
        Context_storageKt.t(r15, r16, new ActivityKt$fixDateTaken$1(r16, r15, new ArrayList(), 50, ContextKt.u(r15).D(), r7, r17, r18));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        if (r17 == false) goto L13;
        ContextKt.e0(r15, e, 0, 2, null);
        return;
    }

    public static /* synthetic */ void u(Activity r0, ArrayList r1, boolean r2, Function0 r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        t(r0, r1, r2, r3);
    }

    @NotNull
    public static final FileInputStream v(@NotNull Activity r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        return new FileInputStream(new File(r2));
    }

    public static final void w(@NotNull final BaseSimpleActivity r2, @NotNull final com.yy.hiyo.camera.album.models.b r3, final boolean r4, @NotNull final Function1<? super OutputStream, Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "fileDirItem");
        Intrinsics.checkNotNullParameter(r5, "callback");
        if (Context_storageKt.s(r2, r3.q()) == false) goto L5;
        r2.p(r3.q(), new ActivityKt$getFileOutputStream$1(r2, r3, r4, r5));
        return;
    L5:
        File r6 = new File(r3.q());
        if (r6.getParentFile().exists() == true) goto L12;
        r6.getParentFile().mkdirs();
    L12:
        r5.invoke(new FileOutputStream(r6));     // Catch: Exception -> L10
        return;
    L10:
        r5.invoke(null);
    }

    public static /* synthetic */ void x(BaseSimpleActivity r0, com.yy.hiyo.camera.album.models.b r1, boolean r2, Function1 r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = false;
    L5:
        w(r0, r1, r2, r3);
    }

    @Nullable
    public static final OutputStream y(@NotNull BaseSimpleActivity r4, @NotNull String r5, @NotNull String r6, @Nullable androidx.documentfile.provider.a r7) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "path");
        Intrinsics.checkNotNullParameter(r6, "mimeType");
        File r0 = new File(r5);
        FileOutputStream r2 = null;
        if (Context_storageKt.s(r4, r5) == false) goto L15;
        if (r7 == null) goto L7;
    L10:
        if (r7 != null) goto L13;
        String r8 = r0.getParent();
        Intrinsics.checkNotNullExpressionValue(r8, "targetFile.parent");
        Z(r4, r8);
        return null;
    L13:
        androidx.documentfile.provider.a r9 = r7.b(r6, c0.o(r5));
        ContentResolver r10 = r4.getApplicationContext().getContentResolver();
        Intrinsics.e(r9);
        return r10.openOutputStream(r9.h());
    L7:
        if (r0.getParentFile().exists() == false) goto L9;
        String r11 = r0.getParent();
        Intrinsics.checkNotNullExpressionValue(r11, "targetFile.parent");
        r7 = Context_storageKt.c(r4, r11);
        goto L10
    L9:
        String r12 = r0.getParentFile().getParent();
        Intrinsics.checkNotNullExpressionValue(r12, "targetFile.parentFile.parent");
        androidx.documentfile.provider.a r13 = Context_storageKt.c(r4, r12);
        Intrinsics.e(r13);
        r7 = r13.a(r0.getParentFile().getName());
        goto L10
    L15:
        if (r0.getParentFile().exists() == true) goto L23;
        r0.getParentFile().mkdirs();
    L23:
        r2 = new FileOutputStream(r0);     // Catch: Exception -> L19
    L22:
        return r2;
    L19:
        e = move-exception;
        ContextKt.e0(r4, e, 0, 2, null);
        goto L22
    }

    public static /* synthetic */ OutputStream z(BaseSimpleActivity r0, String r1, String r2, androidx.documentfile.provider.a r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = null;
    L6:
        return y(r0, r1, r2, r3);
    }
}
