package com.yy.webservice.webwindow.webview;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class WebViewFileChooser implements t {

    @Nullable
    private WebChromeClient.FileChooserParams fileChooserParams;

    @Nullable
    private ValueCallback<Uri[]> filePathCallback;

    @Nullable
    private ValueCallback<Uri> uploadFile;

    public WebViewFileChooser() {
        z.i().p(a0.d0, this);
    }

    private final void clear(boolean r3) {
        if (r3 == false) goto L7;
        ValueCallback<Uri[]> r1 = this.filePathCallback;
        if (r1 == null) goto L7;
        r1.onReceiveValue(null);
    L7:
        this.filePathCallback = null;
        if (r3 == false) goto L12;
        ValueCallback<Uri> r4 = this.uploadFile;
        if (r4 == null) goto L12;
        r4.onReceiveValue(null);
    L12:
        this.uploadFile = null;
        this.fileChooserParams = null;
    }

    private final void onActivityResult(int r2, int r3, Intent r4) {
        if (r2 == 4001) goto L5;
        return;
    L5:
        if (r4 != null) goto L8;
        clear(true);
        return;
    L8:
        Uri[] r5 = WebChromeClient.FileChooserParams.parseResult(r3, r4);
        ValueCallback<Uri[]> r6 = this.filePathCallback;
        if (r6 == null) goto L11;
        Intrinsics.e(r6);
        r6.onReceiveValue(r5);
    L18:
        clear(false);
        return;
    L11:
        ValueCallback<Uri> r7 = this.uploadFile;
        if (r7 == null) goto L18;
        Intrinsics.e(r7);
        if (r5 == null) goto L16;
        Uri r8 = r5[0];
    L17:
        r7.onReceiveValue(r8);
        goto L18
    L16:
        r8 = null;
        goto L17
    }

    private final void showFileChooser(Activity r3) {
        Intent r0 = new Intent("android.intent.action.GET_CONTENT");
        r0.addCategory("android.intent.category.OPENABLE");
        r0.setType("*/*");
        r3.startActivityForResult(Intent.createChooser(r0, x0.k(R.string.title_file_chooser)), 4001);
    }

    public final void destroy() {
        z.i().t(a0.d0, this);
        clear(true);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r6) {
        if (r6 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L27;
        Object r7 = r6.b;
        Intent r3 = null;
        if ((r7 instanceof Object[]) == false) goto L12;
        Object[] r8 = (Object[]) r7;
    L13:
        if (r8 != null) goto L15;
        return;
    L15:
        if (r8.length != 3) goto L17;
        boolean r4 = true;
    L18:
        if (r4 == true) goto L21;
        r8 = null;
    L21:
        if (r8 == null) goto L29;
        Object r1 = r8[0];
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Int");
        int r5 = ((Integer) r1).intValue();
        Object r0 = r8[1];
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Int");
        int r9 = ((Integer) r0).intValue();
        Object r10 = r8[2];
        if ((r10 instanceof Intent) == false) goto L25;
        r3 = (Intent) r10;
    L25:
        onActivityResult(r5, r9, r3);
        return;
    L29:
        return;
    L17:
        r4 = false;
        goto L18
    L12:
        r8 = null;
        goto L13
    L27:
        return;
    L5:
        if (r6.a != a0.d0) goto L7;
        r2 = true;
        goto L8
    }

    @RequiresApi
    public final boolean onShowFileChooser(@NotNull Activity r2, @NotNull WebView r3, @NotNull ValueCallback<Uri[]> r4, @Nullable WebChromeClient.FileChooserParams r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "webView");
        Intrinsics.checkNotNullParameter(r4, "filePathCallback");
        this.filePathCallback = r4;     // Catch: Exception -> L14
        this.fileChooserParams = r5;     // Catch: Exception -> L14
        if (r5 == null) goto L9;
        Intent r6 = r5.createIntent();     // Catch: Exception -> L14
        r2.startActivityForResult(r6, 4001);     // Catch: Exception -> L14
        CharSequence r7 = r5.getTitle();     // Catch: Exception -> L14
        if (r7 != null) goto L8;
        r7 = x0.k(R.string.title_file_chooser);     // Catch: Exception -> L14
    L8:
        Intent r8 = r6.putExtra("android.intent.extra.TITLE", r7);     // Catch: Exception -> L14
    L10:
        if (r8 != null) goto L19;
        showFileChooser(r2);     // Catch: Exception -> L14
        return true;
    L19:
        return true;
    L9:
        r8 = null;
    L14:
        e = move-exception;
        m.c("WebViewFileChooser", "onShowFileChooser ", e, new Object[0]);
        clear(false);
        return false;
    }

    public final void openFileChooser(@NotNull Activity r1, @NotNull ValueCallback<Uri> r2, @Nullable String r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r2, "uploadFile");
        this.uploadFile = r2;     // Catch: Exception -> L5
        showFileChooser(r1);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.c("WebViewFileChooser", "openFileChooser ", e, new Object[0]);
        clear(true);
    }
}
