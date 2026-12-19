package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.bussiness.discovery.bean.p;
import com.yy.hiyo.bbs.widget.ScrollImageFrameLayout;
import com.yy.hiyo.proto.r;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.EAppEventType;
import net.ihago.bbs.srv.mgr.MakeFriendsBCTab;
import net.ihago.bbs.srv.mgr.ReportEventReq;
import net.ihago.bbs.srv.mgr.ReportEventRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends BaseVH<p> {

    @NotNull
    public static final a d = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.discovery.holder.o$a$a, reason: collision with other inner class name */
        public static final class C1083a extends BaseItemBinder<p, o> {

            @Nullable
            private CircleImageView b;

            @Nullable
            private CircleImageView c;

            @Nullable
            private YYTextView d;

            @Nullable
            private ScrollImageFrameLayout f;

            /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.discovery.holder.o$a$a$a, reason: collision with other inner class name */
            public static final class C1084a extends com.yy.hiyo.proto.callback.k<ReportEventRes> {
                C1084a() {
                    super("ReportEventReq");
                }

                @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
                public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
                    x((ReportEventRes) r1, r2, r4);
                }

                @Override // com.yy.hiyo.proto.callback.k
                public void u(@Nullable String r1, int r2) {
                }

                @Override // com.yy.hiyo.proto.callback.k
                public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
                    x((ReportEventRes) r1, r2, r4);
                }

                public void x(@NotNull ReportEventRes r1, long r2, @Nullable String r4) {
                    Intrinsics.checkNotNullParameter(r1, "res");
                }
            }

            C1083a() {
            }

            public static /* synthetic */ void q(View r0) {
                t(r0);
            }

            private static final void t(View r3) {
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "discoverpeople_datingbroadcast_click"));
                c0 r4 = ServiceManagerProxy.d();
                if (r4 == null) goto L7;
                i0 r5 = (i0) r4.U(i0.class);
                if (r5 == null) goto L7;
                r5.nO(com.yy.base.env.a.a() + "channel/broadFriendsList?source=1");
            L7:
                r.o().M(new ReportEventReq.Builder().event(Long.valueOf(EAppEventType.E_APP_EVENT_PEOPLE_FriendsBC_TAB.getValue())).build(), new C1084a());
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((o) r1, (p) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return s(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void h(RecyclerView.a0 r1) {
                u((o) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void i(RecyclerView.a0 r1) {
                v((o) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, p r2) {
                r((o) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return s(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void o(BaseItemBinder.ViewHolder r1) {
                u((o) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void p(BaseItemBinder.ViewHolder r1) {
                v((o) r1);
            }

            protected void r(@NotNull o r9, @NotNull p r10) {
                Intrinsics.checkNotNullParameter(r9, "holder");
                Intrinsics.checkNotNullParameter(r10, "item");
                super.l(r9, r10);
                MakeFriendsBCTab r11 = r10.j();
                YYTextView r12 = this.d;
                if (r12 == null) goto L6;
                r12.setText(r11.total.longValue() + ' ' + x0.k(R.string.dating_broadcast_rooms));
            L6:
                List<UserInfo> r13 = r11.users;
                com.yy.base.imageloader.g.R(this.b, CommonExtensionsKt.C(r13.get(0).avatar, 36, 0, false, 6, null), R.drawable.icon_avatar_default_male);
                if (r13.size() >= 2) goto L11;
                CircleImageView r14 = this.c;
                if (r14 == null) goto L16;
                com.yy.weight.extensions.k.E(r14);
                return;
            L16:
                return;
            L11:
                CircleImageView r15 = this.c;
                if (r15 == null) goto L14;
                com.yy.weight.extensions.k.Y(r15);
            L14:
                com.yy.base.imageloader.g.R(this.c, CommonExtensionsKt.C(r13.get(1).avatar, 36, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            }

            @NotNull
            protected o s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_discover_make_friend_new_item, r4, false);
                this.b = (CircleImageView) r5.findViewById(R.id.image_0);
                this.c = (CircleImageView) r5.findViewById(R.id.image_1);
                this.d = (YYTextView) r5.findViewById(R.id.rooms);
                this.f = (ScrollImageFrameLayout) r5.findViewById(R.id.scrollImage);
                r5.setOnClickListener(new n());
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new o(r5);
            }

            protected void u(@NotNull o r3) {
                Intrinsics.checkNotNullParameter(r3, "holder");
                super.o(r3);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "discoverpeople_datingbroadcast_show"));
                ScrollImageFrameLayout r4 = this.f;
                if (r4 == null) goto L6;
                r4.g();
                return;
            }

            protected void v(@NotNull o r2) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                super.p(r2);
                ScrollImageFrameLayout r3 = this.f;
                if (r3 == null) goto L6;
                r3.h();
                return;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<p, o> a() {
            return new C1083a();
        }
    }

    static {
        d = new a(null);
    }

    public o(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
    }
}
