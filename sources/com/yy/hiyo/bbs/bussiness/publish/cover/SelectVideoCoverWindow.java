package com.yy.hiyo.bbs.bussiness.publish.cover;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.bbs.bussiness.publish.cover.widget.VideoFrameView;
import com.yy.weight.LoadingView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SelectVideoCoverWindow extends DefaultWindow {

    @NotNull
    private final Context a;

    @NotNull
    private final a b;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.h c;

    public SelectVideoCoverWindow(@NotNull Context r6, @NotNull a r7) {
        Intrinsics.checkNotNullParameter(r6, "c");
        Intrinsics.checkNotNullParameter(r7, "callBacks");
        super(r6, r7, "SelectVideoCoverWindow");
        this.a = r6;
        this.b = r7;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r1 = true;
        LayoutInflater r3 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r4 = true;
    L7:
        com.yy.hiyo.bbs.databinding.h r10 = com.yy.hiyo.bbs.databinding.h.c(r3, r8, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…deoCoverBinding::inflate)");
        this.c = r10;
        initView();
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r11 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        if (r8 != null) goto L14;
        r1 = false;
    L14:
        r10 = com.yy.hiyo.bbs.databinding.h.c(r11, r8, r1);
        goto L15
    }

    private static final void Ac(SelectVideoCoverWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a r3 = r1.b;
        if (r3 == null) goto L5;
        r3.onWindowExitEvent(true);
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "cover_pg_recover_click"));
    }

    private static final void Bc(SelectVideoCoverWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a r3 = r1.b;
        if (r3 == null) goto L5;
        r3.Gr();
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "cover_pg_define_click"));
    }

    private static final void Cc(SelectVideoCoverWindow r0, long r1, boolean r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r3 == false) goto L6;
        r0.b.Rw(r4);
        return;
    }

    private final void initView() {
        this.c.b.setOnClickListener(new r(this));
        this.c.c.setOnClickListener(new s(this));
        this.c.d.setOnSeekBarChangeListener(new t(this));
    }

    public static /* synthetic */ void uc(SelectVideoCoverWindow r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void wc(SelectVideoCoverWindow r0, long r1, boolean r3, boolean r4) {
        Cc(r0, r1, r3, r4);
    }

    public static /* synthetic */ void xc(SelectVideoCoverWindow r0, View r1) {
        Ac(r0, r1);
    }

    public final void Ec(long r2, long r4) {
        this.c.d.setMax(r2);
        this.c.d.setProgress(r4);
    }

    @NotNull
    public final Context getC() {
        return this.a;
    }

    @NotNull
    public final a getCallBacks() {
        return this.b;
    }

    @Nullable
    public final Bitmap getCurCoverBitmap() {
        Drawable r0 = this.c.g.getDrawable();
        if ((r0 instanceof BitmapDrawable) == true) goto L5;
        return null;
    L5:
        return ((BitmapDrawable) r0).getBitmap();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public /* bridge */ /* synthetic */ View getNeedOffsetView() {
        return getNeedOffsetView();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public YYView getNeedOffsetView() {
        YYView r0 = this.c.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.statusBar");
        return r0;
    }

    public final long getProgress() {
        return this.c.d.getProgress();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return false;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable r0 = this.c.g.getDrawable();
        this.c.g.setImageBitmap(null);
        if ((r0 instanceof BitmapDrawable) == false) goto L10;
        BitmapDrawable r1 = (BitmapDrawable) r0;
        if (r1.getBitmap() != null) goto L7;
        return;
    L7:
        if (r1.getBitmap().isRecycled() == true) goto L12;
        r1.getBitmap().recycle();
        return;
    L12:
        return;
    }

    public final void setCoverBitmap(@NotNull Bitmap r3) {
        Intrinsics.checkNotNullParameter(r3, "bitmap");
        Drawable r0 = this.c.g.getDrawable();
        this.c.g.setImageBitmap(r3);
        if ((r0 instanceof BitmapDrawable) == false) goto L10;
        BitmapDrawable r1 = (BitmapDrawable) r0;
        if (Intrinsics.c(r1.getBitmap(), r3) == false) goto L7;
        return;
    L7:
        if (r1.getBitmap().isRecycled() == true) goto L12;
        r1.getBitmap().recycle();
        return;
    L12:
        return;
    }

    public final void setCoverPath(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "coverPath");
        VideoFrameView.c(r2, this.c.g);
    }

    public final void setCoverSnapshot(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "covers");
        this.c.d.f(r2);
    }

    public final void setLoadingVisible(boolean r2) {
        if (r2 == false) goto L5;
        LoadingView r3 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.loadingView");
        com.yy.weight.extensions.k.Y(r3);
        return;
    L5:
        LoadingView r4 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.loadingView");
        com.yy.weight.extensions.k.E(r4);
    }
}
