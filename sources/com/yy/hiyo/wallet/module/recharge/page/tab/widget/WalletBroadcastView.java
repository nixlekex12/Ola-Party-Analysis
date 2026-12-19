package com.yy.hiyo.wallet.module.recharge.page.tab.widget;

import android.content.Context;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.wallet.databinding.u0;
import com.yy.weight.extensions.k;
import com.yy.weight.textview.MarqueeTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class WalletBroadcastView extends ConstraintLayout {

    @NotNull
    private final u0 a;

    public WalletBroadcastView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        u0 r7 = u0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …raodcastBinding::inflate)");
        this.a = r7;
        setBackgroundResource(R.drawable.wallet_shape_bg_braodcast);
        r7.d.b();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = u0.b(r8, this);
        goto L7
    }

    public WalletBroadcastView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        u0 r8 = u0.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(context, …raodcastBinding::inflate)");
        this.a = r8;
        setBackgroundResource(R.drawable.wallet_shape_bg_braodcast);
        r8.d.b();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = u0.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void p3(String r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(String r1, View r2) {
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L8;
        i0 r4 = (i0) r3.U(i0.class);
        if (r4 == null) goto L9;
        r4.nO(r1);
        return;
    L9:
        return;
    }

    public final void r3(@Nullable String r5, @Nullable String r6, @Nullable final String r7) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L10:
        boolean r2 = false;
    L11:
        if (r2 == false) goto L13;
        RecycleImageView r3 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.mIvIcon");
        k.Y(r3);
        g.Q(this.a.b, r5);
    L13:
        if (r6 != null) goto L15;
    L20:
        boolean r8 = false;
    L21:
        if (r8 == false) goto L23;
        k.Y(this);
        MarqueeTextView r9 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.mTvContent");
        k.Y(r9);
        this.a.d.setText(Html.fromHtml(r6));
    L23:
        if (r7 != null) goto L25;
    L30:
        r0 = false;
    L31:
        if (r0 == false) goto L34;
        YYImageView r10 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.mIvRightArrow");
        k.Y(r10);
        setOnClickListener(new d(r7));
        return;
    L34:
        return;
    L25:
        if (r7.length() <= 0) goto L27;
        boolean r11 = true;
    L28:
        if (r11 != true) goto L30;
    L27:
        r11 = false;
        goto L28
    L15:
        if (r6.length() <= 0) goto L17;
        boolean r12 = true;
    L18:
        if (r12 != true) goto L20;
        r8 = true;
        goto L21
    L17:
        r12 = false;
        goto L18
    L5:
        if (r5.length() <= 0) goto L7;
        boolean r4 = true;
    L8:
        if (r4 != true) goto L10;
        r2 = true;
        goto L11
    L7:
        r4 = false;
        goto L8
    }
}
