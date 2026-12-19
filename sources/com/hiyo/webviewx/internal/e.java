package com.hiyo.webviewx.internal;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import androidx.webkit.internal.h;
import com.hiyo.webviewx.WebViewX;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class e {

    @NotNull
    public static final e a = null;

    @Nullable
    private static Field b;

    static {
        a = new e();
    }

    private e() {
    }

    public static /* synthetic */ void a(Function1 r0, WebView r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void b(Function1 r0, WebView r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void c(Function1 r0, WebView r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void d(Function1 r0, WebView r1) {
        f(r0, r1);
    }

    private static final void f(Function1 r1, WebView r2) {
        Intrinsics.checkNotNullParameter(r1, "$block");
        Intrinsics.checkNotNullParameter(r2, "$this_onUI");
        r1.invoke(r2);
    }

    private static final void h(Function1<? super WebView, Unit> r0, WebView r1) {
        r0.invoke(r1);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    private static final void i(Function1 r1, WebView r2) {
        Intrinsics.checkNotNullParameter(r1, "$block");
        Intrinsics.checkNotNullParameter(r2, "$this_safeCall");
        h(r1, r2);
    }

    private static final void j(Function1 r1, WebView r2) {
        Intrinsics.checkNotNullParameter(r1, "$block");
        Intrinsics.checkNotNullParameter(r2, "$this_safeCall");
        h(r1, r2);
    }

    private static final void k(Function1 r1, WebView r2) {
        Intrinsics.checkNotNullParameter(r1, "$block");
        Intrinsics.checkNotNullParameter(r2, "$this_safeCall");
        h(r1, r2);
    }

    public final void e(@NotNull final WebView r3, @NotNull final Function1<? super WebView, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "block");
        if (Intrinsics.c(Looper.myLooper(), Looper.getMainLooper()) == false) goto L5;
        r4.invoke(r3);
        return;
    L5:
        new Handler(Looper.getMainLooper()).post(new d(r4, r3));
    }

    @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
    public final void g(@NotNull final WebView r3, @NotNull final Function1<? super WebView, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "block");
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        Field r0 = b;     // Catch: Exception -> L21
        if (r0 != null) goto L12;
        r0 = WebView.class.getDeclaredField("mWebViewThread");     // Catch: Exception -> L21
        r0.setAccessible(true);     // Catch: Exception -> L21
        b = r0;     // Catch: Exception -> L21
    L12:
        Object r1 = r0.get(r3);     // Catch: Exception -> L21
        if (r1 == null) goto L20;
        Looper r2 = (Looper) r1;     // Catch: Exception -> L21
        if (Intrinsics.c(Looper.myLooper(), r2) == true) goto L17;
        new Handler(r2).post(new b(r4, r3));     // Catch: Exception -> L21
        return;
    L17:
        h(r4, r3);     // Catch: Exception -> L21
        return;
    L20:
        throw new NullPointerException("null cannot be cast to non-null type android.os.Looper");     // Catch: Exception -> L21
    L21:
        e = move-exception;
        e.printStackTrace();
        if (Intrinsics.c(Looper.myLooper(), Looper.getMainLooper()) == true) goto L26;
        r3.post(new c(r4, r3));
        return;
    L26:
        h(r4, r3);
        return;
    L5:
        if (Intrinsics.c(Looper.myLooper(), h.a(r3)) == true) goto L7;
        new Handler(h.a(r3)).post(new a(r4, r3));
        return;
    L7:
        h(r4, r3);
    }

    @NotNull
    public final String l(@Nullable WebView r2) {
        if ((r2 instanceof WebViewX) == true) goto L7;
        return "";
    L7:
        return ((WebViewX) r2).getInternalUUID$library_release();
    }
}
