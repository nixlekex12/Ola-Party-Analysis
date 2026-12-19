package com.yy.hiyo.bbs.bussiness.liked;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.extension.c;
import com.yy.hiyo.bbs.bussiness.mixmodule.LikePostPresenter;
import com.yy.hiyo.bbs.databinding.p3;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class LikedTitlePage extends YYFrameLayout {

    @NotNull
    private final p3 a;

    @JvmOverloads
    public LikedTitlePage(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public LikedTitlePage(@NotNull final Context r4, @Nullable AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        p3 r8 = p3.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Win…ikedPostBinding::inflate)");
        this.a = r8;
        r8.b.setPresenter(new LikePostPresenter());
        r8.c.setNavigationOnClickListener(new a(r4));
        return;
    L5:
        e = move-exception;
        c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = p3.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ LikedTitlePage(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(Context r0, View r1) {
        hc(r0, r1);
    }

    private static final void hc(Context r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$context");
        ((Activity) r0).onBackPressed();
    }

    @NotNull
    public final p3 jc() {
        return this.a;
    }
}
