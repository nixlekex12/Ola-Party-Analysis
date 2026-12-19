package com.yy.hiyo.channel.component.invite.online;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.util.y;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.UserTagSource;
import com.yy.hiyo.channel.base.bean.d2;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.channel.base.bean.h0;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GameOpenChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameChannelInfoPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.IGameChannelFollowView;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.ChannelUserStatusInfo;
import com.yy.weight.FlowLayout;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.mgr.ComerFlag;

/* JADX INFO: loaded from: classes6.dex */
public class b extends YYConstraintLayout implements com.yy.hiyo.channel.component.seat.holder.a<com.yy.hiyo.channel.component.invite.base.b> {
    public static final String y = null;
    private static final int z = 0;
    private CircleImageView d;
    private YYTextView f;
    private RecycleImageView g;
    private RecycleImageView h;
    private YYTextView i;
    private YYTextView j;
    private f k;
    private com.yy.hiyo.channel.component.invite.base.b l;
    private FlowLayout m;
    private final Context n;
    private com.yy.hiyo.channel.component.invite.online.c o;
    private YYTextView p;
    private LinearLayout q;
    private RecycleImageView r;
    private YYFrameLayout s;
    private com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d t;
    private UserTagsLayout u;
    private RecycleImageView v;
    private YYTextView w;
    private IGameChannelFollowView x;

    class a implements com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d.b {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d.b
        public /* synthetic */ void a() {
            com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.e.a(this);
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d.b
        public com.yy.hiyo.mvp.base.h b() {
            if (b.s3(this.a) != null) goto L5;
            return null;
        L5:
            return b.s3(this.a).getMvpContext();
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d.b
        public void c() {
            if (b.t3(this.a).f() == false) goto L14;
            IGameChannelFollowView.EntryType r0 = b.u3(this.a).a();
            if (b.v3(this.a) != null) goto L7;
        L13:
            View r1 = b.u3(this.a).getView();
            int r2 = 0;
        L15:
            r1.setVisibility(r2);
            return;
        L7:
            if (r0 != IGameChannelFollowView.EntryType.GAME) goto L11;
            com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "online_enter_channel_but_show").p("room_id", b.w3(this.a));
            StringBuilder r4 = new StringBuilder();
        L9:
            r4.append(b.v3(this.a).a);
            r4.append("");
            com.yy.yylite.commonbase.hiido.i.O(r3.p("other_uid", r4.toString()));
            goto L13
        L11:
            if (r0 != IGameChannelFollowView.EntryType.ROOM) goto L13;
            r3 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "online_enter_game_but_show").p("room_id", b.w3(this.a));
            r4 = new StringBuilder();
            goto L9
        L14:
            r1 = b.u3(this.a).getView();
            r2 = 8;
            goto L15
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d.b
        public boolean r() {
            if (b.s3(this.a) != null) goto L5;
        L9:
            return false;
        L5:
            if (b.s3(this.a).getMvpContext() == null) goto L9;
            if (((GameOpenChannelPresenter) b.s3(this.a).getMvpContext().getPresenter(GameOpenChannelPresenter.class)).jf() == false) goto L9;
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.online.b$b, reason: collision with other inner class name */
    class ViewOnClickListenerC1309b implements View.OnClickListener {
        final /* synthetic */ b a;

        ViewOnClickListenerC1309b(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (b.v3(this.a) == null) goto L6;
            b.y3(this.a).a(b.v3(this.a));
            return;
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ YYSvgaImageView a;
        final /* synthetic */ h0 b;
        final /* synthetic */ b c;

        c(b r1, YYSvgaImageView r2, h0 r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r5) {
            com.yy.base.logger.m.d(b.y, "loadSvga failed,url:%s,exception:%s", new Object[]{this.b.g(), r5.toString()});
            this.a.I();
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            if (r2 == null) goto L5;
            com.opensource.svgaplayer.h r0 = new com.opensource.svgaplayer.h(r2);
            this.a.setImageDrawable(r0);
            this.a.A();
            return;
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            b.s3(this.a);
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            b.s3(this.a);
        }
    }

    public interface f {
        void a(com.yy.hiyo.channel.component.invite.base.b r1);

        void b(com.yy.hiyo.channel.component.invite.base.b r1, TextView r2);
    }

    static {
        y = b.class.getSimpleName();
        z = Color.parseColor("#0b0505");
    }

    b(Context r1) {
        super(r1);
        this.n = r1;
        z3(null);
    }

    private /* synthetic */ void B3(View r4) {
        com.yy.hiyo.user.base.service.a r5 = (com.yy.hiyo.user.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.a.class);
        if (r5 == null) goto L6;
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(this.n);
        r0.x(r5.rM(new com.yy.hiyo.user.base.basic.c(), r0, 4));
        return;
    }

    private String getChannelId() {
        com.yy.hiyo.channel.component.invite.online.c r0 = this.o;
        if (r0 == null) goto L10;
        com.yy.hiyo.mvp.base.h r1 = r0.getMvpContext();
        if (r1 == null) goto L12;
        InvitePresenter r2 = (InvitePresenter) r1.getPresenter(InvitePresenter.class);
        if (r2 != null) goto L9;
        return "";
    L9:
        return r2.e();
    L12:
        return "";
    L10:
        return "";
    }

    private boolean getIsInNewUserTest() {
        com.yy.hiyo.channel.component.invite.online.c r0 = this.o;
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.service.j r1 = r0.b();
        if (r1 != null) goto L7;
        return false;
    L7:
        return !r1.w3().oc();
    L8:
        return false;
    }

    private String getPluginId() {
        com.yy.hiyo.channel.component.invite.online.c r0 = this.o;
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r1 = r0.b();
        if (r1 != null) goto L7;
        return "";
    L7:
        if (r1.R2().yf() != null) goto L9;
        return "";
    L9:
        return r1.R2().yf().getPluginId();
    L10:
        return "";
    }

    public static /* synthetic */ void r3(b r0, View r1) {
        r0.B3(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.invite.online.c s3(b r0) {
        return r0.o;
    }

    private void setNationFlag(UserInfoKS r3) {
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

    static /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d t3(b r0) {
        return r0.t;
    }

    static /* synthetic */ IGameChannelFollowView u3(b r0) {
        return r0.x;
    }

    static /* synthetic */ com.yy.hiyo.channel.component.invite.base.b v3(b r0) {
        return r0.l;
    }

    static /* synthetic */ String w3(b r0) {
        return r0.getChannelId();
    }

    static /* synthetic */ f y3(b r0) {
        return r0.k;
    }

    public void C3(com.yy.hiyo.channel.component.invite.base.b r3) {
        f r0 = this.k;
        if (r0 == null) goto L6;
        r0.b(r3, this.j);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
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
    /* JADX INFO: renamed from: setData, reason: avoid collision after fix types in other method */
    public void setData2(com.yy.hiyo.channel.component.invite.base.b r25) {
        if (r25 != null) goto L5;
        return;
    L5:
        if (r25.c != null) goto L8;
        return;
    L8:
        if (r25.d == false) goto L10;
        Drawable r2 = ContextCompat.getDrawable(getContext(), R.drawable.vip_seat_item_bg);
    L11:
        setBackgroundDrawable(r2);
        this.m.removeAllViews();
        this.m.addView(this.r);
        this.m.addView(this.g);
        this.m.addView(this.u);
        this.m.addView(this.q);
        this.m.addView(this.i);
        this.l = r25;
        String r3 = "";
        if (getIsInNewUserTest() == true) goto L14;
        this.u.t(r25.j, UserTagLocation.LOCATION_MEMBER.getLocation(), r25.a, com.yy.appbase.f.m);
    L24:
        int r4 = 0;
    L26:
        if (r4 >= this.u.getChildCount()) goto L32;
        LinearLayout.LayoutParams r6 = (LinearLayout.LayoutParams) this.u.getChildAt(r4).getLayoutParams();
        if (r4 != (this.u.getChildCount() - 1)) goto L30;
        r6.rightMargin = 0;
    L31:
        r4 = r4 + 1;
        goto L26
    L30:
        r6.rightMargin = com.yy.appbase.f.E;
        goto L31
    L32:
        com.yy.base.logger.m.l("OnlineItemView", "uid: %s,nick: %s,role type: %s", new Object[]{Long.valueOf(r25.a), r25.c.nick, Integer.valueOf(r25.g)});
        com.yy.base.imageloader.g.S(this.d, r25.c.avatar + x1.s(75), 0, com.yy.appbase.ui.utils.b.a(r25.c.sex));
        this.f.setText(r25.c.nick);
        int r5 = r25.e;
        if (r5 == 0) goto L35;
        this.f.setTextColor(r5);
    L36:
        this.r.setVisibility(8);
        setNationFlag(r25.c);
        RecycleImageView r7 = this.g;
        if (r7 == null) goto L55;
        int r8 = r25.g;
        if (15 != r8) goto L41;
    L53:
        r7.setVisibility(0);
        RecycleImageView r9 = this.g;
        int r10 = R.drawable.icon_group_host;
    L54:
        r9.setImageResource(r10);
        goto L55
    L41:
        if (r25.a == r25.b) goto L53;
        if (10 != r8) goto L47;
        r7.setVisibility(0);
        r9 = this.g;
        r10 = R.drawable.icon_group_administrator;
        goto L54
    L47:
        if (r25.h == false) goto L52;
        r7.setVisibility(0);
        if (r25.r == false) goto L51;
        r9 = this.g;
        r10 = R.drawable.icon_room_host;
        goto L54
    L51:
        r9 = this.g;
        r10 = R.drawable.icon_group_member;
        goto L54
    L52:
        r7.setVisibility(8);
    L55:
        RecycleImageView r11 = this.h;
        if (r11 == null) goto L71;
        UserInfoKS r12 = r25.c;
        long r13 = r12.flatBit;
        if (r13 <= 0) goto L66;
        if ((r13 & 2) != 2) goto L66;
        if (com.yy.appbase.account.b.n() != r25.c.uid) goto L64;
        this.q.setVisibility(0);
        this.q.setBackgroundResource(R.drawable.profile_gender_undefined);
        this.h.setImageResource(R.drawable.icon_gender_undefined);
        this.p.setText(x0.k(R.string.text_gender_undefined));
        this.p.setTextColor(x0.b(R.color.color_999999));
        this.q.setOnClickListener(new com.yy.hiyo.channel.component.invite.online.a(this));
        goto L71
    L64:
        this.q.setVisibility(8);
    L66:
        if (r12.sex != 0) goto L68;
        r11.setImageResource(R.drawable.icon_female);
        LinearLayout r14 = this.q;
        int r15 = R.drawable.bg_channel_online_age_and_sex_female;
    L69:
        r14.setBackgroundResource(r15);
        this.p.setText(String.valueOf(com.yy.base.utils.m.e(r25.c.birthday)));
        goto L71
    L68:
        r11.setImageResource(R.drawable.icon_male);
        r14 = this.q;
        r15 = R.drawable.bg_channel_online_age_and_sex_male;
    L71:
        if (this.i == null) goto L79;
        UserInfoKS r16 = r25.c;
        if (r16.hideLocation != 1) goto L75;
    L78:
        this.i.setText(r3);
        goto L79
    L75:
        if (p1.G(r16.lastLoginLocation) == false) goto L77;
        r3 = r25.c.lastLoginLocation;
        goto L78
    L77:
        r3 = x0.k(R.string.profile_no_location);
    L79:
        this.v.setBackgroundDrawable(y.a(r25.m));
        if (this.m == null) goto L94;
        List<h0> r17 = r25.i;
        if (r17 == null) goto L94;
        Iterator<h0> r18 = r17.iterator();
    L85:
        if (r18.hasNext() == false) goto L94;
        h0 r19 = r18.next();
        if (r19 == null) goto L85;
        if (r19.g().endsWith(".svga") == false) goto L92;
        YYSvgaImageView r20 = new YYSvgaImageView(this.n);
        r20.setFillMode(SVGAImageView.FillMode.Forward);
        ViewGroup.LayoutParams r21 = new ViewGroup.LayoutParams(w0.d((r19.h() * 14) / r19.c()), w0.d(14.0f));
        FlowLayout r22 = this.m;
        r22.addView(r20, r22.getChildCount() - 2, r21);
        com.yy.framework.core.ui.svga.i.l(r20, r19.g(), new c(this, r20, r19));
        View.OnClickListener r23 = new d(this);
        View r24 = r20;
    L93:
        r24.setOnClickListener(r23);
        goto L85
    L92:
        RecycleImageView r26 = new RecycleImageView(this.n);
        ViewGroup.LayoutParams r27 = new ViewGroup.LayoutParams(w0.d((r19.h() * 14) / r19.c()), w0.d(14.0f));
        FlowLayout r28 = this.m;
        r28.addView(r26, r28.getChildCount() - 2, r27);
        com.yy.base.imageloader.g.Q(r26, r19.g());
        r23 = new e(this);
        r24 = r26;
    L94:
        com.yy.hiyo.channel.component.invite.online.c r29 = this.o;
        if (r29 == null) goto L97;
        r25.x = r29.c();
    L97:
        C3(r25);
        com.yy.hiyo.channel.component.invite.online.c r30 = this.o;
        if (r30 == null) goto L107;
        com.yy.hiyo.mvp.base.h r31 = r30.getMvpContext();
        if (r31 == null) goto L107;
        if ((r31 instanceof com.yy.hiyo.channel.cbase.context.c) == false) goto L107;
        ChannelUserStatusInfo r32 = ((GameChannelInfoPresenter) r31.getPresenter(GameChannelInfoPresenter.class)).kf(r25.a);
        this.t.e(r32);
        if (ChannelDefine.b(((com.yy.hiyo.channel.cbase.context.c) r31).getChannel().R2().yf().mode) == false) goto L107;
        r32.setChannelId(r25.n);
    L107:
        if (r25.s != ComerFlag.CF_FIRST_RECHARGE.getValue()) goto L119;
        this.w.setVisibility(0);
        return;
    L119:
        return;
    L35:
        this.f.setTextColor(z);
        goto L36
    L14:
        if (r25.w != 1) goto L22;
        ArrayList r33 = new ArrayList(r25.j);
        e2 r34 = new e2(new d2.a(0, 0, "", "", "", "", "", ""), "", "", 0);
        r34.f(true);
        r33.add(0, r34);
        this.u.t(r33, UserTagLocation.LOCATION_MEMBER.getLocation(), r25.a, com.yy.appbase.f.m);
        com.yy.hiyo.channel.component.invite.online.c r35 = this.o;
        if (r35 != null) goto L18;
    L20:
        int r36 = 5;
    L21:
        com.yy.hiyo.channel.base.hiido.c.a.g(r36, r25.a, getChannelId(), getPluginId());
        goto L24
    L18:
        if (r35.c() == false) goto L20;
        r36 = 4;
        goto L21
    L22:
        this.u.t(r25.j, UserTagLocation.LOCATION_MEMBER.getLocation(), r25.a, com.yy.appbase.f.m);
        goto L24
    L10:
        r2 = null;
        goto L11
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.a
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.component.invite.base.b r1) {
        setData2(r1);
    }

    public void setItemListener(f r1) {
        this.k = r1;
    }

    public void setOnlineListCallback(com.yy.hiyo.channel.component.invite.online.c r1) {
        this.o = r1;
    }

    public void z3(@Nullable AttributeSet r4) {
        View.inflate(getContext(), R.layout.room_online_list_item_channel, this);
        setMinHeight(w0.d(75.0f));
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.d = (CircleImageView) findViewById(R.id.avatar);
        this.f = (YYTextView) findViewById(R.id.nick_name);
        this.g = (RecycleImageView) findViewById(R.id.iv_role);
        this.v = (RecycleImageView) findViewById(R.id.iv_status_badge);
        this.h = (RecycleImageView) findViewById(R.id.iv_gender);
        this.q = (LinearLayout) findViewById(R.id.ll_gender_and_age);
        this.p = (YYTextView) findViewById(R.id.tv_age);
        this.i = (YYTextView) findViewById(R.id.tv_location);
        this.j = (YYTextView) findViewById(R.id.action_btn);
        this.m = (FlowLayout) findViewById(R.id.fl_medals);
        this.r = (RecycleImageView) findViewById(R.id.iv_nation_flag);
        this.s = (YYFrameLayout) findViewById(R.id.channel_status_container);
        UserTagsLayout r5 = (UserTagsLayout) findViewById(R.id.userTagLayout);
        this.u = r5;
        r5.setClickSource(UserTagSource.ONLINE_MEMBER);
        this.w = (YYTextView) findViewById(R.id.charge_tag);
        IGameChannelFollowView r6 = com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d.h(IGameChannelFollowView.ViewType.ONLINE_LIST);
        this.x = r6;
        r6.getView().setVisibility(8);
        this.s.addView(this.x.getView(), new FrameLayout.LayoutParams(-1, -1));
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d r7 = new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.d(new a(this));
        this.t = r7;
        r7.i(this.x);
        setOnClickListener(new ViewOnClickListenerC1309b(this));
        if (e0.i() == false) goto L6;
        this.m.setRtl(true);
        return;
    }
}
