package com.yy.hiyo.channel.creator.window.family;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.yy.base.utils.w0;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.FamilyTheme;
import net.ihago.channel.srv.mgr.FamilyThemeInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class o extends com.yy.framework.core.ui.l {

    @NotNull
    private final Function0<Unit> a;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.d b;

    public o(@NotNull Context r3, @NotNull Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "onHideCallback");
        super(r3);
        this.a = r4;
        LayoutInflater r5 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.d r6 = com.yy.hiyo.channel.creator.databinding.d.c(r5);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …ondPanelBinding::inflate)");
        this.b = r6;
        setContent(r6.b(), new RelativeLayout.LayoutParams(-1, -1));
        showBlackMask(true);
        setShowAnim(createRightShowAnimation());
        setHideAnim(createRightHideAnimation());
        r6.d.setOnClickListener(new l());
        r6.b.setOnClickListener(new m(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r7 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.channel.creator.databinding.d.c(r7);
        goto L7
    }

    public static /* synthetic */ void U(o r0, View r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void V(CreateFamilyInfo r0, FamilyThemeInfo r1, o r2, ClassifySecondLevelRow r3, View r4) {
        b0(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void W(View r0) {
        X(r0);
    }

    private static final void X(View r0) {
    }

    private static final void Y(o r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hide(true);
    }

    private static final void b0(CreateFamilyInfo r2, FamilyThemeInfo r3, o r4, ClassifySecondLevelRow r5, View r6) {
        Intrinsics.checkNotNullParameter(r2, "$info");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$itemView");
        r2.setSelectedTheme(r3);
        LinearLayout r7 = r4.b.c;
        Intrinsics.checkNotNullExpressionValue(r7, "bind.conditionsLayout");
        int r8 = r7.getChildCount();
        int r9 = 0;
    L3:
        if (r9 >= r8) goto L12;
        View r0 = r7.getChildAt(r9);
        Intrinsics.checkNotNullExpressionValue(r0, "getChildAt(index)");
        if ((r0 instanceof ClassifySecondLevelRow) == false) goto L7;
        ClassifySecondLevelRow r1 = (ClassifySecondLevelRow) r0;
    L8:
        if (r1 == null) goto L11;
        r1.setSelected(Intrinsics.c(r0, r5));
    L11:
        r9 = r9 + 1;
        goto L3
    L7:
        r1 = null;
        goto L8
    L12:
        r4.hide(true);
        r4.a.invoke();
    }

    public final void Z(@NotNull FamilyTheme r6, @NotNull final CreateFamilyInfo r7) {
        Intrinsics.checkNotNullParameter(r6, "theme");
        Intrinsics.checkNotNullParameter(r7, "info");
        this.b.h.setText(r6.first_type.name);
        List<FamilyThemeInfo> r8 = r6.second_types;
        Intrinsics.checkNotNullExpressionValue(r8, "theme.second_types");
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        final FamilyThemeInfo r0 = (FamilyThemeInfo) r9.next();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        final ClassifySecondLevelRow r1 = new ClassifySecondLevelRow(r2, null, 2, null);
        r1.setOrientation(0);
        r1.setGravity(16);
        String r3 = r0.name;
        Intrinsics.checkNotNullExpressionValue(r3, "secondType.name");
        r1.a(r3);
        r1.setSelected(Intrinsics.c(r0, r7.getSelectedTheme()));
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, w0.d(58));
        com.yy.hiyo.channel.creator.databinding.d r5 = this.b;
        this.b.c.addView(r1, r5.c.indexOfChild(r5.g), r4);
        r1.setOnClickListener(new n(r7, r0, this, r1));
        goto L4
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        if (getParent() != null) goto L5;
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }
}
