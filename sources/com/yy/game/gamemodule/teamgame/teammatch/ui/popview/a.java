package com.yy.game.gamemodule.teamgame.teammatch.ui.popview;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.game.gamemodule.teamgame.teammatch.model.TeamInfo;
import com.yy.game.gamemodule.teamgame.teammatch.module.TeamInviteServicesController;
import com.yy.hiyo.game.base.TeamUserInfo;
import com.yy.hiyo.game.base.teamgame.InviteFriendData;
import com.yy.hiyo.game.base.teamgame.InviteItem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.game.wight.a {
    private YYImageView g;
    private YYLinearLayout h;
    private RecyclerView i;
    private List<InviteItem> j;
    private TeamInfo k;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.ui.popview.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC0957a implements View.OnClickListener {
        final /* synthetic */ a a;

        ViewOnClickListenerC0957a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.d();
        }
    }

    @Override // com.yy.game.wight.a
    protected View c(FrameLayout r5) {
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.invite_pop_view, r5, false);
        this.g = (YYImageView) r0.findViewById(R.id.iv_close);
        this.h = (YYLinearLayout) r0.findViewById(R.id.ll_empty);
        this.i = (RecyclerView) r0.findViewById(R.id.rv_friends);
        this.g.setOnClickListener(new ViewOnClickListenerC0957a(this));
        this.i.setVisibility(8);
        this.i.setLayoutManager(new LinearLayoutManager(this.a));
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        r1.gravity = 17;
        r5.addView(r0, r1);
        return r0;
    }

    @KvoMethodAnnotation(name = "friends", sourceClass = TeamInviteServicesController.InviteFriendContainer.class, thread = 1)
    public void onInviteFriendsChange(com.yy.base.event.kvo.b r9) {
        CopyOnWriteArrayList r0 = new CopyOnWriteArrayList(((TeamInviteServicesController.InviteFriendContainer) r9.t()).friends);
        this.j.clear();
        if (r0.isEmpty() == false) goto L5;
    L4:
        this.h.setVisibility(0);
        this.i.setVisibility(8);
        return;
    L5:
        HashSet r10 = new HashSet();
        TeamInfo r3 = this.k;
        if (r3 != null) goto L8;
    L13:
        ArrayList r4 = new ArrayList();
        Iterator r1 = r0.iterator();
    L15:
        if (r1.hasNext() == false) goto L20;
        InviteFriendData r5 = (InviteFriendData) r1.next();
        com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.b r6 = new com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.b(r5);
        this.j.add(r6);
        if (r10.contains(Long.valueOf(r5.mFriends.i())) == true) goto L15;
        r4.add(r6);
        goto L15
    L20:
        if (r4.isEmpty() == true) goto L4;
        this.h.setVisibility(8);
        this.i.setVisibility(0);
        throw null;
    L8:
        if (r3.getTeamUserInfoList() == null) goto L13;
        Iterator<TeamUserInfo> r7 = this.k.getTeamUserInfoList().iterator();
    L11:
        if (r7.hasNext() == false) goto L13;
        r10.add(Long.valueOf(r7.next().getUid()));
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "teamUserInfoList", sourceClass = TeamInfo.class, thread = 1)
    public void onSeatDatasChange(com.yy.base.event.kvo.b r5) {
        CopyOnWriteArrayList r0 = new CopyOnWriteArrayList((List) r5.o());
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        if (this.j.isEmpty() == true) goto L32;
        HashSet r6 = new HashSet();
        Iterator r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r6.add(Long.valueOf(((TeamUserInfo) r1.next()).getUid()));
        goto L8
    L10:
        ArrayList r2 = new ArrayList(this.j);
        Iterator r3 = r2.iterator();
    L12:
        if (r3.hasNext() == false) goto L19;
        InviteItem r4 = (InviteItem) r3.next();
        if ((r4 instanceof com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.b) == false) goto L12;
        if (r6.contains(Long.valueOf(((InviteFriendData) ((com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.b) r4).data).mFriends.i())) == false) goto L12;
        r3.remove();
        goto L12
    L19:
        if (r2.isEmpty() == false) goto L21;
        this.h.setVisibility(0);
        this.i.setVisibility(8);
        return;
    L21:
        this.h.setVisibility(8);
        this.i.setVisibility(0);
        throw null;
    }
}
