package com.yy.hiyo.channel.base.bean;

import androidx.annotation.NonNull;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.ChannelDefine;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class MyChannelControlConfig {
    public ArrayList<Long> banTimeSelects;
    public ArrayList<String> bgcolors;
    public boolean canCreateChannel;
    public boolean canCreateMultiVideoRoom;
    public boolean canGuestBasicInput;
    public boolean canGuestJoinVoiceChat;
    public boolean canGuestSendBigFace;
    public boolean canGuestSendGif;
    public boolean canGuestSendPK;
    public boolean canGuestSendPhoto;
    public boolean canOpenVoiceChat;
    public boolean canScreenLive;
    public boolean canShowPotential;
    public boolean canSwitchBasePluginToVoiceRoom;
    public Boolean canSwitchVoiceRoomToBasePlugin;
    public boolean canUnseatGuestShowBigFace;
    public boolean canUseGroupBg;
    public boolean canUseShowVideo;
    public String channelId;
    public long channelMaxNum;

    @NonNull
    public ChannelCommonConfig commonConfig;
    public boolean enableDiyPush;
    public long guestMsgSendLimitInBasePlugin;
    public long guestMsgSendLimitInVoicePlugin;
    public boolean lowEndDevice;
    public int maxChannelInput;
    public int maxRoomInput;
    public long memberMsgSendLimitInBasePlugin;
    public long memberMsgSendLimitInVoicePlugin;
    public long onlineLimit;
    public int resultConditionMin;
    public HashMap<Integer, Long> roleLimit;
    public boolean showAlbumInVoicePlugin;
    public boolean showBasicActivityMedal;
    public boolean showBasicGradeMedal;
    public boolean showCameraInVoicePlugin;
    public boolean showRecordInVoicePlugin;
    public boolean upgrade;

    public MyChannelControlConfig() {
        this.canOpenVoiceChat = true;
        this.canSwitchBasePluginToVoiceRoom = true;
        this.canSwitchVoiceRoomToBasePlugin = Boolean.TRUE;
        this.showBasicGradeMedal = false;
        this.showBasicActivityMedal = false;
        this.canGuestBasicInput = true;
        this.canGuestSendGif = true;
        this.canGuestSendBigFace = true;
        this.canGuestSendPhoto = false;
        this.canGuestSendPK = true;
        this.canGuestJoinVoiceChat = true;
        this.maxChannelInput = 500;
        this.canUnseatGuestShowBigFace = true;
        this.upgrade = false;
        this.maxRoomInput = 120;
        this.canCreateMultiVideoRoom = false;
        this.lowEndDevice = false;
        this.canUseShowVideo = false;
        this.canUseGroupBg = false;
        this.enableDiyPush = false;
        this.canScreenLive = false;
        this.canShowPotential = false;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_COMMON);
        if ((r0 instanceof l) == false) goto L5;
        ChannelCommonConfig r1 = ((l) r0).c();
    L6:
        this.commonConfig = r1;
        return;
    L5:
        r1 = new ChannelCommonConfig();
        goto L6
    }

    public String toString() {
        String r1 = "";
        if (ChannelDefine.a == false) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("MyChannelControlConfig{channelId ='");
        r0.append(this.channelId);
        r0.append('\'');
        r0.append("canCreateChannel ='");
        r0.append(this.canCreateChannel);
        r0.append('\'');
        r0.append("channelMaxNum='");
        r0.append(this.channelMaxNum);
        r0.append('\'');
        r0.append("flagsmemberMsgSendLimit='");
        r0.append(this.memberMsgSendLimitInBasePlugin);
        r0.append('\'');
        r0.append("guestMsgSendLimitInBasePlugin='");
        r0.append(this.guestMsgSendLimitInBasePlugin);
        r0.append('\'');
        r0.append("onlineLimit='");
        r0.append(this.onlineLimit);
        r0.append('\'');
        r0.append("roleLimit='");
        r0.append(this.roleLimit);
        r0.append('\'');
        r0.append("canOpenVoiceChat=");
        r0.append(this.canOpenVoiceChat);
        r0.append('\'');
        r0.append("bgcolors='");
        ArrayList<String> r3 = this.bgcolors;
        if (r3 == null) goto L8;
        String r4 = r3.toString();
    L9:
        r0.append(r4);
        r0.append('\'');
        r0.append("banTimeSelects='");
        ArrayList<Long> r5 = this.banTimeSelects;
        if (r5 == null) goto L12;
        r1 = r5.toString();
    L12:
        r0.append(r1);
        r0.append('\'');
        r0.append("canGuestSendGif='");
        r0.append(this.canGuestSendGif);
        r0.append('\'');
        r0.append("canGuestBasicInput='");
        r0.append(this.canGuestBasicInput);
        r0.append('\'');
        r0.append("canGuestSendBigFace='");
        r0.append(this.canGuestSendBigFace);
        r0.append('\'');
        r0.append("canGuestSendPhoto='");
        r0.append(this.canGuestSendPhoto);
        r0.append('\'');
        r0.append("canGuestSendPK='");
        r0.append(this.canGuestSendPK);
        r0.append('\'');
        r0.append("canGuestJoinVoiceChat='");
        r0.append(this.canGuestJoinVoiceChat);
        r0.append('\'');
        r0.append("canUnseatGuestShowBigFace='");
        r0.append(this.canUnseatGuestShowBigFace);
        r0.append('\'');
        r0.append("canCreateMultiVideoRoom='");
        r0.append(this.canCreateMultiVideoRoom);
        r0.append('\'');
        r0.append("lowEndDevice='");
        r0.append(this.lowEndDevice);
        r0.append('\'');
        r0.append("maxChannelInput='");
        r0.append(this.maxChannelInput);
        r0.append('\'');
        r0.append("maxRoomInput='");
        r0.append(this.maxRoomInput);
        r0.append('\'');
        r0.append("canUseShowVideo='");
        r0.append(this.canUseShowVideo);
        r0.append('\'');
        r0.append("canUseGroupBg='");
        r0.append(this.canUseGroupBg);
        r0.append('\'');
        r0.append("enableDiyPush='");
        r0.append(this.enableDiyPush);
        r0.append('\'');
        r0.append("commonConfig='");
        r0.append(this.commonConfig);
        r0.append('\'');
        r0.append('}');
        return r0.toString();
    L8:
        r4 = "";
        goto L9
    }
}
