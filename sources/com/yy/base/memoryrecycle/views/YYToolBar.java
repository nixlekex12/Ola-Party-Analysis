package com.yy.base.memoryrecycle.views;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class YYToolBar extends Toolbar {
    @JvmOverloads
    public YYToolBar(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public YYToolBar(@NotNull final Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        setNavigationOnClickListener(new t(r2));
    }

    public /* synthetic */ YYToolBar(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void a(Context r0, View r1) {
        b(r0, r1);
    }

    private static final void b(Context r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$context");
        Activity r0 = null;
        if ((r1 instanceof Activity) == true) goto L10;
        if ((r1 instanceof ContextWrapper) == false) goto L8;
        r1 = ((ContextWrapper) r1).getBaseContext();
        goto L10
    L8:
        r1 = null;
    L10:
        if ((r1 instanceof Activity) == false) goto L12;
        r0 = (Activity) r1;
    L12:
        if (r0 == null) goto L15;
        r0.onBackPressed();
        return;
    }
}
