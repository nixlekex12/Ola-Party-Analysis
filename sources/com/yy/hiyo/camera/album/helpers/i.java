package com.yy.hiyo.camera.album.helpers;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends ContextWrapper {
    public i(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @TargetApi(24)
    private final Locale a(Configuration r2) {
        return androidx.browser.customtabs.g.a(androidx.appcompat.app.d.a(r2), 0);
    }

    private final Locale b(Configuration r1) {
        return r1.locale;
    }

    @TargetApi(24)
    private final void c(Configuration r1, Locale r2) {
        r1.setLocale(r2);
    }

    private final void d(Configuration r1, Locale r2) {
        r1.locale = r2;
    }

    @NotNull
    public final ContextWrapper e(@NotNull Context r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "language");
        Configuration r0 = r4.getResources().getConfiguration();
        boolean r1 = com.yy.hiyo.camera.base.ablum.helpers.b.j();
        Intrinsics.checkNotNullExpressionValue(r0, "config");
        if (r1 == false) goto L5;
        Locale r2 = a(r0);
    L7:
        if (Intrinsics.c(r5, "") == true) goto L14;
        Intrinsics.e(r2);
        if (Intrinsics.c(r2.getLanguage(), r5) == true) goto L14;
        Locale r3 = new Locale(r5);
        Locale.setDefault(r3);
        if (com.yy.hiyo.camera.base.ablum.helpers.b.j() == false) goto L13;
        c(r0, r3);
        goto L14
    L13:
        d(r0, r3);
    L14:
        Context r6 = r4.createConfigurationContext(r0);
        Intrinsics.checkNotNullExpressionValue(r6, "newContext.createConfigurationContext(config)");
        return new i(r6);
    L5:
        r2 = b(r0);
        goto L7
    }
}
