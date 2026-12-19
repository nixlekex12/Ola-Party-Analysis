package com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class OthersGameInviteLayout extends YYRelativeLayout {

    @NotNull
    private final com.yy.game.databinding.f a;

    public OthersGameInviteLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.game.databinding.f r7 = com.yy.game.databinding.f.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Gam…viteTipsBinding::inflate)");
        this.a = r7;
        setBackgroundResource(R.drawable.talk_bg);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.game.databinding.f.b(r8, this);
        goto L7
    }

    public OthersGameInviteLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.game.databinding.f r7 = com.yy.game.databinding.f.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Gam…viteTipsBinding::inflate)");
        this.a = r7;
        setBackgroundResource(R.drawable.talk_bg);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.game.databinding.f.b(r8, this);
        goto L7
    }

    @NotNull
    public final com.yy.game.databinding.f getBinding() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setGameInfo(@NotNull GameInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        com.yy.base.imageloader.g.Q(this.a.c, r3.getIconUrl());
        this.a.d.setText(r3.getGname());
    }
}
