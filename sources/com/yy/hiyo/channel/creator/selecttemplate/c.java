package com.yy.hiyo.channel.creator.selecttemplate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.creator.bean.ChannelTemplateData;
import com.yy.weight.image.CircleImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends BaseItemBinder.a<ChannelTemplateData> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final CircleImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYTextView d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.selecttemplate.c$a$a, reason: collision with other inner class name */
        public static final class C1389a extends BaseItemBinder<ChannelTemplateData, c> {
            final /* synthetic */ Function1<ChannelTemplateData, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1389a(Function1<? super ChannelTemplateData, Unit> r1) {
                this.b = r1;
            }

            public static /* synthetic */ void q(Function1 r0, ChannelTemplateData r1, View r2) {
                s(r0, r1, r2);
            }

            private static final void s(Function1 r0, ChannelTemplateData r1, View r2) {
                Intrinsics.checkNotNullParameter(r0, "$onItemClick");
                Intrinsics.checkNotNullParameter(r1, "$item");
                r0.invoke(r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((c) r1, (ChannelTemplateData) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, ChannelTemplateData r2) {
                r((c) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            protected void r(@NotNull c r3, @NotNull final ChannelTemplateData r4) {
                Intrinsics.checkNotNullParameter(r3, "holder");
                Intrinsics.checkNotNullParameter(r4, "item");
                super.l(r3, r4);
                final Function1<ChannelTemplateData, Unit> r0 = this.b;
                r3.u(new b(r0, r4));
            }

            @NotNull
            protected c t(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_select_template, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…_template, parent, false)");
                return new c(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<ChannelTemplateData, c> a(@NotNull Function1<? super ChannelTemplateData, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "onItemClick");
            return new C1389a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public c(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iv_icon)");
        this.b = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_title)");
        this.c = (YYTextView) r1;
        View r4 = r3.findViewById(R.id.tv_description);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_description)");
        this.d = (YYTextView) r4;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((ChannelTemplateData) r1);
    }

    public void v(@NotNull ChannelTemplateData r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        g.D(this.b, r5.getIcon(), 45, 45, R.drawable.icon_default_photo);
        this.c.setText(r5.getTitle());
        this.d.setText(r5.getDescription());
    }
}
