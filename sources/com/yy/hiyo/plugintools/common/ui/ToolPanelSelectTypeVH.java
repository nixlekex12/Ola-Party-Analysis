package com.yy.hiyo.plugintools.common.ui;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import com.yy.hiyo.plugintools.base.bomb.PLAYTYPE;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ToolPanelSelectTypeVH extends BaseItemBinder.ViewHolder<com.yy.hiyo.plugintools.common.data.d> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final View b;

    @NotNull
    private final com.yy.hiyo.plugintools.common.callback.c c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @Nullable
    private final com.yy.hiyo.plugintools.bomb.d g;

    @NotNull
    private final kotlin.j h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.common.ui.ToolPanelSelectTypeVH$a$a, reason: collision with other inner class name */
        public static final class C2238a extends BaseItemBinder<com.yy.hiyo.plugintools.common.data.d, ToolPanelSelectTypeVH> {
            final /* synthetic */ com.yy.hiyo.plugintools.common.callback.c b;

            C2238a(com.yy.hiyo.plugintools.common.callback.c r1) {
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
            protected ToolPanelSelectTypeVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_vh_tool_panel_select_type, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new ToolPanelSelectTypeVH(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.plugintools.common.data.d, ToolPanelSelectTypeVH> a(@NotNull com.yy.hiyo.plugintools.common.callback.c r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2238a(r2);
        }
    }

    static {
        i = new a(null);
    }

    public ToolPanelSelectTypeVH(@NotNull View r4, @NotNull com.yy.hiyo.plugintools.common.callback.c r5) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.b = r4;
        this.c = r5;
        View r0 = r4.findViewById(R.id.numTv);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.numTv)");
        YYTextView r1 = (YYTextView) r0;
        this.d = r1;
        View r6 = r4.findViewById(R.id.wordTv);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.wordTv)");
        YYTextView r7 = (YYTextView) r6;
        this.f = r7;
        com.yy.hiyo.channel.service.a r8 = r5.ee();
        BombModuleData r2 = null;
        if ((r8 instanceof com.yy.hiyo.plugintools.bomb.d) == false) goto L5;
        com.yy.hiyo.plugintools.bomb.d r9 = (com.yy.hiyo.plugintools.bomb.d) r8;
    L6:
        this.g = r9;
        this.h = kotlin.k.b(new ToolPanelSelectTypeVH$binder$2(this));
        r1.setOnClickListener(new h(this));
        r7.setOnClickListener(new i(this));
        com.yy.base.event.kvo.helper.a r10 = w();
        if (r9 == null) goto L9;
        r2 = r9.Zh();
    L9:
        r10.d(r2);
        return;
    L5:
        r9 = null;
        goto L6
    }

    public static /* synthetic */ void s(ToolPanelSelectTypeVH r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void t(ToolPanelSelectTypeVH r0, View r1) {
        u(r0, r1);
    }

    private static final void u(ToolPanelSelectTypeVH r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.x(PLAYTYPE.NUM);
    }

    private static final void v(ToolPanelSelectTypeVH r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.x(PLAYTYPE.WORD);
    }

    private final com.yy.base.event.kvo.helper.a w() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final void x(PLAYTYPE r3) {
        com.yy.hiyo.plugintools.bomb.d r0 = this.g;
        if (r0 == null) goto L5;
        BombModuleData r1 = r0.Zh();
    L6:
        if (r1 == null) goto L10;
        r1.setType(r3.getValue());
    L10:
        if (r3 != PLAYTYPE.NUM) goto L12;
        com.yy.hiyo.plugintools.bomb.c.a.g();
        return;
    L12:
        com.yy.hiyo.plugintools.bomb.c.a.w();
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void z() {
        com.yy.hiyo.plugintools.bomb.d r0 = this.g;
        if (r0 == null) goto L9;
        BombModuleData r1 = r0.Zh();
        if (r1 == null) goto L9;
        if (r1.getType() != PLAYTYPE.WORD.getValue()) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L19;
        Drawable r3 = this.d.getBackground();
        if (r3 == null) goto L15;
        r3.setLevel(0);
    L15:
        Drawable r4 = this.f.getBackground();
        if (r4 == null) goto L29;
        r4.setLevel(1);
        return;
    L29:
        return;
    L19:
        Drawable r5 = this.d.getBackground();
        if (r5 == null) goto L23;
        r5.setLevel(1);
    L23:
        Drawable r6 = this.f.getBackground();
        if (r6 == null) goto L30;
        r6.setLevel(0);
        return;
    L30:
        return;
    L9:
        r2 = false;
        goto L10
    }

    @KvoMethodAnnotation(name = "key_bomb_play_type", sourceClass = BombModuleData.class)
    public final void onPlayTypeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        z();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.plugintools.common.data.d r1) {
        y(r1);
    }

    public void y(@NotNull com.yy.hiyo.plugintools.common.data.d r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        z();
    }
}
