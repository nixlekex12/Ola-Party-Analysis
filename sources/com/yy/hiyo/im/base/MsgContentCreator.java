package com.yy.hiyo.im.base;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import ikxd.msg.PushSourceType;
import ikxd.msg.StyleType;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final enum MsgContentCreator extends Enum<MsgContentCreator> {
    private static final /* synthetic */ MsgContentCreator[] $VALUES = null;
    public static final MsgContentCreator Instance = null;

    static {
        MsgContentCreator r0 = new MsgContentCreator("Instance", 0);
        Instance = r0;
        $VALUES = new MsgContentCreator[]{r0};
    }

    private MsgContentCreator(String r1, int r2) {
        super(r1, r2);
    }

    private String initPostCotent(com.yy.hiyo.im.h r4) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("postid", r4.f());     // Catch: JSONException -> L5
        r0.put("posttype", r4.g());     // Catch: JSONException -> L5
        r0.put("image", r4.c());     // Catch: JSONException -> L5
        r0.put(RemoteMessageConst.Notification.CONTENT, r4.a());     // Catch: JSONException -> L5
        r0.put(CrashHianalyticsData.TIME, r4.h());     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public static MsgContentCreator valueOf(String r1) {
        return (MsgContentCreator) Enum.valueOf(MsgContentCreator.class, r1);
    }

    public static MsgContentCreator[] values() {
        return (MsgContentCreator[]) $VALUES.clone();
    }

    public String initAppJumpPushPayload(int r4, String r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r1.put(RemoteMessageConst.Notification.URL, r5);     // Catch: JSONException -> L5
        r0.put("type", r4);     // Catch: JSONException -> L5
        r0.put("appjump", r1);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.base.logger.m.l("MsgContentCreator", "initAppJumpPushPayload ex: %s", new Object[]{e});
        goto L8
    }

    public String initBigEmojiImMsgContent(String r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L5
        r1.put("id", r5);     // Catch: Exception -> L5
        r0.put("bigemoji", r1);     // Catch: Exception -> L5
        r0.put("payload", com.yy.appbase.data.f.e().f("isShow", Boolean.TRUE).a());     // Catch: Exception -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("MsgContentCreator", e);
        goto L8
    }

    public String initChannelInviteImContent(int r6, long r7, String r9, String r10, String r11) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        JSONObject r2 = com.yy.base.utils.json.a.e();
        r1.put("from_uid", r7);     // Catch: JSONException -> L5
        r1.put("roomid", r9);     // Catch: JSONException -> L5
        r1.put("room_token", r11);     // Catch: JSONException -> L5
        r1.put("room_title", r10);     // Catch: JSONException -> L5
        r0.put("channel", r1);     // Catch: JSONException -> L5
        r2.put("isShow", true);     // Catch: JSONException -> L5
        r0.put("payload", r2);     // Catch: JSONException -> L5
        r0.put("type", r6);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.base.logger.m.l("MsgContentCreator", "initVoiceRoomInvitePushPayload ex: %s", new Object[]{e});
        goto L8
    }

    public String initChannelInvitePushPayload(int r6, long r7, String r9, String r10, String r11, String r12) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: JSONException -> L7
        r0.put("type", r6);     // Catch: JSONException -> L7
        r0.put("push_title", r9);     // Catch: JSONException -> L7
        r0.put("push_content", r10);     // Catch: JSONException -> L7
        r0.put("push_source", PushSourceType.kPushSourceChannelInvite.getValue());     // Catch: JSONException -> L7
        r1.put("from_uid", r7);     // Catch: JSONException -> L7
        r1.put("cid", r11);     // Catch: JSONException -> L7
        r1.put("token", r12);     // Catch: JSONException -> L7
        r0.put("channel", r1);     // Catch: JSONException -> L7
        if (r2 == null) goto L10;
        r0.put("avatar", r2.avatar);     // Catch: JSONException -> L7
    L10:
        return r0.toString();
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    public String initEmojiPayload(String r5, String r6, String r7, String r8) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: JSONException -> L7
        r0.put("txt", r5);     // Catch: JSONException -> L7
        r0.put("gameId", r6);     // Catch: JSONException -> L7
        r0.put("push_title", r7);     // Catch: JSONException -> L7
        r0.put("push_content", r8);     // Catch: JSONException -> L7
        if (r1 == null) goto L10;
        r0.put("avatar", r1.avatar);     // Catch: JSONException -> L7
    L10:
        return r0.toString();
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    public String initEnterTeamUpContent(String r3, String r4, String r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put(RemoteMessageConst.Notification.CHANNEL_ID, r3);     // Catch: Exception -> L5
        r0.put("channelName", r4);     // Catch: Exception -> L5
        r0.put("gid", r5);     // Catch: Exception -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("MsgContentCreator", e);
        goto L8
    }

    public String initExpressEmojiImMsgContent(String r4) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L5
        r1.put("id", r4);     // Catch: Exception -> L5
        r0.put("emoji", r1);     // Catch: Exception -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("MsgContentCreator", e);
        goto L8
    }

    public String initFeedbackAllContent(String r3, JSONObject r4) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("feedback", r4);     // Catch: JSONException -> L5
        r0.put("payload", r3);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public JSONObject initFeedbackContent(FeedbackBean r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("type", r5.getType());     // Catch: JSONException -> L8
        r0.put("uid", r5.getUid());     // Catch: JSONException -> L8
        r0.put("platform", r5.getPlatform());     // Catch: JSONException -> L8
        r0.put("version", r5.getVersion());     // Catch: JSONException -> L8
        r0.put("phone_type", r5.getPhoneType());     // Catch: JSONException -> L8
        r0.put("system", r5.getSystem());     // Catch: JSONException -> L8
        r0.put(RemoteMessageConst.Notification.CONTENT, r5.getContent());     // Catch: JSONException -> L8
        r0.put("contact", r5.getContact());     // Catch: JSONException -> L8
        r0.put("log_url", r5.getLogUrl());     // Catch: JSONException -> L8
        r0.put("pic_url", r5.getPicUrl());     // Catch: JSONException -> L8
        r0.put("country", r5.getCountry());     // Catch: JSONException -> L8
    L10:
        return r0;
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    public String initFriendPushPayload(int r4, String r5, long r6) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r1.put("session_id", r5);     // Catch: JSONException -> L5
        r1.put("from_uid", r6);     // Catch: JSONException -> L5
        r0.put("type", r4);     // Catch: JSONException -> L5
        r0.put("friend", r1);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.base.logger.m.l("MsgContentCreator", "initFriendPushPayload ex: %s", new Object[]{e});
        goto L8
    }

    public String initGameIncompatiblePayloadContent(String r5, String r6, String r7, int r8, String r9, String r10) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: JSONException -> L7
        r0.put("gameId", r5);     // Catch: JSONException -> L7
        r0.put("gameName", r6);     // Catch: JSONException -> L7
        r0.put("pkId", r7);     // Catch: JSONException -> L7
        r0.put("gameVersion", r8);     // Catch: JSONException -> L7
        r0.put("push_title", r9);     // Catch: JSONException -> L7
        r0.put("push_content", r10);     // Catch: JSONException -> L7
        if (r1 == null) goto L10;
        r0.put("avatar", r1.avatar);     // Catch: JSONException -> L7
    L10:
        return r0.toString();
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    public String initGameInvalidPayloadContent(String r5, String r6, String r7, String r8, String r9) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: JSONException -> L7
        r0.put("gameId", r5);     // Catch: JSONException -> L7
        r0.put("gameName", r6);     // Catch: JSONException -> L7
        r0.put("pkId", r7);     // Catch: JSONException -> L7
        r0.put("push_title", r8);     // Catch: JSONException -> L7
        r0.put("push_content", r9);     // Catch: JSONException -> L7
        if (r1 == null) goto L10;
        r0.put("avatar", r1.avatar);     // Catch: JSONException -> L7
    L10:
        return r0.toString();
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    public String initImOnlinePayloadContent(boolean r3, long r4) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("isExit", r3);     // Catch: JSONException -> L5
        r0.put("uid", r4);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initImPkPushPayload(int r6, String r7, long r8, String r10, String r11) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: JSONException -> L8
        r1.put("session_id", r7);     // Catch: JSONException -> L8
        r1.put("from_uid", r8);     // Catch: JSONException -> L8
        r0.put("type", r6);     // Catch: JSONException -> L8
        r0.put("im", r1);     // Catch: JSONException -> L8
        r0.put("push_title", r10);     // Catch: JSONException -> L8
        r0.put("push_content", r11);     // Catch: JSONException -> L8
        r0.put("push_source", PushSourceType.kPushSourceGameInvite.getValue());     // Catch: JSONException -> L8
        if (r2 == null) goto L6;
        r0.put("avatar", r2.avatar);     // Catch: JSONException -> L8
    L6:
        r0.put("style", StyleType.StyleTypeGameInvite.getValue());     // Catch: JSONException -> L8
    L11:
        return r0.toString();
    L8:
        e = move-exception;
        com.yy.base.logger.m.l("MsgContentCreator", "initImPushPayload ex: %s", new Object[]{e});
        goto L11
    }

    public String initImPushPayload(int r6, String r7, long r8, int r10, String r11, int r12, String r13, String r14, String r15) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: JSONException -> L8
        r1.put("session_id", r7);     // Catch: JSONException -> L8
        r1.put("from_uid", r8);     // Catch: JSONException -> L8
        r1.put("inviteType", r10);     // Catch: JSONException -> L8
        r1.put("teamId", r11);     // Catch: JSONException -> L8
        r1.put("gameTemplate", r12);     // Catch: JSONException -> L8
        r1.put("gameId", r13);     // Catch: JSONException -> L8
        r0.put("type", r6);     // Catch: JSONException -> L8
        r0.put("im", r1);     // Catch: JSONException -> L8
        r0.put("push_title", r14);     // Catch: JSONException -> L8
        r0.put("push_content", r15);     // Catch: JSONException -> L8
        if (r2 == null) goto L6;
        r0.put("avatar", r2.avatar);     // Catch: JSONException -> L8
    L6:
        r0.put("style", StyleType.StyleTypeGameInvite.getValue());     // Catch: JSONException -> L8
    L11:
        return r0.toString();
    L8:
        e = move-exception;
        com.yy.base.logger.m.l("MsgContentCreator", "initImPushPayload ex: %s", new Object[]{e});
        goto L11
    }

    public String initImPushPayload(int r12, String r13, long r14, String r16, String r17, String r18, int r19, String r20) {
        return initImPushPayload(r12, r13, r14, r16, "", r17, r18, r19, r20);
    }

    public String initImPushPayload(int r6, String r7, long r8, String r10, String r11, String r12, String r13, int r14, String r15) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: JSONException -> L7
        r1.put("session_id", r7);     // Catch: JSONException -> L7
        r1.put("from_uid", r8);     // Catch: JSONException -> L7
        r0.put("type", r6);     // Catch: JSONException -> L7
        r0.put("im", r1);     // Catch: JSONException -> L7
        r0.put("gameid", r11);     // Catch: JSONException -> L7
        r0.put("push_title", r10);     // Catch: JSONException -> L7
        r0.put("push_content", r12);     // Catch: JSONException -> L7
        r0.put("roomPwdToken", r13);     // Catch: JSONException -> L7
        r0.put("pluginMode", r14);     // Catch: JSONException -> L7
        r0.put("channelName", r15);     // Catch: JSONException -> L7
        r0.put("push_source", PushSourceType.kPushSourceUserChat.getValue());     // Catch: JSONException -> L7
        if (r2 == null) goto L10;
        r0.put("avatar", r2.avatar);     // Catch: JSONException -> L7
    L10:
        return r0.toString();
    L7:
        e = move-exception;
        com.yy.base.logger.m.l("MsgContentCreator", "initImPushPayload ex: %s", new Object[]{e});
        goto L10
    }

    public String initImUserChatPushPayload(int r6, String r7, long r8, String r10, String r11, String r12) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: JSONException -> L7
        r1.put("session_id", r7);     // Catch: JSONException -> L7
        r1.put("from_uid", r8);     // Catch: JSONException -> L7
        r1.put("room_source", r12);     // Catch: JSONException -> L7
        r0.put("type", r6);     // Catch: JSONException -> L7
        r0.put("im", r1);     // Catch: JSONException -> L7
        r0.put("push_title", r10);     // Catch: JSONException -> L7
        r0.put("push_content", r11);     // Catch: JSONException -> L7
        r0.put("push_source", PushSourceType.kPushSourceUserChat.getValue());     // Catch: JSONException -> L7
        if (r2 == null) goto L10;
        r0.put("avatar", r2.avatar);     // Catch: JSONException -> L7
    L10:
        return r0.toString();
    L7:
        e = move-exception;
        com.yy.base.logger.m.l("MsgContentCreator", "initImPushPayload ex: %s", new Object[]{e});
        goto L10
    }

    public String initImagePayloadContent(String r5, long r6, String r8, String r9, String r10, int r11, String r12, int r13, boolean r14) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: JSONException -> L18
        r0.put("txt", r5);     // Catch: JSONException -> L18
        r0.put("uid", r6);     // Catch: JSONException -> L18
        r0.put("image_size", r8);     // Catch: JSONException -> L18
        r0.put("push_title", r9);     // Catch: JSONException -> L18
        r0.put("push_content", r10);     // Catch: JSONException -> L18
        r0.put("push_source", PushSourceType.kPushSourceUserChat.getValue());     // Catch: JSONException -> L18
        if (r13 != 2) goto L8;
        r0.put(RemoteMessageConst.FROM, 1);     // Catch: JSONException -> L18
    L7:
        r0.put("isGif", true);     // Catch: JSONException -> L18
    L13:
        if (r1 == null) goto L15;
        r0.put("avatar", r1.avatar);     // Catch: JSONException -> L18
    L15:
        if (r14 == false) goto L21;
        r0.put("from_type", 2);     // Catch: JSONException -> L18
    L21:
        return r0.toString();
    L8:
        if (r11 <= 0) goto L11;
        r0.put(RemoteMessageConst.FROM, r11);     // Catch: JSONException -> L18
    L11:
        if (com.yy.base.imageloader.o.l(r12) == false) goto L13;
        r0.put("tinyGif", r12);     // Catch: JSONException -> L18
    L18:
        e = move-exception;
        e.printStackTrace();
        goto L21
    }

    public String initMsgAcceptContent(String r4, JSONObject r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r1.put("gameid", r4);     // Catch: JSONException -> L5
        r0.put("pk", r1);     // Catch: JSONException -> L5
        r0.put("payload", r5);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initMsgBbsShareContent(String r5, String r6, String r7, String r8, String r9, String r10, String r11, int r12, boolean r13, String r14, String r15, boolean r16, String r17, String r18) {
        JSONObject r1 = com.yy.base.utils.json.a.e();
        JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r0.put(RemoteMessageConst.Notification.URL, r5);     // Catch: JSONException -> L5
        r0.put("id", r6);     // Catch: JSONException -> L5
        r0.put("type", r7);     // Catch: JSONException -> L5
        r0.put("jump_url", r8);     // Catch: JSONException -> L5
        r0.put("title", r9);     // Catch: JSONException -> L5
        r0.put("subtitle", r10);     // Catch: JSONException -> L5
        r0.put(RemoteMessageConst.Notification.CONTENT, r11);     // Catch: JSONException -> L5
        r0.put("source", r12);     // Catch: JSONException -> L5
        r0.put("is_circle", r13);     // Catch: JSONException -> L5
        r0.put("plugin_id", r14);     // Catch: JSONException -> L5
        r0.put("smallUrl", r15);     // Catch: JSONException -> L5
        r0.put("is_multi_video", r16);     // Catch: JSONException -> L5
        r0.put("extra", r17);     // Catch: JSONException -> L5
        r0.put("reverse", r18);     // Catch: JSONException -> L5
        r1.put("share", r0);     // Catch: JSONException -> L5
        JSONObject r2 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r2.put("isShow", true);     // Catch: JSONException -> L5
        r1.put("payload", r2.toString());     // Catch: JSONException -> L5
    L8:
        return r1.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initMsgCancelContent(String r4, JSONObject r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r1.put("gameid", r4);     // Catch: JSONException -> L5
        r0.put("cancelPk", r1);     // Catch: JSONException -> L5
        r0.put("payload", r5);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initMsgGiftWallContent(String r4, String r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r1.put(RemoteMessageConst.Notification.URL, r4);     // Catch: JSONException -> L5
        r1.put(RemoteMessageConst.Notification.CONTENT, r5);     // Catch: JSONException -> L5
        r0.put("giftwall", r1.toString());     // Catch: JSONException -> L5
        JSONObject r6 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r6.put("isShow", true);     // Catch: JSONException -> L5
        r6.put("tip", r5);     // Catch: JSONException -> L5
        r0.put("payload", r6.toString());     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initMsgImageContent(String r4, String r5, int r6, com.yy.hiyo.im.h r7, boolean r8) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L7
        r1.put(RemoteMessageConst.Notification.URL, r4);     // Catch: JSONException -> L7
        r1.put("emoji_type", r6);     // Catch: JSONException -> L7
        r0.put("pic", r1);     // Catch: JSONException -> L7
        r0.put("payload", r5);     // Catch: JSONException -> L7
        r0.put("isFromDiscoveryChange", r8);     // Catch: JSONException -> L7
        if (r7 == null) goto L10;
        r0.put("post", initPostCotent(r7));     // Catch: JSONException -> L7
    L10:
        return r0.toString();
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    public String initMsgInteractiveEmojiContent(int r4, String r5, String r6, boolean r7) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r1.put("txt", r5);     // Catch: JSONException -> L5
        r1.put("type", r4);     // Catch: JSONException -> L5
        r0.put("em", r1);     // Catch: JSONException -> L5
        r0.put("payload", r6);     // Catch: JSONException -> L5
        r0.put("isFromDiscoveryChange", r7);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initMsgInviteContent(String r4, JSONObject r5, boolean r6) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r1.put("gameid", r4);     // Catch: JSONException -> L5
        r0.put("pk", r1);     // Catch: JSONException -> L5
        r0.put("payload", r5);     // Catch: JSONException -> L5
        r0.put("isFromDiscoveryChange", r6);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initMsgPayloadContent(String r3) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("payload", r3);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initMsgRejectContent(String r4, JSONObject r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r1.put("gameid", r4);     // Catch: JSONException -> L5
        r0.put("acpk", r1);     // Catch: JSONException -> L5
        r0.put("payload", r5);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initMsgShareBigContent(String r4, String r5, String r6, String r7, String r8, String r9, boolean r10, String r11, int r12) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r1.put(RemoteMessageConst.Notification.URL, r4);     // Catch: JSONException -> L5
        r1.put("id", r5);     // Catch: JSONException -> L5
        r1.put("type", r6);     // Catch: JSONException -> L5
        r1.put("jump_url", r7);     // Catch: JSONException -> L5
        r1.put("title", r8);     // Catch: JSONException -> L5
        r1.put("button_txt", r9);     // Catch: JSONException -> L5
        r1.put("button", r10);     // Catch: JSONException -> L5
        r1.put(RemoteMessageConst.Notification.CONTENT, r11);     // Catch: JSONException -> L5
        r1.put("source", r12);     // Catch: JSONException -> L5
        r0.put("share", r1);     // Catch: JSONException -> L5
        JSONObject r13 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r13.put("isShow", true);     // Catch: JSONException -> L5
        r0.put("payload", r13.toString());     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initMsgShareSmallContent(String r5, String r6, String r7, String r8, String r9, String r10, String r11, int r12, boolean r13, String r14, String r15, boolean r16, String r17, String r18, int r19) {
        JSONObject r1 = com.yy.base.utils.json.a.e();
        JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r0.put(RemoteMessageConst.Notification.URL, r5);     // Catch: JSONException -> L5
        r0.put("id", r6);     // Catch: JSONException -> L5
        r0.put("type", r7);     // Catch: JSONException -> L5
        r0.put("jump_url", r8);     // Catch: JSONException -> L5
        r0.put("title", r9);     // Catch: JSONException -> L5
        r0.put("subtitle", r10);     // Catch: JSONException -> L5
        r0.put(RemoteMessageConst.Notification.CONTENT, r11);     // Catch: JSONException -> L5
        r0.put("source", r12);     // Catch: JSONException -> L5
        r0.put("is_circle", r13);     // Catch: JSONException -> L5
        r0.put("plugin_id", r14);     // Catch: JSONException -> L5
        r0.put("smallUrl", r15);     // Catch: JSONException -> L5
        r0.put("is_multi_video", r16);     // Catch: JSONException -> L5
        r0.put("roomPwdToken", r18);     // Catch: JSONException -> L5
        r0.put("pluginMode", r19);     // Catch: JSONException -> L5
        r1.put("share", r0);     // Catch: JSONException -> L5
        JSONObject r2 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r2.put("isShow", true);     // Catch: JSONException -> L5
        r2.put("invitationCode", r17);     // Catch: JSONException -> L5
        r1.put("payload", r2.toString());     // Catch: JSONException -> L5
    L8:
        return r1.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initMsgTxtContent(String r4, String r5, com.yy.hiyo.im.h r6, boolean r7) {
        JSONObject r1 = com.yy.base.utils.json.a.e();
        JSONObject r2 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L7
        r2.put("txt", r4);     // Catch: JSONException -> L7
        r1.put("txt", r2);     // Catch: JSONException -> L7
        r1.put("payload", r5);     // Catch: JSONException -> L7
        r1.put("isFromDiscoveryChange", r7);     // Catch: JSONException -> L7
        if (r6 == null) goto L10;
        r1.put("post", initPostCotent(r6));     // Catch: JSONException -> L7
    L10:
        return r1.toString();
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    public String initMtProfileContent(String r4) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r1.put(RemoteMessageConst.FROM, r4);     // Catch: JSONException -> L5
        r0.put(RemoteMessageConst.Notification.CONTENT, r1);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initPayloadContent(long r5, String r7, String r8) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: JSONException -> L7
        r0.put("uid", r5);     // Catch: JSONException -> L7
        r0.put("push_title", r7);     // Catch: JSONException -> L7
        r0.put("push_content", r8);     // Catch: JSONException -> L7
        if (r1 == null) goto L10;
        r0.put("avatar", r1.avatar);     // Catch: JSONException -> L7
    L10:
        return r0.toString();
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    public String initRedPacketInvitePushPayload(String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        JSONObject r2 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r1.put("roomid", r5);     // Catch: JSONException -> L5
        r1.put("room_title", r6);     // Catch: JSONException -> L5
        r1.put("room_token", r7);     // Catch: JSONException -> L5
        r1.put("owner_avatar", r8);     // Catch: JSONException -> L5
        r1.put("img_url", r11);     // Catch: JSONException -> L5
        r1.put("packet_id", r10);     // Catch: JSONException -> L5
        r2.put("inviteUrl", r12);     // Catch: JSONException -> L5
        r0.put("vchat", r1);     // Catch: JSONException -> L5
        r0.put("payload", r9);     // Catch: JSONException -> L5
        r0.put("family", r2);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initSystemMsgTxtContent(String r4, boolean r5) {
        JSONObject r1 = com.yy.base.utils.json.a.e();
        JSONObject r2 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r2.put("txt", r4);     // Catch: JSONException -> L5
        r2.put("hide", r5);     // Catch: JSONException -> L5
        r1.put("txt", r2);     // Catch: JSONException -> L5
    L8:
        return r1.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initTeamUpGameCard(TeamUpGameInfoBean r4) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0 = com.yy.base.utils.json.a.f(com.yy.base.utils.json.a.o(r4));     // Catch: JSONException -> L5
        JSONObject r5 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L5
        r5.put("isShow", true);     // Catch: JSONException -> L5
        r0.put("payload", r5.toString());     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public String initVoiceImMsgContent(String r4, long r5, com.yy.hiyo.im.h r7, boolean r8) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L7
        r1.put(RemoteMessageConst.Notification.URL, r4);     // Catch: Exception -> L7
        r1.put("duration", r5);     // Catch: Exception -> L7
        r0.put("voice", r1);     // Catch: Exception -> L7
        r0.put("payload", com.yy.appbase.data.f.e().f("isShow", Boolean.TRUE).a());     // Catch: Exception -> L7
        r0.put("isFromDiscoveryChange", r8);     // Catch: Exception -> L7
        if (r7 == null) goto L10;
        r0.put("post", initPostCotent(r7));     // Catch: Exception -> L7
    L10:
        return r0.toString();
    L7:
        e = move-exception;
        com.yy.base.logger.m.e("MsgContentCreator", e);
        goto L10
    }

    public String initVoiceRoomInviteImContent(String r6, String r7, String r8, String r9, String r10, boolean r11, String r12, String r13, String r14, String r15, String r16, String r17, String r18, int r19, String r20, String r21) {
        JSONObject r1 = com.yy.base.utils.json.a.e();
        JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L10
        r0.put("roomid", r6);     // Catch: JSONException -> L10
        r0.put("room_title", r7);     // Catch: JSONException -> L10
        r0.put("room_token", r8);     // Catch: JSONException -> L10
        r0.put("owner_avatar", r9);     // Catch: JSONException -> L10
        r0.put("same_city", r11);     // Catch: JSONException -> L10
        r0.put("invited_id", r18);     // Catch: JSONException -> L10
        r0.put("same_city_latlng", r12);     // Catch: JSONException -> L10
        r0.put(RemoteMessageConst.Notification.CONTENT, r14);     // Catch: JSONException -> L10
        r0.put("pluginMode", r19);     // Catch: JSONException -> L10
        r0.put("isPaidLive", com.yy.hiyo.im.o.a(r6));     // Catch: JSONException -> L10
        if (p1.G(r15) == true) goto L6;
    L8:
        r0.put("gid", r17);     // Catch: JSONException -> L10
        r0.put("roomCover", r20);     // Catch: JSONException -> L10
        r0.put("room_source", r21);     // Catch: JSONException -> L10
        r1.put("vchat", r0);     // Catch: JSONException -> L10
        r1.put("payload", r10);     // Catch: JSONException -> L10
        JSONObject r2 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L10
        r2.put("inviteUrl", r13);     // Catch: JSONException -> L10
        r1.put("family", r2);     // Catch: JSONException -> L10
    L13:
        return r1.toString();
    L6:
        if (p1.G(r16) == false) goto L8;
        r0.put("game_trans_key", r15);     // Catch: JSONException -> L10
        r0.put("game_trans_value", r16);     // Catch: JSONException -> L10
    L10:
        e = move-exception;
        e.printStackTrace();
        goto L13
    }

    public String initVoiceRoomInvitePushPayload(int r5, String r6, long r7, String r9, String r10, String r11, String r12, String r13, int r14) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        JSONObject r2 = com.yy.base.utils.json.a.e();
        r1.put("session_id", r6);     // Catch: JSONException -> L5
        r1.put("from_uid", r7);     // Catch: JSONException -> L5
        r1.put("roomid", r9);     // Catch: JSONException -> L5
        r1.put("room_token", r10);     // Catch: JSONException -> L5
        r1.put("room_source", r12);     // Catch: JSONException -> L5
        r1.put("gid", r13);     // Catch: JSONException -> L5
        r1.put("pluginMode", r14);     // Catch: JSONException -> L5
        r2.put("inviteUrl", r11);     // Catch: JSONException -> L5
        r0.put("vchat", r1);     // Catch: JSONException -> L5
        r0.put("type", r5);     // Catch: JSONException -> L5
        r0.put("push_source", PushSourceType.kPushSourceChannelInvite.getValue());     // Catch: JSONException -> L5
        r0.put("family", r2);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.base.logger.m.l("MsgContentCreator", "initVoiceRoomInvitePushPayload ex: %s", new Object[]{e});
        goto L8
    }

    public String initWebJumpPushPayload(int r4, String r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r1.put(RemoteMessageConst.Notification.URL, r5);     // Catch: JSONException -> L5
        r0.put("type", r4);     // Catch: JSONException -> L5
        r0.put("webjump", r1);     // Catch: JSONException -> L5
    L8:
        return r0.toString();
    L5:
        e = move-exception;
        com.yy.base.logger.m.l("MsgContentCreator", "initWebJumpPushPayload ex: %s", new Object[]{e});
        goto L8
    }
}
