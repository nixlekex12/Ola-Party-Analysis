package com.yy.hiyo.channel.plugins.chat.theme.panel.adapter;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends BaseVH<GiftItemInfo> {

    @NotNull
    public static final a g = null;

    @Nullable
    private YYSvgaImageView d;

    @Nullable
    private YYTextView f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.b$a$a, reason: collision with other inner class name */
        public static final class C1568a extends RecyclerView.l {
            C1568a() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.l
            public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
                Intrinsics.checkNotNullParameter(r2, "outRect");
                Intrinsics.checkNotNullParameter(r3, "view");
                Intrinsics.checkNotNullParameter(r4, "parent");
                Intrinsics.checkNotNullParameter(r5, "state");
                r2.set(a1.f().a(7.5f), 0, a1.f().a(7.5f), 0);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.b$a$b, reason: collision with other inner class name */
        public static final class C1569b extends BaseItemBinder<GiftItemInfo, b> {
            C1569b() {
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
            protected b q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.panel_theme_room_selecter_item, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…cter_item, parent, false)");
                return new b(r6);
            }
        }

        public static final class c extends RecyclerView.l {
            c() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.l
            public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
                Intrinsics.checkNotNullParameter(r2, "outRect");
                Intrinsics.checkNotNullParameter(r3, "view");
                Intrinsics.checkNotNullParameter(r4, "parent");
                Intrinsics.checkNotNullParameter(r5, "state");
                r2.set(a1.f().a(2.5f), 0, a1.f().a(2.5f), 0);
            }
        }

        public static final class d extends BaseItemBinder<GiftItemInfo, b> {
            d() {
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
            protected b q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.panel_theme_room_tab_gift_item, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…gift_item, parent, false)");
                return new b(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<GiftItemInfo, b> a(@NotNull YYRecyclerView r2) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            r2.addItemDecoration(new C1568a());
            return new C1569b();
        }

        @NotNull
        public final BaseItemBinder<GiftItemInfo, b> b(@NotNull YYRecyclerView r2) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            r2.addItemDecoration(new c());
            return new d();
        }
    }

    static {
        g = new a(null);
    }

    public b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        this.d = (YYSvgaImageView) r3.findViewById(R.id.theme_config_svga_iv);
        this.f = (YYTextView) r3.findViewById(R.id.theme_config_title_tv);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((GiftItemInfo) r1);
    }

    public void w(@NotNull GiftItemInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        if (TextUtils.isEmpty(r4.getPreviewSvga()) == true) goto L5;
        String r0 = r4.getPreviewSvga();
    L6:
        YYSvgaImageView r1 = this.d;
        if (r1 != null) goto L9;
    L14:
        YYTextView r2 = this.f;
        if (r2 == null) goto L19;
        r2.setText(r4.getName());
        return;
    L19:
        return;
    L9:
        if (TextUtils.isEmpty(r0) == true) goto L14;
        if (o.n(r0) == false) goto L13;
        g.C(r1, r0, 70, 70);
        goto L14
    L13:
        i.m(r1, r0, true);
        goto L14
    L5:
        r0 = r4.getStaticIcon();
        goto L6
    }
}
