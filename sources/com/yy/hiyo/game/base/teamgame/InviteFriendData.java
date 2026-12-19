package com.yy.hiyo.game.base.teamgame;

import com.yy.appbase.kvo.a;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;

/* JADX INFO: loaded from: classes8.dex */
public class InviteFriendData extends e {

    @KvoFieldAnnotation(name = "inviteState")
    public int inviteState;
    public long inviteTs;
    public a mFriends;

    public InviteFriendData(a r1) {
        this.mFriends = r1;
    }
}
