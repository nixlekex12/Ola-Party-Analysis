package com.yy.hiyo.channel.creator.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.creator.n;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class m extends BaseVH<com.yy.hiyo.channel.creator.bean.h> {

    @NotNull
    public static final a h = null;
    private final CircleImageView d;
    private final YYSvgaImageView f;
    private final YYImageView g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.widget.m$a$a, reason: collision with other inner class name */
        public static final class C1390a extends BaseItemBinder<com.yy.hiyo.channel.creator.bean.h, m> {
            final /* synthetic */ int b;

            C1390a(int r1) {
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
            protected m q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(this.b, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(layout, parent, false)");
                return new m(r6);
            }
        }

        public static final class b extends BaseItemBinder<com.yy.hiyo.channel.creator.bean.h, m> {
            final /* synthetic */ int b;

            b(int r1) {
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
            protected m q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(this.b, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(layout, parent, false)");
                return new m(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.creator.bean.h, m> a(int r2) {
            if (r2 != 5) goto L5;
            int r3 = R.layout.layout_creator_seat_ten_item;
        L10:
            return new C1390a(r3);
        L5:
            if (r2 == 6) goto L7;
            r3 = R.layout.layout_creator_seat_eight_item;
            goto L10
        L7:
            r3 = R.layout.layout_creator_seat_twelve_item;
            goto L10
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.creator.bean.h, m> b() {
            return new b(R.layout.layout_creator_seat_center_item);
        }
    }

    static {
        h = new a(null);
    }

    public m(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        this.d = (CircleImageView) r3.findViewById(R.id.my_seat_iv);
        this.f = (YYSvgaImageView) r3.findViewById(R.id.svgaSoundWave);
        this.g = (YYImageView) r3.findViewById(R.id.one_tmp_seat_iv);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.channel.creator.bean.h) r1);
    }

    public void w(@NotNull com.yy.hiyo.channel.creator.bean.h r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        if (r5.a() != 0) goto L5;
        boolean r6 = true;
    L7:
        if (r6 == false) goto L9;
        this.d.setVisibility(0);
        this.f.setVisibility(0);
        this.g.setVisibility(8);
        UserInfoKS r7 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        com.yy.base.imageloader.g.C(this.d, r7.avatar, 50, 50);
        DyResLoader r8 = DyResLoader.a;
        YYSvgaImageView r1 = this.f;
        com.yy.hiyo.dyres.inner.d r2 = n.m;
        Intrinsics.checkNotNullExpressionValue(r2, "party_creator_seat__sound_wave");
        r8.m(r1, r2, true);
        return;
    L9:
        this.d.setVisibility(8);
        this.f.setVisibility(8);
        this.g.setVisibility(0);
        if (this.f.m() == false) goto L14;
        this.f.I();
        return;
    L14:
        return;
    L5:
        r6 = false;
        goto L7
    }
}
