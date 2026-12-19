package com.yy.hiyo.wallet.prop.common.pannel.ui.holder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends BaseItemBinder.ViewHolder<GiftItemInfo> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final RecycleImageView b;

    @NotNull
    private final YYTextView c;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.common.pannel.ui.holder.d$a$a, reason: collision with other inner class name */
        public static final class C2512a extends BaseItemBinder<GiftItemInfo, d> {
            final /* synthetic */ Context b;

            C2512a(Context r1) {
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
            protected d q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = View.inflate(this.b, R.layout.layout_gift_box_decs_item_vh, null);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(context, R.layou…t_box_decs_item_vh, null)");
                return new d(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<GiftItemInfo, d> a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2512a(r2);
        }
    }

    static {
        d = new a(null);
    }

    public d(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.giftIcon);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.giftIcon)");
        this.b = (RecycleImageView) r0;
        View r4 = r3.findViewById(R.id.priceTv);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.priceTv)");
        YYTextView r5 = (YYTextView) r4;
        this.c = r5;
        FontUtils.d(r5, FontUtils.b(FontUtils.FontType.HagoNumber));
    }

    public void s(@NotNull GiftItemInfo r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        this.c.setText(String.valueOf(com.yy.hiyo.wallet.base.revenue.gift.c.o(r8)));
        com.yy.base.imageloader.g.R(this.b, CommonExtensionsKt.C(r8.getStaticIcon(), 50, 50, false, 4, null), R.drawable.icon_gift_default);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(GiftItemInfo r1) {
        s(r1);
    }
}
