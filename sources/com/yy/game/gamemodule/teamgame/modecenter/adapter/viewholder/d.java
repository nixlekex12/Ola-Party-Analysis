package com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.FontUtils;
import com.yy.game.gamemodule.teamgame.teammatch.module.TeamInviteServicesController;
import com.yy.hiyo.game.base.teamgame.InviteFriendData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class d extends b<com.yy.game.gamemodule.teamgame.modecenter.model.d> {
    private TextView c;
    private RecyclerView d;
    private com.yy.game.gamemodule.teamgame.modecenter.adapter.a f;
    private View g;
    private List<String> h;

    private d(View r4) {
        super(r4);
        this.c = (TextView) r4.findViewById(R.id.tv_title);
        this.d = (RecyclerView) r4.findViewById(R.id.invite_icon_list);
        this.g = r4.findViewById(R.id.bg_base);
        FontUtils.d(this.c, FontUtils.a(r4.getContext(), FontUtils.FontType.WenYueXinQingNianTi));
        this.f = new com.yy.game.gamemodule.teamgame.modecenter.adapter.a();
        this.d.setLayoutManager(new LinearLayoutManager(r4.getContext(), 0, false));
        this.d.setAdapter(this.f);
    }

    public static d w(ViewGroup r3) {
        View r4 = LayoutInflater.from(r3.getContext()).inflate(R.layout.view_card_list_invite_item, r3, false);
        if ((r4.getLayoutParams() instanceof FlexboxLayoutManager.LayoutParams) == false) goto L6;
        ((FlexboxLayoutManager.LayoutParams) r4.getLayoutParams()).setFlexBasisPercent(0.998f);
    L6:
        return new d(r4);
    }

    private com.yy.game.gamemodule.teamgame.modecenter.model.j x(String r2) {
        if ("Facebook".equals(r2) == false) goto L7;
        return new com.yy.game.gamemodule.teamgame.modecenter.model.j(1);
    L7:
        if ("Line".equals(r2) == false) goto L11;
        return new com.yy.game.gamemodule.teamgame.modecenter.model.j(2);
    L11:
        if ("Whatsapp".equals(r2) == false) goto L15;
        return new com.yy.game.gamemodule.teamgame.modecenter.model.j(3);
    L15:
        if ("Messenger".equals(r2) == false) goto L19;
        return new com.yy.game.gamemodule.teamgame.modecenter.model.j(4);
    L19:
        if ("vk".equals(r2) == true) goto L21;
        return null;
    L21:
        return new com.yy.game.gamemodule.teamgame.modecenter.model.j(5);
    }

    @KvoMethodAnnotation(name = "friends", sourceClass = TeamInviteServicesController.InviteFriendContainer.class, thread = 1)
    public void onInviteFriendsChange(com.yy.base.event.kvo.b r5) {
        List r6 = (List) r5.n(new ArrayList());
        if (r6 != null) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L13;
        InviteFriendData r1 = (InviteFriendData) r7.next();
        com.yy.appbase.kvo.a r2 = r1.mFriends;
        if (r2 == null) goto L7;
        if (r2.m() == false) goto L7;
        r0.add(r1);
        goto L7
    L13:
        ArrayList r8 = new ArrayList(4);
        if (r0.size() != 0) goto L27;
        List<String> r3 = this.h;
        if (r3 == null) goto L37;
        Iterator<String> r4 = r3.iterator();
    L19:
        if (r4.hasNext() == false) goto L37;
        com.yy.game.gamemodule.teamgame.modecenter.model.j r9 = x(r4.next());
        if (r9 == null) goto L24;
        r8.add(r9);
    L24:
        if (r8.size() < 4) goto L19;
    L37:
        this.f.setData(r8);
        return;
    L27:
        if (r0.size() > 4) goto L32;
        Iterator r10 = r0.iterator();
    L30:
        if (r10.hasNext() == false) goto L37;
        r8.add(new com.yy.game.gamemodule.teamgame.modecenter.model.b((InviteFriendData) r10.next()));
        goto L30
    L32:
        int r11 = 0;
    L34:
        if (r11 >= 3) goto L36;
        r8.add(new com.yy.game.gamemodule.teamgame.modecenter.model.b((InviteFriendData) r0.get(r11)));
        r11 = r11 + 1;
        goto L34
    L36:
        r8.add(new com.yy.game.gamemodule.teamgame.modecenter.model.i(r0.size()));
        goto L37
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.adapter.viewholder.a
    public /* bridge */ /* synthetic */ void t(Object r1) {
        v((com.yy.game.gamemodule.teamgame.modecenter.model.d) r1);
    }

    public void v(com.yy.game.gamemodule.teamgame.modecenter.model.d r3) {
        if (r3.c() == null) goto L5;
        List<String> r0 = r3.c().shareType;
    L6:
        this.h = r0;
        this.g.setBackgroundResource(R.drawable.shape_invite_card_bg);
        com.yy.base.event.kvo.a.a(r3.b(), this, "onInviteFriendsChange");
        return;
    L5:
        r0 = null;
        goto L6
    }
}
