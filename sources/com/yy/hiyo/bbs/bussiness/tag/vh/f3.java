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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f3 extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.p> {

    @NotNull
    public static final a d = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.p, f3> a(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new b(r2);
        }
    }

    @SourceDebugExtension
    public static final class b extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.p, f3> {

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

        public static final class a implements com.yy.appbase.permission.helper.a {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.permission.helper.a
            public void a(@NotNull String[] r2) {
                Intrinsics.checkNotNullParameter(r2, "permission");
                b.u(this.a).onChanged();
            }

            @Override // com.yy.appbase.permission.helper.a
            public void b(@NotNull String[] r2) {
                Intrinsics.checkNotNullParameter(r2, "permission");
                b.u(this.a).onChanged();
            }
        }

        public b(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.b = r2;
        }

        private static final void A(f3 r8, b r9) {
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
            if (r8.itemView.isAttachedToWindow() == false) goto L29;
            View r10 = r9.f;
            if (r10 == null) goto L23;
            r10.setVisibility(8);
        L23:
            YYTextView r11 = r9.d;
            if (r11 == null) goto L27;
            r11.setVisibility(0);
        L27:
            r9.b.onChanged();
            return;
        L29:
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

        private final boolean B() {
            LocationManager r0 = com.yy.base.utils.q1.j(com.yy.base.g.b);
            if (r0 != null) goto L14;
            return false;
        L14:
        L11:
            th = move-exception;
            com.yy.base.logger.m.d("NearbyShareIpLocationTipsVH", Log.getStackTraceString(th), new Object[0]);
            return false;
        L6:
            if (r0.isProviderEnabled("gps") == true) goto L9;
            if (r0.isProviderEnabled("network") == true) goto L9;
            return false;
        L9:
            return true;
        }

        private final void E(Context r3) {
            Intent r0 = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            r0.addFlags(268435456);
            if (r3 == null) goto L6;
            r3.startActivity(r0);
            return;
        }

        public static /* synthetic */ void q(b r0, f3 r1, View r2) {
            x(r0, r1, r2);
        }

        public static /* synthetic */ void r(b r0, f3 r1, View r2) {
            w(r0, r1, r2);
        }

        public static /* synthetic */ void s(f3 r0, b r1) {
            A(r0, r1);
        }

        public static /* synthetic */ void t(b r0, f3 r1, View r2) {
            y(r0, r1, r2);
        }

        public static final /* synthetic */ c u(b r0) {
            return r0.b;
        }

        private static final void w(b r0, f3 r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$holder");
            r0.z(r1);
        }

        private static final void x(b r0, f3 r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$holder");
            r0.z(r1);
        }

        private static final void y(b r0, f3 r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$holder");
            r0.z(r1);
        }

        private final void z(final f3 r15) {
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
            if (B() == true) goto L14;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_click").p("page_show_source", "10").p("text_type", "2"));
            E(r15.itemView.getContext());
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
            r5.setVisibility(4);
        L34:
            com.yy.location.d.f(false);
            com.yy.base.taskexecutor.u.X(new j3(r15, this), 5000);
            return;
        L17:
            if (r3.f() != 0.0d) goto L19;
            boolean r6 = true;
        L20:
            if (r6 == true) goto L26;
            if (r3.e() == 0.0d) goto L25;
            r2 = false;
        L25:
            if (r2 == false) goto L7;
        L19:
            r6 = false;
            goto L20
        L5:
            r0 = false;
            goto L6
        }

        protected void C(@NotNull f3 r2, @NotNull com.yy.hiyo.bbs.bussiness.tag.bean.p r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            v(r2);
        }

        @NotNull
        protected f3 D(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.item_nearby_share_location_requisition_vh, r4, false);
            this.c = (YYTextView) r5.findViewById(R.id.lilt_content);
            this.d = (YYTextView) r5.findViewById(R.id.lilt_right_text);
            this.f = r5.findViewById(R.id.lilt_loading);
            this.g = r5.findViewById(R.id.lilt_layout);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView");
            return new f3(r5);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            C((f3) r1, (com.yy.hiyo.bbs.bussiness.tag.bean.p) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return D(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.tag.bean.p r2) {
            C((f3) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return D(r1, r2);
        }

        public final void v(@NotNull final f3 r20) {
            Intrinsics.checkNotNullParameter(r20, "holder");
            View r2 = this.g;
            boolean r3 = false;
            if (r2 == null) goto L7;
            r2.setVisibility(0);
        L7:
            if (((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L9;
            boolean r4 = true;
        L10:
            ViewGroup.LayoutParams r6 = null;
            if (r4 == false) goto L22;
            View r1 = this.g;
            if (r1 == null) goto L15;
            r6 = r1.getLayoutParams();
        L15:
            if (r6 == null) goto L18;
            r6.height = 1;
        L18:
            View r5 = this.g;
            if (r5 == null) goto L95;
        L21:
            r5.setVisibility(8);
            return;
        L95:
            return;
        L22:
            Context r7 = r20.itemView.getContext();
            Intrinsics.f(r7, "null cannot be cast to non-null type android.app.Activity");
            if (com.yy.appbase.permission.helper.e.v((Activity) r7) == true) goto L41;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_show").p("page_show_source", "10").p("text_type", "1"));
            View r8 = this.g;
            if (r8 == null) goto L27;
            r6 = r8.getLayoutParams();
        L27:
            if (r6 == null) goto L30;
            r6.height = com.yy.base.utils.w0.d(62.0f);
        L30:
            YYTextView r9 = this.c;
            if (r9 == null) goto L34;
            r9.setText(com.yy.base.utils.x0.k(R.string.tips_discover_ip_location_one));
        L34:
            YYTextView r10 = this.d;
            if (r10 == null) goto L38;
            r10.setText(com.yy.base.utils.x0.k(R.string.btn_add_shortcut_setting));
        L38:
            View r11 = r20.itemView;
            View.OnClickListener r12 = new g3(this, r20);
        L39:
            r11.setOnClickListener(r12);
            return;
        L41:
            if (B() == true) goto L57;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_show").p("page_show_source", "10").p("text_type", "2"));
            View r13 = this.g;
            if (r13 == null) goto L45;
            r6 = r13.getLayoutParams();
        L45:
            if (r6 == null) goto L48;
            r6.height = com.yy.base.utils.w0.d(62.0f);
        L48:
            YYTextView r14 = this.c;
            if (r14 == null) goto L52;
            r14.setText(com.yy.base.utils.x0.k(R.string.tips_discover_ip_location_two));
        L52:
            YYTextView r15 = this.d;
            if (r15 == null) goto L56;
            r15.setText(com.yy.base.utils.x0.k(R.string.btn_add_shortcut_setting));
        L56:
            r11 = r20.itemView;
            r12 = new h3(this, r20);
            goto L39
        L57:
            com.yy.location.e r16 = com.yy.location.d.f(false);
            if (r16 != null) goto L60;
        L78:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_opencard_show").p("page_show_source", "10").p("text_type", "3"));
            View r17 = this.g;
            if (r17 == null) goto L81;
            r6 = r17.getLayoutParams();
        L81:
            if (r6 == null) goto L84;
            r6.height = com.yy.base.utils.w0.d(62.0f);
        L84:
            YYTextView r18 = this.c;
            if (r18 == null) goto L88;
            r18.setText(com.yy.base.utils.x0.k(R.string.tips_cannot_get_gps_location));
        L88:
            YYTextView r19 = this.d;
            if (r19 == null) goto L92;
            r19.setText(com.yy.base.utils.x0.k(R.string.title_net_work_error_try_again));
        L92:
            r11 = r20.itemView;
            r12 = new i3(this, r20);
            goto L39
        L60:
            if (r16.f() != 0.0d) goto L62;
            boolean r21 = true;
        L63:
            if (r21 == true) goto L78;
            if (r16.e() != 0.0d) goto L67;
            r3 = true;
        L67:
            if (r3 == true) goto L78;
            View r22 = this.g;
            if (r22 == null) goto L72;
            r6 = r22.getLayoutParams();
        L72:
            if (r6 == null) goto L75;
            r6.height = 1;
        L75:
            r5 = this.g;
            if (r5 != null) goto L21;
            return;
        L62:
            r21 = false;
            goto L63
        L9:
            r4 = false;
            goto L10
        }
    }

    public interface c {
        void onChanged();
    }

    static {
        d = new a(null);
    }

    public f3(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
    }
}
