package com.yy.hiyo.channel.component.familyupgrade;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.hiyo.hgimage.HgImageLoader;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.databinding.g5;
import com.yy.hiyo.channel.plugins.family.base.h;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.family.FamilyLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyUpgradePanel extends YYLinearLayout {

    @NotNull
    private final g5 a;

    @NotNull
    private final j b;

    @Nullable
    private DefaultWindow c;

    public FamilyUpgradePanel(@NotNull final Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r1 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        g5 r0 = g5.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Pan…yUpgradeBinding::inflate)");
        this.a = r0;
        this.b = k.b(new FamilyUpgradePanel$mPanel$2(r5));
        r0.d.setOnClickListener(new a(this));
        setOrientation(1);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r3 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        r0 = g5.b(r3, this);
        goto L7
    }

    private static final void A(h r0, FamilyUpgradePanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$info");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r0.b());
        r1.t(r1.c);
    }

    private final l getMPanel() {
        return (l) this.b.getValue();
    }

    public static /* synthetic */ void r(FamilyUpgradePanel r0, View r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void s(h r0, FamilyUpgradePanel r1, View r2) {
        A(r0, r1, r2);
    }

    private static final void u(FamilyUpgradePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.t(r0.c);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void t(@Nullable DefaultWindow r3) {
        if (r3 == null) goto L6;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L6;
        r4.jc(getMPanel(), true);
    L6:
        this.c = null;
    }

    public final void z(@NotNull final h r7, @NotNull DefaultWindow r8) {
        Intrinsics.checkNotNullParameter(r7, "info");
        Intrinsics.checkNotNullParameter(r8, "window");
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams((int) (r8.getWidth() * 0.78f), -2);
        r1.addRule(13);
        getMPanel().setContent(this, r1);
        int r2 = 0;
        getMPanel().setCanHideOutside(false);
        getMPanel().showBlackMask(true);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setEnableTouchThrough(true);
        this.c = r8;
        this.a.g.setText(r7.a().f());
        this.a.h.setText(x0.k(R.string.tips_family_upgrade));
        RecycleImageView r0 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.iconLevel");
        String r3 = r7.a().h();
        float r4 = 100;
        HgImageLoader.t(r0).l(r3).y(w0.d(r4), w0.d(r4)).m();
        YYImageView r5 = this.a.b;
        int r6 = (int) r7.a().e();
        if (r6 != FamilyLevel.FAMILY_LEVEL_BRONZE.getValue()) goto L6;
        int r9 = R.drawable.bg_family_lv_1;
    L12:
        r5.setImageResource(r9);
        this.a.c.setOnClickListener(new b(r7, this));
        YYTextView r10 = this.a.c;
        if (r7.b().length() <= 0) goto L15;
        boolean r11 = true;
    L16:
        if (r11 == true) goto L19;
        r2 = 8;
    L19:
        r10.setVisibility(r2);
        e0 r12 = r8.getPanelLayer();
        if (r12 == null) goto L23;
        r12.xc(getMPanel(), true);
        return;
    L23:
        return;
    L15:
        r11 = false;
        goto L16
    L6:
        if (r6 != FamilyLevel.FAMILY_LEVEL_SILVER.getValue()) goto L9;
        r9 = R.drawable.bg_family_lv_2;
        goto L12
    L9:
        if (r6 != FamilyLevel.FAMILY_LEVEL_GOLD.getValue()) goto L11;
        r9 = R.drawable.bg_family_lv_3;
        goto L12
    L11:
        r9 = R.drawable.bg_family_lv_4;
        goto L12
    }
}
