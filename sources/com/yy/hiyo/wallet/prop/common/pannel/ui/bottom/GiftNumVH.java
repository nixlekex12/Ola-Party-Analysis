package com.yy.hiyo.wallet.prop.common.pannel.ui.bottom;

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
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class GiftNumVH extends BaseItemBinder.ViewHolder<GiftItemInfo.Number> {

    @NotNull
    public static final a g = null;

    @Nullable
    private final GiftPanelData b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.common.pannel.ui.bottom.GiftNumVH$a$a, reason: collision with other inner class name */
        public static final class C2511a extends BaseItemBinder<GiftItemInfo.Number, GiftNumVH> {
            final /* synthetic */ GiftPanelData b;

            C2511a(GiftPanelData r1) {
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
            protected GiftNumVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_vh_gift_num, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new GiftNumVH(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<GiftItemInfo.Number, GiftNumVH> a(@Nullable GiftPanelData r2) {
            return new C2511a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public GiftNumVH(@NotNull final View r2, @Nullable GiftPanelData r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = r3;
        this.c = k.b(new GiftNumVH$binder$2(this));
        this.d = k.b(new GiftNumVH$selectView$2(r2));
        this.f = k.b(new GiftNumVH$numTv$2(r2));
        r2.setOnClickListener(new com.yy.hiyo.wallet.prop.common.pannel.ui.bottom.a(this));
    }

    public static /* synthetic */ void s(GiftNumVH r0, View r1) {
        t(r0, r1);
    }

    private static final void t(GiftNumVH r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        GiftPanelData r2 = r0.b;
        if (r2 == null) goto L11;
        GiftItemInfo.Number r3 = r0.getData();
        if (r3 == null) goto L8;
        int r4 = r3.getNumber();
    L9:
        r2.setSelectCount(r4);
        return;
    L8:
        r4 = 0;
        goto L9
    }

    private final com.yy.base.event.kvo.helper.a u() {
        return (com.yy.base.event.kvo.helper.a) this.c.getValue();
    }

    private final YYTextView v() {
        return (YYTextView) this.f.getValue();
    }

    private final RecycleImageView w() {
        return (RecycleImageView) this.d.getValue();
    }

    private final void y() {
        GiftPanelData r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        w().getDrawable().setLevel(1);
        return;
    L10:
        w().getDrawable().setLevel(0);
        return;
    L5:
        if (getData().getNumber() != r0.getSelectCount()) goto L7;
        r1 = true;
        goto L8
    }

    @KvoMethodAnnotation(name = "selectCount", sourceClass = GiftPanelData.class)
    public final void onSelectChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        y();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(GiftItemInfo.Number r1) {
        x(r1);
    }

    public void x(@NotNull GiftItemInfo.Number r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        u().a();
        u().d(this.b);
        v().setText(String.valueOf(Integer.valueOf(r3.getNumber())));
        y();
    }
}
