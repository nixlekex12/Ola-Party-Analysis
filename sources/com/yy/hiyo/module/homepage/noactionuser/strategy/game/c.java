package com.yy.hiyo.module.homepage.noactionuser.strategy.game;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c extends YYConstraintLayout implements com.yy.hiyo.module.homepage.noactionuser.d {

    @NotNull
    private final com.yy.hiyo.module.homepage.noactionuser.c d;

    @NotNull
    private final com.yy.hiyo.home.databinding.c f;

    @JvmOverloads
    public c(@NotNull Context r4, @Nullable AttributeSet r5, int r6, @NotNull com.yy.hiyo.module.homepage.noactionuser.a r7, @NotNull com.yy.hiyo.module.homepage.noactionuser.c r8) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r7, "info");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r4, r5, r6);
        this.d = r8;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.home.databinding.c r11 = com.yy.hiyo.home.databinding.c.b(r10, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Lay…tiveGameBinding::inflate)");
        this.f = r11;
        FontUtils.d(r11.l, FontUtils.b(FontUtils.FontType.HagoTitle));
        c0 r12 = ServiceManagerProxy.d();
        if (r12 == null) goto L12;
        i r13 = (i) r12.U(i.class);
        if (r13 == null) goto L12;
        GameInfo r14 = r13.getGameInfoByGid(r7.b());
    L14:
        if (r14 == null) goto L16;
        g.Q(r11.h, r14.getIconUrl());
        r11.l.setText(r14.getGname());
        r11.m.setText(p1.p(x0.k(R.string.tips_no_action_user_active_game_invite), new Object[]{String.valueOf(r7.a()), r14.getGname()}));
    L16:
        g.Q(r11.f, r7.d());
        String r15 = "ICON " + x0.k(R.string.btn_no_action_user_active_game_challenge);
        Drawable r16 = x0.e(R.drawable.icon_no_action_user_active_game_challenge);
        r16.setBounds(0, 0, w0.d(22.0f), w0.d(22.0f));
        com.yy.weight.d r17 = new com.yy.weight.d(r16);
        SpannableString r18 = new SpannableString(r15);
        r18.setSpan(r17, 0, 4, 17);
        r11.d.setText(r18);
        r11.g.setOnClickListener(new a(this));
        r11.d.setOnClickListener(new b(this));
        return;
    L12:
        r14 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r19 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r19, "from(context)");
        r11 = com.yy.hiyo.home.databinding.c.b(r19, this);
        goto L7
    }

    public /* synthetic */ c(Context r7, AttributeSet r8, int r9, com.yy.hiyo.module.homepage.noactionuser.a r10, com.yy.hiyo.module.homepage.noactionuser.c r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 2) == 0) goto L5;
        r8 = null;
    L5:
        AttributeSet r2 = r8;
        if ((r12 & 4) == 0) goto L8;
        int r3 = 0;
    L9:
        this(r7, r2, r3, r10, r11);
        return;
    L8:
        r3 = r9;
        goto L9
    }

    public static /* synthetic */ void r3(c r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(c r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.u1();
    }

    private static final void u3(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.b();
    }

    @Override // com.yy.hiyo.module.homepage.noactionuser.d
    public void M0() {
        this.d.a();
    }

    @NotNull
    public final com.yy.hiyo.module.homepage.noactionuser.c getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
