package com.yy.game.gamemodule.teamgame.teammatch.module.panel;

import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.r;
import com.yy.game.gamemodule.teamgame.teammatch.module.TeamInviteServicesController;
import com.yy.hiyo.game.base.teamgame.InviteFriendData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    TeamInviteServicesController.InviteFriendContainer a;
    private List<InviteFriendData> b;
    private g c;

    public b(TeamInviteServicesController.InviteFriendContainer r1) {
        this.a = r1;
    }

    private void b(List<InviteFriendData> r5, List<InviteFriendData> r6) {
        int r2 = 0;
        if (r.f(r5) == true) goto L9;
        int r0 = 0;
    L6:
        if (r0 >= r5.size()) goto L9;
        com.yy.base.event.kvo.a.h(r5.get(r0), this, "onInviteChange");
        r0 = r0 + 1;
    L9:
        if (r.f(r6) == false) goto L11;
        return;
    L11:
        if (r2 >= r6.size()) goto L16;
        com.yy.base.event.kvo.a.a(r6.get(r2), this, "onInviteChange");
        r2 = r2 + 1;
        goto L11
    }

    private com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c d(InviteFriendData r3) {
        if (r3 == null) goto L12;
        com.yy.appbase.kvo.a r0 = r3.mFriends;
        if (r0 == null) goto L14;
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c r1 = new com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c(r0);
        if (r3.inviteState != 0) goto L9;
        r1.a.e();
    L10:
        r1.c = r3;
        return r1;
    L9:
        r1.a.f();
        goto L10
    L14:
        return null;
    L12:
        return null;
    }

    private List<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c> e(List<InviteFriendData> r5) {
        if (r.f(r5) == true) goto L5;
        ArrayList r0 = new ArrayList(r5.size());
        int r1 = 0;
    L8:
        if (r1 >= r5.size()) goto L16;
        InviteFriendData r2 = r5.get(r1);
        if (r2 == null) goto L15;
        if (r2.mFriends == null) goto L15;
        r0.add(d(r2));
    L15:
        r1 = r1 + 1;
        goto L8
    L16:
        return r0;
    L5:
        return Collections.EMPTY_LIST;
    }

    public void a() {
        List<InviteFriendData> r0 = this.a.friends;
        this.b = r0;
        if (r.f(r0) == true) goto L8;
        int r1 = 0;
    L6:
        if (r1 >= this.b.size()) goto L8;
        com.yy.base.event.kvo.a.a(this.b.get(r1), this, "onInviteChange");
        r1 = r1 + 1;
    L8:
        com.yy.base.event.kvo.a.a(this.a, this, "onInviteFriendsChange");
    }

    public void c(g r1) {
        this.c = r1;
    }

    @KvoMethodAnnotation(name = "inviteState", sourceClass = InviteFriendData.class, thread = 1)
    public void onInviteChange(com.yy.base.event.kvo.b r2) {
        InviteFriendData r3 = (InviteFriendData) r2.t();
        int r0 = r3.inviteState;
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c r4 = d(r3);
        this.c.I(r4);
    }

    @KvoMethodAnnotation(name = "friends", sourceClass = TeamInviteServicesController.InviteFriendContainer.class, thread = 1)
    public void onInviteFriendsChange(com.yy.base.event.kvo.b r2) {
        CopyOnWriteArrayList r0 = new CopyOnWriteArrayList(((TeamInviteServicesController.InviteFriendContainer) r2.t()).friends);
        b(this.b, r0);
        this.b = r0;
        List<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c> r3 = e(r0);
        this.c.J(r3);
    }
}
