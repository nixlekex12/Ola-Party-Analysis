package com.yy.hiyo.tools.revenue.diypush;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.tools.revenue.databinding.t;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.CanDIYPushReq;
import net.ihago.channel.srv.mgr.CanDIYPushRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class g extends l {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.channel.cbase.module.radio.push.a a;

    @NotNull
    private final t b;

    @NotNull
    private final View c;
    private int d;

    @Nullable
    private d f;

    @Nullable
    private WeakReference<e0> g;
    private long h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<CanDIYPushRes> {
        final /* synthetic */ g g;

        b(g r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CanDIYPushRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            g.o0(this.g, 0, null, 3, null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CanDIYPushRes) r1, r2, r4);
        }

        public void x(@NotNull CanDIYPushRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L7;
            Integer r4 = r2.remain_count;
            Intrinsics.checkNotNullExpressionValue(r4, "res.remain_count");
            if (r4.intValue() <= 0) goto L7;
            g r6 = this.g;
            Integer r0 = r2.remain_count;
            Intrinsics.checkNotNullExpressionValue(r0, "res.remain_count");
            int r7 = r0.intValue();
            Integer r1 = r2.max_count;
            Intrinsics.checkNotNullExpressionValue(r1, "res.max_count");
            int r8 = r1.intValue();
            Integer r9 = r2.interval_time;
            Intrinsics.checkNotNullExpressionValue(r9, "res.interval_time");
            g.f0(r6, r7, r8, r9.intValue());
            return;
        L7:
            g r10 = this.g;
            Integer r11 = r2.max_count;
            Intrinsics.checkNotNullExpressionValue(r11, "res.max_count");
            g.c0(r10, r11.intValue(), r2.outter_limit_txt);
        }
    }

    public static final class c implements h {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.tools.revenue.diypush.h
        public void a(@Nullable String r6, boolean r7) {
            g.g0(this.a, r6);
            g r8 = this.a;
            if (r7 == false) goto L10;
            YYTextView r9 = g.W(r8).f;
            if (r9 == null) goto L7;
            CharSequence r10 = r9.getText();
        L8:
            g.Z(r8, String.valueOf(r10));
            return;
        L7:
            r10 = null;
            goto L8
        L10:
            if (r8.isShowing() == true) goto L17;
            long r11 = System.currentTimeMillis();
            if ((r11 - g.X(this.a)) <= 1000) goto L14;
            g.d0(this.a);
        L14:
            g.b0(this.a, r11);
            return;
        }

        @Override // com.yy.hiyo.tools.revenue.diypush.h
        public void onShow() {
            if (this.a.isShowing() == false) goto L6;
            g.Y(this.a, true);
            return;
        }
    }

    static {
        i = new a(null);
    }

    public g(@NotNull Context r5, @NotNull com.yy.hiyo.channel.cbase.module.radio.push.a r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "listener");
        super(r5);
        this.a = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        t r8 = t.c(r2, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(null, Lay…ushPanelBinding::inflate)");
        this.b = r8;
        View r9 = r8.b();
        Intrinsics.checkNotNullExpressionValue(r9, "binding.root");
        this.c = r9;
        setContent(r9);
        ViewGroup.LayoutParams r10 = r9.getLayoutParams();
        Intrinsics.f(r10, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r11 = (RelativeLayout.LayoutParams) r10;
        r11.width = -1;
        r11.height = w0.d(320.0f);
        r11.addRule(12);
        r9.setLayoutParams(r11);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        i0();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r12 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r8 = t.c(r12, null, false);
        goto L7
    }

    public static /* synthetic */ void U(g r0, View r1) {
        k0(r0, r1);
    }

    public static /* synthetic */ void V(g r0, View r1) {
        j0(r0, r1);
    }

    public static final /* synthetic */ t W(g r0) {
        return r0.b;
    }

    public static final /* synthetic */ long X(g r2) {
        return r2.h;
    }

    public static final /* synthetic */ void Y(g r0, boolean r1) {
        r0.hide(r1);
    }

    public static final /* synthetic */ void Z(g r0, String r1) {
        r0.m0(r1);
    }

    public static final /* synthetic */ void b0(g r0, long r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void c0(g r0, int r1, String r2) {
        r0.n0(r1, r2);
    }

    public static final /* synthetic */ void d0(g r0) {
        r0.q0();
    }

    public static final /* synthetic */ void f0(g r0, int r1, int r2, int r3) {
        r0.t0(r1, r2, r3);
    }

    public static final /* synthetic */ void g0(g r0, String r1) {
        r0.u0(r1);
    }

    private final void h0() {
        CanDIYPushReq r0 = new CanDIYPushReq.Builder().build();
        r.o().M(r0, new b(this));
    }

    private final void i0() {
        YYTextView r0 = this.b.f;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new e(this));
    L5:
        YYTextView r1 = this.b.d;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new f(this));
        return;
    }

    private static final void j0(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.p0();
    }

    private static final void k0(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        YYTextView r2 = r0.b.f;
        if (r2 == null) goto L5;
        CharSequence r3 = r2.getText();
    L6:
        r0.m0(String.valueOf(r3));
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void m0(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L9;
        int r0 = this.d;
        if (r0 <= 0) goto L10;
        this.d = r0 - 1;
        com.yy.hiyo.channel.cbase.module.radio.push.a r1 = this.a;
        Intrinsics.e(r3);
        r1.a(r3);
        u0("");
        this.h = System.currentTimeMillis();
        hide(true);
        return;
    L10:
        return;
    }

    private final void n0(int r4, String r5) {
        YYTextView r0 = this.b.c;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        YYTextView r1 = this.b.h;
        if (r1 == null) goto L10;
        r1.setVisibility(8);
    L10:
        YYConstraintLayout r2 = this.b.b;
        if (r2 == null) goto L15;
        r2.setVisibility(8);
    L15:
        if (TextUtils.isEmpty(r5) == true) goto L20;
        YYTextView r3 = this.b.c;
        if (r3 == null) goto L20;
        r3.setText(r5);
    L20:
        if (r4 <= 0) goto L23;
        ToastUtils.q(getContext(), x0.l(R.string.radio_live_diy_push_send_limit, new Object[]{Integer.valueOf(r4)}), 0);
        return;
    }

    static /* synthetic */ void o0(g r0, int r1, String r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = null;
    L8:
        r0.n0(r1, r2);
    }

    private final void p0() {
        Context r0 = getContext();
        CharSequence r2 = null;
        if ((r0 instanceof FragmentActivity) == false) goto L5;
        FragmentActivity r1 = (FragmentActivity) r0;
    L6:
        if (r1 == null) goto L11;
        Window r3 = r1.getWindow();
        if (r3 == null) goto L11;
        r3.setSoftInputMode(48);
    L11:
        if (this.f != null) goto L13;
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        this.f = new d(r4, new c(this));
    L13:
        YYTextView r5 = this.b.f;
        if (r5 == null) goto L16;
        r2 = r5.getText();
    L16:
        String r6 = String.valueOf(r2);
        d r7 = this.f;
        if (r7 == null) goto L20;
        r7.C(r6);
        r7.show();
        return;
    L20:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void q0() {
        WeakReference<e0> r0 = this.g;
        if (r0 == null) goto L8;
        e0 r1 = r0.get();
        if (r1 == null) goto L9;
        r1.xc(this, true);
        return;
    L9:
        return;
    }

    private final void t0(int r5, int r6, int r7) {
        this.d = r5;
        YYTextView r0 = this.b.c;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        YYTextView r1 = this.b.h;
        if (r1 == null) goto L9;
        r1.setVisibility(0);
        r1.setText(x0.l(R.string.radio_live_diy_push_tips, new Object[]{Integer.valueOf(r5), Integer.valueOf(r6), Integer.valueOf(r7)}));
    L9:
        YYConstraintLayout r8 = this.b.b;
        if (r8 == null) goto L14;
        r8.setVisibility(0);
        return;
    }

    @SuppressLint({"SetTextI18n"})
    private final void u0(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L11;
        YYTextView r0 = this.b.d;
        if (r0 == null) goto L7;
        r0.setBackgroundResource(R.drawable.bg_0dffffff_20dp);
        r0.setTextColor(x0.b(R.color.color_4dffffff));
    L7:
        YYTextView r1 = this.b.f;
        if (r1 == null) goto L18;
        r1.setText("");
    L18:
        YYTextView r2 = this.b.g;
        if (r2 == null) goto L27;
        StringBuilder r3 = new StringBuilder();
        if (r4 == null) goto L24;
        int r5 = r4.length();
    L25:
        r3.append(30 - r5);
        r3.append("/30");
        r2.setText(r3.toString());
        return;
    L24:
        r5 = 30;
        goto L25
    L27:
        return;
    L11:
        YYTextView r6 = this.b.d;
        if (r6 == null) goto L14;
        r6.setBackgroundResource(R.drawable.bg_ffc102_20dp);
        r6.setTextColor(x0.b(R.color.white));
    L14:
        YYTextView r7 = this.b.f;
        if (r7 == null) goto L18;
        r7.setText(r4);
        goto L18
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.module.radio.push.a getListener() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void r0(@Nullable DefaultWindow r2) {
        if (r2 == null) goto L6;
        e0 r3 = r2.getPanelLayer();
        if (r3 == null) goto L6;
        this.g = new WeakReference(r3);
        r3.xc(this, true);
    L6:
        this.d = 0;
        h0();
    }
}
