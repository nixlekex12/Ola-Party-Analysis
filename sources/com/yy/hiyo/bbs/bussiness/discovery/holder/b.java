package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.proto.r;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.CityUser;
import net.ihago.bbs.srv.mgr.EAppEventType;
import net.ihago.bbs.srv.mgr.ReportEventReq;
import net.ihago.bbs.srv.mgr.ReportEventRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseVH<com.yy.hiyo.bbs.bussiness.discovery.bean.l> {

    @NotNull
    public static final a d = null;
    private static final int f = 0;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.discovery.holder.b$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1073a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.discovery.bean.l, b> {

            @Nullable
            private YYTextView b;

            @Nullable
            private RoundImageView c;

            @Nullable
            private RoundImageView d;

            @Nullable
            private RoundImageView f;

            @Nullable
            private com.yy.hiyo.bbs.bussiness.discovery.bean.l g;

            /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.discovery.holder.b$a$a$a, reason: collision with other inner class name */
            public static final class C1074a extends com.yy.hiyo.proto.callback.k<ReportEventRes> {
                C1074a() {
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

            C1073a() {
            }

            public static /* synthetic */ void q(C1073a r0, View r1) {
                t(r0, r1);
            }

            private static final void t(C1073a r2, View r3) {
                Intrinsics.checkNotNullParameter(r2, "this$0");
                if (r2.g == null) goto L5;
                com.yy.hiyo.newhome.v5.d.a.d((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
            L5:
                r.o().M(new ReportEventReq.Builder().event(Long.valueOf(EAppEventType.E_APP_EVENT_PEOPLE_CITY_TAB.getValue())).build(), new C1074a());
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "discoverpeople_city_click"));
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((b) r1, (com.yy.hiyo.bbs.bussiness.discovery.bean.l) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return s(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.discovery.bean.l r2) {
                r((b) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return s(r1, r2);
            }

            protected void r(@NotNull b r11, @NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.l r12) {
                Intrinsics.checkNotNullParameter(r11, "holder");
                Intrinsics.checkNotNullParameter(r12, "item");
                super.l(r11, r12);
                this.g = r12;
                YYTextView r13 = this.b;
                if (r13 == null) goto L5;
                r13.setText(x0.l(R.string.short_tips_post_count, new Object[]{r12.j().total_posts}));
            L5:
                List<CityUser> r14 = r12.j().city_users;
                if (r14.size() <= 0) goto L30;
                RoundImageView r15 = this.c;
                if (r15 == null) goto L11;
                r15.setVisibility(0);
            L11:
                com.yy.base.imageloader.g.Q(this.c, CommonExtensionsKt.C(r14.get(0).user.avatar, 80, 0, false, 6, null));
                if (r14.size() <= 1) goto L27;
                RoundImageView r16 = this.d;
                if (r16 == null) goto L17;
                r16.setVisibility(0);
            L17:
                com.yy.base.imageloader.g.Q(this.d, CommonExtensionsKt.C(r14.get(1).user.avatar, 80, 0, false, 6, null));
                if (r14.size() <= 2) goto L24;
                RoundImageView r17 = this.f;
                if (r17 == null) goto L23;
                r17.setVisibility(0);
            L23:
                com.yy.base.imageloader.g.Q(this.f, CommonExtensionsKt.C(r14.get(2).user.avatar, 80, 0, false, 6, null));
                return;
            L24:
                RoundImageView r18 = this.f;
                if (r18 == null) goto L36;
            L33:
                r18.setVisibility(4);
                return;
            L36:
                return;
            L27:
                r18 = this.d;
                if (r18 != null) goto L33;
                return;
            L30:
                r18 = this.c;
                if (r18 != null) goto L33;
            }

            @NotNull
            protected b s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_discover_same_city_item, r4, false);
                this.b = (YYTextView) r5.findViewById(R.id.ldsci_title_2);
                this.c = (RoundImageView) r5.findViewById(R.id.ldsci_image_0);
                this.d = (RoundImageView) r5.findViewById(R.id.ldsci_image_1);
                this.f = (RoundImageView) r5.findViewById(R.id.ldsci_image_2);
                RoundImageView r6 = this.c;
                ViewGroup.LayoutParams r0 = null;
                if (r6 == null) goto L5;
                ViewGroup.LayoutParams r7 = r6.getLayoutParams();
            L6:
                if (r7 == null) goto L9;
                r7.width = b.d.b();
            L9:
                if (r7 == null) goto L12;
                r7.height = b.d.b();
            L12:
                RoundImageView r8 = this.d;
                if (r8 == null) goto L15;
                ViewGroup.LayoutParams r9 = r8.getLayoutParams();
            L16:
                if (r9 == null) goto L19;
                r9.width = b.d.b();
            L19:
                if (r9 == null) goto L22;
                r9.height = b.d.b();
            L22:
                RoundImageView r10 = this.f;
                if (r10 == null) goto L25;
                r0 = r10.getLayoutParams();
            L25:
                if (r0 == null) goto L28;
                r0.width = b.d.b();
            L28:
                if (r0 == null) goto L31;
                r0.height = b.d.b();
            L31:
                r5.setOnClickListener(new com.yy.hiyo.bbs.bussiness.discovery.holder.a(this));
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "discoverpeople_city_show"));
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new b(r5);
            L15:
                r9 = null;
                goto L16
            L5:
                r7 = null;
                goto L6
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.discovery.bean.l, b> a() {
            return new C1073a();
        }

        public final int b() {
            return b.w();
        }
    }

    static {
        d = new a(null);
        f = (w0.i() - w0.d(128.0f)) / 3;
    }

    public b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
    }

    public static final /* synthetic */ int w() {
        return f;
    }
}
