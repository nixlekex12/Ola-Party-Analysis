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
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class q3 extends BaseVH<com.yy.hiyo.bbs.base.bean.t0> {

    @NotNull
    public static final a d = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.base.bean.t0, q3> a() {
            return new b();
        }
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.bbs.base.bean.t0, q3> implements com.yy.framework.core.t {

        @Nullable
        private YYTextView b;

        @Nullable
        private YYTextView c;

        @Nullable
        private View d;

        @Nullable
        private View f;

        @Nullable
        private View g;

        @Nullable
        private q3 h;

        public static final class a implements com.yy.appbase.permission.helper.a {
            final /* synthetic */ b a;
            final /* synthetic */ q3 b;

            a(b r1, q3 r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.permission.helper.a
            public void a(@NotNull String[] r2) {
                Intrinsics.checkNotNullParameter(r2, "permission");
                this.a.u(this.b);
            }

            @Override // com.yy.appbase.permission.helper.a
            public void b(@NotNull String[] r2) {
                Intrinsics.checkNotNullParameter(r2, "permission");
                this.a.u(this.b);
            }
        }

        public b() {
            com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.U0, this);
        }

        private final boolean A() {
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

        private final void D(Context r3) {
            Intent r0 = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            r0.addFlags(268435456);
            if (r3 == null) goto L6;
            r3.startActivity(r0);
            return;
        }

        public static /* synthetic */ void q(b r0, q3 r1, View r2) {
            w(r0, r1, r2);
        }

        public static /* synthetic */ void r(b r0, q3 r1, View r2) {
            x(r0, r1, r2);
        }

        public static /* synthetic */ void s(b r0, q3 r1, View r2) {
            v(r0, r1, r2);
        }

        public static /* synthetic */ void t(q3 r0, b r1) {
            z(r0, r1);
        }

        private static final void v(b r0, q3 r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$holder");
            r0.y(r1);
        }

        private static final void w(b r0, q3 r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$holder");
            r0.y(r1);
        }

        private static final void x(b r0, q3 r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$holder");
            r0.y(r1);
        }

        private final void y(final q3 r18) {
            boolean r4 = true;
            if (((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L5;
            boolean r2 = true;
        L7:
            if (r2 == false) goto L12;
            View r1 = this.g;
            if (r1 == null) goto L50;
            r1.setVisibility(8);
            return;
        L50:
            return;
        L12:
            Context r3 = r18.itemView.getContext();
            Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Activity");
            if (com.yy.appbase.permission.helper.e.v((Activity) r3) == true) goto L16;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_click").p("page_show_source", "10").p("text_type", "1"));
            Context r5 = r18.itemView.getContext();
            Intrinsics.f(r5, "null cannot be cast to non-null type android.app.Activity");
            com.yy.appbase.permission.helper.e.H((Activity) r5, new a(this, r18), true);
            return;
        L16:
            if (A() == true) goto L18;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_click").p("page_show_source", "10").p("text_type", "2"));
            D(r18.itemView.getContext());
            return;
        L18:
            com.yy.location.e r6 = com.yy.location.d.f(false);
            if (r6 != null) goto L21;
        L32:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_click").p("page_show_source", "10").p("text_type", "3"));
            View r7 = this.d;
            if (r7 == null) goto L36;
            r7.setVisibility(0);
        L36:
            YYTextView r8 = this.c;
            if (r8 == null) goto L40;
            r8.setVisibility(8);
        L40:
            View r9 = this.f;
            if (r9 == null) goto L44;
            r9.setVisibility(8);
        L44:
            com.yy.location.d.f(false);
            com.yy.base.taskexecutor.u.X(new u3(r18, this), 5000);
            return;
        L21:
            if (r6.f() != 0.0d) goto L23;
            boolean r10 = true;
        L24:
            if (r10 == true) goto L32;
            if (r6.e() == 0.0d) goto L29;
            r4 = false;
        L29:
            if (r4 == true) goto L32;
            u(r18);
            return;
        L23:
            r10 = false;
            goto L24
        L5:
            r2 = false;
            goto L7
        }

        private static final void z(q3 r8, b r9) {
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
            View r4 = r9.d;
            if (r4 == null) goto L23;
            r4.setVisibility(8);
        L23:
            YYTextView r5 = r9.c;
            if (r5 == null) goto L27;
            r5.setVisibility(0);
        L27:
            View r6 = r9.f;
            if (r6 == null) goto L31;
            r6.setVisibility(0);
        L31:
            r9.u(r8);
            return;
        L33:
            return;
        L5:
            if (r1.f() != 0.0d) goto L7;
            boolean r7 = true;
        L8:
            if (r7 == true) goto L16;
            if (r1.e() == 0.0d) goto L13;
            r0 = false;
        L13:
            if (r0 == true) goto L16;
            r2 = r8.itemView.getContext();
            r3 = R.string.get_direct_gps_success;
            goto L17
        L7:
            r7 = false;
            goto L8
        }

        protected void B(@NotNull q3 r2, @NotNull com.yy.hiyo.bbs.base.bean.t0 r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            u(r2);
        }

        @NotNull
        protected q3 C(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.square_layout_ip_location_tips, r4, false);
            this.b = (YYTextView) r5.findViewById(R.id.slilt_content);
            this.c = (YYTextView) r5.findViewById(R.id.slilt_right_text);
            this.d = r5.findViewById(R.id.slilt_loading);
            this.f = r5.findViewById(R.id.slilt_arrow);
            this.g = r5.findViewById(R.id.slilt_layout);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView");
            q3 r6 = new q3(r5);
            this.h = r6;
            return r6;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            B((q3) r1, (com.yy.hiyo.bbs.base.bean.t0) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return C(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.base.bean.t0 r2) {
            B((q3) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return C(r1, r2);
        }

        @Override // com.yy.framework.core.t
        public void notify(@Nullable com.yy.framework.core.y r1) {
            q3 r2 = this.h;
            if (r2 == null) goto L6;
            u(r2);
            return;
        }

        public final void u(@NotNull final q3 r18) {
            Intrinsics.checkNotNullParameter(r18, "holder");
            boolean r4 = true;
            if (((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L5;
            boolean r2 = true;
        L7:
            if (r2 == false) goto L12;
            View r1 = this.g;
            if (r1 == null) goto L74;
        L11:
            r1.setVisibility(8);
            return;
        L74:
            return;
        L12:
            Context r3 = r18.itemView.getContext();
            Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Activity");
            if (com.yy.appbase.permission.helper.e.v((Activity) r3) == true) goto L29;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_show").p("page_show_source", "10").p("text_type", "1"));
            View r5 = this.g;
            if (r5 == null) goto L18;
            r5.setVisibility(0);
        L18:
            YYTextView r6 = this.b;
            if (r6 == null) goto L22;
            r6.setText(com.yy.base.utils.x0.k(R.string.tips_discover_ip_location_one));
        L22:
            YYTextView r7 = this.c;
            if (r7 == null) goto L26;
            r7.setText(com.yy.base.utils.x0.k(R.string.btn_add_shortcut_setting));
        L26:
            View r8 = r18.itemView;
            View.OnClickListener r9 = new r3(this, r18);
        L27:
            r8.setOnClickListener(r9);
            return;
        L29:
            if (A() == true) goto L43;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_show").p("page_show_source", "10").p("text_type", "2"));
            View r10 = this.g;
            if (r10 == null) goto L34;
            r10.setVisibility(0);
        L34:
            YYTextView r11 = this.b;
            if (r11 == null) goto L38;
            r11.setText(com.yy.base.utils.x0.k(R.string.tips_discover_ip_location_two));
        L38:
            YYTextView r12 = this.c;
            if (r12 == null) goto L42;
            r12.setText(com.yy.base.utils.x0.k(R.string.btn_add_shortcut_setting));
        L42:
            r8 = r18.itemView;
            r9 = new s3(this, r18);
            goto L27
        L43:
            com.yy.location.e r13 = com.yy.location.d.f(true);
            if (r13 != null) goto L46;
        L59:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_show").p("page_show_source", "10").p("text_type", "3"));
            View r14 = this.g;
            if (r14 == null) goto L63;
            r14.setVisibility(0);
        L63:
            YYTextView r15 = this.b;
            if (r15 == null) goto L67;
            r15.setText(com.yy.base.utils.x0.k(R.string.tips_cannot_get_gps_location));
        L67:
            YYTextView r16 = this.c;
            if (r16 == null) goto L71;
            r16.setText(com.yy.base.utils.x0.k(R.string.title_net_work_error_try_again));
        L71:
            r8 = r18.itemView;
            r9 = new t3(this, r18);
            goto L27
        L46:
            if (r13.f() != 0.0d) goto L48;
            boolean r17 = true;
        L49:
            if (r17 == true) goto L59;
            if (r13.e() == 0.0d) goto L54;
            r4 = false;
        L54:
            if (r4 == true) goto L59;
            r1 = this.g;
            if (r1 != null) goto L11;
            return;
        L48:
            r17 = false;
            goto L49
        L5:
            r2 = false;
            goto L7
        }
    }

    static {
        d = new a(null);
    }

    public q3(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
    }
}
