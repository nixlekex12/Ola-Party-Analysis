package com.yy.hiyo.plugintools.throwthunder.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.i;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.plugintools.common.data.ToolPanelRulesBean;
import com.yy.hiyo.plugintools.common.ui.ToolPanelRulesVH;
import com.yy.hiyo.plugintools.common.ui.ToolPanelSeatsVH;
import com.yy.hiyo.plugintools.common.ui.ToolPanelSelectSeatUpVH;
import com.yy.hiyo.plugintools.common.ui.ToolPanelTitleVH;
import com.yy.hiyo.plugintools.databinding.o;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ThrowThunderIntroPanel extends YYConstraintLayout {

    @NotNull
    public static final a l = null;

    @NotNull
    private final com.yy.hiyo.plugintools.common.callback.c d;

    @NotNull
    private final o f;

    @NotNull
    private final List<Object> g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @Nullable
    private AbsChannelWindow j;

    @NotNull
    private final com.yy.hiyo.plugintools.common.ui.b k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends l.f {
        final /* synthetic */ ThrowThunderIntroPanel a;

        b(ThrowThunderIntroPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r1, boolean r2) {
            super.N8(r1, r2);
            this.a.getCallback().g();
        }
    }

    static {
        l = new a(null);
    }

    public ThrowThunderIntroPanel(@NotNull final Context r5, @NotNull com.yy.hiyo.plugintools.common.callback.c r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super(r5);
        this.d = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        o r8 = o.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…troPanelBinding::inflate)");
        this.f = r8;
        this.g = new ArrayList();
        this.h = k.b(new ThrowThunderIntroPanel$mPanel$2(r5));
        this.i = k.b(new ThrowThunderIntroPanel$mAdapter$2(this));
        this.k = new com.yy.hiyo.plugintools.common.ui.b();
        t3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = o.c(r9, this, true);
        goto L7
    }

    private final f getMAdapter() {
        return (f) this.i.getValue();
    }

    private final l getMPanel() {
        return (l) this.h.getValue();
    }

    public static /* synthetic */ void r3(ThrowThunderIntroPanel r0, View r1) {
        u3(r0, r1);
    }

    public static final /* synthetic */ List s3(ThrowThunderIntroPanel r0) {
        return r0.g;
    }

    private final void t3() {
        getMAdapter().w(com.yy.hiyo.plugintools.common.data.f.class, ToolPanelTitleVH.g.a(this.d));
        getMAdapter().w(ToolPanelRulesBean.class, ToolPanelRulesVH.a.b(ToolPanelRulesVH.j, null, 1, null));
        getMAdapter().w(com.yy.hiyo.plugintools.common.data.e.class, ToolPanelSelectSeatUpVH.h.a(this.d));
        getMAdapter().w(com.yy.hiyo.plugintools.common.data.a.class, ToolPanelSeatsVH.h.a(this.d));
        this.f.f.setAdapter(getMAdapter());
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        this.f.f.setLayoutManager(r0);
        this.f.f.addItemDecoration(this.k);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, (int) (((double) a1.f().m()) * this.d.Q()));
        this.f.b.setOnClickListener(new com.yy.hiyo.plugintools.throwthunder.ui.b(this));
        getMPanel().setListener(new b(this));
        r1.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r1);
    }

    private static final void u3(ThrowThunderIntroPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.A();
    }

    @NotNull
    public final com.yy.hiyo.plugintools.common.callback.c getCallback() {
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
        this.f.c.setEnabled(r2);
        if (r2 == false) goto L5;
        this.f.c.setTextColor(i.e("#FF000000"));
        YYTextView r3 = this.f.c;
        int r0 = R.drawable.bg_ffef16_corner_5;
    L6:
        r3.setBackgroundResource(r0);
        return;
    L5:
        this.f.c.setTextColor(i.e("#4D000000"));
        r3 = this.f.c;
        r0 = R.drawable.bg_gray_corner_5;
        goto L6
    }

    public final void v3() {
        AbsChannelWindow r0 = this.j;
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(getMPanel(), true);
    L7:
        this.j = null;
    }

    public final void w3(@Nullable AbsChannelWindow r3, boolean r4) {
        this.j = r3;
        boolean r0 = true;
        if (r3 == null) goto L7;
        e0 r5 = r3.getPanelLayer();
        if (r5 == null) goto L7;
        r5.xc(getMPanel(), true);
    L7:
        if (r4 == false) goto L9;
    L12:
        setClickEnable(r0);
        return;
    L9:
        if (this.d.gd().getSelectSeatList().size() > 1) goto L12;
        r0 = false;
        goto L12
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void y3(@NotNull List<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "listOf");
        this.g.clear();
        this.g.addAll(r2);
        this.k.b(r2.size());
        getMAdapter().notifyDataSetChanged();
    }
}
