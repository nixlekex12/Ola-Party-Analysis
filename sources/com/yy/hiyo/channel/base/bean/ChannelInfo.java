package com.yy.hiyo.channel.base.bean;

import androidx.annotation.Nullable;
import biz.ChannelCarouselType;
import biz.ChannelType;
import com.yy.base.utils.DontProguardClass;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class ChannelInfo {
    public String announcement;
    public String avatar;
    public boolean canWatchRtc;
    public int carouselType;
    public int channelShowPermit;
    public String channelTemplateId;
    public String chatBg;
    public long createTime;
    public long creator;
    public String cvid;
    public long disbandExpireSecond;
    public int enterMode;
    public int firstType;
    public boolean forbidAge;
    public String gid;
    public int guestSpeakLimitBitmask;
    public String highActiveTitle;
    public String indieGameId;
    public String intro;
    public boolean isBgInReview;
    public boolean isOffcial;
    public boolean isPrivate;
    public boolean isSameCity;
    public boolean isShowChannelNick;
    public boolean isShowChannelTitle;
    public long joinActiveDays;
    public long joinActiveMic;
    public long joinActiveTime;
    public Boolean joinConditionOr;
    public int joinMode;
    public long joinPayLevel;
    public String lightEffect;
    public int lockEnterMode;
    public String lowActiveTitle;
    public int mBgmMode;
    public long masterLimit;
    public String midActiveTitle;
    public String name;
    public boolean noShowInPublic;
    public boolean notAutoInviteMicro;
    public int openVoiceChatMode;
    public long ownerUid;
    public ThemeItemBean partyTheme;
    public int partyThemeId;
    public String password;
    public String pid;
    public int postOperRole;
    public int postSyncContent;
    public int postSyncRole;
    public CInterregion region;
    public boolean relate;
    public long roleCount;
    public long roleLimit;
    public String roomAvatar;
    public int roomShowType;
    public SameCityInfo sameCityInfo;
    public int secondType;
    public boolean sendPicSwitch;
    public long showUid;
    public String source;
    public int speakMode;
    public ChannelTag tag;
    public ThemeItemBean theme;
    public int themeId;
    public int type;
    public int version;
    public String videoStreamInfo;
    public int voiceEnterMode;
    public boolean whetherHideChannel;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ChannelVersion {
    }

    public ChannelInfo() {
        this.pid = "";
        this.gid = "";
        this.name = "";
        this.announcement = "";
        this.intro = "";
        this.password = "";
        this.avatar = "";
        this.roomAvatar = "";
        this.speakMode = 1;
        this.enterMode = 1;
        this.openVoiceChatMode = 2;
        this.joinMode = 2;
        this.lockEnterMode = 1;
        this.guestSpeakLimitBitmask = 69633;
        this.tag = new ChannelTag();
        this.postSyncRole = 1;
        this.postSyncContent = 0;
        this.postOperRole = 1;
        this.mBgmMode = 0;
        this.source = "";
        this.joinPayLevel = 0;
        this.joinActiveTime = 0;
        this.joinActiveDays = 0;
        this.joinActiveMic = 0;
        this.joinConditionOr = Boolean.FALSE;
        this.highActiveTitle = "";
        this.midActiveTitle = "";
        this.lowActiveTitle = "";
        this.isShowChannelNick = true;
        this.isShowChannelTitle = true;
        this.carouselType = ChannelCarouselType.CCT_NONE.getValue();
        this.forbidAge = false;
        this.canWatchRtc = false;
        this.sendPicSwitch = true;
        this.channelTemplateId = "";
        this.videoStreamInfo = "";
        this.noShowInPublic = false;
    }

    public String getChannelId() {
        return this.gid;
    }

    @Nullable
    public String getParentId() {
        return this.pid;
    }

    public String getTopId() {
        if (isTopChannel() == false) goto L6;
        return getChannelId();
    L6:
        return this.pid;
    }

    public boolean isAmongUs() {
        return "hago.amongus".equals(this.source);
    }

    public boolean isAmongUsUser() {
        return "hago.amongus-user".equals(this.source);
    }

    public boolean isCrawler() {
        return "crawler".equals(this.source);
    }

    public boolean isFamily() {
        return "hago.family".equals(this.source);
    }

    public boolean isGroupParty() {
        if (this.roomShowType != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isLock() {
        if (this.enterMode != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isLoopMicRoom() {
        if (this.carouselType != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L5;
    L8:
        return true;
    L5:
        if (this.carouselType == ChannelCarouselType.CCT_UNION.getValue()) goto L8;
        return false;
    }

    public boolean isTopChannel() {
        if (this.type != ChannelType.CT_TOP.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isValidData() {
        if (com.yy.base.utils.p1.G(this.gid) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.ownerUid <= 0) goto L7;
        return true;
    }

    public String toString() {
        if (com.yy.base.utils.g.e() == true) goto L7;
        return this.gid;
    L7:
        return "ChannelInfo{pid='" + this.pid + "', gid='" + this.gid + "', type=" + this.type + ", ownerUid=" + this.ownerUid + ", createTime=" + this.createTime + ", creator=" + this.creator + ", name='" + this.name + "', announcement='" + this.announcement + "', intro='" + this.intro + "', password='" + this.password + "', avatar='" + this.avatar + "', version=" + this.version + ", speakMode=" + this.speakMode + ", joinMode=" + this.enterMode + ", openVoiceChatMode=" + this.openVoiceChatMode + ", beRoleMode=" + this.joinMode + ", voiceEnterMode=" + this.voiceEnterMode + ", lockEnterMode=" + this.lockEnterMode + ", guestSpeakLimitBitmask=" + this.guestSpeakLimitBitmask + ", disbandExpireSecond=" + this.disbandExpireSecond + ", isOffcial=" + this.isOffcial + ", isPrivate=" + this.isPrivate + ", theme=" + this.theme + ", tag=" + this.tag + ", themeId=" + this.themeId + ", cvid='" + this.cvid + "', isSameCity=" + this.isSameCity + ", sameCityInfo=" + this.sameCityInfo + ", postSyncRole=" + this.postSyncRole + ", postSyncContent=" + this.postSyncContent + ", partyTheme=" + this.partyTheme + ", partyThemeId=" + this.partyThemeId + ", mBgmMode=" + this.mBgmMode + ", source='" + this.source + "', joinPayLevel=" + this.joinPayLevel + ", joinActiveTime=" + this.joinActiveTime + ", joinActiveMic=" + this.joinActiveMic + ", joinActiveDays=" + this.joinActiveDays + ", joinConditionOr=" + this.joinConditionOr + "', firstType=" + this.firstType + ", secondType=" + this.secondType + ", region=" + this.region + ", showUid=" + this.showUid + ", roomShowType=" + this.roomShowType + ", channelShowPermit=" + this.channelShowPermit + ", lightEffect=" + this.lightEffect + ", roleCount=" + this.roleCount + ", noShowInPublic=" + this.noShowInPublic + '}';
    }
}
