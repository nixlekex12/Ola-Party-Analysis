package com.yy.hiyo.gamelist.home.ui.widget;

import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class FlagIconWrapper {

    @NotNull
    private final YYPlaceHolderView a;

    @NotNull
    private final kotlin.j b;

    public FlagIconWrapper(@NotNull YYPlaceHolderView r2) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        this.a = r2;
        this.b = k.b(new FlagIconWrapper$iconText$2(this));
    }

    public static final /* synthetic */ YYPlaceHolderView a(FlagIconWrapper r0) {
        return r0.a;
    }

    private final YYTextView b() {
        return (YYTextView) this.b.getValue();
    }

    public static /* synthetic */ void e(FlagIconWrapper r7, com.yy.hiyo.gamelist.home.data.c r8, boolean r9, float r10, float r11, float r12, float r13, int r14, Object r15) {
        if ((r14 & 2) == 0) goto L5;
        boolean r2 = true;
    L7:
        if ((r14 & 4) == 0) goto L9;
        float r3 = 0.0f;
    L11:
        if ((r14 & 8) == 0) goto L13;
        float r4 = 0.0f;
    L15:
        if ((r14 & 16) == 0) goto L17;
        float r5 = 0.0f;
    L19:
        if ((r14 & 32) == 0) goto L21;
        float r6 = 0.0f;
    L22:
        r7.c(r8, r2, r3, r4, r5, r6);
        return;
    L21:
        r6 = r13;
        goto L22
    L17:
        r5 = r12;
        goto L19
    L13:
        r4 = r11;
        goto L15
    L9:
        r3 = r10;
        goto L11
    L5:
        r2 = r9;
        goto L7
    }

    public static /* synthetic */ void f(FlagIconWrapper r9, boolean r10, com.yy.hiyo.gamelist.home.data.c r11, boolean r12, float r13, float r14, float r15, float r16, int r17, Object r18) {
        if ((r17 & 4) == 0) goto L5;
        boolean r4 = true;
    L7:
        if ((r17 & 8) == 0) goto L9;
        float r5 = 0.0f;
    L11:
        if ((r17 & 16) == 0) goto L13;
        float r6 = 0.0f;
    L15:
        if ((r17 & 32) == 0) goto L17;
        float r7 = 0.0f;
    L19:
        if ((r17 & 64) == 0) goto L21;
        float r8 = 0.0f;
    L22:
        r9.d(r10, r11, r4, r5, r6, r7, r8);
        return;
    L21:
        r8 = r16;
        goto L22
    L17:
        r7 = r15;
        goto L19
    L13:
        r6 = r14;
        goto L15
    L9:
        r5 = r13;
        goto L11
    L5:
        r4 = r12;
        goto L7
    }

    public final void c(@Nullable com.yy.hiyo.gamelist.home.data.c r6, boolean r7, float r8, float r9, float r10, float r11) {
        if (r6 == null) goto L5;
        if (r7 == false) goto L5;
        com.yy.weight.extensions.k.Y(b());
        YYTextView r12 = b();
        r12.setText(r6.d());
        r12.setTextSize(10.0f);
        r12.setTextColor(-1);
        r12.setPadding(CommonExtensionsKt.d(4).intValue(), CommonExtensionsKt.d(2).intValue(), CommonExtensionsKt.d(4).intValue(), CommonExtensionsKt.d(2).intValue());
        r12.setCompoundDrawablePadding(CommonExtensionsKt.d(2).intValue());
        r12.setBackgroundResource(r6.a());
        r12.setRadius(r8, r9, r11, r10);
        com.yy.weight.e.a(r12, r6.c(), 0, 0, 0);
        return;
    L5:
        com.yy.weight.extensions.k.E(b());
    }

    public final void d(boolean r8, @Nullable com.yy.hiyo.gamelist.home.data.c r9, boolean r10, float r11, float r12, float r13, float r14) {
        if (r10 == false) goto L6;
        if (r8 == false) goto L5;
        com.yy.weight.extensions.k.Y(b());
        b().setBackgroundColor(com.yy.base.utils.i.e("#FF5463"));
        com.yy.weight.e.a(b(), R.drawable.icon_game_favourite, 0, 0, 0);
        b().setText("");
        b().setRadius(r11, r12, r14, r13);
        b().setPadding(CommonExtensionsKt.d(4).intValue(), 0, CommonExtensionsKt.d(4).intValue(), 0);
        return;
    L5:
        c(r9, r10, r11, r12, r13, r14);
        return;
    L6:
        com.yy.weight.extensions.k.E(b());
    }
}
