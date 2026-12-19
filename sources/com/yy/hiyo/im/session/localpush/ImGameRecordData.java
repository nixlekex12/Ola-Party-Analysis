package com.yy.hiyo.im.session.localpush;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class ImGameRecordData {

    @SerializedName("isNotTargetUser")
    public boolean isNotTargetUser;

    @SerializedName("lastPlayGameId")
    public String lastPlayGameId;

    @SerializedName("lastPlayGameTime")
    public long lastPlayGameTime;

    @SerializedName("mCondition")
    public IgnorePushCondition mCondition;

    @SerializedName("mGameList")
    public List<ImGamePushData> mGameList;

    @SerializedName("todayCheckTime")
    public String todayCheckTime;

    @DontProguardClass
    public static class IgnorePushCondition {

        @SerializedName("ignoreMsg")
        public int ignoreMsgCount;

        @SerializedName("notClickAndGameShortTime")
        public int notClickAndGameShortTime;

        public IgnorePushCondition() {
        }

        public String toString() {
            return "IgnorePushCondition{notClickAndGameShortTime=" + this.notClickAndGameShortTime + ", ignoreMsgCount=" + this.ignoreMsgCount + '}';
        }
    }

    @DontProguardClass
    public static class ImGamePushData {

        @SerializedName("gameId")
        public String gameId;

        @SerializedName("isNotify")
        public boolean isNotify;

        @SerializedName("lastPlayTime")
        public long lastPlayTime;

        @SerializedName("playCount")
        public int playCount;

        public ImGamePushData() {
        }

        public String toString() {
            return "ImGamePushData{gameId='" + this.gameId + "', playCount=" + this.playCount + ", lastPlayTime=" + this.lastPlayTime + ", isNotify=" + this.isNotify + '}';
        }
    }

    public ImGameRecordData() {
        this.lastPlayGameId = "";
        this.todayCheckTime = "";
    }

    public String toString() {
        return "ImGameRecordData{lastPlayGameId='" + this.lastPlayGameId + "', lastPlayGameTime=" + this.lastPlayGameTime + ", todayCheckTime='" + this.todayCheckTime + "', isNotTargetUser=" + this.isNotTargetUser + ", mGameList=" + this.mGameList + ", mCondition=" + this.mCondition + '}';
    }
}
