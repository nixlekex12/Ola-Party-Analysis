package com.yy.hiyo.plugintools.common.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import com.yy.hiyo.plugintools.base.bomb.PLAYTYPE;
import com.yy.hiyo.plugintools.common.data.ToolPanelRulesBean;
import com.yy.hiyo.proto.RoomPluginType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ToolPanelRulesVH extends BaseItemBinder.ViewHolder<ToolPanelRulesBean> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final View b;

    @Nullable
    private final com.yy.hiyo.plugintools.common.callback.c c;
    private final YYTextView d;
    private final YYTextView f;

    @NotNull
    private final RecycleImageView g;

    @Nullable
    private final com.yy.hiyo.plugintools.bomb.d h;

    @NotNull
    private final kotlin.j i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.common.ui.ToolPanelRulesVH$a$a, reason: collision with other inner class name */
        public static final class C2234a extends BaseItemBinder<ToolPanelRulesBean, ToolPanelRulesVH> {
            final /* synthetic */ com.yy.hiyo.plugintools.common.callback.c b;

            C2234a(com.yy.hiyo.plugintools.common.callback.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected ToolPanelRulesVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_vh_tool_panel_rules, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new ToolPanelRulesVH(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ BaseItemBinder b(a r0, com.yy.hiyo.plugintools.common.callback.c r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            return r0.a(r1);
        }

        @NotNull
        public final BaseItemBinder<ToolPanelRulesBean, ToolPanelRulesVH> a(@Nullable com.yy.hiyo.plugintools.common.callback.c r2) {
            return new C2234a(r2);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RoomPluginType.values().length];
            r0[RoomPluginType.RPT_THROWTHUNDER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[RoomPluginType.RPT_TRUTHORDARE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[RoomPluginType.RPT_KAIKOUZHONG.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    static {
        j = new a(null);
    }

    public ToolPanelRulesVH(@NotNull View r2, @Nullable com.yy.hiyo.plugintools.common.callback.c r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = r2;
        this.c = r3;
        this.d = (YYTextView) r2.findViewById(R.id.rulesTitle);
        this.f = (YYTextView) r2.findViewById(R.id.rulesContent);
        View r4 = r2.findViewById(R.id.rulesImg);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.rulesImg)");
        this.g = (RecycleImageView) r4;
        BombModuleData r5 = null;
        if (r3 == null) goto L5;
        com.yy.hiyo.channel.service.a r6 = r3.ee();
    L7:
        if ((r6 instanceof com.yy.hiyo.plugintools.bomb.d) == false) goto L9;
        com.yy.hiyo.plugintools.bomb.d r7 = (com.yy.hiyo.plugintools.bomb.d) r6;
    L10:
        this.h = r7;
        this.i = kotlin.k.b(new ToolPanelRulesVH$binder$2(this));
        com.yy.base.event.kvo.helper.a r0 = s();
        if (r7 == null) goto L13;
        r5 = r7.Zh();
    L13:
        r0.d(r5);
        return;
    L9:
        r7 = null;
        goto L10
    L5:
        r6 = null;
        goto L7
    }

    private final com.yy.base.event.kvo.helper.a s() {
        return (com.yy.base.event.kvo.helper.a) this.i.getValue();
    }

    private final void u(RoomPluginType r4) {
        if (r4 != null) goto L4;
        int r5 = -1;
    L5:
        boolean r0 = true;
        if (r5 != 1) goto L8;
        this.d.setText(x0.k(R.string.throw_thunder_dialog_rule_title));
        YYTextView r6 = this.f;
        int r1 = R.string.throw_thunder_dialog_rule_content;
    L26:
        r6.setText(x0.k(r1));
        return;
    L8:
        if (r5 != 2) goto L10;
        this.d.setText(x0.k(R.string.tips_bud_redhead_rule_title));
        r6 = this.f;
        r1 = R.string.tips_bud_redhead_rules_content;
        goto L26
    L10:
        if (r5 != 3) goto L28;
        com.yy.hiyo.plugintools.bomb.d r7 = this.h;
        if (r7 == null) goto L19;
        BombModuleData r8 = r7.Zh();
        if (r8 == null) goto L19;
        if (r8.getType() != PLAYTYPE.WORD.getValue()) goto L19;
    L20:
        YYTextView r9 = this.d;
        if (r0 == false) goto L23;
        r9.setText(x0.k(R.string.tips_bomb_text_rule_title));
        r6 = this.f;
        r1 = R.string.tips_bomb_text_rule_content;
        goto L26
    L23:
        r9.setText(x0.k(R.string.tips_bomb_num_rule_title));
        r6 = this.f;
        r1 = R.string.tips_bomb_num_rule_content;
    L19:
        r0 = false;
        goto L20
    L28:
        return;
    L4:
        r5 = b.a[r4.ordinal()];
        goto L5
    }

    @KvoMethodAnnotation(name = "kvo_bg_res", sourceClass = ToolPanelRulesBean.class)
    public final void onBudBgChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        com.yy.hiyo.dyres.inner.d r4 = (com.yy.hiyo.dyres.inner.d) r3.o();
        if (r4 == null) goto L6;
        DyResLoader.a.f(this.g, r4);
        return;
    }

    @KvoMethodAnnotation(name = "key_bomb_play_type", sourceClass = BombModuleData.class)
    public final void onPlayTypeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        ToolPanelRulesBean r3 = getData();
        if (r3 == null) goto L5;
        RoomPluginType r4 = r3.getType();
    L6:
        RoomPluginType r0 = RoomPluginType.RPT_KAIKOUZHONG;
        if (r4 != r0) goto L10;
        u(r0);
        return;
    L10:
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(ToolPanelRulesBean r1) {
        t(r1);
    }

    public void t(@NotNull ToolPanelRulesBean r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        u(r4.getType());
        if (r4.getShowImage() == true) goto L5;
        this.g.setVisibility(8);
    L6:
        s().d(r4);
        return;
    L5:
        this.g.setVisibility(0);
        DyResLoader.a.f(this.g, r4.getResource());
        goto L6
    }
}
