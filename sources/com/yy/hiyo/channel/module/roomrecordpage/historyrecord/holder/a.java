package com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.module.roomrecordpage.historyrecord.bean.a> {

    @NotNull
    public static final C1527a c = null;

    @NotNull
    private final YYTextView b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.a$a, reason: collision with other inner class name */
    public static final class C1527a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.a$a$a, reason: collision with other inner class name */
        public static final class C1528a extends BaseItemBinder<com.yy.hiyo.channel.module.roomrecordpage.historyrecord.bean.a, a> {
            C1528a() {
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
            protected a q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = k(r3, r4, R.layout.layout_voice_room_history_date_item_channel);
                Intrinsics.checkNotNullExpressionValue(r5, "createItemView(\n        …                        )");
                return new a(r5);
            }
        }

        private C1527a() {
        }

        public /* synthetic */ C1527a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.roomrecordpage.historyrecord.bean.a, a> a() {
            return new C1528a();
        }
    }

    static {
        c = new C1527a(null);
    }

    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        View r3 = r2.findViewById(R.id.tv_date);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tv_date)");
        this.b = (YYTextView) r3;
    }

    public void s(@NotNull com.yy.hiyo.channel.module.roomrecordpage.historyrecord.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.b.setText(r2.a());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.module.roomrecordpage.historyrecord.bean.a r1) {
        s(r1);
    }
}
