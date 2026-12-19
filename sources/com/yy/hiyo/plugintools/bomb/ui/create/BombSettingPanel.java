package com.yy.hiyo.plugintools.bomb.ui.create;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import com.yy.base.utils.i;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import com.yy.hiyo.plugintools.bomb.d;
import com.yy.hiyo.plugintools.common.data.ToolPanelRulesBean;
import com.yy.hiyo.plugintools.common.ui.ToolPanelRulesVH;
import com.yy.hiyo.plugintools.common.ui.ToolPanelSeatsVH;
import com.yy.hiyo.plugintools.common.ui.ToolPanelSelectBombVH;
import com.yy.hiyo.plugintools.common.ui.ToolPanelSelectTypeVH;
import com.yy.hiyo.plugintools.common.ui.ToolPanelTitleVH;
import com.yy.hiyo.plugintools.common.ui.ToolPanelWordGroupVH;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import me.drakeet.multitype.f;
import net.ihago.money.api.hitbymouth.WordConfig;
import net.ihago.money.api.hitbymouth.WordItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BombSettingPanel extends YYConstraintLayout {

    @NotNull
    public static final a o = null;

    @NotNull
    private final Context d;

    @NotNull
    private final com.yy.hiyo.plugintools.common.callback.c f;

    @Nullable
    private final d g;

    @NotNull
    private final com.yy.hiyo.plugintools.databinding.d h;

    @NotNull
    private final List<Object> i;

    @NotNull
    private final j j;

    @NotNull
    private final j k;

    @Nullable
    private AbsChannelWindow l;

    @NotNull
    private final com.yy.hiyo.plugintools.common.ui.b m;

    @NotNull
    private final j n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends l.f {
        final /* synthetic */ BombSettingPanel a;

        b(BombSettingPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r1, boolean r2) {
            super.N8(r1, r2);
            this.a.getCallback().g();
        }
    }

    static {
        o = new a(null);
    }

    public BombSettingPanel(@NotNull Context r4, @NotNull com.yy.hiyo.plugintools.common.callback.c r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r4;
        this.f = r5;
        com.yy.hiyo.channel.service.a r6 = r5.ee();
        if ((r6 instanceof d) == false) goto L5;
        d r7 = (d) r6;
    L6:
        this.g = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L9
        com.yy.hiyo.plugintools.databinding.d r9 = com.yy.hiyo.plugintools.databinding.d.c(r1, this, true);     // Catch: Exception -> L9
    L11:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…ingPanelBinding::inflate)");
        this.h = r9;
        this.i = new ArrayList();
        this.j = k.b(new BombSettingPanel$mPanel$2(this));
        this.k = k.b(new BombSettingPanel$mAdapter$2(this));
        this.m = new com.yy.hiyo.plugintools.common.ui.b();
        this.n = k.b(BombSettingPanel$mWordPanelAdapter$2.INSTANCE);
        y3();
        return;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.plugintools.databinding.d.c(r10, this, true);
        goto L11
    L5:
        r7 = null;
        goto L6
    }

    private static final void B3(BombSettingPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.v3();
    }

    private static final void C3(BombSettingPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.w3();
    }

    private final f getMAdapter() {
        return (f) this.k.getValue();
    }

    private final l getMPanel() {
        return (l) this.j.getValue();
    }

    private final f getMWordPanelAdapter() {
        return (f) this.n.getValue();
    }

    public static /* synthetic */ void r3(BombSettingPanel r0, View r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void s3(BombSettingPanel r0, View r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void t3(BombSettingPanel r0, View r1) {
        z3(r0, r1);
    }

    public static final /* synthetic */ List u3(BombSettingPanel r0) {
        return r0.i;
    }

    private final void v3() {
        this.h.j.setVisibility(8);
    }

    private final void w3() {
        com.yy.hiyo.plugintools.bomb.c.a.v();
        d r0 = this.g;
        if (r0 == null) goto L7;
        BombModuleData r1 = r0.Zh();
        if (r1 == null) goto L7;
        WordItem r2 = r1.getTempSelectWord();
    L8:
        if (r2 == null) goto L11;
        this.g.Zh().setSelectWord(this.g.Zh().getTempSelectWord());
        v3();
        return;
    L11:
        return;
    L7:
        r2 = null;
        goto L8
    }

    private final void y3() {
        getMAdapter().w(com.yy.hiyo.plugintools.common.data.f.class, ToolPanelTitleVH.g.a(this.f));
        getMAdapter().w(ToolPanelRulesBean.class, ToolPanelRulesVH.j.a(this.f));
        getMAdapter().w(com.yy.hiyo.plugintools.common.data.a.class, ToolPanelSeatsVH.h.a(this.f));
        getMAdapter().w(com.yy.hiyo.plugintools.common.data.d.class, ToolPanelSelectTypeVH.i.a(this.f));
        getMAdapter().w(com.yy.hiyo.plugintools.common.data.b.class, ToolPanelSelectBombVH.o.a(this.f));
        this.h.i.setAdapter(getMAdapter());
        LinearLayoutManager r0 = new LinearLayoutManager(this.d);
        this.h.i.setLayoutManager(r0);
        this.h.i.addItemDecoration(this.m);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, (int) (((double) a1.f().m()) * this.f.Q()));
        this.h.d.setOnClickListener(new com.yy.hiyo.plugintools.bomb.ui.create.a(this));
        getMPanel().setListener(new b(this));
        r1.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r1);
        this.h.l.setOnClickListener(new com.yy.hiyo.plugintools.bomb.ui.create.b(this));
        getMWordPanelAdapter().w(WordItem.class, ToolPanelWordGroupVH.h.a(this.f));
        this.h.f.setOnClickListener(new c(this));
    }

    private static final void z3(BombSettingPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.A();
    }

    public final void D3() {
        AbsChannelWindow r0 = this.l;
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(getMPanel(), true);
    L7:
        v3();
    }

    public final void H3() {
        d r0 = this.g;
        List<WordItem> r1 = null;
        if (r0 == null) goto L5;
        BombModuleData r2 = r0.Zh();
    L6:
        if (r2 == null) goto L15;
        d r3 = this.g;
        if (r3 == null) goto L13;
        BombModuleData r4 = r3.Zh();
        if (r4 == null) goto L13;
        WordItem r5 = r4.getSelectWord();
    L14:
        r2.setTempSelectWord(r5);
    L13:
        r5 = null;
    L15:
        f r6 = getMWordPanelAdapter();
        d r7 = this.g;
        if (r7 == null) goto L22;
        BombModuleData r8 = r7.Zh();
        if (r8 == null) goto L22;
        WordConfig r9 = r8.getWordConfig();
        if (r9 == null) goto L22;
        r1 = r9.groups;
    L22:
        if (r1 != null) goto L24;
        r1 = r.m();
    L24:
        r6.y(r1);
        this.h.m.setAdapter(getMWordPanelAdapter());
        this.h.m.setLayoutManager(new LinearLayoutManager(this.d));
        this.h.j.setVisibility(0);
        return;
    L5:
        r2 = null;
        goto L6
    }

    public final void J3(@NotNull List<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "listOf");
        this.i.clear();
        this.i.addAll(r2);
        this.m.b(r2.size());
        getMAdapter().notifyDataSetChanged();
    }

    public final void a0(@Nullable AbsChannelWindow r3) {
        this.l = r3;
        v3();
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

    @Nullable
    public final d getService() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        D3();
    }

    public final void setClickEnable(boolean r2) {
        this.h.d.setEnabled(r2);
        if (r2 == false) goto L5;
        this.h.d.setTextColor(i.e("#FF000000"));
        YYTextView r3 = this.h.d;
        int r0 = R.drawable.bg_ffef16_corner_5;
    L6:
        r3.setBackgroundResource(r0);
        return;
    L5:
        this.h.d.setTextColor(i.e("#4D000000"));
        r3 = this.h.d;
        r0 = R.drawable.bg_gray_corner_5;
        goto L6
    }
}
