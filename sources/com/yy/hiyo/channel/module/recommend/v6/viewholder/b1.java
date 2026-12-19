package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.hiyo.channel.module.recommend.databinding.u1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b1 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.k0> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final u1 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.b1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1511a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.k0, b1> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1511a(com.yy.appbase.common.event.c r1) {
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
            protected b1 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                u1 r8 = u1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                b1 r9 = new b1(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = u1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.k0, b1> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1511a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public b1(@NotNull u1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYLinearLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new a1(this));
    }

    public static /* synthetic */ void w(b1 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(b1 r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.hiyo.channel.module.recommend.base.bean.k0 r7 = r5.getData();
        if (r7 == null) goto L5;
        Integer r8 = Integer.valueOf(r7.u());
    L7:
        if (r8 == null) goto L16;
        if (r8.intValue() != 0) goto L16;
        com.yy.appbase.common.event.b r9 = r5.t();
        if (r9 == null) goto L14;
        com.yy.hiyo.channel.module.recommend.base.bean.k0 r3 = r5.getData();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r9, new com.yy.hiyo.channel.module.recommend.v2.common.r(r3), null, 2, null);
    L14:
        RoomTrack.INSTANCE.reportNationClick(r5.getData().q());
        return;
    L16:
        if (r8 != null) goto L19;
        return;
    L19:
        if (r8.intValue() != 1) goto L25;
        com.yy.appbase.common.event.b r10 = r5.t();
        if (r10 == null) goto L26;
        com.yy.appbase.common.event.b.a.a(r10, com.yy.hiyo.channel.module.recommend.v2.common.c0.a, null, 2, null);
        return;
    L26:
        return;
    L25:
        return;
    L5:
        r8 = null;
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.module.recommend.base.bean.k0) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.k0 r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        if (r3.u() != 0) goto L5;
        this.d.c.setText(r3.d());
        com.yy.base.imageloader.g.Q(this.d.b, r3.r() + x1.s(75));
        return;
    L5:
        YYTextView r4 = this.d.c;
        if (getAdapterPosition() <= 8) goto L8;
        int r0 = R.string.pack_up;
    L9:
        r4.setText(r0);
        RecycleImageView r5 = this.d.b;
        if (getAdapterPosition() <= 8) goto L12;
        int r1 = R.drawable.ic_collpase;
    L13:
        r5.setImageResource(r1);
        return;
    L12:
        r1 = R.drawable.ic_expand;
        goto L13
    L8:
        r0 = R.string.show_more;
        goto L9
    }
}
