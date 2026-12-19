package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m1 extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.j> {

    @NotNull
    public static final a d = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.m1$a$a, reason: collision with other inner class name */
        public static final class C1159a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.j, m1> {

            @Nullable
            private RoundImageView b;

            @Nullable
            private RoundImageView c;

            @Nullable
            private RoundImageView d;

            @Nullable
            private View f;

            @Nullable
            private View g;

            @Nullable
            private View h;

            C1159a() {
            }

            public static /* synthetic */ void q(C1159a r0, View r1) {
                t(r0, r1);
            }

            private static final void t(C1159a r0, View r1) {
                Intrinsics.checkNotNullParameter(r0, "this$0");
                r0.u();
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((m1) r1, (com.yy.hiyo.bbs.bussiness.tag.bean.j) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return s(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.tag.bean.j r2) {
                r((m1) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return s(r1, r2);
            }

            protected void r(@NotNull m1 r8, @NotNull com.yy.hiyo.bbs.bussiness.tag.bean.j r9) {
                Intrinsics.checkNotNullParameter(r8, "holder");
                Intrinsics.checkNotNullParameter(r9, "item");
                super.l(r8, r9);
                List<String> r10 = r9.a();
                if (r10 != null) goto L5;
                return;
            L5:
                View r11 = this.f;
                if (r11 == null) goto L8;
                com.yy.weight.extensions.k.E(r11);
            L8:
                View r12 = this.g;
                if (r12 == null) goto L11;
                com.yy.weight.extensions.k.E(r12);
            L11:
                View r13 = this.h;
                if (r13 == null) goto L15;
                com.yy.weight.extensions.k.E(r13);
            L15:
                if (r10.size() <= 0) goto L20;
                com.yy.base.imageloader.g.Q(this.b, CommonExtensionsKt.C(r10.get(0), 27, 27, false, 4, null));
                View r14 = this.f;
                if (r14 == null) goto L20;
                com.yy.weight.extensions.k.Y(r14);
            L20:
                if (r10.size() <= 1) goto L25;
                com.yy.base.imageloader.g.Q(this.c, CommonExtensionsKt.C(r10.get(1), 27, 27, false, 4, null));
                View r15 = this.g;
                if (r15 == null) goto L25;
                com.yy.weight.extensions.k.Y(r15);
            L25:
                if (r10.size() <= 2) goto L30;
                com.yy.base.imageloader.g.Q(this.d, CommonExtensionsKt.C(r10.get(2), 27, 27, false, 4, null));
                View r16 = this.h;
                if (r16 == null) goto L31;
                com.yy.weight.extensions.k.Y(r16);
                return;
            L31:
                return;
            }

            @NotNull
            protected m1 s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_discover_people_channel_entrance, r4, false);
                this.b = (RoundImageView) r5.findViewById(R.id.img0);
                this.c = (RoundImageView) r5.findViewById(R.id.img1);
                this.d = (RoundImageView) r5.findViewById(R.id.img2);
                this.f = r5.findViewById(R.id.image0_stroke);
                this.g = r5.findViewById(R.id.image1_stroke);
                this.h = r5.findViewById(R.id.image2_stroke);
                r5.setOnClickListener(new l1(this));
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new m1(r5);
            }

            public final void u() {
                Message r0 = Message.obtain();
                r0.what = com.yy.hiyo.channel.b.g;
                DiscoveryChannelParams.From r2 = DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE;
                r0.obj = new DiscoveryChannelParams(r2);
                com.yy.framework.core.v.r().v(r0);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_show").p("discoverd_group_source", String.valueOf(r2.getIndex())));
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.j, m1> a() {
            return new C1159a();
        }
    }

    static {
        d = new a(null);
    }

    public m1(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
    }
}
