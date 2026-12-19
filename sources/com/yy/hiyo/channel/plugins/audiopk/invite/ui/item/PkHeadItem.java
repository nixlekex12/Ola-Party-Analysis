package com.yy.hiyo.channel.plugins.audiopk.invite.ui.item;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.dd;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.l;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.m;
import com.yy.hiyo.channel.plugins.audiopk.pk.AudioPkReportTrack;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.channel.srv.roompk.MatchInviteSwitch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PkHeadItem extends com.yy.appbase.ui.adapter.b<com.yy.hiyo.channel.plugins.audiopk.databinding.d, com.yy.hiyo.channel.plugins.audiopk.invite.data.g> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final m c;
    private final boolean d;
    private boolean f;

    @Nullable
    private com.yy.hiyo.pk.base.ui.dialog.c g;

    @NotNull
    private final kotlin.j h;
    private boolean i;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.invite.ui.item.PkHeadItem$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements n<LayoutInflater, ViewGroup, Boolean, com.yy.hiyo.channel.plugins.audiopk.databinding.d> {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        AnonymousClass1() {
            super(3, com.yy.hiyo.channel.plugins.audiopk.databinding.d.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/yy/hiyo/channel/plugins/audiopk/databinding/LayoutAudioPkInviteHeaderItemBinding;", 0);
        }

        @NotNull
        public final com.yy.hiyo.channel.plugins.audiopk.databinding.d invoke(@NotNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            return com.yy.hiyo.channel.plugins.audiopk.databinding.d.c(r2, r3, r4);
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.databinding.d invoke(LayoutInflater r1, ViewGroup r2, Boolean r3) {
            return invoke(r1, r2, r3.booleanValue());
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.invite.ui.item.PkHeadItem$a$a, reason: collision with other inner class name */
        public static final class C1540a extends BaseItemBinder<com.yy.hiyo.channel.plugins.audiopk.invite.data.g, PkHeadItem> {
            final /* synthetic */ m b;
            final /* synthetic */ boolean c;

            C1540a(m r1, boolean r2) {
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
            protected PkHeadItem q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                return new PkHeadItem(r4, r5, this.b, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.plugins.audiopk.invite.data.g, PkHeadItem> a(@NotNull m r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C1540a(r2, r3);
        }
    }

    public static final class b implements com.yy.hiyo.pk.base.ui.dialog.a {
        final /* synthetic */ PkHeadItem a;

        b(PkHeadItem r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.pk.base.ui.dialog.a
        public void a(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            com.yy.hiyo.pk.base.ui.dialog.c r6 = PkHeadItem.I(this.a);
            if (r6 == null) goto L5;
            r6.dismiss();
        L5:
            PkHeadItem.K(this.a, new l("", r4, true));
            com.yy.hiyo.channel.cbase.e.b.putString("key_audio_pk_punishment", r4);
        }
    }

    public static final class c implements Animation.AnimationListener {
        final /* synthetic */ PkHeadItem a;
        final /* synthetic */ View b;

        c(PkHeadItem r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r2) {
            PkHeadItem.J(this.a, false);
            this.b.setAlpha(1.0f);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r2) {
            PkHeadItem.J(this.a, true);
            this.b.setAlpha(0.5f);
        }
    }

    static {
        j = new a(null);
    }

    public PkHeadItem(@NotNull LayoutInflater r2, @NotNull ViewGroup r3, @NotNull m r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "inflater");
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "listener");
        super(r2, r3, AnonymousClass1.INSTANCE);
        this.c = r4;
        this.d = r5;
        this.h = k.b(PkHeadItem$dateFormat$2.INSTANCE);
        s().c.setOnClickListener(new com.yy.hiyo.channel.plugins.audiopk.invite.ui.item.b(this));
        s().f.setOnClickListener(new com.yy.hiyo.channel.plugins.audiopk.invite.ui.item.c(this));
        s().d.setOnClickListener(new d(this));
        s().p.setOnClickListener(new e(this));
        s().y.setOnClickListener(new f(this));
        s().r.setOnClickListener(new g(this));
        s().g.setOnClickListener(new h(this));
        dd r6 = (dd) UnifyConfig.INSTANCE.getConfigData(BssCode.VIDEO_PK_CONFIG);
        if (r6 == null) goto L7;
        List<Integer> r7 = r6.b();
        if (r7 == null) goto L7;
        boolean r8 = !r7.isEmpty();
    L8:
        this.f = r8;
        return;
    L7:
        r8 = false;
        goto L8
    }

    public static /* synthetic */ void A(PkHeadItem r0, View r1) {
        C(r0, r1);
    }

    private static final void B(PkHeadItem r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.D();
    }

    private static final void C(PkHeadItem r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.K4();
    }

    private static final void D(PkHeadItem r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.T(r2);
        l r3 = r1.M();
        if (r3 == null) goto L6;
        r1.Q(r3);
        return;
    }

    private static final void E(PkHeadItem r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.S();
        AudioPkReportTrack.a.a(r2.c.B0(), com.yy.appbase.account.b.n());
    }

    private static final void F(PkHeadItem r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.f == false) goto L5;
        r2.c.h1();
    L5:
        AudioPkReportTrack.a.n(r2.c.B0(), com.yy.appbase.account.b.n());
    }

    private static final void G(PkHeadItem r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.i1();
    }

    private static final void H(PkHeadItem r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.plugins.audiopk.invite.data.i r4 = r2.getData().f();
        String r0 = null;
        if (r4 == null) goto L5;
        String r5 = r4.b();
    L7:
        if (TextUtils.isEmpty(r5) == true) goto L17;
        c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L18;
        i0 r7 = (i0) r6.U(i0.class);
        if (r7 == null) goto L19;
        com.yy.hiyo.channel.plugins.audiopk.invite.data.i r8 = r2.getData().f();
        if (r8 == null) goto L15;
        r0 = r8.b();
    L15:
        r7.nO(r0);
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    L5:
        r5 = null;
        goto L7
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.ui.dialog.c I(PkHeadItem r0) {
        return r0.g;
    }

    public static final /* synthetic */ void J(PkHeadItem r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void K(PkHeadItem r0, l r1) {
        r0.Q(r1);
    }

    private final SimpleDateFormat L() {
        return (SimpleDateFormat) this.h.getValue();
    }

    private final l M() {
        if (getData() != null) goto L6;
        return null;
    L6:
        int r0 = getData().g().size();
        int r1 = (int) (Math.random() * ((double) r0));
        return getData().g().get(r1);
    }

    private final void O(boolean r2) {
        if (r2 == false) goto L8;
        s().t.setVisibility(0);
        s().s.setVisibility(0);
        s().w.setVisibility(0);
        MatchInviteSwitch r3 = getData().d();
        if (r3 == null) goto L6;
        Boolean r4 = r3.do_not_accept;
    L7:
        R(com.yy.appbase.extension.a.a(r4));
        s().s.setOnClickListener(new i(this));
        return;
    L6:
        r4 = null;
        goto L7
    L8:
        s().t.setVisibility(8);
        s().s.setVisibility(8);
        s().w.setVisibility(8);
    }

    private static final void P(PkHeadItem r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        MatchInviteSwitch r4 = r2.getData().d();
        if (r4 == null) goto L5;
        Boolean r5 = r4.do_not_accept;
    L6:
        boolean r6 = !com.yy.appbase.extension.a.a(r5);
        MatchInviteSwitch r0 = new MatchInviteSwitch.Builder().do_not_accept(Boolean.valueOf(r6)).show(Boolean.TRUE).build();
        r2.R(r6);
        r2.c.T0(r6);
        m r7 = r2.c;
        Intrinsics.checkNotNullExpressionValue(r0, "target");
        r7.Ba(r0);
        r2.getData().l(r0);
        return;
    L5:
        r5 = null;
        goto L6
    }

    private final void Q(l r2) {
        this.c.O0(r2);
        s().p.setText(r2.b());
    }

    private final void R(boolean r2) {
        if (r2 == false) goto L4;
        YYImageView r3 = s().s;
        int r0 = R.drawable.icon_on;
    L5:
        r3.setImageResource(r0);
        return;
    L4:
        r3 = s().s;
        r0 = R.drawable.icon_off;
        goto L5
    }

    private final void S() {
        Context r0 = this.itemView.getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((FragmentActivity) r0).getWindow().setSoftInputMode(48);
        if (this.g != null) goto L5;
        Context r1 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.context");
        this.g = new com.yy.hiyo.pk.base.ui.dialog.c(r1, new b(this));
    L5:
        String r2 = s().p.getText().toString();
        com.yy.hiyo.pk.base.ui.dialog.c r3 = this.g;
        if (r3 == null) goto L8;
        r3.I(131072, r2);
    L8:
        com.yy.hiyo.pk.base.ui.dialog.c r4 = this.g;
        if (r4 == null) goto L11;
        r4.C(50);
    L11:
        com.yy.hiyo.pk.base.ui.dialog.c r5 = this.g;
        if (r5 == null) goto L15;
        r5.show();
        return;
    }

    private final void T(View r3) {
        if (r3.getContext() != null) goto L5;
        return;
    L5:
        if (this.i == true) goto L10;
        Animation r0 = AnimationUtils.loadAnimation(r3.getContext(), R.anim.pk_content_refresh_anim);
        r0.setAnimationListener(new c(this, r3));
        r3.startAnimation(r0);
        return;
    }

    public static /* synthetic */ void t(PkHeadItem r0, View r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void u(PkHeadItem r0, View r1) {
        H(r0, r1);
    }

    public static /* synthetic */ void v(PkHeadItem r0, View r1) {
        G(r0, r1);
    }

    public static /* synthetic */ void w(PkHeadItem r0, View r1) {
        P(r0, r1);
    }

    public static /* synthetic */ void x(PkHeadItem r0, View r1) {
        E(r0, r1);
    }

    public static /* synthetic */ void y(PkHeadItem r0, View r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void z(PkHeadItem r0, View r1) {
        B(r0, r1);
    }

    public void N(@NotNull com.yy.hiyo.channel.plugins.audiopk.invite.data.g r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        MatchInviteSwitch r0 = r9.d();
        if (r0 == null) goto L5;
        Boolean r1 = r0.show;
    L6:
        O(com.yy.appbase.extension.a.a(r1));
        long r2 = 60;
        long r3 = r9.a() % r2;
        YYTextView r4 = s().y;
        if (r3 != 0) goto L9;
        StringBuilder r5 = new StringBuilder();
        r5.append(r9.a() / r2);
        r5.append(' ');
        String r6 = x0.k(R.string.tip_wemeet_minutes);
    L10:
        r5.append(r6);
        r4.setText(r5.toString());
        l r7 = M();
        if (r7 == null) goto L16;
        String r8 = com.yy.hiyo.channel.cbase.e.b.getString("key_audio_pk_punishment", "");
        if (TextUtils.isEmpty(r8) == true) goto L15;
        Intrinsics.e(r8);
        r7 = new l("", r8, true);
    L15:
        Q(r7);
    L16:
        YYLinearLayout r10 = s().f;
        if (r9.h() == false) goto L19;
        r10.setBackgroundResource(R.drawable.shape_bg_ffb717_21dp);
        YYTextView r11 = s().q;
        int r12 = R.color.white;
    L20:
        r11.setTextColor(x0.b(r12));
        s().x.setTextColor(x0.b(r12));
        r10.setClickable(true);
        if (r9.i() > 0) goto L23;
    L25:
        YYTextView r13 = s().x;
        int r14 = 8;
    L26:
        r13.setVisibility(r14);
        if (this.d == true) goto L29;
        View r15 = s().h;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.ownerActivityLy");
    L35:
        com.yy.weight.extensions.k.E(r15);
        return;
    L29:
        if (r9.f() == null) goto L37;
        YYRelativeLayout r16 = s().h;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.ownerActivityLy");
        com.yy.weight.extensions.k.Y(r16);
        com.yy.base.imageloader.g.Q(s().i, r9.f().a());
        s().j.setText(r9.f().c());
        NumberFormat r17 = p1.y(2);
        r17.setRoundingMode(RoundingMode.DOWN);
        s().k.setText(p1.u(r9.f().d(), r17));
        if (TextUtils.isEmpty(r9.f().b()) == true) goto L33;
        YYTextView r18 = s().g;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.ownerActivityDetails");
        com.yy.weight.extensions.k.Y(r18);
        return;
    L33:
        r15 = s().g;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.ownerActivityDetails");
        goto L35
    L37:
        return;
    L23:
        if (r9.b() <= 0) goto L25;
        String r19 = L().format(Long.valueOf(r9.i()));
        String r20 = L().format(Long.valueOf(r9.b()));
        s().x.setText(r19 + " - " + r20);
        r13 = s().x;
        r14 = 0;
        goto L26
    L19:
        r10.setBackgroundResource(R.drawable.shape_bg_dedede_21dp);
        r11 = s().q;
        r12 = R.color.color_8C8C92;
        goto L20
    L9:
        r5 = new StringBuilder();
        r5.append(r9.a());
        r6 = " S";
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        N((com.yy.hiyo.channel.plugins.audiopk.invite.data.g) r1);
    }
}
