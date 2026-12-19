package com.yy.appbase.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.db.ListIntegerConverter;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.RelationInfo;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class ImMessageDBBean_ implements EntityInfo<ImMessageDBBean> {
    public static final Property<ImMessageDBBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<ImMessageDBBean> __CURSOR_FACTORY = null;
    public static final Class<ImMessageDBBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<ImMessageDBBean> __ID_PROPERTY = null;
    public static final ImMessageDBBean_ __INSTANCE = null;
    public static final Property<ImMessageDBBean> againstDesc = null;
    public static final Property<ImMessageDBBean> againstSource = null;
    public static final Property<ImMessageDBBean> bindType = null;
    public static final Property<ImMessageDBBean> channelId = null;
    public static final Property<ImMessageDBBean> chatType = null;
    public static final Property<ImMessageDBBean> clientSendTime = null;
    public static final Property<ImMessageDBBean> content = null;
    public static final Property<ImMessageDBBean> contentType = null;
    public static final Property<ImMessageDBBean> diamondNum = null;
    public static final Property<ImMessageDBBean> emojiType = null;
    public static final Property<ImMessageDBBean> extra = null;
    public static final Property<ImMessageDBBean> fakeType = null;
    public static final Property<ImMessageDBBean> familyLevel = null;
    public static final Property<ImMessageDBBean> familyName = null;
    public static final Property<ImMessageDBBean> fromDiscoveryPage = null;
    public static final Property<ImMessageDBBean> fromGameWinCount = null;
    public static final Property<ImMessageDBBean> fromType = null;
    public static final Property<ImMessageDBBean> gameId = null;
    public static final Property<ImMessageDBBean> gameState = null;
    public static final Property<ImMessageDBBean> gpOrderId = null;
    public static final Property<ImMessageDBBean> id = null;
    public static final RelationInfo<ImMessageDBBean, ImSessionDBBean> imSession = null;
    public static final Property<ImMessageDBBean> imSessionId = null;
    public static final Property<ImMessageDBBean> imageUrl = null;
    public static final Property<ImMessageDBBean> invitationCode = null;
    public static final Property<ImMessageDBBean> invitedId = null;
    public static final Property<ImMessageDBBean> isRead = null;
    public static final Property<ImMessageDBBean> isSameCity = null;
    public static final Property<ImMessageDBBean> isSendByMe = null;
    public static final Property<ImMessageDBBean> jumpType = null;
    public static final Property<ImMessageDBBean> jumpUrl = null;
    public static final Property<ImMessageDBBean> linkMap = null;
    public static final Property<ImMessageDBBean> memberCount = null;
    public static final Property<ImMessageDBBean> memberLimit = null;
    public static final Property<ImMessageDBBean> msgId = null;
    public static final Property<ImMessageDBBean> msgInnertype = null;
    public static final Property<ImMessageDBBean> msgType = null;
    public static final Property<ImMessageDBBean> newGuideStrategyType = null;
    public static final Property<ImMessageDBBean> officeTxtButton = null;
    public static final Property<ImMessageDBBean> officeTxtTitle = null;
    public static final Property<ImMessageDBBean> orderId = null;
    public static final Property<ImMessageDBBean> orderState = null;
    public static final Property<ImMessageDBBean> orderTime = null;
    public static final Property<ImMessageDBBean> postContent = null;
    public static final Property<ImMessageDBBean> postCreatorAvatar = null;
    public static final Property<ImMessageDBBean> postId = null;
    public static final Property<ImMessageDBBean> postImage = null;
    public static final Property<ImMessageDBBean> postImgCount = null;
    public static final Property<ImMessageDBBean> postLiked = null;
    public static final Property<ImMessageDBBean> postTime = null;
    public static final Property<ImMessageDBBean> postType = null;
    public static final Property<ImMessageDBBean> price = null;
    public static final Property<ImMessageDBBean> pushid = null;
    public static final Property<ImMessageDBBean> reportContent = null;
    public static final Property<ImMessageDBBean> reportNick = null;
    public static final Property<ImMessageDBBean> reportNote = null;
    public static final Property<ImMessageDBBean> reportPunishment = null;
    public static final Property<ImMessageDBBean> reportReason = null;
    public static final Property<ImMessageDBBean> reportTime = null;
    public static final Property<ImMessageDBBean> reportTitle = null;
    public static final Property<ImMessageDBBean> reserve1 = null;
    public static final Property<ImMessageDBBean> reserve2 = null;
    public static final Property<ImMessageDBBean> reserve3 = null;
    public static final Property<ImMessageDBBean> reserve4 = null;
    public static final Property<ImMessageDBBean> reserve5 = null;
    public static final Property<ImMessageDBBean> reserveInt1 = null;
    public static final Property<ImMessageDBBean> reserveInt2 = null;
    public static final Property<ImMessageDBBean> reserveInt3 = null;
    public static final Property<ImMessageDBBean> reserveInt4 = null;
    public static final Property<ImMessageDBBean> reserveInt5 = null;
    public static final Property<ImMessageDBBean> revokeType = null;
    public static final Property<ImMessageDBBean> roomHostAvagtar = null;
    public static final Property<ImMessageDBBean> roomName = null;
    public static final Property<ImMessageDBBean> roomPwdToken = null;
    public static final Property<ImMessageDBBean> roomSource = null;
    public static final Property<ImMessageDBBean> roomeId = null;
    public static final Property<ImMessageDBBean> sameCityLatLng = null;
    public static final Property<ImMessageDBBean> sendTime = null;
    public static final Property<ImMessageDBBean> serial = null;
    public static final Property<ImMessageDBBean> sessionId = null;
    public static final Property<ImMessageDBBean> setId = null;
    public static final Property<ImMessageDBBean> source = null;
    public static final Property<ImMessageDBBean> srcCurrencySymbol = null;
    public static final Property<ImMessageDBBean> status = null;
    public static final Property<ImMessageDBBean> strategyType = null;
    public static final Property<ImMessageDBBean> tag = null;
    public static final Property<ImMessageDBBean> tags = null;
    public static final Property<ImMessageDBBean> targetGameWinCount = null;
    public static final Property<ImMessageDBBean> toUserHeader = null;
    public static final Property<ImMessageDBBean> toUserId = null;
    public static final Property<ImMessageDBBean> toUserName = null;
    public static final Property<ImMessageDBBean> ttl = null;
    public static final Property<ImMessageDBBean> uid = null;
    public static final Property<ImMessageDBBean> uuid = null;
    public static final Property<ImMessageDBBean> violatingMsg = null;

    @Internal
    static final class a implements io.objectbox.internal.c<ImMessageDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(ImMessageDBBean r3) {
            return b(r3);
        }

        public long b(ImMessageDBBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = ImMessageDBBean.class;
        __CURSOR_FACTORY = new ImMessageDBBeanCursor.a();
        __ID_GETTER = new a();
        ImMessageDBBean_ r0 = new ImMessageDBBean_();
        __INSTANCE = r0;
        Class r12 = Long.TYPE;
        Property<ImMessageDBBean> r11 = new Property(r0, 0, 1, r12, "id", true, "id");
        id = r11;
        Property<ImMessageDBBean> r13 = new Property(r0, 1, 2, r12, "uid");
        uid = r13;
        Property<ImMessageDBBean> r14 = new Property(r0, 2, 3, String.class, RemoteMessageConst.Notification.CONTENT);
        content = r14;
        Property<ImMessageDBBean> r15 = new Property(r0, 3, 4, r12, RemoteMessageConst.MSGID);
        msgId = r15;
        Class r7 = Boolean.TYPE;
        Property<ImMessageDBBean> r16 = new Property(r0, 4, 5, r7, "isSendByMe");
        isSendByMe = r16;
        Property<ImMessageDBBean> r17 = new Property(r0, 5, 6, r12, RemoteMessageConst.SEND_TIME);
        sendTime = r17;
        Property<ImMessageDBBean> r18 = new Property(r0, 6, 7, r12, "clientSendTime");
        clientSendTime = r18;
        Property<ImMessageDBBean> r19 = new Property(r0, 7, 8, r7, "isRead");
        isRead = r19;
        Class r21 = Integer.TYPE;
        Property<ImMessageDBBean> r20 = new Property(r0, 8, 9, r21, "status");
        status = r20;
        Property<ImMessageDBBean> r22 = new Property(r0, 9, 10, r21, "fakeType");
        fakeType = r22;
        Property<ImMessageDBBean> r23 = new Property(r0, 10, 11, r21, "msgType");
        msgType = r23;
        Property<ImMessageDBBean> r24 = new Property(r0, 11, 84, r12, "msgInnertype");
        msgInnertype = r24;
        Property<ImMessageDBBean> r25 = new Property(r0, 12, 85, r12, "pushid");
        pushid = r25;
        Property<ImMessageDBBean> r26 = new Property(r0, 13, 12, r21, "contentType");
        contentType = r26;
        Property<ImMessageDBBean> r27 = new Property(r0, 14, 58, String.class, "violatingMsg");
        violatingMsg = r27;
        Property<ImMessageDBBean> r28 = new Property(r0, 15, 13, String.class, "extra");
        extra = r28;
        Property<ImMessageDBBean> r29 = new Property(r0, 16, 14, String.class, RemoteMessageConst.Notification.TAG);
        tag = r29;
        Property<ImMessageDBBean> r30 = new Property(r0, 17, 15, String.class, "reserve1");
        reserve1 = r30;
        Property<ImMessageDBBean> r31 = new Property(r0, 18, 16, String.class, "reserve2");
        reserve2 = r31;
        Property<ImMessageDBBean> r32 = new Property(r0, 19, 17, String.class, "reserve3");
        reserve3 = r32;
        Property<ImMessageDBBean> r33 = new Property(r0, 20, 18, String.class, "reserve4");
        reserve4 = r33;
        Property<ImMessageDBBean> r34 = new Property(r0, 21, 47, String.class, "reserve5");
        reserve5 = r34;
        Property<ImMessageDBBean> r35 = new Property(r0, 22, 48, r21, "reserveInt1");
        reserveInt1 = r35;
        Property<ImMessageDBBean> r36 = new Property(r0, 23, 92, r21, "reserveInt2");
        reserveInt2 = r36;
        Property<ImMessageDBBean> r37 = new Property(r0, 24, 93, r21, "reserveInt3");
        reserveInt3 = r37;
        Property<ImMessageDBBean> r38 = new Property(r0, 25, 94, r21, "reserveInt4");
        reserveInt4 = r38;
        Property<ImMessageDBBean> r39 = new Property(r0, 26, 95, r21, "reserveInt5");
        reserveInt5 = r39;
        Property<ImMessageDBBean> r40 = new Property(r0, 27, 19, r21, "fromType");
        fromType = r40;
        Property<ImMessageDBBean> r41 = new Property(r0, 28, 20, r21, "chatType");
        chatType = r41;
        Property<ImMessageDBBean> r42 = new Property(r0, 29, 21, String.class, "sessionId");
        sessionId = r42;
        Property<ImMessageDBBean> r43 = new Property(r0, 30, 80, r7, "fromDiscoveryPage");
        fromDiscoveryPage = r43;
        Property<ImMessageDBBean> r44 = new Property(r0, 31, 22, r12, "toUserId");
        toUserId = r44;
        Property<ImMessageDBBean> r45 = new Property(r0, 32, 23, String.class, "toUserName");
        toUserName = r45;
        Property<ImMessageDBBean> r46 = new Property(r0, 33, 24, String.class, "toUserHeader");
        toUserHeader = r46;
        Property<ImMessageDBBean> r47 = new Property(r0, 34, 25, String.class, "imageUrl");
        imageUrl = r47;
        Property<ImMessageDBBean> r48 = new Property(r0, 35, 26, String.class, "jumpUrl");
        jumpUrl = r48;
        Property<ImMessageDBBean> r49 = new Property(r0, 36, 28, String.class, "reportTitle");
        reportTitle = r49;
        Property<ImMessageDBBean> r50 = new Property(r0, 37, 29, String.class, "reportContent");
        reportContent = r50;
        Property<ImMessageDBBean> r51 = new Property(r0, 38, 30, String.class, "reportNick");
        reportNick = r51;
        Property<ImMessageDBBean> r52 = new Property(r0, 39, 31, String.class, "reportReason");
        reportReason = r52;
        Property<ImMessageDBBean> r53 = new Property(r0, 40, 32, r12, "reportTime");
        reportTime = r53;
        Property<ImMessageDBBean> r54 = new Property(r0, 41, 33, String.class, "reportPunishment");
        reportPunishment = r54;
        Property<ImMessageDBBean> r55 = new Property(r0, 42, 34, String.class, "reportNote");
        reportNote = r55;
        Property<ImMessageDBBean> r56 = new Property(r0, 43, 69, String.class, "againstSource");
        againstSource = r56;
        Property<ImMessageDBBean> r57 = new Property(r0, 44, 70, String.class, "againstDesc");
        againstDesc = r57;
        Property<ImMessageDBBean> r58 = new Property(r0, 45, 35, String.class, "roomeId");
        roomeId = r58;
        Property<ImMessageDBBean> r59 = new Property(r0, 46, 36, String.class, "roomName");
        roomName = r59;
        Property<ImMessageDBBean> r60 = new Property(r0, 47, 37, String.class, "roomHostAvagtar");
        roomHostAvagtar = r60;
        Property<ImMessageDBBean> r61 = new Property(r0, 48, 38, String.class, "roomPwdToken");
        roomPwdToken = r61;
        Property<ImMessageDBBean> r62 = new Property(r0, 49, 86, String.class, "invitationCode");
        invitationCode = r62;
        Property<ImMessageDBBean> r63 = new Property(r0, 50, 79, String.class, "roomSource");
        roomSource = r63;
        Property<ImMessageDBBean> r64 = new Property(r0, 51, 50, r7, "isSameCity");
        isSameCity = r64;
        Property<ImMessageDBBean> r65 = new Property(r0, 52, 51, String.class, "sameCityLatLng");
        sameCityLatLng = r65;
        Property<ImMessageDBBean> r66 = new Property(r0, 53, 59, r21, "strategyType");
        strategyType = r66;
        Property<ImMessageDBBean> r67 = new Property(r0, 54, 60, r21, "newGuideStrategyType");
        newGuideStrategyType = r67;
        Property<ImMessageDBBean> r68 = new Property(r0, 55, 61, String.class, "postId");
        postId = r68;
        Property<ImMessageDBBean> r69 = new Property(r0, 56, 62, r21, "postType");
        postType = r69;
        Property<ImMessageDBBean> r70 = new Property(r0, 57, 63, r12, "postTime");
        postTime = r70;
        Property<ImMessageDBBean> r71 = new Property(r0, 58, 64, String.class, "postImage");
        postImage = r71;
        Property<ImMessageDBBean> r72 = new Property(r0, 59, 65, String.class, "postContent");
        postContent = r72;
        Property<ImMessageDBBean> r73 = new Property(r0, 60, 66, String.class, "postCreatorAvatar");
        postCreatorAvatar = r73;
        Property<ImMessageDBBean> r74 = new Property(r0, 61, 77, r21, "postImgCount");
        postImgCount = r74;
        Property<ImMessageDBBean> r75 = new Property(r0, 62, 78, r7, "postLiked");
        postLiked = r75;
        Property<ImMessageDBBean> r76 = new Property(r0, 63, 68, String.class, "setId");
        setId = r76;
        Property<ImMessageDBBean> r77 = new Property(r0, 64, 49, r21, "bindType");
        bindType = r77;
        Property<ImMessageDBBean> r78 = new Property(r0, 65, 52, r21, "emojiType");
        emojiType = r78;
        Property<ImMessageDBBean> r79 = new Property(r0, 66, 56, r21, "source");
        source = r79;
        Property<ImMessageDBBean> r80 = new Property(r0, 67, 76, r21, RemoteMessageConst.TTL);
        ttl = r80;
        Property<ImMessageDBBean> r81 = new Property(r0, 68, 39, String.class, "gpOrderId");
        gpOrderId = r81;
        Property<ImMessageDBBean> r82 = new Property(r0, 69, 40, String.class, "orderId");
        orderId = r82;
        Property<ImMessageDBBean> r83 = new Property(r0, 70, 54, String.class, RemoteMessageConst.Notification.CHANNEL_ID);
        channelId = r83;
        Property<ImMessageDBBean> r84 = new Property(r0, 71, 55, String.class, "gameId");
        gameId = r84;
        Property<ImMessageDBBean> r85 = new Property(r0, 72, 87, r21, "fromGameWinCount");
        fromGameWinCount = r85;
        Property<ImMessageDBBean> r86 = new Property(r0, 73, 88, r21, "targetGameWinCount");
        targetGameWinCount = r86;
        Property<ImMessageDBBean> r87 = new Property(r0, 74, 89, r21, "gameState");
        gameState = r87;
        Property<ImMessageDBBean> r88 = new Property(r0, 75, 53, r21, "jumpType");
        jumpType = r88;
        Property<ImMessageDBBean> r89 = new Property(r0, 76, 57, String.class, "serial");
        serial = r89;
        Property<ImMessageDBBean> r90 = new Property(r0, 77, 67, String.class, "uuid");
        uuid = r90;
        Property<ImMessageDBBean> r91 = new Property(r0, 78, 71, r12, "memberCount");
        memberCount = r91;
        Property<ImMessageDBBean> r92 = new Property(r0, 79, 72, r12, "memberLimit");
        memberLimit = r92;
        Property<ImMessageDBBean> r93 = new Property(r0, 80, 73, String.class, "familyName");
        familyName = r93;
        Property<ImMessageDBBean> r94 = new Property(r0, 81, 75, r21, "familyLevel");
        familyLevel = r94;
        Property<ImMessageDBBean> r95 = new Property(r0, 82, 81, String.class, "invitedId");
        invitedId = r95;
        Property<ImMessageDBBean> r96 = new Property(r0, 83, 82, String.class, "linkMap", false, "linkMap", MapIntegerConverter.class, Map.class);
        linkMap = r96;
        Property<ImMessageDBBean> r97 = new Property(r0, 84, 96, String.class, "tags", false, "tags", ListIntegerConverter.class, List.class);
        tags = r97;
        Property<ImMessageDBBean> r8 = new Property(r0, 85, 83, r21, "revokeType");
        revokeType = r8;
        Property<ImMessageDBBean> r9 = new Property(r0, 86, 45, String.class, "srcCurrencySymbol");
        srcCurrencySymbol = r9;
        Property<ImMessageDBBean> r10 = new Property(r0, 87, 41, r12, "orderTime");
        orderTime = r10;
        Property<ImMessageDBBean> r98 = new Property(r0, 88, 42, r12, "diamondNum");
        diamondNum = r98;
        Property<ImMessageDBBean> r99 = new Property(r0, 89, 43, r21, "orderState");
        orderState = r99;
        Property<ImMessageDBBean> r210 = new Property(r0, 90, 44, Double.TYPE, "price");
        price = r210;
        Property<ImMessageDBBean> r100 = new Property(r0, 91, 90, String.class, "officeTxtTitle");
        officeTxtTitle = r100;
        Property<ImMessageDBBean> r101 = new Property(r0, 92, 91, String.class, "officeTxtButton");
        officeTxtButton = r101;
        Property<ImMessageDBBean> r102 = new Property(r0, 93, 27, r12, "imSessionId", true);
        imSessionId = r102;
        __ALL_PROPERTIES = new Property[]{r11, r13, r14, r15, r16, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r8, r9, r10, r98, r99, r210, r100, r101, r102};
        __ID_PROPERTY = r11;
        imSession = new RelationInfo(r0, ImSessionDBBean_.__INSTANCE, r102, new AnonymousClass1());
    }

    public ImMessageDBBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<ImMessageDBBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<ImMessageDBBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "ImMessageDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<ImMessageDBBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 6;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "ImMessageDBBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<ImMessageDBBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<ImMessageDBBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
