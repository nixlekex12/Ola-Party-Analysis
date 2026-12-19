package com.yy.hiyo.channel.component.dragbar.game;

import android.content.Context;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.r;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.plugins.game.databinding.b;
import com.yy.weight.image.CropImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a extends YYLinearLayout {
    private final boolean a;

    @NotNull
    private final b b;

    public a(@NotNull Context r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        super(r3);
        this.a = r4;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        b r7 = b.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ScreenBgBinding::inflate)");
        this.b = r7;
        boolean r8 = this.a;
        CropImageView r9 = r7.b;
        if (r8 == false) goto L10;
        g.R(r9, com.yy.hiyo.channel.plugins.game.a.a.f(), R.drawable.bg_bocai_game_public_screen_default);
        return;
    L10:
        g.P(r9, R.drawable.bg_assist_game_public_screen_default);
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r10 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = b.b(r10, this);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void r() {
        this.b.b.requestLayout();
        this.b.b.invalidate();
    }

    public final void setBgUrl(@Nullable String r3) {
        if (r.e(r3) == true) goto L13;
        CropImageView r0 = this.b.b;
        if (r0 != null) goto L8;
        return;
    L8:
        if (this.a == false) goto L10;
        int r1 = R.drawable.bg_bocai_game_public_screen_default;
    L11:
        g.R(r0, r3, r1);
        return;
    L10:
        r1 = R.drawable.bg_assist_game_public_screen_default;
        goto L11
    }
}
