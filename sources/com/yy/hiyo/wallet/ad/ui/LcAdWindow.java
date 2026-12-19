package com.yy.hiyo.wallet.ad.ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.e0;
import com.hgrouter.annotation.RouterPage;
import com.hiyo.hgimage.HgImageLoader;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.LcAdConfig;
import com.yy.architecture.DefaultRouterPage;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.extension.c;
import com.yy.hiyo.wallet.databinding.l0;
import com.yy.weight.extensions.k;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import kotlinx.coroutines.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@RouterPage
@SourceDebugExtension
public final class LcAdWindow extends DefaultRouterPage {

    @NotNull
    private final l0 d;

    @NotNull
    private final j f;

    public LcAdWindow() {
        ViewGroup r1 = getBaseLayer();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r3 = false;
        LayoutInflater r5 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r1 == null) goto L6;
        boolean r6 = true;
    L7:
        l0 r0 = l0.c(r5, r1, r6);     // Catch: Exception -> L9
    L14:
        YYFrameLayout r4 = r0.b;
        GradientDrawable r7 = new GradientDrawable();
        r7.setColor(i.e("#73000000"));
        r7.setStroke(w0.d(1), i.e("#9B9B9B"));
        r7.setCornerRadius(w0.d(15));
        r4.setBackground(r7);
        int r8 = StatusBarManager.INSTANCE.getStatusBarHeight(getContext());
        if (r8 <= w0.d(30)) goto L17;
        ViewGroup.LayoutParams r9 = r0.b.getLayoutParams();
        Intrinsics.f(r9, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) r9).topMargin = r8 + w0.d(10);
    L17:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(baseLayer…        }\n        }\n    }");
        this.d = r0;
        this.f = new e0(z.b(a.class), new LcAdWindow$special$$inlined$viewModels$default$2(this), new LcAdWindow$special$$inlined$viewModels$default$1(this));
        return;
    L6:
        r6 = false;
    L9:
        e = move-exception;
        c.b.a(r2, e);
        LayoutInflater r10 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        if (r1 == null) goto L13;
        r3 = true;
    L13:
        r0 = l0.c(r10, r1, r3);
        goto L14
    }

    public static final /* synthetic */ a Bc(LcAdWindow r0) {
        return r0.getMViewModel();
    }

    public static final /* synthetic */ void Cc(LcAdWindow r0) {
        r0.Fc();
    }

    public static final /* synthetic */ void Ec(LcAdWindow r0, int r1) {
        r0.Ic(r1);
    }

    private final void Fc() {
        this.d.f.setText("");
        this.d.c.setImageResource(R.drawable.game_source_dialog_close);
        k.k(this.d.b, 0, new LcAdWindow$onCountdownEnd$1(this), 1, null);
    }

    private final void Ic(int r9) {
        YYTextView r0 = this.d.f;
        StringBuilder r1 = new StringBuilder();
        r1.append(r9);
        r1.append('s');
        r0.setText(r1.toString());
        g.d(com.yy.base.coroutine.a.c(this), null, null, new LcAdWindow$startCountdown$1(r9, this, null), 3, null);
    }

    private final a getMViewModel() {
        return (a) this.f.getValue();
    }

    private final void setupData(final LcAdConfig r8) {
        String r0 = r8.getWindowBgColor();
        if (r0 == null) goto L5;
        this.d.b().setBackgroundColor(i.e(r0));
    L5:
        YYImageView r1 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.ivImage");
        String r2 = r8.getImageUrl();
        HgImageLoader.t(r1).l(r2).y(Integer.MIN_VALUE, Integer.MIN_VALUE).m();
        k.k(this.d.b(), 0, new AnonymousClass2(this, r8), 1, null);
        Ic(r8.getCountdownTime());
    }

    @Override // com.yy.architecture.DefaultRouterPage
    protected void Ac(@Nullable Bundle r2) {
        Intrinsics.e(r2);
        LcAdConfig r3 = (LcAdConfig) r2.getParcelable("config");
        Intrinsics.e(r3);
        setupData(r3);
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }
}
