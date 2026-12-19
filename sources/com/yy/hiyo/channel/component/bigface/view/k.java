package com.yy.hiyo.channel.component.bigface.view;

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
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends BaseItemBinder.ViewHolder<com.yy.hiyo.bigface.base.data.bean.a> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final YYTextView b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bigface.view.k$a$a, reason: collision with other inner class name */
        public static final class C1258a extends BaseItemBinder<com.yy.hiyo.bigface.base.data.bean.a, k> {
            final /* synthetic */ com.yy.hiyo.channel.component.bigface.b b;

            C1258a(com.yy.hiyo.channel.component.bigface.b r1) {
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
            protected k q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_emoji_buy_more_item, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new k(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bigface.base.data.bean.a, k> a(@Nullable com.yy.hiyo.channel.component.bigface.b r2) {
            return new C1258a(r2);
        }
    }

    static {
        c = new a(null);
    }

    public k(@NotNull View r2, @Nullable final com.yy.hiyo.channel.component.bigface.b r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        View r4 = r2.findViewById(R.id.jumpTv);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.jumpTv)");
        YYTextView r5 = (YYTextView) r4;
        this.b = r5;
        r5.setOnClickListener(new j(r3));
    }

    public static /* synthetic */ void s(com.yy.hiyo.channel.component.bigface.b r0, View r1) {
        t(r0, r1);
    }

    private static final void t(com.yy.hiyo.channel.component.bigface.b r0, View r1) {
        if (r0 == null) goto L5;
        r0.I1();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.bigface.base.data.bean.a r1) {
        u(r1);
    }

    public void u(@NotNull com.yy.hiyo.bigface.base.data.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
    }
}
