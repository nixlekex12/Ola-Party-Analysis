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
import com.yy.base.utils.a1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends BaseVH<String> {

    @NotNull
    public static final C1566a g = null;
    private final int d;

    @Nullable
    private YYSvgaImageView f;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.a$a, reason: collision with other inner class name */
    public static final class C1566a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.a$a$a, reason: collision with other inner class name */
        public static final class C1567a extends RecyclerView.l {
            C1567a() {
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

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.a$a$b */
        public static final class b extends BaseItemBinder<String, a> {
            b() {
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
            protected a q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.panel_theme_room_selecter_item, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…cter_item, parent, false)");
                return new a(r6, 55);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.a$a$c */
        public static final class c extends RecyclerView.l {
            c() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.l
            public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
                Intrinsics.checkNotNullParameter(r2, "outRect");
                Intrinsics.checkNotNullParameter(r3, "view");
                Intrinsics.checkNotNullParameter(r4, "parent");
                Intrinsics.checkNotNullParameter(r5, "state");
                r2.set(a1.f().a(3.5f), 0, a1.f().a(3.5f), 0);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.a$a$d */
        public static final class d extends BaseItemBinder<String, a> {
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
            protected a q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.panel_theme_room_tab_bigface_item, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…face_item, parent, false)");
                return new a(r6, 32);
            }
        }

        private C1566a() {
        }

        public /* synthetic */ C1566a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<String, a> a(@NotNull YYRecyclerView r2) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            r2.addItemDecoration(new C1567a());
            return new b();
        }

        @NotNull
        public final BaseItemBinder<String, a> b(@NotNull YYRecyclerView r2) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            r2.addItemDecoration(new c());
            return new d();
        }
    }

    static {
        g = new C1566a(null);
    }

    public a(@NotNull View r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        this.d = r4;
        this.f = (YYSvgaImageView) r3.findViewById(R.id.theme_config_svga_iv);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((String) r1);
    }

    public void w(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        YYSvgaImageView r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return;
    L7:
        if (o.n(r3) == false) goto L9;
        int r1 = this.d;
        g.C(r0, r3, r1, r1);
        return;
    L9:
        i.m(r0, r3, true);
    }
}
