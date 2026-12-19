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
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.proto.r;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.EAppEventType;
import net.ihago.bbs.srv.mgr.ReportEventReq;
import net.ihago.bbs.srv.mgr.ReportEventRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends BaseVH<com.yy.hiyo.bbs.bussiness.discovery.bean.m> {

    @NotNull
    public static final a d = null;
    private static final int f = 0;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.discovery.holder.h$a$a, reason: collision with other inner class name */
        public static final class C1079a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.discovery.bean.m, h> {

            @Nullable
            private YYTextView b;

            @Nullable
            private YYTextView c;

            @Nullable
            private RoundImageView d;

            @Nullable
            private RoundImageView f;

            @Nullable
            private RoundImageView g;

            @Nullable
            private com.yy.hiyo.bbs.bussiness.discovery.bean.m h;

            /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.discovery.holder.h$a$a$a, reason: collision with other inner class name */
            public static final class C1080a extends com.yy.hiyo.proto.callback.k<ReportEventRes> {
                C1080a() {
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

            C1079a() {
            }

            public static /* synthetic */ void q(C1079a r0, View r1) {
                t(r0, r1);
            }

            private static final void t(C1079a r8, View r9) {
                Intrinsics.checkNotNullParameter(r8, "this$0");
                com.yy.hiyo.bbs.bussiness.discovery.bean.m r10 = r8.h;
                if (r10 == null) goto L5;
                v r11 = v.r();
                int r0 = com.yy.appbase.a.s.a;
                String r2 = r10.j().tag.tid;
                Intrinsics.checkNotNullExpressionValue(r2, "it.selfieTagTab.tag.tid");
                r11.e(r0, new w0(r2, 11, false, 4, null));
            L5:
                r.o().M(new ReportEventReq.Builder().event(Long.valueOf(EAppEventType.E_APP_EVENT_PEOPLE_SELFIE_TAG_TAB.getValue())).build(), new C1080a());
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "discoverpeople_selfie_click"));
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((h) r1, (com.yy.hiyo.bbs.bussiness.discovery.bean.m) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return s(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.discovery.bean.m r2) {
                r((h) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return s(r1, r2);
            }

            protected void r(@NotNull h r11, @NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.m r12) {
                Intrinsics.checkNotNullParameter(r11, "holder");
                Intrinsics.checkNotNullParameter(r12, "item");
                super.l(r11, r12);
                this.h = r12;
                YYTextView r13 = this.b;
                if (r13 == null) goto L5;
                r13.setText(r12.j().tag.text);
            L5:
                YYTextView r14 = this.c;
                if (r14 == null) goto L8;
                r14.setText(x0.l(R.string.tips_hot_tag_post_count, new Object[]{r12.j().tag.use_count}));
            L8:
                List<UserInfo> r15 = r12.j().users;
                if (r15.size() <= 0) goto L49;
                RoundImageView r16 = this.d;
                if (r16 == null) goto L14;
                r16.setVisibility(0);
            L14:
                com.yy.base.imageloader.g.Q(this.d, CommonExtensionsKt.C(r15.get(0).avatar, 80, 0, false, 6, null));
                if (r15.size() <= 1) goto L39;
                RoundImageView r17 = this.d;
                if (r17 == null) goto L19;
                r17.r(true, false, true, false);
            L19:
                RoundImageView r18 = this.f;
                if (r18 == null) goto L23;
                r18.setVisibility(0);
            L23:
                com.yy.base.imageloader.g.Q(this.f, CommonExtensionsKt.C(r15.get(1).avatar, 80, 0, false, 6, null));
                if (r15.size() <= 2) goto L33;
                RoundImageView r19 = this.f;
                if (r19 == null) goto L28;
                r19.r(false, false, false, false);
            L28:
                RoundImageView r110 = this.g;
                if (r110 == null) goto L32;
                r110.setVisibility(0);
            L32:
                com.yy.base.imageloader.g.Q(this.g, CommonExtensionsKt.C(r15.get(2).avatar, 80, 0, false, 6, null));
                return;
            L33:
                RoundImageView r111 = this.f;
                if (r111 == null) goto L36;
                r111.r(false, true, false, true);
            L36:
                RoundImageView r112 = this.g;
                if (r112 == null) goto L63;
            L60:
                r112.setVisibility(4);
                return;
            L63:
                return;
            L39:
                RoundImageView r113 = this.d;
                if (r113 == null) goto L42;
                r113.r(true, true, true, true);
            L42:
                RoundImageView r114 = this.f;
                if (r114 == null) goto L46;
                r114.setVisibility(4);
            L46:
                r112 = this.g;
                if (r112 != null) goto L60;
                return;
            L49:
                RoundImageView r115 = this.d;
                if (r115 == null) goto L53;
                r115.setVisibility(4);
            L53:
                RoundImageView r116 = this.f;
                if (r116 == null) goto L57;
                r116.setVisibility(4);
            L57:
                r112 = this.g;
                if (r112 != null) goto L60;
            }

            @NotNull
            protected h s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_discover_selfie_tag_new_item, r4, false);
                this.b = (YYTextView) r5.findViewById(R.id.ldsti_title);
                this.c = (YYTextView) r5.findViewById(R.id.ldsti_title_2);
                this.d = (RoundImageView) r5.findViewById(R.id.ldsti_image_0);
                this.f = (RoundImageView) r5.findViewById(R.id.ldsti_image_1);
                this.g = (RoundImageView) r5.findViewById(R.id.ldsti_image_2);
                RoundImageView r6 = this.d;
                ViewGroup.LayoutParams r0 = null;
                if (r6 == null) goto L5;
                ViewGroup.LayoutParams r7 = r6.getLayoutParams();
            L6:
                if (r7 == null) goto L9;
                r7.width = h.d.b();
            L9:
                if (r7 == null) goto L12;
                r7.height = h.d.b();
            L12:
                RoundImageView r8 = this.f;
                if (r8 == null) goto L15;
                ViewGroup.LayoutParams r9 = r8.getLayoutParams();
            L16:
                if (r9 == null) goto L19;
                r9.width = h.d.b();
            L19:
                if (r9 == null) goto L22;
                r9.height = h.d.b();
            L22:
                RoundImageView r10 = this.g;
                if (r10 == null) goto L25;
                r0 = r10.getLayoutParams();
            L25:
                if (r0 == null) goto L28;
                r0.width = h.d.b();
            L28:
                if (r0 == null) goto L31;
                r0.height = h.d.b();
            L31:
                r5.setOnClickListener(new g(this));
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "discoverpeople_selfie_show"));
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new h(r5);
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
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.discovery.bean.m, h> a() {
            return new C1079a();
        }

        public final int b() {
            return h.w();
        }
    }

    static {
        d = new a(null);
        f = (com.yy.base.utils.w0.i() - com.yy.base.utils.w0.d(104.0f)) / 3;
    }

    public h(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
    }

    public static final /* synthetic */ int w() {
        return f;
    }
}
