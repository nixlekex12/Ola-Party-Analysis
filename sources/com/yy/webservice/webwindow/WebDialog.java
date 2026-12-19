package com.yy.webservice.webwindow;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import android.view.WindowManager;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.webservice.WebEnvSettings;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class WebDialog implements f {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final Context mContext;

    @NotNull
    private final WebEnvSettings mWebEnvSettings;

    @NotNull
    private final j page$delegate;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public WebDialog(@NotNull WebEnvSettings r2, @NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r2, "mWebEnvSettings");
        Intrinsics.checkNotNullParameter(r3, "mContext");
        this.mWebEnvSettings = r2;
        this.mContext = r3;
        this.page$delegate = k.b(new WebDialog$page$2(this));
    }

    public static /* synthetic */ void a(DialogInterface r0) {
        init$lambda$1$lambda$0(r0);
    }

    private final WebPage getPage() {
        return (WebPage) this.page$delegate.getValue();
    }

    private static final void init$lambda$1$lambda$0(DialogInterface r0) {
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* bridge */ /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.c2;
    }

    @NotNull
    public final Context getMContext() {
        return this.mContext;
    }

    @NotNull
    public final WebEnvSettings getMWebEnvSettings() {
        return this.mWebEnvSettings;
    }

    @NotNull
    public final IWebUi getWebUi() {
        return getPage();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        if (r4 == null) goto L23;
        r4.setContentView(getPage());
        Window r0 = r4.getWindow();
        if (r0 == null) goto L6;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L8:
        if (r1 == null) goto L11;
        r1.width = -1;
    L11:
        if (r1 == null) goto L14;
        r1.height = -1;
    L14:
        Window r2 = r4.getWindow();
        if (r2 == null) goto L17;
        r2.setGravity(17);
    L17:
        Window r3 = r4.getWindow();
        if (r3 == null) goto L21;
        r3.setAttributes(r1);
    L21:
        r4.setOnDismissListener(new a());
        return;
    L6:
        r1 = null;
        goto L8
    }
}
