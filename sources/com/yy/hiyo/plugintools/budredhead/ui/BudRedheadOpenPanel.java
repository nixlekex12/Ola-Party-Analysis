package com.yy.hiyo.plugintools.budredhead.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.plugintools.common.data.ToolPanelRulesBean;
import com.yy.hiyo.plugintools.common.ui.ToolPanelRulesVH;
import com.yy.hiyo.plugintools.common.ui.ToolPanelSeatsVH;
import com.yy.hiyo.plugintools.common.ui.ToolPanelTitleVH;
import com.yy.hiyo.plugintools.common.ui.ToolsPanelSelectTypeVH;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BudRedheadOpenPanel extends YYConstraintLayout {

    @NotNull
    public static final a m = null;

    @NotNull
    private final Context d;

    @NotNull
    private final com.yy.hiyo.plugintools.common.callback.c f;

    @NotNull
    private final com.yy.hiyo.plugintools.databinding.f g;

    @NotNull
    private final List<Object> h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @Nullable
    private AbsChannelWindow k;

    @NotNull
    private final com.yy.hiyo.plugintools.common.ui.b l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ BudRedheadOpenPanel a;

        b(BudRedheadOpenPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
            super.N8(r1, r2);
            this.a.getCallback().g();
        }
    }

    static {
        m = new a(null);
    }

    public BudRedheadOpenPanel(@NotNull Context r4, @NotNull com.yy.hiyo.plugintools.common.callback.c r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r4;
        this.f = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.plugintools.databinding.f r7 = com.yy.hiyo.plugintools.databinding.f.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…eadPanelBinding::inflate)");
        this.g = r7;
        this.h = new ArrayList();
        this.i = kotlin.k.b(new BudRedheadOpenPanel$mPanel$2(this));
        this.j = kotlin.k.b(new BudRedheadOpenPanel$mAdapter$2(this));
        this.l = new com.yy.hiyo.plugintools.common.ui.b();
        t3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.plugintools.databinding.f.c(r8, this, true);
        goto L7
    }

    private final me.drakeet.multitype.f getMAdapter() {
        return (me.drakeet.multitype.f) this.j.getValue();
    }

    private final com.yy.framework.core.ui.l getMPanel() {
        return (com.yy.framework.core.ui.l) this.i.getValue();
    }

    public static /* synthetic */ void r3(BudRedheadOpenPanel r0, View r1) {
        u3(r0, r1);
    }

    public static final /* synthetic */ List s3(BudRedheadOpenPanel r0) {
        return r0.h;
    }

    private final void t3() {
        getMAdapter().w(com.yy.hiyo.plugintools.common.data.f.class, ToolPanelTitleVH.g.a(this.f));
        getMAdapter().w(ToolPanelRulesBean.class, ToolPanelRulesVH.a.b(ToolPanelRulesVH.j, null, 1, null));
        getMAdapter().w(com.yy.hiyo.plugintools.common.data.a.class, ToolPanelSeatsVH.h.a(this.f));
        getMAdapter().w(com.yy.hiyo.plugintools.common.data.c.class, ToolsPanelSelectTypeVH.j.a(this.f));
        this.g.f.setAdapter(getMAdapter());
        LinearLayoutManager r0 = new LinearLayoutManager(this.d);
        this.g.f.setLayoutManager(r0);
        this.g.f.addItemDecoration(this.l);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, (int) (((double) a1.f().m()) * this.f.Q()));
        this.g.b.setOnClickListener(new com.yy.hiyo.plugintools.budredhead.ui.a(this));
        getMPanel().setListener(new b(this));
        r1.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r1);
    }

    private static final void u3(BudRedheadOpenPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.A();
    }

    public final void a0(@Nullable AbsChannelWindow r3) {
        this.k = r3;
        if (r3 == null) goto L8;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L9;
        r4.xc(getMPanel(), true);
        return;
    L9:
        return;
    }

    @NotNull
    public final com.yy.hiyo.plugintools.common.callback.c getCallback() {
        return this.f;
    }

    @NotNull
    public final Context getMContext() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v3();
    }

    public final void setClickEnable(boolean r2) {
        this.g.c.setEnabled(r2);
        if (r2 == false) goto L5;
        this.g.c.setTextColor(com.yy.base.utils.i.e("#FF000000"));
        YYTextView r3 = this.g.c;
        int r0 = R.drawable.bg_ffef16_corner_5;
    L6:
        r3.setBackgroundResource(r0);
        return;
    L5:
        this.g.c.setTextColor(com.yy.base.utils.i.e("#4D000000"));
        r3 = this.g.c;
        r0 = R.drawable.bg_gray_corner_5;
        goto L6
    }

    public final void v3() {
        AbsChannelWindow r0 = this.k;
        if (r0 == null) goto L8;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(getMPanel(), true);
        return;
    L9:
        return;
    }

    public final void w3(@NotNull List<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "listOf");
        this.h.clear();
        this.h.addAll(r2);
        this.l.b(r2.size());
        getMAdapter().notifyDataSetChanged();
    }
}
