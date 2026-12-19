package com.yy.hiyo.channel.plugins.party3d.profile;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final com.yy.hiyo.channel.plugins.party3d.databinding.n a;

    public b(@NotNull Context r6, boolean r7, @NotNull final View.OnClickListener r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r8, "listener");
        super(r6, R.style.normal_yydialog);
        com.yy.hiyo.channel.plugins.party3d.databinding.n r9 = com.yy.hiyo.channel.plugins.party3d.databinding.n.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r9, "inflate(layoutInflater)");
        this.a = r9;
        setContentView(r9.b());
        Window r0 = getWindow();
        ViewGroup.MarginLayoutParams r1 = null;
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r2 = r0.getAttributes();
    L6:
        if (r2 == null) goto L8;
        r2.gravity = 80;
        r2.width = -1;
        r2.height = -2;
        r2.dimAmount = 0.0f;
    L8:
        if (r0 == null) goto L10;
        r0.setAttributes(r2);
        r0.getDecorView().setPadding(0, 0, 0, 0);
    L10:
        DyResLoader r3 = DyResLoader.a;
        YYSvgaImageView r4 = r9.b;
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.channel.plugins.party3d.a.t;
        Intrinsics.checkNotNullExpressionValue(r5, "party_3d_send_dress_guide");
        r3.m(r4, r5, true);
        r9.b().setOnClickListener(new a(r8));
        if (r7 == false) goto L18;
        ViewGroup.LayoutParams r10 = r9.b.getLayoutParams();
        if ((r10 instanceof ViewGroup.MarginLayoutParams) == false) goto L15;
        r1 = (ViewGroup.MarginLayoutParams) r10;
    L15:
        if (r1 == null) goto L18;
        r1.bottomMargin = w0.d(56);
    L18:
        r9.c.setTypeface(FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        return;
    L5:
        r2 = null;
        goto L6
    }

    public static /* synthetic */ void p(View.OnClickListener r0, View r1) {
        r(r0, r1);
    }

    private static final void r(View.OnClickListener r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$listener");
        r1.onClick(r2);
    }
}
