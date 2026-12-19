package com.yy.hiyo.coins.gamecoins.view.coingradeland;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.coins.gamecoins.bean.c;
import com.yy.hiyo.coins.gamecoins.interfaces.i;
import com.yy.hiyo.coins.gamecoins.view.BaseUserView;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class UserStartView extends BaseUserView implements i {
    public UserStartView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.i
    public void D5(int r5, @Nullable com.yy.hiyo.coins.gamecoins.bean.a r6) {
        super.mc(r5);
        if (r5 != 2) goto L13;
        YYTextView r7 = getDouble();
        if (r7 == null) goto L14;
        d0 r0 = d0.a;
        String r1 = x0.k(R.string.btn_coin_grade_multiple);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.btn_coin_grade_multiple)");
        Object[] r2 = new Object[1];
        if (r6 == null) goto L10;
        Integer r8 = Integer.valueOf(r6.c());
    L11:
        r2[0] = r8;
        String r9 = String.format(r1, Arrays.copyOf(r2, 1));
        Intrinsics.checkNotNullExpressionValue(r9, "format(format, *args)");
        r7.setText(r9);
        return;
    L10:
        r8 = null;
        goto L11
    L14:
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.BaseUserView
    @NotNull
    public c getViewConfig() {
        return new c(R.layout.layout_coin_user_start, 0);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.BaseUserView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.BaseUserView
    @Nullable
    public Drawable jc(int r2) {
        if (r2 != 2) goto L5;
        int r3 = R.drawable.bg_coin_multiple_top;
    L10:
        return x0.e(r3);
    L5:
        if (r2 == 3) goto L7;
        return null;
    L7:
        r3 = R.drawable.bg_coin_pass_top;
        goto L10
    }
}
