package com.yy.im.chatim.ui;

import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.yy.appbase.ui.panel.IPanelView;
import com.yy.base.utils.a0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.im.chatim.IMContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MsgWindow extends DefaultWindow implements IPanelView {

    @NotNull
    private IMContext a;

    @Nullable
    private MotionEvent b;

    @Nullable
    private f c;

    @Nullable
    private Function0<Unit> d;

    @Nullable
    private com.yy.appbase.ui.panel.b f;

    @NotNull
    private final IPanelView.Type g;

    public MsgWindow(@NotNull IMContext r3, @Nullable g0 r4) {
        Intrinsics.checkNotNullParameter(r3, "mImContext");
        super(r3.getContext(), r4, "MessagePage");
        this.a = r3;
        setWindowType(100);
        uc();
        this.g = IPanelView.Type.IM;
    }

    private final void uc() {
        if (this.c != null) goto L6;
        this.a.l0(this);
        this.c = new f(this.a);
        getBaseLayer().addView(this.c);
        return;
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    public boolean Y6() {
        if (this.a.y().vf() == false) goto L6;
        return true;
    L6:
        if (this.a.y().kf() == false) goto L10;
        a0.b(getContext(), this);
        return true;
    L10:
        if (this.a.v().Cf() == false) goto L12;
        return true;
    L12:
        this.a.u().G0();
        return false;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        this.b = r3;
    L10:
        return super.dispatchTouchEvent(r3);
    L5:
        if (r3.getAction() != 0) goto L7;
        r0 = true;
        goto L7
    }

    @Nullable
    public com.yy.appbase.ui.panel.b getController() {
        return this.f;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        f r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.findViewById(R.id.im_title_layout);
    }

    @Nullable
    public final Function0<Unit> getOnDetach() {
        return this.d;
    }

    @Nullable
    public final MotionEvent getTouchEvent() {
        return this.b;
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    @NotNull
    public IPanelView.Type getType() {
        return this.g;
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    public void onDetach() {
        this.a.onDestroy();
        Function0<Unit> r0 = this.d;
        if (r0 == null) goto L6;
        r0.invoke();
        return;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    public void onHide() {
        this.a.E0(Lifecycle.Event.ON_STOP);
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    public void onShow() {
        this.a.E0(Lifecycle.Event.ON_RESUME);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        setSoftInputMode(16);
    }

    public void setController(@Nullable com.yy.appbase.ui.panel.b r1) {
        this.f = r1;
    }

    public final void setOnDetach(@Nullable Function0<Unit> r1) {
        this.d = r1;
    }

    public final void wc(@NotNull IMContext r2) {
        Intrinsics.checkNotNullParameter(r2, "imContext");
        this.a = r2;
        if (this.c == null) goto L5;
        getBaseLayer().removeView(this.c);
        this.c = null;
    L5:
        uc();
    }
}
