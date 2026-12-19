package com.yy.game.gamemodule.teamgame.modecenter.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.m;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.g0;
import com.yy.game.gamemodule.teamgame.modecenter.adapter.b;
import com.yy.game.gamemodule.teamgame.modecenter.model.c;
import com.yy.game.gamemodule.teamgame.modecenter.model.f;
import com.yy.game.gamemodule.teamgame.modecenter.model.h;
import com.yy.game.gamemodule.teamgame.modecenter.model.k;
import com.yy.game.gamemodule.teamgame.teammatch.module.TeamInviteServicesController;
import com.yy.hiyo.game.base.config.GameShareConfig;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.teamgame.IInviteCallback;
import com.yy.hiyo.game.base.teamgame.InviteEntrance;
import com.yy.hiyo.game.base.teamgame.InviteEntranceItem;
import com.yy.hiyo.game.base.teamgame.InviteFriendData;
import com.yy.hiyo.game.base.teamgame.InviteFriendItem;
import com.yy.hiyo.game.base.teamgame.InviteItem;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ModeCenterWindow extends AbsModeCenterWindow implements View.OnClickListener, IInviteCallback, b.c {
    private final String a;
    private a b;
    private View c;
    private RecycleImageView d;
    private View f;
    private RecyclerView g;
    private RecyclerView h;
    private ImageView i;
    private ImageView j;
    private TextView k;
    private ImageView l;
    private TextView m;
    private TextView n;
    private RoundImageView o;
    private RoundImageView p;
    private View q;
    private TextView r;
    private TextView s;
    private View t;
    private View u;
    private com.yy.game.gamemodule.teamgame.helper.a v;
    private b w;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.a x;
    private c y;

    public ModeCenterWindow(Context r1, g0 r2, String r3) {
        super(r1, r2, r3);
        this.a = "ModeCenterWindow";
        if ((r2 instanceof a) == false) goto L5;
        this.b = (a) r2;
    L5:
        Ec();
        setNeedFullScreen(true);
        Ic();
    }

    private void Cc() {
        c r0 = this.y;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.a() != null) goto L8;
        return;
    L8:
        com.yy.base.event.kvo.a.a(this.y.a(), this, "onInviteFriendsChange");
    }

    private void Ec() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.mode_center_layout, getBaseLayer());
        this.c = r0;
        this.d = (RecycleImageView) r0.findViewById(R.id.iv_bg);
        this.f = this.c.findViewById(R.id.view_bg_color);
        this.g = (RecyclerView) this.c.findViewById(R.id.rv_mode_list);
        this.h = (RecyclerView) this.c.findViewById(R.id.rv_invite);
        this.i = (ImageView) this.c.findViewById(R.id.iv_back);
        this.j = (ImageView) this.c.findViewById(R.id.iv_rules);
        this.k = (TextView) this.c.findViewById(R.id.tv_invite_title);
        this.n = (TextView) this.c.findViewById(R.id.tv_name);
        this.m = (TextView) this.c.findViewById(R.id.tv_age);
        this.l = (ImageView) this.c.findViewById(R.id.iv_sex);
        this.o = (RoundImageView) this.c.findViewById(R.id.iv_avatar);
        this.p = (RoundImageView) this.c.findViewById(R.id.iv_avatar_bg);
        this.q = this.c.findViewById(R.id.ll_info);
        this.r = (TextView) this.c.findViewById(R.id.tv_win_count);
        this.s = (TextView) this.c.findViewById(R.id.tv_play_count);
        this.u = this.c.findViewById(R.id.rule_guide_tip);
        this.t = this.c.findViewById(R.id.rule_guide_cover);
        FontUtils.d(this.k, FontUtils.a(getContext(), FontUtils.FontType.WenYueXinQingNianTi));
        this.d.getLayoutParams().height = w0.j(getContext());
        b r1 = new b();
        this.w = r1;
        r1.A(this);
        this.w.x(this.g);
    }

    private void Ic() {
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
    }

    private void Jc(List<InviteItem> r5) {
        if (this.x != null) goto L6;
        com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.a r0 = new com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.a();
        this.x = r0;
        r0.setCallback(this);
        this.h.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.h.setAdapter(this.x);
    L6:
        if (this.k.getVisibility() == 0) goto L8;
        this.k.setVisibility(0);
    L8:
        this.x.setDatas(r5);
    }

    private void Kc() {
        c r0 = this.y;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.a() != null) goto L8;
        return;
    L8:
        com.yy.base.event.kvo.a.h(this.y.a(), this, "onInviteFriendsChange");
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.AbsModeCenterWindow
    public void Ac() {
        if (this.v != null) goto L5;
        this.v = new com.yy.game.gamemodule.teamgame.helper.a(this.j, this.t, this.u);
    L5:
        this.v.i();
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.AbsModeCenterWindow
    public void Bc() {
        com.yy.game.gamemodule.teamgame.helper.a r0 = this.v;
        if (r0 == null) goto L6;
        r0.j();
        return;
    }

    public void Fc() {
        c r0 = this.y;
        if (r0 != null) goto L5;
        return;
    L5:
        List<InviteFriendData> r1 = r0.a().friends;
        GameShareConfig r2 = this.y.b();
        ArrayList r3 = new ArrayList();
        if (r1 == null) goto L16;
        int r5 = 0;
        int r6 = 0;
    L9:
        if (r5 >= r1.size()) goto L18;
        InviteFriendData r7 = r1.get(r5);
        if (r7.mFriends.m() == false) goto L15;
        r6 = r6 + 1;
        if (r6 > 6) goto L15;
        r3.add(new InviteFriendItem(r7));
    L15:
        r5 = r5 + 1;
    L18:
        if (r6 <= 6) goto L20;
        String r4 = x0.l(R.string.x_online, new Object[]{Integer.valueOf(r6)});
    L21:
        r3.add(new InviteEntranceItem(new InviteEntrance(0, r4)));
        if (r2 == null) goto L46;
        List<String> r8 = r2.shareType;
        if (r8 == null) goto L46;
        if (r8.isEmpty() == true) goto L46;
        Iterator<String> r9 = r2.shareType.iterator();
    L29:
        if (r9.hasNext() == false) goto L46;
        String r10 = r9.next();
        if (r10.equals("Whatsapp") == true) goto L32;
        if (r10.equals("Messenger") == true) goto L36;
        if (r10.equals("Line") == true) goto L39;
        if (r10.equals("Facebook") == true) goto L42;
        if (r10.equals("vk") == false) goto L29;
        InviteEntranceItem r11 = new InviteEntranceItem(new InviteEntrance(5));
    L33:
        r3.add(r11);
        goto L29
    L42:
        r11 = new InviteEntranceItem(new InviteEntrance(1));
        goto L33
    L39:
        r11 = new InviteEntranceItem(new InviteEntrance(2));
        goto L33
    L36:
        r11 = new InviteEntranceItem(new InviteEntrance(4));
        goto L33
    L32:
        r11 = new InviteEntranceItem(new InviteEntrance(3));
    L46:
        Jc(r3);
        return;
    L20:
        r4 = "";
        goto L21
    L16:
        r6 = 0;
        goto L18
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.adapter.b.c
    public void R2(com.yy.game.gamemodule.teamgame.modecenter.model.a r2) {
        a r0 = this.b;
        if (r0 == null) goto L6;
        r0.R2(r2);
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        int r3 = r2.getId();
        if (r3 != R.id.iv_back) goto L8;
        a r4 = this.b;
        if (r4 == null) goto L13;
        r4.v();
        return;
    L13:
        return;
    L8:
        if (r3 != R.id.iv_rules) goto L15;
        a r5 = this.b;
        if (r5 == null) goto L16;
        r5.A0();
        return;
    L16:
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        Kc();
    }

    @Override // com.yy.hiyo.game.base.teamgame.IInviteCallback
    public void onHagoClick() {
        a r0 = this.b;
        if (r0 == null) goto L6;
        r0.onHagoClick();
        return;
    }

    @Override // com.yy.hiyo.game.base.teamgame.IInviteCallback
    public void onInviteClick(InviteFriendData r2) {
        a r0 = this.b;
        if (r0 == null) goto L6;
        r0.onInviteClick(r2);
        return;
    }

    @KvoMethodAnnotation(name = "friends", sourceClass = TeamInviteServicesController.InviteFriendContainer.class, thread = 1)
    public void onInviteFriendsChange(com.yy.base.event.kvo.b r1) {
        Fc();
    }

    @Override // com.yy.hiyo.game.base.teamgame.IInviteCallback
    public void onSharePlatformClick(int r2) {
        a r0 = this.b;
        if (r0 == null) goto L6;
        r0.onSharePlatformClick(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.AbsModeCenterWindow
    public void setGuideVisiable(boolean r2) {
        if (r2 == false) goto L4;
        ImageView r3 = this.j;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.j;
        r0 = 8;
        goto L5
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.AbsModeCenterWindow
    public void setUserInfo(UserInfoKS r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        this.n.setText(r5.nick);
        this.m.setText("" + m.e(r5.birthday));
        if (r5.sex != 0) goto L7;
        int r0 = -1223571;
        ImageView r1 = this.l;
        int r2 = R.drawable.ic_sex_fenale;
    L8:
        r1.setImageResource(r2);
        this.p.setImageDrawable(new ColorDrawable(r0));
        g.S(this.o, r5.avatar + x1.s(75), 0, com.yy.appbase.ui.utils.b.a(r5.sex));
        if ((this.q.getBackground() instanceof GradientDrawable) == false) goto L12;
        ((GradientDrawable) this.q.getBackground()).setColor(r0);
        return;
    L12:
        return;
    L7:
        r0 = -12749584;
        r1 = this.l;
        r2 = R.drawable.ic_sex_male;
        goto L8
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.AbsModeCenterWindow
    public void uc(String r2, String r3) {
        int r4 = Color.parseColor(r2);     // Catch: Exception -> L4
    L6:
        this.f.setBackgroundColor(r4);
        this.d.l(false);
        g.Q(this.d, r3);
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("ModeCenterWindow", e);
        r4 = -15721400;
        goto L6
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.AbsModeCenterWindow
    public void wc(List<GameModeInfo> r5, c r6) {
        ArrayList r0 = new ArrayList();
        r0.add(new k(x0.k(R.string.short_title_match_to_play)));
        if (r5 == null) goto L18;
        Iterator<GameModeInfo> r7 = r5.iterator();
    L6:
        if (r7.hasNext() == false) goto L18;
        GameModeInfo r1 = r7.next();
        if (r1.getCardType() != 1) goto L11;
        f r2 = new com.yy.game.gamemodule.teamgame.modecenter.model.g(r1);
    L14:
        a r3 = this.b;
        if (r3 == null) goto L17;
        r3.CK(r2);
    L17:
        r0.add(r2);
        goto L6
    L11:
        if (r1.getCardType() != 2) goto L13;
        r2 = new h(r1);
        goto L14
    L13:
        r2 = new com.yy.game.gamemodule.teamgame.modecenter.model.g(r1);
    L18:
        this.y = r6;
        if (r6 == null) goto L21;
        Cc();
    L21:
        this.w.setData(r0);
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.AbsModeCenterWindow
    public void xc(int r4, int r5) {
        this.s.setText("" + r5);
        this.r.setText("" + r4);
    }
}
