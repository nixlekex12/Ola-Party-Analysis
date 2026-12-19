package com.yy.hiyo.channel.creator.window.family;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.creator.bean.RoomCreateData;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.FamilyTheme;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyThemesPanel extends com.yy.framework.core.ui.l {

    @NotNull
    private final DefaultWindow a;

    @NotNull
    private final CreateFamilyInfo b;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.c c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    public FamilyThemesPanel(@NotNull Context r3, @NotNull DefaultWindow r4, @NotNull CreateFamilyInfo r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "window");
        Intrinsics.checkNotNullParameter(r5, "familyInfo");
        super(r3);
        this.a = r4;
        this.b = r5;
        LayoutInflater r6 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.c r7 = com.yy.hiyo.channel.creator.databinding.c.c(r6);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …mesPanelBinding::inflate)");
        this.c = r7;
        com.yy.base.event.kvo.helper.a r8 = new com.yy.base.event.kvo.helper.a(this);
        this.d = r8;
        setContent(r7.b(), new RelativeLayout.LayoutParams(-1, -1));
        showBlackMask(true);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        r7.c.setOnClickListener(new k());
        r8.d(((com.yy.hiyo.channel.creator.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.c.class)).a());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r9 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = com.yy.hiyo.channel.creator.databinding.c.c(r9);
        goto L7
    }

    public static /* synthetic */ void U(View r0) {
        W(r0);
    }

    public static /* synthetic */ void V(FamilyTheme r0, FamilyThemesPanel r1, View r2) {
        Y(r0, r1, r2);
    }

    private static final void W(View r0) {
    }

    public static final /* synthetic */ void X(FamilyThemesPanel r0, boolean r1) {
        r0.hide(r1);
    }

    private static final void Y(FamilyTheme r0, FamilyThemesPanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$theme");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r0.second_types.isEmpty() == false) goto L5;
        r1.b.setSelectedTheme(r0.first_type);
        r1.hide(true);
        return;
    L5:
        r1.Z(r0);
    }

    private final void Z(FamilyTheme r4) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        o r0 = new o(r1, new FamilyThemesPanel$showSecondPanel$panel$1(this));
        r0.Z(r4, this.b);
        this.a.getPanelLayer().Ac(r0, true);
        this.a.getPanelLayer().jc(this, false);
    }

    @KvoMethodAnnotation(name = "familyThemes", sourceClass = RoomCreateData.class, thread = 1)
    private final void onFamilyThemeChanged(com.yy.base.event.core.d r9) {
        Iterator<T> r10 = ((com.yy.hiyo.channel.creator.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.c.class)).a().getFamilyThemes().iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        final FamilyTheme r0 = (FamilyTheme) r10.next();
        CreateFamilyInfo r2 = this.b;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        a r7 = new a(r2, r3, null, 4, null);
        r7.setOrientation(0);
        r7.setGravity(16);
        r7.a(r0);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-1, w0.d(58));
        com.yy.hiyo.channel.creator.databinding.c r4 = this.c;
        this.c.b.addView(r7, r4.b.indexOfChild(r4.f), r1);
        r7.setOnClickListener(new j(r0, this));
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
