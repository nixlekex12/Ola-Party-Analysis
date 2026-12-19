package com.yy.hiyo.bbs.bussiness.publish.preview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.bbs.databinding.g1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PhotoPreviewWindow extends DefaultWindow {

    @NotNull
    private final a a;

    @NotNull
    private final g1 b;

    public PhotoPreviewWindow(@Nullable Context r4, @NotNull a r5, @NotNull g0 r6, @Nullable String r7) {
        Intrinsics.checkNotNullParameter(r5, "listener");
        Intrinsics.checkNotNullParameter(r6, "callBacks");
        super(r4, r6, r7);
        this.a = r5;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r10 = true;
        LayoutInflater r1 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r2 = true;
    L7:
        g1 r11 = g1.c(r1, r8, r2);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…oPreviewBinding::inflate)");
        this.b = r11;
        initView();
        return;
    L6:
        r2 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        if (r8 != null) goto L14;
        r10 = false;
    L14:
        r11 = g1.c(r12, r8, r10);
        goto L15
    }

    private static final void Ac(PhotoPreviewWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.a();
        r0.a.b();
    }

    private final void initView() {
        this.b.b.setOnClickListener(new b(this));
        this.b.c.setOnClickListener(new c(this));
    }

    public static /* synthetic */ void uc(PhotoPreviewWindow r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void wc(PhotoPreviewWindow r0, View r1) {
        xc(r0, r1);
    }

    private static final void xc(PhotoPreviewWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.b();
    }

    public final void Bc(@NotNull String r2, @NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "title");
        this.b.f.setText(r3);
        g.K(this.b.d, r2, R.drawable.icon_default_photo);
        YYTextView r5 = this.b.c;
        if (r4 == false) goto L5;
        int r6 = 0;
    L6:
        r5.setVisibility(r6);
        return;
    L5:
        r6 = 4;
        goto L6
    }

    @NotNull
    public final a getListener() {
        return this.a;
    }
}
