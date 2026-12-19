package com.yy.hiyo.channel.dialog;

import android.app.Dialog;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.hiyo.channel.base.h;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements f {
    private long a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    public a(long r2, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "header");
        this.a = r2;
        this.b = r4;
        this.c = r5;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.t0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        r5.setCancelable(false);
        r5.setCanceledOnTouchOutside(false);
        Window r6 = r5.getWindow();
        if (r6 == null) goto L7;
        WindowManager.LayoutParams r0 = r6.getAttributes();
    L9:
        if (r0 == null) goto L11;
        r0.height = -1;
    L11:
        if (r0 == null) goto L13;
        r0.width = -1;
    L13:
        if (r6 == null) goto L15;
        r6.setAttributes(r0);
    L15:
        Intrinsics.e(r6);
        r6.setContentView(R.layout.dialog_jump_to_chat);
        SVGAImageView r1 = (SVGAImageView) r6.findViewById(R.id.toChatSvga);
        CircleImageView r7 = (CircleImageView) r6.findViewById(R.id.mHeader);
        DyResLoader r2 = DyResLoader.a;
        d r3 = h.f;
        Intrinsics.checkNotNullExpressionValue(r3, "loading_to_room");
        r2.m(r1, r3, true);
        com.yy.base.imageloader.g.R(r7, this.c + x1.s(75), R.drawable.icon_avatar_default_male);
        return;
    L7:
        r0 = null;
        goto L9
    }
}
