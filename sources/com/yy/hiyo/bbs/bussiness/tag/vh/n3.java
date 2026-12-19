package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class n3 extends BaseVH<com.yy.appbase.recommend.bean.m> {

    @NotNull
    public static final a d = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.n3$a$a, reason: collision with other inner class name */
        public static final class C1161a extends BaseItemBinder<com.yy.appbase.recommend.bean.m, n3> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1161a(com.yy.appbase.common.event.c r1) {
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
            protected n3 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_bbs_operation_banner, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                n3 r6 = new n3(r5);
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
        public final BaseItemBinder<com.yy.appbase.recommend.bean.m, n3> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1161a(r2);
        }
    }

    static {
        d = new a(null);
    }

    public n3(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
    }

    public static /* synthetic */ void w(com.yy.appbase.recommend.bean.m r0, View r1) {
        y(r0, r1);
    }

    private static final void y(com.yy.appbase.recommend.bean.m r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "$data");
        com.yy.appbase.service.i0 r5 = (com.yy.appbase.service.i0) ServiceManagerProxy.c().U(com.yy.appbase.service.i0.class);
        List<com.yy.appbase.recommend.bean.b> r0 = r3.a();
        String r2 = null;
        if (r0 == null) goto L7;
        com.yy.appbase.recommend.bean.b r1 = r0.get(0);
        if (r1 == null) goto L7;
        String r6 = r1.b();
    L8:
        r5.FI(Uri.parse(r6));
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20036879");
        List<com.yy.appbase.recommend.bean.b> r8 = r3.a();
        if (r8 == null) goto L13;
        com.yy.appbase.recommend.bean.b r9 = r8.get(0);
        if (r9 == null) goto L13;
        r2 = r9.a();
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("banner_id", r2).p("function_id", "activity_banner_click"));
        return;
    L7:
        r6 = null;
        goto L8
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((com.yy.appbase.recommend.bean.m) r1);
    }

    public void x(@NotNull final com.yy.appbase.recommend.bean.m r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        ImageView r0 = (ImageView) this.itemView.findViewById(R.id.iv_opereation);
        List<com.yy.appbase.recommend.bean.b> r1 = r10.a();
        if (r1 == null) goto L7;
        com.yy.appbase.recommend.bean.b r2 = r1.get(0);
        if (r2 == null) goto L7;
        String r3 = r2.c();
    L8:
        int r4 = com.yy.base.utils.x1.c;
        com.yy.base.imageloader.g.R(r0, CommonExtensionsKt.C(r3, r4, (int) ((r4 * 2) / 3.0f), false, 4, null), R.drawable.bg_viewpager);
        this.itemView.setOnClickListener(new m3(r10));
        if ((!r10.b()) == false) goto L12;
        r10.c(true);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("banner_id", r10.a().get(0).a()).p("function_id", "activity_banner_show"));
        return;
    L12:
        return;
    L7:
        r3 = null;
        goto L8
    }
}
