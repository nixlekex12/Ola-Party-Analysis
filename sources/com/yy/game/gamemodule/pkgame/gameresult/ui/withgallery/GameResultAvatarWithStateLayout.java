package com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.game.databinding.j;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameResultAvatarWithStateLayout extends YYConstraintLayout {

    @NotNull
    private final j d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GameResultState.values().length];
            r0[GameResultState.WIN.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[GameResultState.TIE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[GameResultState.LOSE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public GameResultAvatarWithStateLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        j r7 = j.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Gam…teLayoutBinding::inflate)");
        this.d = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = j.b(r8, this);
        goto L7
    }

    public GameResultAvatarWithStateLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        j r7 = j.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Gam…teLayoutBinding::inflate)");
        this.d = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = j.b(r8, this);
        goto L7
    }

    @NotNull
    public final j getBinding() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
        com.yy.base.imageloader.g.Q(this.d.b, r2);
    }

    public final void setResultState(@NotNull GameResultState r3) {
        Intrinsics.checkNotNullParameter(r3, "state");
        int r4 = a.a[r3.ordinal()];
        if (r4 != 1) goto L5;
        this.d.b.setBorderColor(-10496);
        YYImageView r5 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.mIvWinCrown");
        k.Y(r5);
        return;
    L5:
        if (r4 != 2) goto L7;
    L9:
        this.d.b.setBorderColor(-2960686);
        YYImageView r6 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mIvWinCrown");
        k.E(r6);
        return;
    L7:
        if (r4 == 3) goto L9;
    }
}
