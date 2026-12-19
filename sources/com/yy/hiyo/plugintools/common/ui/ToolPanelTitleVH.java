package com.yy.hiyo.plugintools.common.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.plugintools.base.common.ToolSeatData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ToolPanelTitleVH extends BaseItemBinder.ViewHolder<com.yy.hiyo.plugintools.common.data.f> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.plugintools.common.callback.c b;
    private final YYImageView c;
    private final YYTextView d;

    @NotNull
    private final kotlin.j f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.common.ui.ToolPanelTitleVH$a$a, reason: collision with other inner class name */
        public static final class C2239a extends BaseItemBinder<com.yy.hiyo.plugintools.common.data.f, ToolPanelTitleVH> {
            final /* synthetic */ com.yy.hiyo.plugintools.common.callback.c b;

            C2239a(com.yy.hiyo.plugintools.common.callback.c r1) {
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
            protected ToolPanelTitleVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_vh_tool_panel_title, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new ToolPanelTitleVH(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.plugintools.common.data.f, ToolPanelTitleVH> a(@NotNull com.yy.hiyo.plugintools.common.callback.c r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2239a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public ToolPanelTitleVH(@NotNull View r2, @NotNull com.yy.hiyo.plugintools.common.callback.c r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.b = r3;
        YYImageView r4 = (YYImageView) r2.findViewById(R.id.selectResult);
        this.c = r4;
        YYTextView r5 = (YYTextView) r2.findViewById(R.id.selectAllTv);
        this.d = r5;
        this.f = kotlin.k.b(new ToolPanelTitleVH$binder$2(this));
        r4.setOnClickListener(new j(this));
        r5.setOnClickListener(new k(this));
    }

    public static /* synthetic */ void s(ToolPanelTitleVH r0, View r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void t(ToolPanelTitleVH r0, View r1) {
        v(r0, r1);
    }

    private static final void u(ToolPanelTitleVH r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.I1();
    }

    private static final void v(ToolPanelTitleVH r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.I1();
    }

    private final com.yy.base.event.kvo.helper.a w() {
        return (com.yy.base.event.kvo.helper.a) this.f.getValue();
    }

    @KvoMethodAnnotation(name = "key_select_all", sourceClass = ToolSeatData.class)
    public final void onSelectAll(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L6;
        this.c.setSelected(r3.booleanValue());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.plugintools.common.data.f r1) {
        x(r1);
    }

    public void x(@NotNull com.yy.hiyo.plugintools.common.data.f r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        w().a();
        w().d(this.b.gd());
    }
}
