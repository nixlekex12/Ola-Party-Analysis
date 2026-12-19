package com.yy.game.module.share;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.game.databinding.l;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d implements f {

    @NotNull
    private final e a;

    @NotNull
    private final String b;

    @NotNull
    private final com.yy.game.databinding.b c;

    public d(@NotNull e r4) {
        Intrinsics.checkNotNullParameter(r4, "builder");
        this.a = r4;
        this.b = "CoopGameShareDialog";
        Context r5 = r4.e();
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.game.databinding.b r6 = com.yy.game.databinding.b.c(r1);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(builder.c…ameShareBinding::inflate)");
        this.c = r6;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.game.databinding.b.c(r7);
        goto L7
    }

    public static /* synthetic */ void a(Dialog r0, d r1, View r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void b(Dialog r0, d r1, com.yy.hiyo.share.base.a r2, View r3) {
        d(r0, r1, r2, r3);
    }

    private final void c(final Dialog r11, final com.yy.hiyo.share.base.a r12) {
        switch(r12.b()) {
            case 0: goto L15;
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L12;
            case 4: goto L4;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L4;
            case 9: goto L8;
            case 10: goto L7;
            case 11: goto L6;
            case 12: goto L4;
            case 13: goto L5;
            default: goto L4;
        };
    L4:
        int r1 = 0;
        int r3 = 0;
        int r4 = 0;
    L16:
        if (r1 == 0) goto L27;
        if (r3 == 0) goto L27;
        if (r4 == 0) goto L27;
        YYLinearLayout r2 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r2, "viewBinding.channelContainer");
        LayoutInflater r6 = LayoutInflater.from(r2.getContext());     // Catch: Exception -> L23
        Intrinsics.checkNotNullExpressionValue(r6, "from(root.context)");     // Catch: Exception -> L23
        l r0 = l.c(r6, r2, true);     // Catch: Exception -> L23
    L25:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(viewBindi…nnelViewBinding::inflate)");
        r0.b.setImageResource(r3);
        r0.c.setText(r4);
        r0.b().setId(r1);
        r0.b().setOnClickListener(new c(r11, this, r12));
        return;
    L23:
        e = move-exception;
        com.yy.framework.extension.a r7 = com.yy.framework.extension.c.b;
        Context r8 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "root.context");
        r7.a(r8, e);
        LayoutInflater r9 = LayoutInflater.from(r2.getContext());
        Intrinsics.checkNotNullExpressionValue(r9, "from(root.context)");
        r0 = l.c(r9, r2, true);
    L27:
        m.d(this.b, "not support platform: " + r12.b(), new Object[0]);
        return;
    L5:
        r1 = R.id.share_native;
        r3 = R.drawable.share_native;
        r4 = R.string.friends;
        goto L16
    L6:
        r1 = R.id.share_platform_zalo;
        r3 = R.drawable.ico_share_zalo;
        r4 = R.string.share_platform_zalo;
        goto L16
    L7:
        r1 = R.id.share_copy_link;
        r3 = R.drawable.ico_share_copy_link;
        r4 = R.string.title_share_copy_link;
        goto L16
    L8:
        r1 = R.id.share_platform_vk;
        r3 = R.drawable.ico_share_vk;
        r4 = R.string.share_platform_vk;
        goto L16
    L9:
        r1 = R.id.share_platform_snapchat;
        r3 = R.drawable.ico_share_snapchat;
        r4 = R.string.share_platform_snapchat;
        goto L16
    L10:
        r1 = R.id.share_platform_messenger;
        r3 = R.drawable.ico_share_messenger;
        r4 = R.string.share_platform_messenger;
        goto L16
    L11:
        r1 = R.id.share_platform_facebook;
        r3 = R.drawable.ico_share_facebook;
        r4 = R.string.share_platform_facebook;
        goto L16
    L12:
        r1 = R.id.share_platform_instagram;
        r3 = R.drawable.ico_share_ins;
        r4 = R.string.share_platform_instagram;
        goto L16
    L13:
        r1 = R.id.share_platform_whatsapp;
        r3 = R.drawable.ico_share_whatsapp;
        r4 = R.string.share_platform_whatsapp;
        goto L16
    L14:
        r1 = R.id.share_platform_line;
        r3 = R.drawable.ico_share_line;
        r4 = R.string.share_platform_line;
        goto L16
    L15:
        r1 = R.id.share_others;
        r3 = R.drawable.profile_share_others_nor;
        r4 = R.string.title_share_others;
        goto L16
    }

    private static final void d(Dialog r0, d r1, com.yy.hiyo.share.base.a r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$channel");
        r0.dismiss();
        r1.a.i().invoke(r2);
    }

    private static final void e(Dialog r0, d r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        r1.a.j().invoke();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ int getId() {
        return com.yy.framework.core.ui.dialog.frame.e.b(this);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r4) {
        Intrinsics.checkNotNullParameter(r4, "dialog");
        r4.setCancelable(false);
        r4.setCanceledOnTouchOutside(false);
        r4.setContentView(this.c.b());
        g.C(this.c.g, this.a.d(), 60, 60);
        this.c.i.setText(this.a.c());
        this.c.h.setText(this.a.h());
        g.C(this.c.k, this.a.f(), 23, 23);
        this.c.l.setText(this.a.g());
        Iterator<T> r0 = this.a.b().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        c(r4, (com.yy.hiyo.share.base.a) r0.next());
        goto L4
    L6:
        this.c.d.setOnClickListener(new b(r4, this));
    }
}
