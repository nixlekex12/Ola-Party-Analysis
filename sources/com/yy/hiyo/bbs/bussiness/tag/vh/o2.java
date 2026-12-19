package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o2 extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.p> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final c d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.p, o2> a(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new b(r2);
        }
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.p, o2> {

        @NotNull
        private final c b;

        @Nullable
        private YYTextView c;

        @Nullable
        private YYTextView d;

        @Nullable
        private View f;

        @Nullable
        private View g;

        @Nullable
        private View h;

        @Nullable
        private RecycleImageView i;

        public static final class a implements com.yy.appbase.permission.helper.a {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.permission.helper.a
            public void a(@NotNull String[] r2) {
                Intrinsics.checkNotNullParameter(r2, "permission");
                b.x(this.a).onChanged();
            }

            @Override // com.yy.appbase.permission.helper.a
            public void b(@NotNull String[] r2) {
                Intrinsics.checkNotNullParameter(r2, "permission");
                b.x(this.a).onChanged();
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.o2$b$b, reason: collision with other inner class name */
        public static final class C1164b implements c {
            C1164b() {
            }

            @Override // com.yy.hiyo.bbs.bussiness.tag.vh.o2.c
            public void onChanged() {
            }
        }

        public b(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.b = r2;
        }

        private static final void A(b r0, o2 r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$holder");
            r0.F(r1);
        }

        private static final void B(b r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            View r0 = r2.h;
            if (r0 == null) goto L5;
            ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        L6:
            if (r1 == null) goto L13;
            YYTextView r3 = r2.c;
            if (r3 == null) goto L11;
            int r4 = r3.getHeight();
        L12:
            r1.height = r4;
            goto L13
        L11:
            r4 = com.yy.base.utils.w0.d(43.0f);
        L13:
            RecycleImageView r5 = r2.i;
            if (r5 == null) goto L17;
            r5.setImageResource(R.drawable.bg_ip_location_vh_head);
            return;
        L17:
            return;
        L5:
            r1 = null;
            goto L6
        }

        private static final void C(b r0, o2 r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$holder");
            r0.F(r1);
        }

        private static final void D(b r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            View r0 = r2.h;
            if (r0 == null) goto L5;
            ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        L6:
            if (r1 == null) goto L13;
            YYTextView r3 = r2.c;
            if (r3 == null) goto L11;
            int r4 = r3.getHeight();
        L12:
            r1.height = r4;
            goto L13
        L11:
            r4 = com.yy.base.utils.w0.d(43.0f);
        L13:
            RecycleImageView r5 = r2.i;
            if (r5 == null) goto L17;
            r5.setImageResource(R.drawable.bg_ip_location_vh_head);
            return;
        L17:
            return;
        L5:
            r1 = null;
            goto L6
        }

        private static final void E(b r0, o2 r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$holder");
            r0.F(r1);
        }

        private final void F(final o2 r15) {
            boolean r2 = true;
            if (((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L8;
        L7:
            this.b.onChanged();
            return;
        L8:
            Context r1 = r15.itemView.getContext();
            Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
            if (com.yy.appbase.permission.helper.e.v((Activity) r1) == true) goto L12;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_click").p("page_show_source", "10").p("text_type", "1"));
            Context r16 = r15.itemView.getContext();
            Intrinsics.f(r16, "null cannot be cast to non-null type android.app.Activity");
            com.yy.appbase.permission.helper.e.H((Activity) r16, new a(this), true);
            return;
        L12:
            if (H() == true) goto L14;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_click").p("page_show_source", "10").p("text_type", "2"));
            K(r15.itemView.getContext());
            return;
        L14:
            com.yy.location.e r3 = com.yy.location.d.f(false);
            if (r3 != null) goto L17;
        L26:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_click").p("page_show_source", "10").p("text_type", "3"));
            View r4 = this.f;
            if (r4 == null) goto L30;
            r4.setVisibility(0);
        L30:
            YYTextView r5 = this.d;
            if (r5 == null) goto L34;
            r5.setVisibility(8);
        L34:
            View r6 = this.g;
            if (r6 == null) goto L38;
            r6.setVisibility(8);
        L38:
            com.yy.location.d.f(false);
            com.yy.base.taskexecutor.u.X(new v2(r15, this), 5000);
            return;
        L17:
            if (r3.f() != 0.0d) goto L19;
            boolean r7 = true;
        L20:
            if (r7 == true) goto L26;
            if (r3.e() == 0.0d) goto L25;
            r2 = false;
        L25:
            if (r2 == false) goto L7;
        L19:
            r7 = false;
            goto L20
        L5:
            r0 = false;
            goto L6
        }

        private static final void G(o2 r8, b r9) {
            Intrinsics.checkNotNullParameter(r8, "$holder");
            Intrinsics.checkNotNullParameter(r9, "this$0");
            boolean r0 = true;
            com.yy.location.e r1 = com.yy.location.d.f(true);
            if (r1 != null) goto L5;
        L16:
            Context r2 = r8.itemView.getContext();
            int r3 = R.string.get_direct_gps_failed;
        L17:
            ToastUtils.n(r2, com.yy.base.utils.x0.k(r3));
            if (r8.itemView.isAttachedToWindow() == false) goto L33;
            View r10 = r9.f;
            if (r10 == null) goto L23;
            r10.setVisibility(8);
        L23:
            YYTextView r11 = r9.d;
            if (r11 == null) goto L27;
            r11.setVisibility(0);
        L27:
            View r12 = r9.g;
            if (r12 == null) goto L31;
            r12.setVisibility(0);
        L31:
            r9.b.onChanged();
            return;
        L33:
            return;
        L5:
            if (r1.f() != 0.0d) goto L7;
            boolean r4 = true;
        L8:
            if (r4 == true) goto L16;
            if (r1.e() == 0.0d) goto L13;
            r0 = false;
        L13:
            if (r0 == true) goto L16;
            r2 = r8.itemView.getContext();
            r3 = R.string.get_direct_gps_success;
            goto L17
        L7:
            r4 = false;
            goto L8
        }

        private final boolean H() {
            LocationManager r0 = com.yy.base.utils.q1.j(com.yy.base.g.b);
            if (r0 != null) goto L14;
            return false;
        L14:
        L11:
            th = move-exception;
            com.yy.base.logger.m.d("IpLocationTipsVH", Log.getStackTraceString(th), new Object[0]);
            return false;
        L6:
            if (r0.isProviderEnabled("gps") == true) goto L9;
            if (r0.isProviderEnabled("network") == true) goto L9;
            return false;
        L9:
            return true;
        }

        private final void K(Context r3) {
            Intent r0 = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            r0.addFlags(268435456);
            if (r3 == null) goto L6;
            r3.startActivity(r0);
            return;
        }

        public static /* synthetic */ void q(b r0) {
            D(r0);
        }

        public static /* synthetic */ void r(b r0, o2 r1, View r2) {
            C(r0, r1, r2);
        }

        public static /* synthetic */ void s(b r0) {
            B(r0);
        }

        public static /* synthetic */ void t(b r0) {
            z(r0);
        }

        public static /* synthetic */ void u(b r0, o2 r1, View r2) {
            E(r0, r1, r2);
        }

        public static /* synthetic */ void v(o2 r0, b r1) {
            G(r0, r1);
        }

        public static /* synthetic */ void w(b r0, o2 r1, View r2) {
            A(r0, r1, r2);
        }

        public static final /* synthetic */ c x(b r0) {
            return r0.b;
        }

        private static final void z(b r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            View r0 = r2.h;
            if (r0 == null) goto L5;
            ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        L6:
            if (r1 == null) goto L13;
            YYTextView r3 = r2.c;
            if (r3 == null) goto L11;
            int r4 = r3.getHeight();
        L12:
            r1.height = r4;
            goto L13
        L11:
            r4 = com.yy.base.utils.w0.d(43.0f);
        L13:
            RecycleImageView r5 = r2.i;
            if (r5 == null) goto L17;
            r5.setImageResource(R.drawable.bg_ip_location_vh_head);
            return;
        L17:
            return;
        L5:
            r1 = null;
            goto L6
        }

        protected void I(@NotNull o2 r2, @NotNull com.yy.hiyo.bbs.bussiness.tag.bean.p r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            y(r2);
        }

        @NotNull
        protected o2 J(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.layout_ip_location_tips, r4, false);
            this.c = (YYTextView) r5.findViewById(R.id.lilt_content);
            this.d = (YYTextView) r5.findViewById(R.id.lilt_right_text);
            this.f = r5.findViewById(R.id.lilt_loading);
            this.g = r5.findViewById(R.id.lilt_arrow);
            this.i = (RecycleImageView) r5.findViewById(R.id.lilt_head);
            this.h = r5.findViewById(R.id.lilt_layout);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView");
            return new o2(r5, new C1164b());
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            I((o2) r1, (com.yy.hiyo.bbs.bussiness.tag.bean.p) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return J(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.tag.bean.p r2) {
            I((o2) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return J(r1, r2);
        }

        public final void y(@NotNull final o2 r18) {
            Intrinsics.checkNotNullParameter(r18, "holder");
            boolean r4 = true;
            if (((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L5;
            boolean r2 = true;
        L6:
            ViewGroup.LayoutParams r3 = null;
            if (r2 == false) goto L14;
            View r1 = this.h;
            if (r1 == null) goto L11;
            r3 = r1.getLayoutParams();
        L11:
            if (r3 == null) goto L75;
        L13:
            r3.height = 0;
            return;
        L75:
            return;
        L14:
            Context r5 = r18.itemView.getContext();
            Intrinsics.f(r5, "null cannot be cast to non-null type android.app.Activity");
            if (com.yy.appbase.permission.helper.e.v((Activity) r5) == true) goto L30;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_show").p("page_show_source", "10").p("text_type", "1"));
            YYTextView r6 = this.c;
            if (r6 == null) goto L20;
            r6.setText(com.yy.base.utils.x0.k(R.string.tips_discover_ip_location_one));
        L20:
            YYTextView r7 = this.d;
            if (r7 == null) goto L24;
            r7.setText(com.yy.base.utils.x0.k(R.string.btn_add_shortcut_setting));
        L24:
            YYTextView r8 = this.c;
            if (r8 == null) goto L27;
            r8.post(new p2(this));
        L27:
            View r9 = r18.itemView;
            View.OnClickListener r10 = new q2(this, r18);
        L28:
            r9.setOnClickListener(r10);
            return;
        L30:
            if (H() == true) goto L43;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_show").p("page_show_source", "10").p("text_type", "2"));
            YYTextView r11 = this.c;
            if (r11 == null) goto L35;
            r11.setText(com.yy.base.utils.x0.k(R.string.tips_discover_ip_location_two));
        L35:
            YYTextView r12 = this.d;
            if (r12 == null) goto L39;
            r12.setText(com.yy.base.utils.x0.k(R.string.btn_add_shortcut_setting));
        L39:
            YYTextView r13 = this.c;
            if (r13 == null) goto L42;
            r13.post(new r2(this));
        L42:
            r9 = r18.itemView;
            r10 = new s2(this, r18);
            goto L28
        L43:
            com.yy.location.e r14 = com.yy.location.d.f(false);
            if (r14 != null) goto L46;
        L61:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_show").p("page_show_source", "10").p("text_type", "3"));
            YYTextView r15 = this.c;
            if (r15 == null) goto L65;
            r15.setText(com.yy.base.utils.x0.k(R.string.tips_cannot_get_gps_location));
        L65:
            YYTextView r16 = this.d;
            if (r16 == null) goto L69;
            r16.setText(com.yy.base.utils.x0.k(R.string.title_net_work_error_try_again));
        L69:
            YYTextView r17 = this.c;
            if (r17 == null) goto L72;
            r17.post(new t2(this));
        L72:
            r9 = r18.itemView;
            r10 = new u2(this, r18);
            goto L28
        L46:
            if (r14.f() != 0.0d) goto L48;
            boolean r19 = true;
        L49:
            if (r19 == true) goto L61;
            if (r14.e() == 0.0d) goto L54;
            r4 = false;
        L54:
            if (r4 == true) goto L61;
            View r20 = this.h;
            if (r20 == null) goto L59;
            r3 = r20.getLayoutParams();
        L59:
            if (r3 != null) goto L13;
            return;
        L48:
            r19 = false;
            goto L49
        L5:
            r2 = false;
            goto L6
        }
    }

    public interface c {
        void onChanged();
    }

    static {
        f = new a(null);
    }

    public o2(@NotNull View r3, @NotNull c r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "listener");
        super(r3, null, 2, null);
        this.d = r4;
    }
}
