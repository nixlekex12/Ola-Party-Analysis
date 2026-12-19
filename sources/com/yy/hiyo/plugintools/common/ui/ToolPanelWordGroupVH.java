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
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.hitbymouth.WordItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ToolPanelWordGroupVH extends BaseItemBinder.ViewHolder<WordItem> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.plugintools.common.callback.c b;
    private final YYImageView c;
    private final YYTextView d;

    @Nullable
    private final com.yy.hiyo.plugintools.bomb.d f;

    @NotNull
    private final kotlin.j g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.common.ui.ToolPanelWordGroupVH$a$a, reason: collision with other inner class name */
        public static final class C2240a extends BaseItemBinder<WordItem, ToolPanelWordGroupVH> {
            final /* synthetic */ com.yy.hiyo.plugintools.common.callback.c b;

            C2240a(com.yy.hiyo.plugintools.common.callback.c r1) {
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
            protected ToolPanelWordGroupVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_vh_tool_panel_word_group, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new ToolPanelWordGroupVH(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<WordItem, ToolPanelWordGroupVH> a(@NotNull com.yy.hiyo.plugintools.common.callback.c r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2240a(r2);
        }
    }

    static {
        h = new a(null);
    }

    public ToolPanelWordGroupVH(@NotNull View r2, @NotNull com.yy.hiyo.plugintools.common.callback.c r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.b = r3;
        this.c = (YYImageView) r2.findViewById(R.id.selectResult);
        this.d = (YYTextView) r2.findViewById(R.id.wordTypeTv);
        com.yy.hiyo.channel.service.a r4 = r3.ee();
        if ((r4 instanceof com.yy.hiyo.plugintools.bomb.d) == false) goto L5;
        com.yy.hiyo.plugintools.bomb.d r5 = (com.yy.hiyo.plugintools.bomb.d) r4;
    L6:
        this.f = r5;
        this.g = kotlin.k.b(new ToolPanelWordGroupVH$binder$2(this));
        r2.setOnClickListener(new l(this));
        return;
    L5:
        r5 = null;
        goto L6
    }

    public static /* synthetic */ void s(ToolPanelWordGroupVH r0, View r1) {
        t(r0, r1);
    }

    private static final void t(ToolPanelWordGroupVH r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.plugintools.bomb.d r2 = r0.f;
        if (r2 == null) goto L5;
        BombModuleData r3 = r2.Zh();
    L6:
        if (r3 == null) goto L9;
        r3.setTempSelectWord(r0.getData());
    L9:
        com.yy.hiyo.plugintools.bomb.c.a.q();
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final com.yy.base.event.kvo.helper.a u() {
        return (com.yy.base.event.kvo.helper.a) this.g.getValue();
    }

    @KvoMethodAnnotation(name = "key_temp_select_word_group", sourceClass = BombModuleData.class)
    public final void onSelectAll(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        YYImageView r5 = this.c;
        com.yy.hiyo.plugintools.bomb.d r0 = this.f;
        String r1 = null;
        if (r0 == null) goto L9;
        BombModuleData r2 = r0.Zh();
        if (r2 == null) goto L9;
        WordItem r3 = r2.getTempSelectWord();
        if (r3 == null) goto L9;
        String r6 = r3.key;
    L10:
        WordItem r7 = getData();
        if (r7 == null) goto L13;
        r1 = r7.key;
    L13:
        r5.setSelected(Intrinsics.c(r6, r1));
        return;
    L9:
        r6 = null;
        goto L10
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(WordItem r1) {
        v(r1);
    }

    public void v(@NotNull WordItem r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        u().a();
        com.yy.base.event.kvo.helper.a r0 = u();
        com.yy.hiyo.plugintools.bomb.d r1 = this.f;
        if (r1 == null) goto L5;
        BombModuleData r2 = r1.Zh();
    L6:
        r0.d(r2);
        this.d.setText(r3.text);
        return;
    L5:
        r2 = null;
        goto L6
    }
}
