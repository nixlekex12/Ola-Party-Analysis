package com.yy.hiyo.plugintools.common.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.plugintools.base.budredhead.BudRedheadModuleData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ToolsPanelSelectTypeVH extends BaseItemBinder.ViewHolder<com.yy.hiyo.plugintools.common.data.c> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final View b;

    @NotNull
    private final com.yy.hiyo.plugintools.common.callback.c c;
    private final YYTextView d;
    private final YYTextView f;
    private final YYTextView g;

    @NotNull
    private final kotlin.j h;
    private boolean i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.common.ui.ToolsPanelSelectTypeVH$a$a, reason: collision with other inner class name */
        public static final class C2241a extends BaseItemBinder<com.yy.hiyo.plugintools.common.data.c, ToolsPanelSelectTypeVH> {
            final /* synthetic */ com.yy.hiyo.plugintools.common.callback.c b;

            C2241a(com.yy.hiyo.plugintools.common.callback.c r1) {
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
            protected ToolsPanelSelectTypeVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_vh_new_select_type, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new ToolsPanelSelectTypeVH(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.plugintools.common.data.c, ToolsPanelSelectTypeVH> a(@NotNull com.yy.hiyo.plugintools.common.callback.c r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2241a(r2);
        }
    }

    static {
        j = new a(null);
    }

    public ToolsPanelSelectTypeVH(@NotNull View r8, @NotNull com.yy.hiyo.plugintools.common.callback.c r9) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        Intrinsics.checkNotNullParameter(r9, "callback");
        super(r8);
        this.b = r8;
        this.c = r9;
        YYTextView r0 = (YYTextView) r8.findViewById(R.id.normalBtn);
        this.d = r0;
        YYTextView r10 = (YYTextView) r8.findViewById(R.id.cpBtn);
        this.f = r10;
        this.g = (YYTextView) r8.findViewById(R.id.newTv);
        this.h = kotlin.k.b(new ToolsPanelSelectTypeVH$binder$2(this));
        this.i = true;
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(r10, 0, new AnonymousClass2(this), 1, null);
    }

    public static final /* synthetic */ boolean s(ToolsPanelSelectTypeVH r0) {
        return r0.i;
    }

    public static final /* synthetic */ void t(ToolsPanelSelectTypeVH r0, boolean r1) {
        r0.i = r1;
    }

    private final com.yy.base.event.kvo.helper.a u() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    @KvoMethodAnnotation(name = "key_bud_redhead_cp_type", sourceClass = BudRedheadModuleData.class)
    public final void onSelectType(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        Boolean r6 = (Boolean) r5.o();
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.booleanValue() == true) goto L7;
        this.d.setTextColor(x0.b(R.color.color_ffef16));
        this.f.setTextColor(x0.b(R.color.white));
        this.d.setBackgroundResource(R.drawable.bg_seatup_selected);
        YYTextView r7 = this.f;
    L8:
        r7.setBackgroundResource(R.drawable.bg_seatup_unselect);
        return;
    L7:
        this.f.setTextColor(x0.b(R.color.color_ffef16));
        this.d.setTextColor(x0.b(R.color.white));
        this.f.setBackgroundResource(R.drawable.bg_seatup_selected);
        r7 = this.d;
        goto L8
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.plugintools.common.data.c r1) {
        w(r1);
    }

    @NotNull
    public final com.yy.hiyo.plugintools.common.callback.c v() {
        return this.c;
    }

    public void w(@NotNull com.yy.hiyo.plugintools.common.data.c r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        u().a();
        u().d(this.c.tb());
        boolean r4 = com.yy.appbase.account.a.a().getBoolean("key_new_tag", true);
        this.i = r4;
        if (r4 == false) goto L5;
        YYTextView r5 = this.g;
        Intrinsics.checkNotNullExpressionValue(r5, "newTv");
        com.yy.weight.extensions.k.Y(r5);
        return;
    L5:
        YYTextView r6 = this.g;
        Intrinsics.checkNotNullExpressionValue(r6, "newTv");
        com.yy.weight.extensions.k.E(r6);
    }
}
