package com.yy.im.module.room.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.v;
import com.yy.im.module.room.data.ImGameCardInfo;
import com.yy.im.module.room.post.PostItemVersion;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private static volatile AtomicLong a;

    static {
        a = new AtomicLong(-1000);
    }

    @NonNull
    public static com.yy.im.model.a a(long r3, String r5) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        long r1 = System.currentTimeMillis();
        r0.setSendTime(r1);
        r0.setClientSendTime(r1);
        r0.setUid(r3);
        r0.setToUserId(com.yy.appbase.account.b.n());
        r0.setFromType(0);
        r0.setMsgType(74);
        r0.setStatus(0);
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r3));
        r0.setGameId(r5);
        return new com.yy.im.model.a(r0);
    }

    public static com.yy.im.model.a b(GameInfo r14, String r15, long r16, String r18, Map<String, Object> r19, long r20, int r22, String r23, long r24, int r26) {
        return c(r14, r15, r16, r18, r19, r20, r22, r23, r24, Collections.emptyList(), r26);
    }

    public static com.yy.im.model.a c(GameInfo r2, String r3, long r4, String r6, Map<String, Object> r7, long r8, int r10, String r11, long r12, List<String> r14, int r15) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        ImGameCardInfo r1 = new ImGameCardInfo();
        r1.mGameInfo = r2;
        r1.mPkId = r3;
        r1.mStartTime = r4;
        r1.mGameModeName = r6;
        r1.mGameState = r10;
        r1.mPortraitUrl = r11;
        r1.friendAvatars = r14;
        r1.winCount = r15;
        boolean r5 = false;
        r0.setFromType(0);
        r0.setMsgType(55);
        r0.setStatus(0);
        if (r7 == null) goto L20;
        if ((r7.get("roomId") instanceof String) == false) goto L8;
        r0.setRoomeId((String) r7.get("roomId"));
    L8:
        if ((r7.get("infoPayload") instanceof String) == false) goto L11;
        r0.setReserve1((String) r7.get("infoPayload"));
    L11:
        if ((r7.get("coinGradeType") instanceof Integer) == false) goto L14;
        r0.setReserve2(r7.get("coinGradeType").toString());
    L14:
        if ((r7.get("isGold") instanceof Boolean) == false) goto L17;
        r0.setReserve3(r7.get("isGold").toString());
    L17:
        if ((r7.get("is_send_from_other_platform_share_landing_page") instanceof Boolean) == false) goto L20;
        Object r9 = r7.get("is_send_from_other_platform_share_landing_page");
        Objects.requireNonNull(r9);
        r0.setReserve4(r9.toString());
    L20:
        if (r10 != 2) goto L22;
        r0.setUid(r8);
        r0.setToUserId(com.yy.appbase.account.b.n());
    L23:
        r0.setSendByMe(r5);
        r1.isInviteByMe = r5;
        r0.setExtra(new com.google.gson.e().u(r1));
        r0.setSendTime(System.currentTimeMillis());
        r0.setClientSendTime(System.currentTimeMillis());
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r12));
        return new com.yy.im.model.a(r0);
    L22:
        r0.setUid(com.yy.appbase.account.b.n());
        r0.setToUserId(r12);
        r5 = true;
        goto L23
    }

    public static com.yy.im.model.a d(GameInfo r3, long r4, long r6) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setFromType(0);
        r0.setMsgType(79);
        r0.setStatus(0);
        r0.setUid(com.yy.appbase.account.b.n());
        r0.setToUserId(r4);
        r0.setSendByMe(true);
        r0.setSendTime(System.currentTimeMillis());
        r0.setClientSendTime(System.currentTimeMillis());
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r6));
        r0.setGameId(r3.gid);
        return new com.yy.im.model.a(r0);
    }

    public static com.yy.im.model.a e(String r2, long r3, int r5, long r6, int r8, int r9, boolean r10, String r11) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setStatus(0);
        r0.setUid(r3);
        r0.setGameId(r2);
        r0.setToUserId(r6);
        r0.setGameState(r9);
        r0.setFromGameWinCount(r5);
        r0.setTargetGameWinCount(r8);
        r0.setSendByMe(true);
        r0.setSameCity(r10);
        r0.setSameCityLatLng(r11);
        r0.setSendTime(System.currentTimeMillis());
        r0.setClientSendTime(System.currentTimeMillis());
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r6));
        r0.setMsgType(80);
        return new com.yy.im.model.a(r0);
    }

    public static com.yy.im.model.a f(long r3, String r5, long r6, boolean r8) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setContent(r5);
        if (r8 == false) goto L5;
        r0.setUid(com.yy.appbase.account.b.n());
        r0.setToUserId(r3);
    L6:
        r0.setSendTime(r6);
        r0.setClientSendTime(r6);
        r0.setContentType(1);
        r0.setMsgType(58);
        r0.setChatType(1);
        r0.setFromType(0);
        r0.setStatus(0);
        r0.setSendByMe(r8);
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r3));
        return new com.yy.im.model.a(r0);
    L5:
        r0.setUid(r3);
        r0.setToUserId(com.yy.appbase.account.b.n());
        goto L6
    }

    @NonNull
    public static com.yy.im.model.a g(long r3) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        long r1 = System.currentTimeMillis();
        r0.setSendTime(r1);
        r0.setClientSendTime(r1);
        r0.setUid(r3);
        r0.setToUserId(com.yy.appbase.account.b.n());
        r0.setFromType(0);
        r0.setMsgType(78);
        r0.setStatus(0);
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r3));
        return new com.yy.im.model.a(r0);
    }

    @NonNull
    public static com.yy.im.model.a h(long r3, String r5) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        long r1 = System.currentTimeMillis();
        r0.setContent(r5);
        r0.setSendTime(r1);
        r0.setClientSendTime(r1);
        r0.setUid(com.yy.appbase.account.b.n());
        r0.setToUserId(r3);
        r0.setFromType(0);
        r0.setMsgType(60);
        r0.setStatus(0);
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r3));
        return new com.yy.im.model.a(r0);
    }

    public static com.yy.im.model.a i(String r4, long r5, String r7, String r8, long r9, int r11) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        if (r.s(r4) <= 5) goto L5;
        r4 = r4.substring(0, 5) + "..";
    L5:
        r0.setContent(p1.p(x0.k(R.string.tips_overdue_game_invite), new Object[]{r4, r7}));
        r0.setSendTime(r9);
        r0.setClientSendTime(r9);
        r0.setUid(r5);
        r0.setFromType(0);
        r0.setMsgType(52);
        r0.setStatus(0);
        r0.setGameId(r8);
        r0.setReserveInt1(r11);
        if (r11 != 1) goto L8;
        r0.setStrategyType(1);
    L8:
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r5));
        return new com.yy.im.model.a(r0);
    }

    @NonNull
    public static com.yy.im.model.a j(String r3, long r4, String r6) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        long r1 = System.currentTimeMillis();
        r0.setContent(r6);
        r0.setSendTime(r1);
        r0.setClientSendTime(r1);
        r0.setUid(r4);
        r0.setFromType(0);
        r0.setMsgType(59);
        r0.setStatus(0);
        r0.setGameId(r3);
        r0.setNewGuideStrategyType(4);
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r4));
        return new com.yy.im.model.a(r0);
    }

    public static com.yy.im.model.a k(String r3, long r4) {
        long r0 = System.currentTimeMillis();
        ImMessageDBBean r2 = new ImMessageDBBean();
        r2.setContent(r3);
        r2.setSendTime(r0);
        r2.setClientSendTime(r0);
        r2.setUid(r4);
        r2.setToUserId(com.yy.appbase.account.b.n());
        r2.setFromType(0);
        r2.setMsgType(4);
        r2.setStatus(0);
        r2.setSessionId(v.e(com.yy.appbase.account.b.n(), r4));
        return new com.yy.im.model.a(r2);
    }

    public static com.yy.im.model.a l(long r1, String r3, long r4, int r6) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setContent(r3);
        r0.setUid(r1);
        r0.setSendTime(r4);
        r0.setClientSendTime(r4);
        r0.setContentType(1);
        r0.setMsgType(r6);
        r0.setChatType(1);
        r0.setFromType(0);
        r0.setStatus(0);
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r1));
        return new com.yy.im.model.a(r0);
    }

    public static ImMessageDBBean m(long r1, long r3, String r5) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setUid(r3);
        r0.setSessionId(v.e(r1, r3));
        r0.setSendTime(System.currentTimeMillis());
        r0.setFromType(0);
        r0.setMsgType(16);
        r0.setStatus(0);
        r0.setClientSendTime(System.currentTimeMillis());
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        r0.setExtObj(p1.o(x0.k(R.string.short_summary_wemeet_im_match_tip), new Object[]{r5}));
        return r0;
    }

    public static ImMessageDBBean n(long r1, long r3, String r5, long r6) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setUid(r3);
        r0.setSessionId(v.e(r1, r3));
        r0.setSendTime(System.currentTimeMillis());
        r0.setFromType(0);
        r0.setMsgType(16);
        r0.setStatus(0);
        r0.setClientSendTime(System.currentTimeMillis());
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        String r2 = t(r6);
        r0.setExtObj(p1.o(x0.k(R.string.tip_wemeet_match_time), new Object[]{r5, r2}));
        return r0;
    }

    public static com.yy.im.model.a o(String r3, long r4) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setContent("");
        r0.setSendTime(System.currentTimeMillis());
        r0.setClientSendTime(System.currentTimeMillis());
        r0.setUid(r4);
        r0.setToUserId(com.yy.appbase.account.b.n());
        r0.setFromType(0);
        r0.setMsgType(61);
        r0.setStatus(0);
        r0.setGameId(r3);
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r4));
        return new com.yy.im.model.a(r0);
    }

    private static com.yy.im.model.a p(ImMessageDBBean r3, BasePostInfo r4, PostItemVersion r5) {
        com.yy.hiyo.im.h r0 = com.yy.hiyo.im.i.a.a(r4);
        if (r0 != null) goto L6;
        return null;
    L6:
        r3.setSendByMe(true);
        r3.setPostId(r0.f());
        r3.setPostType(r0.g());
        if (r0.h() != null) goto L9;
        long r1 = 0;
    L10:
        r3.setPostTime(r1);
        r3.setPostContent(r0.a());
        r3.setPostImage(r0.c());
        r3.setpostCreatorAvatar(r0.b());
        if (r5 != PostItemVersion.V2) goto L14;
        r3.setPostImgCount(r0.d());
        r3.setPostLiked(r0.e());
        r3.setExtObj(r4);
    L14:
        return new com.yy.im.model.a(r3);
    L9:
        r1 = r0.h().longValue();
        goto L10
    }

    @Nullable
    public static com.yy.im.model.a q(BasePostInfo r5, long r6, PostItemVersion r8) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        long r1 = System.currentTimeMillis();
        r0.setSendByMe(true);
        r0.setSessionId(v.e(r6, com.yy.appbase.account.b.n()));
        r0.setToUserId(r6);
        r0.setUid(r6);
        if (r8 != PostItemVersion.V1) goto L5;
        int r7 = 57;
    L6:
        r0.setMsgType(r7);
        r0.setStatus(0);
        r0.setClientSendTime(r1);
        r0.setSendTime(r1);
        return p(r0, r5, r8);
    L5:
        r7 = 68;
        goto L6
    }

    public static com.yy.im.model.a r(String r3, String r4, int r5, int r6) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setUid(com.yy.appbase.account.b.n());
        r0.setContent(r3);
        r0.setReserve2(r3);
        r0.setTag(r4);
        r0.setContentType(2);
        r0.setSendByMe(true);
        r0.setMsgType(0);
        r0.setChatType(1);
        r0.setFromType(0);
        r0.setStatus(2);
        r0.setSendTime(System.currentTimeMillis());
        r0.setReserve1(r5 + ":" + r6);
        return new com.yy.im.model.a(r0);
    }

    @NonNull
    public static com.yy.im.model.a s(long r3, boolean r5) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        long r1 = System.currentTimeMillis();
        r0.setSendTime(r1);
        r0.setClientSendTime(r1);
        r0.setUid(r3);
        r0.setToUserId(com.yy.appbase.account.b.n());
        r0.setFromType(0);
        r0.setMsgType(71);
        r0.setExtObj(Boolean.valueOf(r5));
        r0.setStatus(0);
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r3));
        return new com.yy.im.model.a(r0);
    }

    private static String t(long r8) {
        long r0 = (System.currentTimeMillis() / 1000) - r8;
        if (r0 >= 60) goto L6;
        return x0.k(R.string.tip_wemeet_moment);
    L6:
        if (r0 >= 3600) goto L14;
        long r1 = r0 / 60;
        if (r1 <= 1) goto L10;
        int r9 = R.string.tip_wemeet_minutes;
    L11:
        StringBuilder r10 = new StringBuilder();
    L12:
        r10.append(r1);
        r10.append(" ");
        r10.append(x0.k(r9));
        return r10.toString();
    L10:
        r9 = R.string.tip_wemeet_minute;
        goto L11
    L14:
        if (r0 >= 86400) goto L21;
        r1 = r0 / 3600;
        if (r1 <= 1) goto L18;
        r9 = R.string.tip_wemeet_hours;
    L19:
        r10 = new StringBuilder();
        goto L12
    L18:
        r9 = R.string.tip_wemeet_hour;
        goto L19
    L21:
        if (r0 >= 2592000) goto L28;
        r1 = r0 / 86400;
        if (r1 <= 1) goto L25;
        r9 = R.string.tip_wemeet_days;
    L26:
        r10 = new StringBuilder();
        goto L12
    L25:
        r9 = R.string.tip_wemeet_day;
        goto L26
    L28:
        if (r0 >= 31104000) goto L34;
        r1 = r0 / 2592000;
        if (r1 <= 1) goto L32;
        r9 = R.string.tip_wemeet_months;
    L33:
        r10 = new StringBuilder();
        goto L12
    L32:
        r9 = R.string.tip_wemeet_month;
        goto L33
    L34:
        r1 = r0 / 31104000;
        if (r1 <= 1) goto L37;
        r9 = R.string.tip_wemeet_years;
    L38:
        r10 = new StringBuilder();
        goto L12
    L37:
        r9 = R.string.tip_wemeet_year;
        goto L38
    }
}
