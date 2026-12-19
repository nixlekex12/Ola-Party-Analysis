package com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.game.databinding.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameResultScoreLayout extends YYLinearLayout {

    @NotNull
    private final i a;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GameResultState.values().length];
            r0[GameResultState.WIN.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[GameResultState.LOSE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[GameResultState.TIE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public GameResultScoreLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        i r7 = i.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Gam…reLayoutBinding::inflate)");
        this.a = r7;
        if (isInEditMode() == true) goto L10;
        YYTextView r8 = r7.c;
        FontUtils.FontType r0 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r8, FontUtils.b(r0));
        FontUtils.d(r7.b, FontUtils.b(r0));
    L10:
        setGravity(17);
        setOrientation(0);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = i.b(r9, this);
        goto L7
    }

    public GameResultScoreLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        i r7 = i.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Gam…reLayoutBinding::inflate)");
        this.a = r7;
        if (isInEditMode() == true) goto L10;
        YYTextView r8 = r7.c;
        FontUtils.FontType r9 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r8, FontUtils.b(r9));
        FontUtils.d(r7.b, FontUtils.b(r9));
    L10:
        setGravity(17);
        setOrientation(0);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r10 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = i.b(r10, this);
        goto L7
    }

    @NotNull
    public final i getBinding() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r(int r2, int r3, @NotNull GameResultState r4) {
        Intrinsics.checkNotNullParameter(r4, "state");
        this.a.c.setText(String.valueOf(r2));
        this.a.b.setText(String.valueOf(r3));
        int r5 = a.a[r4.ordinal()];
        if (r5 != 1) goto L5;
        this.a.c.setTextColor(-16126);
    L12:
        this.a.b.setTextColor(-1);
        return;
    L5:
        if (r5 != 2) goto L7;
        this.a.c.setTextColor(-1);
        this.a.b.setTextColor(-16126);
        return;
    L7:
        if (r5 != 3) goto L15;
        this.a.c.setTextColor(-1);
        goto L12
    }
}
