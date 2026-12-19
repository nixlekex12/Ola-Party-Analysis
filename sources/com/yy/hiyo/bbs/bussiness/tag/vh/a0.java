package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.g> {

    @NotNull
    public static final a f = null;

    @NotNull
    private RecycleImageView d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.a0$a$a, reason: collision with other inner class name */
        public static final class C1145a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.g, a0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1145a(com.yy.appbase.common.event.c r1) {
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
            protected a0 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_bbs_new_user_module, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                a0 r6 = new a0(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.g, a0> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1145a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public a0(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.deleteIv);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.deleteIv)");
        this.d = (RecycleImageView) r0;
        r3.setOnClickListener(new y(this));
        this.d.setOnClickListener(new z(this));
    }

    public static /* synthetic */ void w(a0 r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void x(a0 r0, View r1) {
        y(r0, r1);
    }

    private static final void y(a0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L5;
        com.yy.appbase.common.event.b.a.a(r4, com.yy.hiyo.bbs.bussiness.tag.event.f.a, null, 2, null);
    L5:
        com.yy.hiyo.bbs.b1.a.a0();
    }

    private static final void z(a0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.getData() == null) goto L8;
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L9;
        com.yy.hiyo.bbs.bussiness.tag.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.bbs.bussiness.tag.event.c(r5), null, 2, null);
        return;
    L9:
        return;
    }
}
