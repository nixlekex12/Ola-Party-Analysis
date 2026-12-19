package com.yy.hiyo.linkmic.business.invitepanel;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.h0;
import com.yy.weight.FlowLayout;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class y extends BaseItemBinder.ViewHolder<com.yy.hiyo.linkmic.data.entity.f> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.linkmic.databinding.a b;
    private int c;

    @NotNull
    private final String d;

    @NotNull
    private final c f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.linkmic.business.invitepanel.y$a$a, reason: collision with other inner class name */
        public static final class C2020a extends BaseItemBinder<com.yy.hiyo.linkmic.data.entity.f, y> {
            final /* synthetic */ com.yy.hiyo.linkmic.business.invitepanel.b b;
            final /* synthetic */ String c;

            C2020a(com.yy.hiyo.linkmic.business.invitepanel.b r1, String r2) {
                this.b = r1;
                this.c = r2;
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
            protected y q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.hiyo.linkmic.databinding.a r5 = com.yy.hiyo.linkmic.databinding.a.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new y(r5, this.b, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.linkmic.data.entity.f, y> a(@NotNull com.yy.hiyo.linkmic.business.invitepanel.b r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "clickListener");
            Intrinsics.checkNotNullParameter(r3, "tabType");
            return new C2020a(r2, r3);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ YYSvgaImageView a;

        b(YYSvgaImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            this.a.I();
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r2) {
            if (r2 == null) goto L5;
            com.opensource.svgaplayer.h r0 = new com.opensource.svgaplayer.h(r2);
            this.a.setImageDrawable(r0);
            this.a.A();
            return;
        }
    }

    public static final class c implements Runnable {
        final /* synthetic */ y a;

        c(y r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y.A(this.a) > 0) goto L5;
            y.B(this.a);
            return;
        L5:
            y r0 = this.a;
            y.C(r0, y.A(r0) - 1);
            YYTextView r1 = this.a.D().i;
            y r2 = this.a;
            r1.setBackgroundToNull();
            r1.setText(x0.l(R.string.tips_ktv_ending_coundown, new Object[]{Integer.valueOf(y.A(r2))}));
            r1.setTextColor(x0.b(R.color.color_999999));
            com.yy.base.taskexecutor.u.X(this, 990);
        }
    }

    static {
        g = new a(null);
    }

    public y(@NotNull com.yy.hiyo.linkmic.databinding.a r3, @NotNull final com.yy.hiyo.linkmic.business.invitepanel.b r4, @NotNull final String r5) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        Intrinsics.checkNotNullParameter(r4, "listener");
        Intrinsics.checkNotNullParameter(r5, "tabType");
        super(r3.b());
        this.b = r3;
        this.d = r5;
        M();
        r3.c.setOnClickListener(new t(r4, this));
        r3.i.setOnClickListener(new u(this, r5, r4));
        r3.d.setOnClickListener(new v(r4, this));
        this.f = new c(this);
    }

    public static final /* synthetic */ int A(y r0) {
        return r0.c;
    }

    public static final /* synthetic */ void B(y r0) {
        r0.K();
    }

    public static final /* synthetic */ void C(y r0, int r1) {
        r0.c = r1;
    }

    private final void E(com.yy.hiyo.linkmic.data.entity.f r7) {
        this.b.b.removeAllViews();
        if (r7 == null) goto L18;
        List<Integer> r8 = r7.b();
        if (r8 == null) goto L26;
        List<h0> r9 = J(r8);
        if (r9 == null) goto L27;
        Iterator<T> r10 = r9.iterator();
    L10:
        if (r10.hasNext() == false) goto L28;
        h0 r0 = (h0) r10.next();
        if (r0 == null) goto L13;
        String r1 = r0.g();
        Intrinsics.checkNotNullExpressionValue(r1, "honorBean.url");
        if (kotlin.text.h.y(r1, ".svga", false, 2, null) == true) goto L16;
        F(r0);
        goto L10
    L16:
        H(r0);
        goto L10
    L13:
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    }

    private final void F(h0 r5) {
        RecycleImageView r0 = new RecycleImageView(this.itemView.getContext());
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(w0.d((r5.h() * 14) / r5.c()), w0.d(14.0f));
        FlowLayout r2 = this.b.b;
        r2.addView(r0, r2.getChildCount() - 2, r1);
        com.yy.base.imageloader.g.Q(r0, r5.g());
        r0.setOnClickListener(new x());
    }

    private static final void G(View r0) {
    }

    private final void H(h0 r5) {
        YYSvgaImageView r0 = new YYSvgaImageView(this.itemView.getContext());
        r0.setFillMode(SVGAImageView.FillMode.Forward);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(w0.d((r5.h() * 14) / r5.c()), w0.d(14.0f));
        FlowLayout r2 = this.b.b;
        r2.addView(r0, r2.getChildCount() - 2, r1);
        com.yy.framework.core.ui.svga.i.l(r0, r5.g(), new b(r0));
        r0.setOnClickListener(new w());
    }

    private static final void I(View r0) {
    }

    private final List<h0> J(List<Integer> r3) {
        ArrayList r0 = new ArrayList();
        if (com.yy.base.utils.r.f(r3) == true) goto L7;
        com.yy.hiyo.channel.base.service.l r1 = (com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class);
        if (r1 == null) goto L7;
        List<h0> r4 = r1.sD(r3);
        Intrinsics.e(r4);
        r0.addAll(r4);
    L7:
        return r0;
    }

    private final void K() {
        this.b.i.setEnabled(true);
        M();
    }

    private final void M() {
        if (Intrinsics.c(this.d, "3") == false) goto L5;
        this.b.i.setVisibility(8);
        this.b.d.setVisibility(8);
    L7:
        if (Intrinsics.c(this.d, "2") == false) goto L11;
        this.b.d.setVisibility(8);
        YYTextView r0 = this.b.i;
        r0.setText(x0.k(R.string.btn_invite_friend_invitable));
        r0.setBackgroundResource(R.drawable.select_mic_link_invite_bg);
        int r1 = R.color.white;
    L9:
        r0.setTextColor(x0.b(r1));
        return;
    L11:
        if (Intrinsics.c(this.d, "1") == false) goto L14;
        this.b.d.setVisibility(0);
        r0 = this.b.i;
        r0.setText(x0.k(R.string.accept));
        r0.setBackgroundResource(R.drawable.select_mic_link_accept_bg);
        r1 = R.color.black;
        goto L9
    L14:
        return;
    L5:
        this.b.i.setVisibility(0);
        this.b.d.setVisibility(0);
        goto L7
    }

    public static /* synthetic */ void s(View r0) {
        I(r0);
    }

    public static /* synthetic */ void t(y r0, String r1, com.yy.hiyo.linkmic.business.invitepanel.b r2, View r3) {
        y(r0, r1, r2, r3);
    }

    public static /* synthetic */ void u(com.yy.hiyo.linkmic.business.invitepanel.b r0, y r1, View r2) {
        z(r0, r1, r2);
    }

    public static /* synthetic */ void v(View r0) {
        G(r0);
    }

    public static /* synthetic */ void w(com.yy.hiyo.linkmic.business.invitepanel.b r0, y r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(com.yy.hiyo.linkmic.business.invitepanel.b r0, y r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$listener");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.e(r1.getData());
    }

    private static final void y(y r2, String r3, com.yy.hiyo.linkmic.business.invitepanel.b r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$tabType");
        Intrinsics.checkNotNullParameter(r4, "$listener");
        com.yy.hiyo.linkmic.data.entity.f r6 = r2.getData();
        if (r6 == null) goto L9;
        com.yy.hiyo.linkmic.data.entity.e r7 = r6.a();
        if (r7 == null) goto L9;
        if (r7.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L9;
        boolean r8 = true;
    L10:
        if (r8 == false) goto L14;
        ToastUtils.q(r2.itemView.getContext(), x0.k(R.string.tips_no_invite_link_mic), 0);
        return;
    L14:
        if (Intrinsics.c(r3, "2") == false) goto L17;
        r2.b.i.setEnabled(false);
        r4.a(r2.getData());
        r2.c = 30;
        com.yy.base.taskexecutor.u.W(r2.f);
        return;
    L17:
        if (Intrinsics.c(r3, "1") == false) goto L21;
        r4.b(r2.getData());
        return;
    L21:
        return;
    L9:
        r8 = false;
        goto L10
    }

    private static final void z(com.yy.hiyo.linkmic.business.invitepanel.b r6, y r7, View r8) {
        Intrinsics.checkNotNullParameter(r6, "$listener");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.hiyo.linkmic.business.invitepanel.b.a.a(r6, r7.getData().c().uid, false, 2, null);
    }

    @NotNull
    public final com.yy.hiyo.linkmic.databinding.a D() {
        return this.b;
    }

    public void L(@NotNull com.yy.hiyo.linkmic.data.entity.f r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        RoundImageView r0 = this.b.c;
        UserInfoKS r1 = r6.c();
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.avatar;
    L6:
        com.yy.base.imageloader.g.Q(r0, r3);
        YYTextView r4 = this.b.h;
        UserInfoKS r5 = r6.c();
        if (r5 == null) goto L9;
        String r7 = r5.nick;
    L10:
        r4.setText(r7);
        boolean r8 = true;
        if (r6.d() != true) goto L13;
        boolean r9 = true;
    L15:
        if (r9 == false) goto L17;
        View r10 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r10, "itemView");
        com.yy.weight.extensions.k.Y(r10);
    L18:
        UserInfoKS r11 = r6.c();
        if (r11 != null) goto L21;
    L23:
        boolean r12 = false;
    L24:
        if (r12 == false) goto L26;
        this.b.f.setImageResource(R.drawable.icon_round_female);
        YYLinearLayout r13 = this.b.g;
        int r14 = R.drawable.bg_channel_online_age_and_sex_female;
    L27:
        r13.setBackgroundResource(r14);
        UserInfoKS r15 = r6.c();
        if (r15 == null) goto L30;
        r2 = r15.birthday;
    L30:
        this.b.j.setText(String.valueOf(com.yy.base.utils.m.e(r2)));
        E(r6);
        com.yy.hiyo.linkmic.data.entity.e r16 = r6.a();
        if (r16 != null) goto L33;
    L35:
        r8 = false;
    L36:
        if (r8 == false) goto L39;
        com.yy.base.taskexecutor.u.Z(this.f);
        K();
        return;
    L39:
        return;
    L33:
        if (r16.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L35;
    L26:
        this.b.f.setImageResource(R.drawable.icon_round_male);
        r13 = this.b.g;
        r14 = R.drawable.bg_channel_online_age_and_sex_male;
        goto L27
    L21:
        if (r11.sex != 0) goto L23;
        r12 = true;
        goto L24
    L17:
        View r17 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r17, "itemView");
        com.yy.weight.extensions.k.E(r17);
        goto L18
    L13:
        r9 = false;
        goto L15
    L9:
        r7 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.linkmic.data.entity.f r1) {
        L(r1);
    }
}
