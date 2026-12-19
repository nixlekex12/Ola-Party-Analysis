package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.match;

import net.ihago.ymicro.api.interactivegamematch.AcceptNotify;
import net.ihago.ymicro.api.interactivegamematch.RandomMatchNotify;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static final /* synthetic */ String a(AcceptNotify r0) {
        return c(r0);
    }

    public static final /* synthetic */ String b(RandomMatchNotify r0) {
        return d(r0);
    }

    private static final String c(AcceptNotify r2) {
        return "AcceptNotify(inviter=" + r2.inviter + ", invitee=" + r2.invitee + ", invitee_cid=" + r2.invitee_cid + ", invite_id=" + r2.invite_id + ", gid=" + r2.gid + ')';
    }

    private static final String d(RandomMatchNotify r2) {
        return "RandomMatchNotify(gid=" + r2.gid + ", red_team_uid=" + r2.red_team_uid + ", red_team_cid=" + r2.red_team_cid + ", blue_team_uid=" + r2.blue_team_uid + ", blue_team_cid=" + r2.blue_team_cid + ", match_ok=" + r2.match_ok + ')';
    }
}
