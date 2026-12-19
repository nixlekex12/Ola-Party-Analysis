package com.yy.appbase.data;

import android.text.SpannableString;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import io.objectbox.BoxStore;
import io.objectbox.annotation.Convert;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.Transient;
import io.objectbox.relation.ToOne;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public class ImMessageDBBean implements b {
    transient BoxStore __boxStore;
    String againstDesc;
    String againstSource;
    int bindType;
    private String channelId;
    int chatType;

    @Index
    long clientSendTime;
    String content;
    int contentType;
    private long diamondNum;
    int emojiType;

    @Transient
    Object extObj;
    String extra;
    int fakeType;
    private int familyLevel;
    private String familyName;
    boolean fromDiscoveryPage;
    private int fromGameWinCount;
    int fromType;
    private String gameId;
    private int gameState;
    private String gpOrderId;

    @Id
    public long id;
    public ToOne<ImSessionDBBean> imSession;
    String imageUrl;
    String invitationCode;
    private String invitedId;
    boolean isRead;
    boolean isSameCity;
    boolean isSendByMe;
    private int jumpType;
    String jumpUrl;

    @Nullable
    @Convert
    private Map<String, Integer> linkMap;
    private long memberCount;
    private long memberLimit;
    long msgId;
    long msgInnertype;
    int msgType;
    int newGuideStrategyType;
    private String officeTxtButton;
    private String officeTxtTitle;
    private String orderId;
    private int orderState;
    private long orderTime;
    String postContent;
    String postCreatorAvatar;
    String postId;
    String postImage;
    int postImgCount;
    boolean postLiked;
    long postTime;
    int postType;
    private double price;
    long pushid;
    String reportContent;
    String reportNick;
    String reportNote;
    String reportPunishment;
    String reportReason;
    long reportTime;
    String reportTitle;
    String reserve1;
    String reserve2;
    String reserve3;
    String reserve4;
    String reserve5;
    int reserveInt1;
    int reserveInt2;
    int reserveInt3;
    int reserveInt4;
    int reserveInt5;
    private int revokeType;
    String roomHostAvagtar;
    String roomName;
    String roomPwdToken;
    private String roomSource;
    String roomeId;
    String sameCityLatLng;
    long sendTime;
    private String serial;
    String sessionId;
    String setId;
    int source;

    @Transient
    SpannableString spannableString;
    private String srcCurrencySymbol;
    int status;
    int strategyType;
    String tag;

    @Nullable
    @Convert
    private List<Integer> tags;
    private int targetGameWinCount;
    String toUserHeader;
    long toUserId;
    String toUserName;
    private int ttl;
    long uid;
    private String uuid;
    String violatingMsg;

    public ImMessageDBBean() {
        this.imSession = new ToOne(this, ImMessageDBBean_.imSession);
        this.content = "";
        this.fakeType = 0;
        this.fromType = 0;
        this.chatType = 1;
        this.strategyType = 0;
        this.newGuideStrategyType = 0;
        this.revokeType = -1;
    }

    public static ImMessageDBBean copy(ImMessageDBBean r3) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setContent(r3.getContent());
        r0.setExtObj(r3.getExtObj());
        r0.setToUserId(r3.getToUserId());
        r0.setUid(r3.getUid());
        r0.setToUserHeader(r3.getToUserHeader());
        r0.setToUserName(r3.getToUserName());
        r0.setChatType(r3.getChatType());
        r0.setExtra(r3.getExtra());
        r0.setFakeType(r3.getFakeType());
        r0.setFromType(r3.getFromType());
        r0.setContentType(r3.getContentType());
        r0.setImageUrl(r3.getImageUrl());
        r0.setJumpUrl(r3.getJumpUrl());
        r0.setMsgId(r3.getMsgId());
        r0.setRead(r3.isRead());
        r0.setStatus(r3.getStatus());
        r0.setSendByMe(r3.isSendByMe());
        r0.setSessionId(r3.getSessionId());
        r0.setTag(r3.getTag());
        r0.setViolatingMsg(r3.getViolatingMsg());
        r0.setReserve1(r3.getReserve1());
        r0.setReserve2(r3.getReserve2());
        r0.setReserve3(r3.getReserve3());
        r0.setReserve4(r3.getReserve4());
        r0.setSendTime(r3.getSendTime());
        r0.setMsgType(r3.getMsgType());
        r0.setClientSendTime(r3.getClientSendTime());
        r0.setReportContent(r3.getReportContent());
        r0.setReportNick(r3.getReportNick());
        r0.setReportNote(r3.getReportNote());
        r0.setReportPunishment(r3.getReportPunishment());
        r0.setReportReason(r3.getReportReason());
        r0.setReportTime(r3.getReportTime());
        r0.setReportTitle(r3.getReportTitle());
        r0.setRoomeId(r3.getRoomeId());
        r0.setRoomName(r3.getRoomName());
        r0.setRoomPwdToken(r3.getRoomPwdToken());
        r0.setRoomHostAvagtar(r3.getRoomHostAvagtar());
        r0.setSameCity(r3.isSameCity());
        r0.setFromDiscoveryPage(r3.getFromDiscoveryPage());
        r0.setSameCityLatLng(r3.getSameCityLatLng());
        r0.setPostId(r3.getPostId());
        r0.setPostType(r3.getPostType());
        r0.setPostTime(r3.getPostTime());
        r0.setPostContent(r3.getPostContent());
        r0.setPostImage(r3.getPostImage());
        r0.setPostImgCount(r3.getPostImgCount());
        r0.setPostLiked(r3.isPostLiked());
        r0.setSpannableString(r3.getSpannableString());
        r0.setReserve5(r3.getReserve5());
        r0.setReserveInt1(r3.getReserveInt1());
        r0.setReserveInt2(r3.getReserveInt2());
        r0.setReserveInt3(r3.getReserveInt3());
        r0.setReserveInt4(r3.getReserveInt4());
        r0.setReserveInt5(r3.getReserveInt5());
        r0.setBindType(r3.getBindType());
        r0.setEmojiType(r3.getEmojiType());
        r0.setJumpType(r3.getJumpType());
        r0.setSource(r3.getSource());
        r0.setSerial(r3.getSerial());
        r0.setStrategyType(r3.getStrategyType());
        r0.setNewGuideStrategyType(r3.getNewGuideStrategyType());
        r0.setUuid(r3.getUuid());
        r0.setSetId(r3.getSetId());
        r0.setTtl(r3.getTtl());
        r0.setLinkMap(r3.getLinkMap());
        r0.setFromGameWinCount(r3.getFromGameWinCount());
        r0.setTargetGameWinCount(r3.getTargetGameWinCount());
        r0.setGameState(r3.getGameState());
        r0.setPushid(r3.getPushid());
        r0.setMsgInnertype(r3.getMsgInnertype());
        r0.setRevokeType(r3.getRevokeType());
        r0.setTags(r3.getTags());
        return r0;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public String getAgainstDesc() {
        return this.againstDesc;
    }

    public String getAgainstSource() {
        return this.againstSource;
    }

    public int getBindType() {
        return this.bindType;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public int getChatType() {
        return this.chatType;
    }

    public long getClientSendTime() {
        return this.clientSendTime;
    }

    public String getContent() {
        return this.content;
    }

    public int getContentType() {
        return this.contentType;
    }

    public long getDiamondNum() {
        return this.diamondNum;
    }

    public int getEmojiType() {
        return this.emojiType;
    }

    public Object getExtObj() {
        return this.extObj;
    }

    public String getExtra() {
        String r0 = this.extra;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public int getFakeType() {
        return this.fakeType;
    }

    public int getFamilyLevel() {
        return this.familyLevel;
    }

    public String getFamilyName() {
        return this.familyName;
    }

    public boolean getFromDiscoveryPage() {
        return this.fromDiscoveryPage;
    }

    public int getFromGameWinCount() {
        return this.fromGameWinCount;
    }

    public int getFromType() {
        return this.fromType;
    }

    public String getGameId() {
        return this.gameId;
    }

    public int getGameState() {
        return this.gameState;
    }

    public String getGpOrderId() {
        return this.gpOrderId;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    public int[] getImageSize() {
        String r0 = this.reserve1;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.contains(":") == false) goto L19;
        String[] r1 = this.reserve1.split(":", 2);
        if (r1.length != 2) goto L20;
        int r2 = p1.N(r1[1]);     // Catch: NumberFormatException -> L12
        int[] r3 = {p1.N(r1[0]), r2};     // Catch: NumberFormatException -> L12
        if (r3[0] <= 0) goto L21;
        if (r2 <= 0) goto L22;
        return r3;
    L22:
        return null;
    L21:
        return null;
    L12:
        e = move-exception;
        e.printStackTrace();
        return null;
    L20:
        return null;
    L19:
        return null;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return Long.valueOf(this.clientSendTime);
    }

    public String getInvitationCode() {
        return this.invitationCode;
    }

    public String getInvitedId() {
        return this.invitedId;
    }

    public int getJumpType() {
        return this.jumpType;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    public Map<String, Integer> getLinkMap() {
        return this.linkMap;
    }

    @Override // com.yy.appbase.data.b
    public long getLongIndex() {
        return this.clientSendTime;
    }

    @Override // com.yy.appbase.data.b
    public int getMaxStoreNum() {
        if (com.yy.base.g.f == false) goto L6;
        return 1000;
    L6:
        return AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
    }

    public long getMemberCount() {
        return this.memberCount;
    }

    public long getMemberLimit() {
        return this.memberLimit;
    }

    public long getMsgId() {
        return this.msgId;
    }

    public long getMsgInnertype() {
        return this.msgInnertype;
    }

    public int getMsgType() {
        return this.msgType;
    }

    public int getNewGuideStrategyType() {
        return this.newGuideStrategyType;
    }

    public String getOfficeTxtButton() {
        return this.officeTxtButton;
    }

    public String getOfficeTxtTitle() {
        return this.officeTxtTitle;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public int getOrderState() {
        return this.orderState;
    }

    public long getOrderTime() {
        return this.orderTime;
    }

    public String getPostContent() {
        return this.postContent;
    }

    public String getPostId() {
        return this.postId;
    }

    public String getPostImage() {
        return this.postImage;
    }

    public int getPostImgCount() {
        return this.postImgCount;
    }

    public long getPostTime() {
        return this.postTime;
    }

    public int getPostType() {
        return this.postType;
    }

    public double getPrice() {
        return this.price;
    }

    public long getPushid() {
        return this.pushid;
    }

    public String getReportContent() {
        return this.reportContent;
    }

    public String getReportNick() {
        return this.reportNick;
    }

    public String getReportNote() {
        return this.reportNote;
    }

    public String getReportPunishment() {
        return this.reportPunishment;
    }

    public String getReportReason() {
        return this.reportReason;
    }

    public long getReportTime() {
        return this.reportTime;
    }

    public String getReportTitle() {
        return this.reportTitle;
    }

    public String getReserve1() {
        return this.reserve1;
    }

    public String getReserve2() {
        return this.reserve2;
    }

    public String getReserve3() {
        return this.reserve3;
    }

    public String getReserve4() {
        return this.reserve4;
    }

    public String getReserve5() {
        return this.reserve5;
    }

    public int getReserveInt1() {
        return this.reserveInt1;
    }

    public int getReserveInt2() {
        return this.reserveInt2;
    }

    public int getReserveInt3() {
        return this.reserveInt3;
    }

    public int getReserveInt4() {
        return this.reserveInt4;
    }

    public int getReserveInt5() {
        return this.reserveInt5;
    }

    public int getRevokeType() {
        return this.revokeType;
    }

    public String getRoomHostAvagtar() {
        return this.roomHostAvagtar;
    }

    public String getRoomName() {
        return this.roomName;
    }

    public String getRoomPwdToken() {
        return this.roomPwdToken;
    }

    public String getRoomSource() {
        return this.roomSource;
    }

    public String getRoomeId() {
        return this.roomeId;
    }

    public String getSameCityLatLng() {
        return this.sameCityLatLng;
    }

    public long getSendTime() {
        return this.sendTime;
    }

    public String getSerial() {
        return this.serial;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getSetId() {
        return this.setId;
    }

    public int getSource() {
        return this.source;
    }

    public SpannableString getSpannableString() {
        return this.spannableString;
    }

    public String getSrcCurrencySymbol() {
        return this.srcCurrencySymbol;
    }

    public int getStatus() {
        return this.status;
    }

    public int getStrategyType() {
        return this.strategyType;
    }

    public String getTag() {
        return this.tag;
    }

    public List<Integer> getTags() {
        return this.tags;
    }

    public int getTargetGameWinCount() {
        return this.targetGameWinCount;
    }

    public String getToUserHeader() {
        return this.toUserHeader;
    }

    public long getToUserId() {
        return this.toUserId;
    }

    public String getToUserName() {
        return this.toUserName;
    }

    public int getTtl() {
        return this.ttl;
    }

    public long getUid() {
        return this.uid;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getViolatingMsg() {
        return this.violatingMsg;
    }

    public String getpostCreatorAvatar() {
        return this.postCreatorAvatar;
    }

    public boolean isEmoji() {
        if (this.emojiType != 1) goto L5;
        return true;
    L5:
        if (isGifWithFileName() == true) goto L10;
        return false;
    L10:
        return true;
    }

    public boolean isGifWithFileName() {
    L8:
        e = move-exception;
        e.printStackTrace();
        return false;
    L4:
        if (TextUtils.isEmpty(this.content) == false) goto L6;
        return false;
    L6:
        int r1 = this.content.lastIndexOf(".");     // Catch: Exception -> L8
        return this.content.substring(r1).contains("gif");
    }

    public boolean isPostLiked() {
        return this.postLiked;
    }

    public boolean isRead() {
        return this.isRead;
    }

    public boolean isSameCity() {
        return this.isSameCity;
    }

    public boolean isSendByMe() {
        return this.isSendByMe;
    }

    public boolean isTenorGif() {
        if (this.contentType == 2) goto L5;
        return false;
    L5:
        if (getReserveInt1() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    public void setAgainstDesc(String r1) {
        this.againstDesc = r1;
    }

    public void setAgainstSource(String r1) {
        this.againstSource = r1;
    }

    public void setBindType(int r1) {
        this.bindType = r1;
    }

    public void setChannelId(String r1) {
        this.channelId = r1;
    }

    public void setChatType(int r1) {
        this.chatType = r1;
    }

    public void setClientSendTime(long r1) {
        this.clientSendTime = r1;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setContentType(int r1) {
        this.contentType = r1;
    }

    public void setDiamondNum(long r1) {
        this.diamondNum = r1;
    }

    public void setEmojiType(int r1) {
        this.emojiType = r1;
    }

    public void setExtObj(Object r1) {
        this.extObj = r1;
    }

    public void setExtra(String r1) {
        this.extra = r1;
    }

    public void setFakeType(int r1) {
        this.fakeType = r1;
    }

    public void setFamilyLevel(int r1) {
        this.familyLevel = r1;
    }

    public void setFamilyName(String r1) {
        this.familyName = r1;
    }

    public void setFromDiscoveryPage(boolean r1) {
        this.fromDiscoveryPage = r1;
    }

    public void setFromGameWinCount(int r1) {
        this.fromGameWinCount = r1;
    }

    public void setFromType(int r1) {
        this.fromType = r1;
    }

    public void setGameId(String r1) {
        this.gameId = r1;
    }

    public void setGameState(int r1) {
        this.gameState = r1;
    }

    public void setGpOrderId(String r1) {
        this.gpOrderId = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public void setImageUrl(String r1) {
        this.imageUrl = r1;
    }

    public void setInvitationCode(String r1) {
        this.invitationCode = r1;
    }

    public void setInvitedId(String r1) {
        this.invitedId = r1;
    }

    public void setJumpType(int r1) {
        this.jumpType = r1;
    }

    public void setJumpUrl(String r1) {
        this.jumpUrl = r1;
    }

    public void setLinkMap(@Nullable Map<String, Integer> r1) {
        this.linkMap = r1;
    }

    public void setMemberCount(long r1) {
        this.memberCount = r1;
    }

    public void setMemberLimit(long r1) {
        this.memberLimit = r1;
    }

    public void setMsgId(long r1) {
        this.msgId = r1;
    }

    public void setMsgInnertype(long r1) {
        this.msgInnertype = r1;
    }

    public void setMsgType(int r1) {
        this.msgType = r1;
    }

    public void setNewGuideStrategyType(int r1) {
        this.newGuideStrategyType = r1;
    }

    public void setOfficeTxtButton(String r1) {
        this.officeTxtButton = r1;
    }

    public void setOfficeTxtTitle(String r1) {
        this.officeTxtTitle = r1;
    }

    public void setOrderCurrencySymbol(String r1) {
        this.srcCurrencySymbol = r1;
    }

    public void setOrderId(String r1) {
        this.orderId = r1;
    }

    public void setOrderState(int r1) {
        this.orderState = r1;
    }

    public void setOrderTime(long r1) {
        this.orderTime = r1;
    }

    public void setPostContent(String r1) {
        this.postContent = r1;
    }

    public void setPostId(String r1) {
        this.postId = r1;
    }

    public void setPostImage(String r1) {
        this.postImage = r1;
    }

    public void setPostImgCount(int r1) {
        this.postImgCount = r1;
    }

    public void setPostLiked(boolean r1) {
        this.postLiked = r1;
    }

    public void setPostTime(long r1) {
        this.postTime = r1;
    }

    public void setPostType(int r1) {
        this.postType = r1;
    }

    public void setPrice(double r1) {
        this.price = r1;
    }

    public void setPushid(long r1) {
        this.pushid = r1;
    }

    public void setRead(boolean r1) {
        this.isRead = r1;
    }

    public void setRechargeGpOrderId(String r1) {
        this.gpOrderId = r1;
    }

    public void setRechargeOrderId(String r1) {
        this.orderId = r1;
    }

    public void setRechargePrice(double r1) {
        this.price = r1;
    }

    public void setReportContent(String r1) {
        this.reportContent = r1;
    }

    public void setReportNick(String r1) {
        this.reportNick = r1;
    }

    public void setReportNote(String r1) {
        this.reportNote = r1;
    }

    public void setReportPunishment(String r1) {
        this.reportPunishment = r1;
    }

    public void setReportReason(String r1) {
        this.reportReason = r1;
    }

    public void setReportTime(long r1) {
        this.reportTime = r1;
    }

    public void setReportTitle(String r1) {
        this.reportTitle = r1;
    }

    public void setReserve1(String r1) {
        this.reserve1 = r1;
    }

    public void setReserve2(String r1) {
        this.reserve2 = r1;
    }

    public void setReserve3(String r1) {
        this.reserve3 = r1;
    }

    public void setReserve4(String r1) {
        this.reserve4 = r1;
    }

    public void setReserve5(String r1) {
        this.reserve5 = r1;
    }

    public void setReserveInt1(int r1) {
        this.reserveInt1 = r1;
    }

    public void setReserveInt2(int r1) {
        this.reserveInt2 = r1;
    }

    public void setReserveInt3(int r1) {
        this.reserveInt3 = r1;
    }

    public void setReserveInt4(int r1) {
        this.reserveInt4 = r1;
    }

    public void setReserveInt5(int r1) {
        this.reserveInt5 = r1;
    }

    public void setRevokeType(int r1) {
        this.revokeType = r1;
    }

    public void setRoomHostAvagtar(String r1) {
        this.roomHostAvagtar = r1;
    }

    public void setRoomName(String r1) {
        this.roomName = r1;
    }

    public void setRoomPwdToken(String r1) {
        this.roomPwdToken = r1;
    }

    public void setRoomSource(String r1) {
        this.roomSource = r1;
    }

    public void setRoomeId(String r1) {
        this.roomeId = r1;
    }

    public void setSameCity(boolean r1) {
        this.isSameCity = r1;
    }

    public void setSameCityLatLng(String r1) {
        this.sameCityLatLng = r1;
    }

    public void setSendByMe(boolean r1) {
        this.isSendByMe = r1;
    }

    public void setSendTime(long r1) {
        this.sendTime = r1;
    }

    public void setSerial(String r1) {
        this.serial = r1;
    }

    public void setSessionId(String r1) {
        this.sessionId = r1;
    }

    public void setSetId(String r1) {
        this.setId = r1;
    }

    public void setSource(int r1) {
        this.source = r1;
    }

    public void setSpannableString(SpannableString r1) {
        this.spannableString = r1;
    }

    public void setStatus(int r1) {
        this.status = r1;
    }

    public void setStrategyType(int r1) {
        this.strategyType = r1;
    }

    public void setTag(String r1) {
        this.tag = r1;
    }

    public void setTags(List<Integer> r1) {
        this.tags = r1;
    }

    public void setTargetGameWinCount(int r1) {
        this.targetGameWinCount = r1;
    }

    public void setToUserHeader(String r1) {
        this.toUserHeader = r1;
    }

    public void setToUserId(long r1) {
        this.toUserId = r1;
    }

    public void setToUserName(String r1) {
        this.toUserName = r1;
    }

    public void setTtl(int r1) {
        this.ttl = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }

    public void setUuid(String r1) {
        this.uuid = r1;
    }

    public void setViolatingMsg(String r1) {
        this.violatingMsg = r1;
    }

    public void setpostCreatorAvatar(String r1) {
        this.postCreatorAvatar = r1;
    }

    public String toString() {
        return "ImMessageDBBean{id=" + this.id + ", uid=" + this.uid + ", content='" + this.content + "', msgId=" + this.msgId + ", isSendByMe=" + this.isSendByMe + ", sendTime=" + this.sendTime + ", clientSendTime=" + this.clientSendTime + ", isRead=" + this.isRead + ", status=" + this.status + ", fakeType=" + this.fakeType + ", msgType=" + this.msgType + ", contentType=" + this.contentType + ", extra='" + this.extra + "', tag='" + this.tag + "', reserve1='" + this.reserve1 + "', reserve2='" + this.reserve2 + "', reserve3='" + this.reserve3 + "', reserve4='" + this.reserve4 + "', fromType=" + this.fromType + ", chatType=" + this.chatType + ", sessionId='" + this.sessionId + "', toUserId=" + this.toUserId + ", toUserName='" + this.toUserName + "', toUserHeader='" + this.toUserHeader + "', imageUrl='" + this.imageUrl + "', jumpUrl='" + this.jumpUrl + "', extObj=" + this.extObj + ", imSession=" + this.imSession + ", reportContent=" + this.reportContent + ", reportNick=" + this.reportNick + ", reportNote=" + this.reportNote + ", reportPunishment=" + this.reportPunishment + ", reportReason=" + this.reportReason + ", reportTitle=" + this.reportTitle + ", reportTime=" + this.reportTime + ", againstSource=" + this.againstSource + ", againstDesc=" + this.againstDesc + ", orderId=" + this.orderId + ", orderState=" + this.orderState + ", gpOrderId=" + this.gpOrderId + ", jumpType=" + this.jumpType + ", source=" + this.source + ", postId=" + this.postId + ", postTime=" + this.postTime + ", postType=" + this.postType + ", postContent=" + this.postContent + ", postImage=" + this.postImage + ", strategyType=" + this.strategyType + ", newGuideStrategyType=" + this.newGuideStrategyType + ", uuid=" + this.uuid + ", setId=" + this.setId + ", fromGameWinCount=" + this.fromGameWinCount + ", targetGameWinCount=" + this.targetGameWinCount + ", gameState=" + this.gameState + '}';
    }
}
