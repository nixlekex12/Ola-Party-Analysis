package com.yy.hiyo.ktvtool.level.popularity.demotion;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.channel.base.bean.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends BaseItemBinder.ViewHolder<p0> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final RecycleImageView b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.level.popularity.demotion.d$a$a, reason: collision with other inner class name */
        public static final class C1987a extends BaseItemBinder<p0, d> {
            C1987a() {
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                q((d) r1, (p0) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, p0 r2) {
                q((d) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            protected void q(@NotNull d r2, @NotNull p0 r3) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                Intrinsics.checkNotNullParameter(r3, "item");
                super.l(r2, r3);
            }

            @NotNull
            protected d r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.panel_ktv_demotion_item, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new d(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<p0, d> a() {
            return new C1987a();
        }
    }

    static {
        c = new a(null);
    }

    public d(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        View r3 = r2.findViewById(R.id.panel_ktv_demotion_item_iv);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.…nel_ktv_demotion_item_iv)");
        this.b = (RecycleImageView) r3;
    }

    public void s(@NotNull p0 r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        g.Q(this.b, r2.a());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(p0 r1) {
        s(r1);
    }
}
