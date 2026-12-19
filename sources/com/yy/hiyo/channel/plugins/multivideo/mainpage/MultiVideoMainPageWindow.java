package com.yy.hiyo.channel.plugins.multivideo.mainpage;

import android.content.Context;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.DefaultWindow;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MultiVideoMainPageWindow extends DefaultWindow {

    @NotNull
    private j a;

    public MultiVideoMainPageWindow(@NotNull Context r2, boolean r3, @NotNull l r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r4, "MultiVideoMainPageWindow");
        this.a = new j(r2, r3, r4);
        getBaseLayer().addView(this.a);
    }

    public final void Ac(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.a.x4(r2);
    }

    public final void Bc(int r2, @Nullable String r3, @Nullable String r4, @NotNull List<String> r5) {
        Intrinsics.checkNotNullParameter(r5, "avatarList");
        this.a.y4(r2, r3, r4, r5);
        if (r2 != 0) goto L5;
        YYFrameLayout r6 = this.a.getVideoPreviewContainer();
        r6.removeAllViews();
        com.yy.weight.extensions.k.E(r6);
        return;
    L5:
        com.yy.weight.extensions.k.Y(this.a.getVideoPreviewContainer());
    }

    public final void Cc(@NotNull List<? extends com.yy.hiyo.channel.plugins.multivideo.mainpage.data.c> r9, long r10, boolean r12, long r13) {
        Intrinsics.checkNotNullParameter(r9, "list");
        this.a.z4(r9, r10, r12, r13);
    }

    public final void Ec(long r2) {
        this.a.A4(r2);
    }

    @NotNull
    public final YYFrameLayout getPreviewContainer() {
        return this.a.getVideoPreviewContainer();
    }

    public final void uc() {
        this.a.i4();
    }

    public final void wc() {
        this.a.j4();
    }

    public final void xc() {
        this.a.o4();
    }
}
