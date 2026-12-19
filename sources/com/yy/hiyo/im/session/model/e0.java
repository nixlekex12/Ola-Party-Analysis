package com.yy.hiyo.im.session.model;

import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.k1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.cp.base.bean.CpModuleData;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public class e0 extends ChatSession<ImMessageDBBean> {
    private static final String c0 = null;
    private static final int d0 = 0;
    private RelationInfo V;
    private BlacklistInfo W;
    private WeakReference<com.yy.hiyo.im.session.interfaces.f> X;
    private volatile boolean Y;
    private int Z;
    private int a0;
    private final com.yy.base.event.kvo.helper.a b0;

    class a implements com.yy.base.callback.a<Spannable> {
        final /* synthetic */ e0 a;

        a(e0 r1) {
            this.a = r1;
        }

        public void a(Spannable r2) {
            this.a.t0(r2);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Spannable r1) {
            a(r1);
        }
    }

    static {
        c0 = x1.s(75);
        d0 = w0.d(25.0f);
    }

    public e0(ImMessageDBBean r5) {
        super(0, r5);
        this.b0 = new com.yy.base.event.kvo.helper.a(this);
        final long r0 = Q0();
        ServiceManagerProxy.d().d(com.yy.appbase.service.g0.class, new d0(this, r0));
    }

    public static /* synthetic */ void E0(e0 r0, com.yy.hiyo.cp.base.a r1) {
        r0.S0(r1);
    }

    public static /* synthetic */ void F0(e0 r0, long r1, com.yy.hiyo.relation.base.a r3) {
        r0.R0(r1, r3);
    }

    public static /* synthetic */ Unit G0(e0 r0, Spannable r1) {
        return r0.T0(r1);
    }

    public static /* synthetic */ void H0(e0 r0, long r1, com.yy.appbase.service.g0 r3) {
        r0.U0(r1, r3);
    }

    private void K0() {
        UserInfoKS r0 = this.s;
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.a.a(r0, this, "onUserInfoLoaded");
        com.yy.base.event.kvo.a.a(this.s, this, "onNickChange");
        com.yy.base.event.kvo.a.a(this.s, this, "onAvatarChange");
    }

    private String M0(ImMessageDBBean r8) {
        if (r8.getToUserId() != com.yy.appbase.account.b.n()) goto L5;
        boolean r0 = true;
    L6:
        String r9 = r8.getReserve2();
        if (r9.length() <= 12) goto L9;
        r9 = r9.substring(0, 12);
    L9:
        if (r0 == false) goto L12;
        return x0.l(R.string.tips_im_post_liked_by_other, new Object[]{""});
    L12:
        return x0.l(R.string.tips_im_like_other_post, new Object[]{r9});
    L5:
        r0 = false;
        goto L6
    }

    public static SpannableString O0(int r4) {
        SpannableString r0 = new SpannableString(" ");
        Drawable r5 = x0.e(com.yy.appbase.util.f.a.get(r4).intValue());
        if (r5 == null) goto L5;
        int r1 = d0;
        r5.setBounds(0, 0, r1, r1);
        r0.setSpan(new ImageSpan(r5), 0, 1, 17);
    L5:
        return r0;
    }

    private /* synthetic */ void R0(long r2, com.yy.hiyo.relation.base.a r4) {
        this.V = r4.zE(r2);
        this.W = r4.Wk(r2);
        com.yy.base.event.kvo.a.c(this.V, this);
        com.yy.base.event.kvo.a.c(this.W, this);
    }

    private /* synthetic */ void S0(com.yy.hiyo.cp.base.a r1) {
        com.yy.base.event.kvo.a.c(r1.Iq(), this);
    }

    private /* synthetic */ Unit T0(Spannable r1) {
        t0(r1);
        return null;
    }

    private /* synthetic */ void U0(long r1, com.yy.appbase.service.g0 r3) {
        z0(r3.u3(r1));
        K0();
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public CharSequence B() {
        if (z() == false) goto L9;
        if (E() <= 0) goto L9;
        return k1.a(new k1.b[]{new k1.c("[" + x0.l(R.string.im_channel_un_read_msg_count, new Object[]{Integer.valueOf(E())}) + "] ", -6710887), new k1.c(super.B(), -6710887)});
    L9:
        return super.B();
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void C0() {
        UserInfoKS r0 = this.s;
        if (r0 == null) goto L5;
        com.yy.base.event.kvo.a.e(r0, this);
        this.s = null;
    L5:
        RelationInfo r1 = this.V;
        if (r1 == null) goto L8;
        com.yy.base.event.kvo.a.e(r1, this);
        com.yy.base.event.kvo.a.e(this.W, this);
    L8:
        this.X = null;
        this.Y = false;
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
    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        ImMessageDBBean r0 = q();
        o0(r0.getSessionId());
        String r1 = r0.getContent();
        if (r0.getFromType() != 6) goto L5;
    L6:
        r1 = r0.getReserve1();
    L7:
        X0();
        t0(EmojiManager.INSTANCE.getExpressionString(r1));
        if (r0.getMsgType() == 101) goto L10;
    L12:
        String r6 = "";
        if (r0.getContentType() != 2) goto L16;
        String r2 = x0.k(R.string.img_tag);
        r0.setContent(r2);
        t0(r2);
    L45:
        if (r0.getMsgType() != 5) goto L49;
        SpannableString r3 = new SpannableString("[img] " + x0.k(R.string.like_profile_msg));
        Drawable r4 = x0.e(R.drawable.icon_favor_little);
        r4.setBounds(0, 0, r4.getIntrinsicWidth(), r4.getIntrinsicHeight());
        r3.setSpan(new ImageSpan(r4), 0, 5, 17);
        CharSequence r5 = r3;
    L47:
        t0(r5);
    L119:
        u0(r0.getSendTime());
        l0(r0.getSendTime());
        long r7 = Q0();
        setUid(r7);
        if (ChatSessionViewModel.D == r7) goto L127;
        if (r0.isSendByMe() == true) goto L130;
        if (r0.getMsgType() == 69) goto L130;
        x0(E() + 1);
    L130:
        if ((r0.getExtObj() instanceof Boolean) == true) goto L132;
    L134:
        W0(r0.getStrategyType());
        V0(r0.getNewGuideStrategyType());
        return;
    L132:
        if (((Boolean) r0.getExtObj()).booleanValue() == false) goto L134;
        x0(0);
        goto L134
    L127:
        if (E() == 0) goto L130;
        x0(0);
        goto L130
    L49:
        if (r0.getMsgType() != 30) goto L53;
        StringBuilder r8 = new StringBuilder();
        r8.append("[");
        String r9 = x0.k(R.string.title_room_list_title);
    L51:
        r8.append(r9);
        r8.append("]");
        r5 = r8.toString();
        goto L47
    L53:
        if (r0.getMsgType() != 23) goto L68;
        if ("base".equals(r0.getReserve3()) == false) goto L58;
        int r10 = R.string.subtitle_im_session_invitation_base_mode;
    L95:
        r5 = x0.k(r10);
        goto L47
    L58:
        if ("radio".equals(r0.getReserve3()) == false) goto L61;
        r10 = R.string.subtitle_im_session_invitation_live_mode;
        goto L95
    L61:
        if ("multivideo".equals(r0.getReserve3()) == false) goto L63;
    L66:
        r10 = R.string.subtitle_im_session_invitation_voice_mode;
        goto L95
    L63:
        if ("chat".equals(r0.getReserve3()) == true) goto L66;
        r8 = new StringBuilder();
        r8.append("[");
        r9 = x0.k(R.string.title_room_list_title);
        goto L51
    L68:
        if (r0.getMsgType() != 35) goto L71;
        r8 = new StringBuilder();
        r8.append("[");
        r9 = x0.k(R.string.title_im_list_show);
        goto L51
    L71:
        if (r0.getMsgType() != 41) goto L76;
        int r11 = R.string.title_audio_voice_tag;
    L73:
        String r12 = x0.k(r11);
    L74:
        r0.setContent(r12);
        r5 = r12;
        goto L47
    L76:
        if (r0.getMsgType() != 43) goto L79;
        r11 = R.string.title_big_emoji_tag;
        goto L73
    L79:
        if (r0.getMsgType() != 102) goto L82;
    L80:
        r5 = com.yy.hiyo.im.g.a.a(r0);
        goto L47
    L82:
        if (r0.getMsgType() != 59) goto L85;
        r5 = r0.getReserve1();
        goto L47
    L85:
        if (r0.getMsgType() != 57) goto L87;
    L118:
        t0("");
        goto L119
    L87:
        if (r0.getMsgType() == 68) goto L118;
        if (r0.getMsgType() != 69) goto L93;
        r12 = M0(r0);
        goto L74
    L93:
        if (r0.getMsgType() != 72) goto L97;
        r10 = R.string.im_game_card_outside;
        goto L95
    L97:
        if (r0.getMsgType() != 73) goto L100;
        r10 = R.string.im_invite_enter_team_up_room_outside;
        goto L95
    L100:
        if (r0.getMsgType() != 74) goto L103;
        r10 = R.string.im_create_team_up_channel_tips;
        goto L95
    L103:
        if (r0.getMsgType() != 78) goto L106;
        r10 = R.string.im_hago_official_tip_content;
        goto L95
    L106:
        if (r0.getMsgType() == 75) goto L80;
        if (r0.getMsgType() != 80) goto L119;
        if (r0.getGameState() != 3) goto L113;
        int r13 = R.string.tip_im_session_game_resule_win;
    L114:
        Object[] r14 = new Object[1];
        if (p1.G(r0.getSameCityLatLng()) == false) goto L117;
        r6 = r0.getSameCityLatLng();
    L117:
        r14[0] = r6;
        String r15 = x0.l(r13, r14);
        SpannableString r16 = new SpannableString("[img] " + r15);
        Drawable r17 = x0.e(R.drawable.icon_game_invite);
        r17.setBounds(0, 0, r17.getIntrinsicWidth(), r17.getIntrinsicHeight());
        r16.setSpan(new ImageSpan(r17), 0, 5, 17);
        r0.setContent(r15);
        t0(r16);
        goto L119
    L113:
        r13 = R.string.tip_im_session_game_resule_loser;
        goto L114
    L16:
        if (r0.getContentType() != 6) goto L32;
        if ((r0.getExtObj() instanceof Map) == false) goto L25;
        GameMessageModel r18 = (GameMessageModel) com.yy.base.utils.json.a.j(com.yy.base.utils.json.a.o(r0.getExtObj()), GameMessageModel.class);
        if (r18 == null) goto L25;
        if (TextUtils.isEmpty(r18.getGameName()) == true) goto L25;
        r0.setExtObj(r18);
    L25:
        if ((r0.getExtObj() instanceof GameMessageModel) == false) goto L45;
        if (r0.isSendByMe() == false) goto L29;
        int r19 = R.string.game_invite_tips;
    L30:
        String r20 = x0.l(r19, new Object[]{((GameMessageModel) r0.getExtObj()).getGameName()});
        SpannableString r21 = new SpannableString("[img] " + r20);
        Drawable r22 = x0.e(R.drawable.icon_game_invite);
        r22.setBounds(0, 0, r22.getIntrinsicWidth(), r22.getIntrinsicHeight());
        r21.setSpan(new ImageSpan(r22), 0, 5, 17);
        r0.setContent(r20);
        t0(r21);
        goto L45
    L29:
        r19 = R.string.invite_game;
        goto L30
    L32:
        if (r0.getContentType() != 11) goto L42;
        if ((r0.getExtObj() instanceof com.yy.hiyo.wallet.base.revenue.gift.bean.d) == false) goto L40;
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r23 = (com.yy.hiyo.wallet.base.revenue.gift.bean.d) r0.getExtObj();
        if (r23.p() != null) goto L38;
        String r24 = "";
    L39:
        J0(r24, r23.h().c());
        goto L45
    L38:
        r24 = r23.p().getStaticIcon();
        goto L39
    L40:
        com.yy.base.logger.m.l("SingleChatSession", "bindGiftMsg GiftBroResult is null ", new Object[0]);
        J0(r0.getReserve1(), p1.V(r0.getReserve2()));
        goto L45
    L42:
        if (r0.getContentType() != 20) goto L45;
        L0(r0);
        goto L45
    L10:
        if (TextUtils.isEmpty(r0.getContent()) == true) goto L12;
        t0(O0(p1.N(r0.getContent())));
        goto L12
    L5:
        if (r0.getFromType() != 7) goto L7;
        goto L6
    }

    public void I0(com.yy.hiyo.im.session.interfaces.f r5) {
        if (this.Y == false) goto L5;
        return;
    L5:
        this.Y = true;
        this.X = new WeakReference(r5);
        UserInfoKS r6 = this.s;
        if (r6 == null) goto L8;
        final long r0 = r6.uid;
    L9:
        ServiceManagerProxy.d().d(com.yy.hiyo.relation.base.a.class, new b0(this, r0));
        ServiceManagerProxy.d().d(com.yy.hiyo.cp.base.a.class, new c0(this));
        return;
    L8:
        r0 = Q0();
        goto L9
    }

    public void J0(String r12, int r13) {
        IChainSpan r4 = ChainSpan.L().w(x0.l(R.string.summary_im_send_gift, new Object[]{String.valueOf(r13)}), new Object[]{com.yy.weight.span.f.d().e(13).c(x0.b(R.color.grey_999999)).b()});
        String r6 = r12 + c0;
        int r8 = d0;
        r4.b("[gift]", r6, r8, r8, R.drawable.icon_gift_box, com.yy.weight.span.c.f()).z(new a(this)).build();
    }

    public void L0(ImMessageDBBean r6) {
        ChainSpan r0 = ChainSpan.L();
        String r1 = r6.getReserve4();
        if (r6.isSendByMe() == false) goto L5;
        String r2 = x0.l(R.string.im_send_gift, new Object[]{r1});
    L6:
        r0.append(r2);
        IChainSpan r3 = r0.d();
        String r7 = r6.getReserve1();
        int r4 = d0;
        r3.r(r7, r4, r4);
        r0.h(new a0(this));
        return;
    L5:
        r2 = x0.l(R.string.im_receive_gift, new Object[]{r1});
        goto L6
    }

    public int N0() {
        return this.a0;
    }

    public int P0() {
        return this.Z;
    }

    public long Q0() {
        ImMessageDBBean r0 = q();
        if (r0.isSendByMe() == false) goto L6;
        return r0.getToUserId();
    L6:
        return r0.getUid();
    }

    public void V0(int r1) {
        this.a0 = r1;
    }

    public void W0(int r1) {
        this.Z = r1;
    }

    public void X0() {
        T(0);
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r0 == null) goto L6;
        UserInfoKS r1 = r0.u3(Q0());
        Z(com.yy.appbase.ui.utils.b.a(r1.sex));
        v0(r1.nick);
        ArrayList r2 = new ArrayList(1);
        r2.add(r1.avatar);
        U(r2);
        return;
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public void onAvatarChange(com.yy.base.event.kvo.b r1) {
        if (r1.i() == false) goto L5;
        return;
    L5:
        X0();
    }

    @KvoMethodAnnotation(name = "kvo_cp_map", sourceClass = CpModuleData.class, thread = 1)
    public void onCpChange(com.yy.base.event.kvo.b r3) {
        ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.cp.base.a.class)).gg(Q0());
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
    public void onNickChange(com.yy.base.event.kvo.b r1) {
        if (r1.i() == false) goto L5;
        return;
    L5:
        X0();
    }

    @KvoMethodAnnotation(name = "finishAll", sourceClass = UserInfoKS.class, thread = 1)
    public void onUserInfoLoaded(com.yy.base.event.kvo.b r2) {
        X0();
        WeakReference<com.yy.hiyo.im.session.interfaces.f> r3 = this.X;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.get() == null) goto L9;
        this.X.get().n(this, c());
        return;
    }

    @KvoMethodAnnotation(name = "blacked", sourceClass = BlacklistInfo.class, thread = 1)
    public void updateBlack(com.yy.base.event.kvo.b r2) {
        WeakReference<com.yy.hiyo.im.session.interfaces.f> r0 = this.X;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.X.get().d(this, (BlacklistInfo) r2.t());
        return;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public void updateFollowStatus(com.yy.base.event.kvo.b r3) {
        RelationInfo r0 = (RelationInfo) r3.t();
        WeakReference<com.yy.hiyo.im.session.interfaces.f> r1 = this.X;
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.get() == null) goto L9;
        this.X.get().x(this, r0);
        this.X.get().j0(this, r0, (Relation) r3.p());
        return;
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void y0(int r2) {
        boolean r0 = true;
        if (r2 == 1) goto L6;
        r0 = false;
    L6:
        p0(r0);
        super.y0(r2);
    }
}
