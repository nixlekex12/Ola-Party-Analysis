package com.yy.im.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.im.databinding.x;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GameHeaderView extends YYFrameLayout {

    @NotNull
    private final x a;

    public GameHeaderView(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        x r7 = x.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…meHeaderBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = x.b(r8, this);
        goto L7
    }

    public final void gc(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "headerUrl");
        g.R(this.a.c, r3, R.drawable.icon_avatar_default_male);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void hc(int r2) {
        if (r2 != 1) goto L5;
        CircleImageView r3 = this.a.d;
        int r0 = R.drawable.im_game_result_win_mask;
    L9:
        r3.setImageResource(r0);
        return;
    L5:
        if (r2 == 2) goto L7;
        r3 = this.a.d;
        r0 = R.drawable.im_game_result_tie_mask;
        goto L9
    L7:
        r3 = this.a.d;
        r0 = R.drawable.im_game_result_lost_mask;
        goto L9
    }

    public final void jc(boolean r2) {
        if (r2 != true) goto L6;
        YYImageView r3 = this.a.b;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L6:
        if (r2 == true) goto L9;
        r3 = this.a.b;
        r0 = 8;
        goto L5
    }
}
