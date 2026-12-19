package com.yy.hiyo.tools.revenue.actweb.ui;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.data.o;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class e extends BaseWebActPanel {
    public e(@NotNull Context r2, @NotNull com.yy.hiyo.tools.revenue.actweb.c r3, @NotNull ViewPager.OnPageChangeListener r4, @NotNull l.f r5, boolean r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "onPageChangeListener");
        Intrinsics.checkNotNullParameter(r5, "listener");
        super(r2, r3, r4, r5, r6, r7);
        getBinding().b.setOnClickListener(new d(this));
    }

    public static /* synthetic */ void H3(e r0, View r1) {
        J3(r0, r1);
    }

    private static final void J3(e r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.K3();
        RoomTrack r3 = RoomTrack.INSTANCE;
        o r0 = r1.getCurrentTab();
        if (r0 == null) goto L5;
        String r4 = r0.a();
    L7:
        if (r1.getFullScreenMode() == false) goto L9;
        String r5 = "1";
    L10:
        r3.fullScreenClick(r4, r5);
        return;
    L9:
        r5 = "0";
        goto L10
    L5:
        r4 = null;
        goto L7
    }

    private final void K3() {
        if (getCallback().ZL() == false) goto L7;
        getCallback().y1();
        return;
    L7:
        if (getTranslucent() == false) goto L19;
        AdaptiveSlidingTabLayout r0 = getBinding().c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.panelTabs");
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L18;
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        if (getTranslucent() == true) goto L13;
    L15:
        int r3 = 0;
    L16:
        ((ViewGroup.MarginLayoutParams) r2).topMargin = r3;
        r0.setLayoutParams(r2);
        goto L19
    L13:
        if (getFullScreenMode() == true) goto L15;
        r3 = getStatusBarHeightWithDefault();
        goto L16
    L18:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L19:
        ViewGroup.LayoutParams r4 = getLayoutParams();
        if (r4 == null) goto L34;
        if (getTranslucent() == true) goto L24;
    L26:
        int r5 = getHalfScreenH();
    L27:
        r4.height = r5;
        setLayoutParams(r4);
        setFullScreenMode(!getFullScreenMode());
        YYImageView r6 = getBinding().b;
        if (getFullScreenMode() == false) goto L30;
        int r7 = R.drawable.icon_arrow_dow;
    L31:
        r6.setImageResource(r7);
        getCallback().Co(getFullScreenMode());
        return;
    L30:
        r7 = R.drawable.icon_arrow_top;
        goto L31
    L24:
        if (getFullScreenMode() == true) goto L26;
        r5 = -1;
        goto L27
    L34:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.ui.BaseWebActPanel
    public void B3() {
        RoomTrack r0 = RoomTrack.INSTANCE;
        o r1 = getCurrentTab();
        if (r1 == null) goto L5;
        String r2 = r1.a();
    L6:
        if (r2 != null) goto L8;
        r2 = "";
    L8:
        r0.halfWebClick(r2);
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.ui.BaseWebActPanel, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.ui.BaseWebActPanel
    public boolean z3(int r3, @Nullable KeyEvent r4) {
        if (r3 == 4) goto L5;
    L17:
        return false;
    L5:
        if (r4 != null) goto L7;
    L9:
        boolean r5 = false;
    L10:
        if (r5 == false) goto L17;
        if (getFullScreenMode() == false) goto L17;
        if (getCallback().ZL() == true) goto L17;
        K3();
        return true;
    L7:
        if (r4.getAction() != 1) goto L9;
        r5 = true;
        goto L10
    }
}
