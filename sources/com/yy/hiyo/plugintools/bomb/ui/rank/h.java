package com.yy.hiyo.plugintools.bomb.ui.rank;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class h extends BaseItemBinder.ViewHolder<com.yy.hiyo.plugintools.base.bomb.a> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.plugintools.bomb.callback.a b;
    private final YYTextView c;
    private final RoundConerImageView d;
    private final YYTextView f;
    private final YYTextView g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.bomb.ui.rank.h$a$a, reason: collision with other inner class name */
        public static final class C2231a extends BaseItemBinder<com.yy.hiyo.plugintools.base.bomb.a, h> {
            final /* synthetic */ com.yy.hiyo.plugintools.bomb.callback.a b;

            C2231a(com.yy.hiyo.plugintools.bomb.callback.a r1) {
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
            protected h q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_vh_bomb_rank_item, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new h(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.plugintools.base.bomb.a, h> a(@NotNull com.yy.hiyo.plugintools.bomb.callback.a r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2231a(r2);
        }
    }

    static {
        h = new a(null);
    }

    public h(@NotNull View r3, @NotNull com.yy.hiyo.plugintools.bomb.callback.a r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r3);
        this.b = r4;
        this.c = (YYTextView) r3.findViewById(R.id.rankNumTv);
        RoundConerImageView r5 = (RoundConerImageView) r3.findViewById(R.id.avatarIv);
        this.d = r5;
        YYTextView r0 = (YYTextView) r3.findViewById(R.id.nickTv);
        this.f = r0;
        this.g = (YYTextView) r3.findViewById(R.id.scoreTv);
        r5.setOnClickListener(new f(this));
        r0.setOnClickListener(new g(this));
    }

    public static /* synthetic */ void s(h r0, View r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void t(h r0, View r1) {
        v(r0, r1);
    }

    private static final void u(h r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.b.X(r2.getData().e());
    }

    private static final void v(h r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.b.X(r2.getData().e());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.plugintools.base.bomb.a r1) {
        w(r1);
    }

    public void w(@NotNull com.yy.hiyo.plugintools.base.bomb.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.c.setText(String.valueOf(r4.c()));
        com.yy.base.imageloader.g.C(this.d, r4.a(), 30, 30);
        this.f.setText(r4.b());
        this.g.setText(String.valueOf(r4.d()));
        YYTextView r5 = this.g;
        Intrinsics.checkNotNullExpressionValue(r5, "scoreTv");
        k.D(r5, FontUtils.FontType.HagoNumber);
        YYTextView r6 = this.f;
        Intrinsics.checkNotNullExpressionValue(r6, "nickTv");
        k.D(r6, FontUtils.FontType.ROBOTO_REGULAR);
    }
}
