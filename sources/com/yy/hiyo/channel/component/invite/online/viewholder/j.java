package com.yy.hiyo.channel.component.invite.online.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.y;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.h0;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.hiyo.channel.component.invite.online.o;
import com.yy.hiyo.channel.databinding.z3;
import com.yy.weight.FlowLayout;
import com.yy.weight.image.CircleImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class j extends BaseVH<com.yy.hiyo.channel.component.invite.base.b> {

    @NotNull
    public static final a u = null;

    @NotNull
    private final z3 d;

    @Nullable
    private b f;
    private final int g;

    @NotNull
    private final CircleImageView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final RecycleImageView j;

    @NotNull
    private final RecycleImageView k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final YYTextView m;

    @NotNull
    private final FlowLayout n;

    @NotNull
    private final Context o;

    @NotNull
    private final YYTextView p;

    @NotNull
    private final LinearLayout q;

    @NotNull
    private final RecycleImageView r;

    @NotNull
    private final UserTagsLayout s;

    @NotNull
    private final RecycleImageView t;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.online.viewholder.j$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1317a extends BaseItemBinder<com.yy.hiyo.channel.component.invite.base.b, j> {
            final /* synthetic */ b b;

            C1317a(b r1) {
                this.b = r1;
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
            protected j q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                z3 r8 = z3.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…tialItemBinding::inflate)");
                return new j(r8, this.b);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = z3.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final me.drakeet.multitype.d<com.yy.hiyo.channel.component.invite.base.b, j> a(@Nullable b r2) {
            return new C1317a(r2);
        }
    }

    public interface b {
        void a(@NotNull com.yy.hiyo.channel.component.invite.base.b r1);

        void b(@NotNull com.yy.hiyo.channel.component.invite.base.b r1);

        void c(@NotNull com.yy.hiyo.channel.component.invite.base.b r1);
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ YYSvgaImageView a;
        final /* synthetic */ h0 b;

        c(YYSvgaImageView r1, h0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r5) {
            Intrinsics.checkNotNullParameter(r5, "e");
            m.d(com.yy.hiyo.channel.component.invite.online.b.y, "loadSvga failed,url:%s,exception:%s", new Object[]{this.b.g(), r5.toString()});
            this.a.I();
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
            com.opensource.svgaplayer.h r0 = new com.opensource.svgaplayer.h(r2);
            this.a.setImageDrawable(r0);
            this.a.A();
        }
    }

    static {
        u = new a(null);
    }

    public j(@NotNull z3 r4, @Nullable b r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = r5;
        this.g = Color.parseColor("#0b0505");
        CircleImageView r6 = r4.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.avatar");
        this.h = r6;
        YYTextView r7 = r4.l;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.nickName");
        this.i = r7;
        RecycleImageView r8 = r4.i;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.ivRole");
        this.j = r8;
        RecycleImageView r9 = r4.g;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.ivGender");
        this.k = r9;
        YYTextView r10 = r4.p;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.tvLocation");
        this.l = r10;
        YYTextView r11 = r4.b;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.actionBtn");
        this.m = r11;
        FlowLayout r12 = r4.f;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.flMedals");
        this.n = r12;
        Context r1 = r4.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.root.context");
        this.o = r1;
        YYTextView r2 = r4.n;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvAge");
        this.p = r2;
        YYLinearLayout r3 = r4.k;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.llGenderAndAge");
        this.q = r3;
        RecycleImageView r13 = r4.h;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.ivNationFlag");
        this.r = r13;
        UserTagsLayout r14 = r4.q;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.userTagLayout");
        this.s = r14;
        RecycleImageView r15 = r4.j;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.ivStatusBadge");
        this.t = r15;
        this.itemView.setOnClickListener(new g(this));
        if (e0.i() == false) goto L6;
        r12.setRtl(true);
        return;
    }

    public static /* synthetic */ void A(j r0, com.yy.hiyo.channel.component.invite.base.b r1, View r2) {
        I(r0, r1, r2);
    }

    private static final void B(j r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getData() == null) goto L8;
        b r3 = r1.f;
        if (r3 == null) goto L9;
        com.yy.hiyo.channel.component.invite.base.b r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
        return;
    L9:
        return;
    }

    private static final void D(View r0) {
    }

    private static final void E(View r0) {
    }

    private final void F(UserInfoKS r3) {
        if (r3 != null) goto L4;
    L8:
        this.r.setVisibility(8);
        return;
    L4:
        if (TextUtils.isEmpty(r3.country) == true) goto L8;
        String r4 = com.yy.hiyo.channel.base.utils.m.a.a(r3.country);
        if (p1.G(r4) == false) goto L10;
        this.r.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.r, r4);
        return;
    }

    private static final void H(j r0, com.yy.hiyo.channel.component.invite.base.b r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        b r3 = r0.f;
        if (r3 == null) goto L5;
        r3.b(r1);
    L5:
        com.yy.hiyo.channel.base.service.j r4 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r1.v);
        if (r4 == null) goto L12;
        com.yy.hiyo.channel.base.service.plugin.a r5 = r4.R2();
        if (r5 == null) goto L12;
        ChannelPluginData r6 = r5.yf();
        if (r6 == null) goto L12;
        String r7 = r6.getId();
    L13:
        o.d(r7, r1.v);
        return;
    L12:
        r7 = null;
        goto L13
    }

    private static final void I(j r0, com.yy.hiyo.channel.component.invite.base.b r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        b r3 = r0.f;
        if (r3 == null) goto L5;
        r3.c(r1);
    L5:
        com.yy.hiyo.channel.base.service.j r4 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r1.v);
        if (r4 == null) goto L12;
        com.yy.hiyo.channel.base.service.plugin.a r5 = r4.R2();
        if (r5 == null) goto L12;
        ChannelPluginData r6 = r5.yf();
        if (r6 == null) goto L12;
        String r7 = r6.getId();
    L13:
        o.c(r7, r1.v);
        return;
    L12:
        r7 = null;
        goto L13
    }

    public static /* synthetic */ void w(View r0) {
        E(r0);
    }

    public static /* synthetic */ void x(View r0) {
        D(r0);
    }

    public static /* synthetic */ void y(j r0, View r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void z(j r0, com.yy.hiyo.channel.component.invite.base.b r1, View r2) {
        H(r0, r1, r2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void C(@NotNull com.yy.hiyo.channel.component.invite.base.b r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.setData(r12);
        if (r12.c != null) goto L6;
        return;
    L6:
        if (r12.d == false) goto L8;
        this.d.b().setBackgroundDrawable(ContextCompat.getDrawable(this.o, R.drawable.vip_seat_item_bg));
    L9:
        this.n.removeAllViews();
        this.n.addView(this.r);
        this.n.addView(this.j);
        this.n.addView(this.s);
        this.n.addView(this.q);
        this.n.addView(this.l);
        this.s.t(r12.j, UserTagLocation.LOCATION_MEMBER.getLocation(), r12.a, com.yy.appbase.f.m);
        int r0 = this.s.getChildCount();
        int r2 = 0;
        int r3 = 0;
    L11:
        if (r3 >= r0) goto L17;
        ViewGroup.LayoutParams r5 = this.s.getChildAt(r3).getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams r6 = (LinearLayout.LayoutParams) r5;
        if (r3 != (this.s.getChildCount() - 1)) goto L15;
        r6.rightMargin = 0;
    L16:
        r3 = r3 + 1;
        goto L11
    L15:
        r6.rightMargin = com.yy.appbase.f.E;
        goto L16
    L17:
        m.l("OnlineItemView", "uid: %s,nick: %s,role type: %s", new Object[]{Long.valueOf(r12.a), r12.c.nick, Integer.valueOf(r12.g)});
        com.yy.base.imageloader.g.S(this.h, r12.c.avatar + x1.s(75), 0, com.yy.appbase.ui.utils.b.a(r12.c.sex));
        this.i.setText(r12.c.nick);
        int r1 = r12.e;
        if (r1 == 0) goto L20;
        this.i.setTextColor(r1);
    L21:
        this.r.setVisibility(8);
        F(r12.c);
        int r7 = r12.g;
        if (15 != r7) goto L24;
    L36:
        this.j.setVisibility(0);
        RecycleImageView r4 = this.j;
        int r8 = R.drawable.icon_group_host;
    L37:
        r4.setImageResource(r8);
    L39:
        if (r12.c.sex != 0) goto L41;
        this.k.setImageResource(R.drawable.icon_female);
        LinearLayout r9 = this.q;
        int r10 = R.drawable.bg_channel_online_age_and_sex_female;
    L42:
        r9.setBackgroundResource(r10);
        UserInfoKS r11 = r12.c;
        if (r11.hideLocation != 1) goto L45;
        String r13 = "";
    L49:
        this.l.setText(r13);
        this.p.setText(String.valueOf(com.yy.base.utils.m.e(r12.c.birthday)));
        this.t.setBackgroundDrawable(y.a(r12.m));
        List<h0> r14 = r12.i;
        if (r14 == null) goto L62;
        Iterator<h0> r15 = r14.iterator();
    L53:
        if (r15.hasNext() == false) goto L62;
        h0 r16 = r15.next();
        if (r16 == null) goto L53;
        String r17 = r16.g();
        Intrinsics.checkNotNullExpressionValue(r17, "honorBean.url");
        if (kotlin.text.h.y(r17, ".svga", false, 2, null) == false) goto L60;
        YYSvgaImageView r18 = new YYSvgaImageView(this.o);
        r18.setFillMode(SVGAImageView.FillMode.Forward);
        ViewGroup.LayoutParams r19 = new ViewGroup.LayoutParams(w0.d((r16.h() * 14) / r16.c()), w0.d(14.0f));
        FlowLayout r20 = this.n;
        r20.addView(r18, r20.getChildCount() - 2, r19);
        com.yy.framework.core.ui.svga.i.l(r18, r16.g(), new c(r18, r16));
        View.OnClickListener r21 = new e();
        View r22 = r18;
    L61:
        r22.setOnClickListener(r21);
        goto L53
    L60:
        RecycleImageView r23 = new RecycleImageView(this.o);
        ViewGroup.LayoutParams r24 = new ViewGroup.LayoutParams(w0.d((r16.h() * 14) / r16.c()), w0.d(14.0f));
        FlowLayout r25 = this.n;
        r25.addView(r23, r25.getChildCount() - 2, r24);
        com.yy.base.imageloader.g.Q(r23, r16.g());
        r21 = new f();
        r22 = r23;
    L62:
        G(r12);
        long r26 = r12.t;
        if (r26 <= 0) goto L66;
        this.d.o.setText(x0.l(R.string.tips_potential_contribution, new Object[]{String.valueOf(r26)}));
    L66:
        if (r12.u <= 0) goto L73;
        UserInfoKS r27 = r12.c;
        if (r27 != null) goto L70;
    L72:
        int r28 = r2 ^ 1;
        YYTextView r29 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r29, "binding.seatIndex");
        com.yy.weight.extensions.k.Y(r29);
        this.d.m.setText(String.valueOf(r12.u));
        this.d.m.getBackground().setLevel(r28);
        return;
    L70:
        if (r27.sex != ESexType.ESTFemale.getValue()) goto L72;
        r2 = 1;
        goto L72
    L73:
        YYTextView r110 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r110, "binding.seatIndex");
        com.yy.weight.extensions.k.E(r110);
        return;
    L45:
        if (p1.G(r11.lastLoginLocation) == false) goto L47;
        r13 = r12.c.lastLoginLocation;
        goto L49
    L47:
        r13 = x0.k(R.string.profile_no_location);
        goto L49
    L41:
        this.k.setImageResource(R.drawable.icon_male);
        r9 = this.q;
        r10 = R.drawable.bg_channel_online_age_and_sex_male;
        goto L42
    L24:
        if (r12.a == r12.b) goto L36;
        if (10 != r7) goto L30;
        this.j.setVisibility(0);
        r4 = this.j;
        r8 = R.drawable.icon_group_administrator;
        goto L37
    L30:
        if (r12.h == false) goto L35;
        this.j.setVisibility(0);
        if (r12.r == false) goto L34;
        r4 = this.j;
        r8 = R.drawable.icon_room_host;
        goto L37
    L34:
        r4 = this.j;
        r8 = R.drawable.icon_group_member;
        goto L37
    L35:
        this.j.setVisibility(8);
        goto L39
    L20:
        this.i.setTextColor(this.g);
        goto L21
    L8:
        this.d.b().setBackgroundDrawable(null);
        goto L9
    }

    public final void G(@NotNull final com.yy.hiyo.channel.component.invite.base.b r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        if (r6.p == false) goto L6;
        this.m.setText(x0.k(R.string.tips_potential_mention));
        com.yy.weight.extensions.k.Y(this.m);
        YYTextView r0 = this.m;
        View.OnClickListener r1 = new h(this, r6);
    L5:
        r0.setOnClickListener(r1);
        return;
    L6:
        int r2 = r6.f;
        if (r2 != 1) goto L10;
        com.yy.weight.extensions.k.Y(this.m);
        this.m.setText(R.string.invited);
    L9:
        this.m.setOnClickListener(null);
        return;
    L10:
        if (r2 == 0) goto L12;
        return;
    L12:
        if (ChannelDefine.i(r6.k) == true) goto L27;
        com.yy.hiyo.channel.base.l r3 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r3 == null) goto L23;
        String r4 = r6.v;
        if (r4 != null) goto L18;
        r4 = "";
    L18:
        com.yy.hiyo.channel.base.service.j r5 = r3.tm(r4);
        if (r5 == null) goto L23;
        d1 r7 = r5.t3();
        if (r7 == null) goto L23;
        Boolean r8 = Boolean.valueOf(r7.O(com.yy.appbase.account.b.n()));
    L25:
        if (com.yy.appbase.extension.a.a(r8) == false) goto L27;
        com.yy.weight.extensions.k.Y(this.m);
        this.m.setText(R.string.btn_profile_card_sit);
        r0 = this.m;
        r1 = new i(this, r6);
    L23:
        r8 = null;
    L27:
        com.yy.weight.extensions.k.E(this.m);
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(getData().v);
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L9;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L9;
        String r3 = r2.getId();
    L10:
        o.j(r3, getData().v, getAdapterPosition(), getData().p, getData().a);
        return;
    L9:
        r3 = null;
        goto L10
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        C((com.yy.hiyo.channel.component.invite.base.b) r1);
    }
}
