package com.yy.hiyo.plugintools.calculator.ui;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.plugintools.calculator.callback.CalculatorType;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.room.api.calculator.SpinGame;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class CalculatorSelectPanel extends YYConstraintLayout implements com.yy.hiyo.plugintools.calculator.callback.d {

    @NotNull
    public static final b p = null;

    @NotNull
    private final com.yy.hiyo.plugintools.calculator.callback.a d;

    @NotNull
    private final String[] f;

    @NotNull
    private final String[] g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @Nullable
    private AbsChannelWindow j;

    @NotNull
    private final j k;

    @NotNull
    private com.yy.hiyo.plugintools.databinding.g l;

    @NotNull
    private final j m;
    private boolean n;
    private int o;

    public static final class a extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ CalculatorSelectPanel a;

        a(CalculatorSelectPanel r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            super.onPageSelected(r2);
            if (r2 != CalculatorSelectPanel.t3(this.a)) goto L5;
            return;
        L5:
            CalculatorSelectPanel.v3(this.a, r2);
            CalculatorSelectPanel.u3(this.a);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        p = new b(null);
    }

    public CalculatorSelectPanel(@NotNull final Context r5, @NotNull com.yy.hiyo.plugintools.calculator.callback.a r6) {
        Intrinsics.checkNotNullParameter(r5, "mContext");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super(r5);
        this.d = r6;
        this.f = new String[]{x0.k(R.string.tips_calculator_title), x0.k(R.string.tips_float_game)};
        this.g = new String[]{x0.k(R.string.tips_calculator_title)};
        this.h = k.b(new CalculatorSelectPanel$giftCalculatorItemView$2(this));
        this.i = k.b(new CalculatorSelectPanel$floatGameItemView$2(this));
        this.k = k.b(new CalculatorSelectPanel$mPanel$2(r5));
        com.yy.hiyo.plugintools.databinding.g r7 = com.yy.hiyo.plugintools.databinding.g.c(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(r7, "inflate(LayoutInflater.from(context), this, true)");
        this.l = r7;
        this.m = k.b(new CalculatorSelectPanel$tabsAdapter$2(this));
        this.l.g.setAdapter(getTabsAdapter());
        this.l.g.f(false);
        com.yy.hiyo.plugintools.databinding.g r8 = this.l;
        r8.d.setViewPager(r8.g);
        this.l.g.addOnPageChangeListener(new a(this));
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, w0.d(384));
        r9.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r9);
        this.l.c.setOnClickListener(new com.yy.hiyo.plugintools.calculator.ui.a(this));
    }

    private final FloatGameItemView getFloatGameItemView() {
        return (FloatGameItemView) this.i.getValue();
    }

    private final f getGiftCalculatorItemView() {
        return (f) this.h.getValue();
    }

    private final l getMPanel() {
        return (l) this.k.getValue();
    }

    private final g getTabsAdapter() {
        return (g) this.m.getValue();
    }

    public static /* synthetic */ void r3(CalculatorSelectPanel r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(CalculatorSelectPanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        KeyEvent.Callback r3 = r1.K2(r1.l.d.getCurrentTab());
        if ((r3 instanceof com.yy.hiyo.plugintools.calculator.callback.c) == false) goto L5;
        com.yy.hiyo.plugintools.calculator.callback.c r4 = (com.yy.hiyo.plugintools.calculator.callback.c) r3;
    L6:
        if (r4 == null) goto L9;
        CalculatorType r5 = r4.getViewType();
        if (r5 == null) goto L9;
    L10:
        r1.d.Pb(r5);
        return;
    L9:
        r5 = CalculatorType.CHARM_TYPE;
        goto L10
    L5:
        r4 = null;
        goto L6
    }

    public static final /* synthetic */ int t3(CalculatorSelectPanel r0) {
        return r0.o;
    }

    public static final /* synthetic */ void u3(CalculatorSelectPanel r0) {
        r0.z();
    }

    public static final /* synthetic */ void v3(CalculatorSelectPanel r0, int r1) {
        r0.o = r1;
    }

    private final void z() {
        int r0 = this.o;
        if (r0 != 0) goto L6;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.c1();
        return;
    L6:
        if (r0 != 1) goto L10;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.M1();
        return;
    }

    @Override // com.yy.hiyo.plugintools.calculator.callback.d
    @NotNull
    public View K2(int r1) {
        if (r1 != 0) goto L5;
        return getGiftCalculatorItemView();
    L5:
        return getFloatGameItemView();
    }

    public final void a0(@Nullable AbsChannelWindow r3) {
        this.j = r3;
        if (r3 == null) goto L7;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L7;
        r4.xc(getMPanel(), true);
    L7:
        g r5 = getTabsAdapter();
        if (this.n == false) goto L10;
        String[] r0 = this.f;
    L11:
        r5.b(r0);
        this.l.d.r();
        z();
        return;
    L10:
        r0 = this.g;
        goto L11
    }

    @NotNull
    public final com.yy.hiyo.plugintools.calculator.callback.a getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void w3() {
        AbsChannelWindow r0 = this.j;
        if (r0 == null) goto L8;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(getMPanel(), true);
        return;
    L9:
        return;
    }

    public final void y3(@NotNull String r2, @NotNull List<SpinGame> r3) {
        Intrinsics.checkNotNullParameter(r2, "jumpUrl");
        Intrinsics.checkNotNullParameter(r3, "gameList");
        if (r3.isEmpty() == false) goto L7;
        if (this.n == false) goto L7;
    L10:
        this.n = !r3.isEmpty();
    L12:
        if (this.n == false) goto L14;
        getFloatGameItemView().e(r2, r3);
    L14:
        g r4 = getTabsAdapter();
        if (this.n == false) goto L17;
        String[] r5 = this.f;
    L18:
        r4.b(r5);
        this.l.d.r();
        return;
    L17:
        r5 = this.g;
    L7:
        if ((!r3.isEmpty()) == false) goto L12;
        if (this.n == true) goto L12;
        goto L10
    }
}
