package com.yy.hiyo.wallet.base.action;

import android.net.Uri;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.LinkStyle;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public class ActivityAction implements Serializable {
    public static final String MORA_LINK_URL = "mora";
    public Map<String, String> actExtraInfos;
    public int activityType;
    public String backgroundUrl;
    public int countdownRemainSeconds;
    public Boolean disableTab;
    public long endTime;
    public List<Integer> exclusionPlugins;
    public String floatGameLabel;
    public String gameId;
    public List<String> giftIds;
    public boolean hasRead;
    public boolean hasShowRed;
    public int height;
    public String iconUrl;
    public long id;
    public boolean isH5BigPage;
    public LinkShowType linkType;
    public String linkUrl;
    public int lowEndHeight;
    public String lowEndUrl;
    public int lowEndWidth;
    public int originType;
    public PictureType pictureType;
    public String privilegeBubbleText;
    public int refreshMinutes;
    public long responseAt;
    public int roomPluginType;
    public int shakeContinueType;
    public int shakeSeconds;
    public int shakeStayRoomSeconds;
    public int shakeSvgaType;
    public ShowLogic showLogic;
    public long startTime;
    public String tabIcon;
    public String tagName;
    public String title;
    public int width;
    public float windowScale;

    public static final enum ActivityType extends Enum<ActivityType> {
        private static final /* synthetic */ ActivityType[] $VALUES = null;
        public static final ActivityType FIRST_CHARGE = null;
        public static final ActivityType FLOAT_GAME = null;
        public static final ActivityType NORMAL = null;
        public static final ActivityType ORDER_BOX = null;
        public int type;

        static {
            ActivityType r0 = new ActivityType("NORMAL", 0, 0);
            NORMAL = r0;
            ActivityType r1 = new ActivityType("FIRST_CHARGE", 1, 1);
            FIRST_CHARGE = r1;
            ActivityType r3 = new ActivityType("FLOAT_GAME", 2, 2);
            FLOAT_GAME = r3;
            ActivityType r5 = new ActivityType("ORDER_BOX", 3, 232);
            ORDER_BOX = r5;
            $VALUES = new ActivityType[]{r0, r1, r3, r5};
        }

        private ActivityType(String r1, int r2, int r3) {
            super(r1, r2);
            this.type = r3;
        }

        public static ActivityType from(int r5) {
            ActivityType[] r0 = values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L9;
            ActivityType r3 = r0[r2];
            if (r3.type == r5) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r3;
        L9:
            return NORMAL;
        }

        public static ActivityType valueOf(String r1) {
            return (ActivityType) Enum.valueOf(ActivityType.class, r1);
        }

        public static ActivityType[] values() {
            return (ActivityType[]) $VALUES.clone();
        }
    }

    public static final enum LinkShowType extends Enum<LinkShowType> {
        private static final /* synthetic */ LinkShowType[] $VALUES = null;
        public static final LinkShowType APP = null;
        public static final LinkShowType DIALOG = null;
        public static final LinkShowType FLOAT_GAME = null;
        public static final LinkShowType FLOAT_WEB = null;
        public static final LinkShowType GAME_ROOM = null;
        public static final LinkShowType NEW_WINDOW = null;
        public static final LinkShowType NOTHING = null;
        public static final LinkShowType TRANSPARENT_H5 = null;

        static {
            LinkShowType r0 = new LinkShowType("NEW_WINDOW", 0);
            NEW_WINDOW = r0;
            LinkShowType r1 = new LinkShowType("DIALOG", 1);
            DIALOG = r1;
            LinkShowType r3 = new LinkShowType(GrsBaseInfo.CountryCodeSource.APP, 2);
            APP = r3;
            LinkShowType r5 = new LinkShowType("TRANSPARENT_H5", 3);
            TRANSPARENT_H5 = r5;
            LinkShowType r7 = new LinkShowType("FLOAT_GAME", 4);
            FLOAT_GAME = r7;
            LinkShowType r9 = new LinkShowType("FLOAT_WEB", 5);
            FLOAT_WEB = r9;
            LinkShowType r11 = new LinkShowType("GAME_ROOM", 6);
            GAME_ROOM = r11;
            LinkShowType r13 = new LinkShowType("NOTHING", 7);
            NOTHING = r13;
            $VALUES = new LinkShowType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        }

        private LinkShowType(String r1, int r2) {
            super(r1, r2);
        }

        public static LinkShowType valueOf(String r1) {
            return (LinkShowType) Enum.valueOf(LinkShowType.class, r1);
        }

        public static LinkShowType[] values() {
            return (LinkShowType[]) $VALUES.clone();
        }
    }

    public static final enum PictureType extends Enum<PictureType> {
        private static final /* synthetic */ PictureType[] $VALUES = null;
        public static final PictureType H5 = null;
        public static final PictureType IMAGE = null;
        public static final PictureType IMAGE_TITLE = null;
        public static final PictureType SVGA = null;
        public static final PictureType UNKOWN = null;

        static {
            PictureType r0 = new PictureType("IMAGE", 0);
            IMAGE = r0;
            PictureType r1 = new PictureType("IMAGE_TITLE", 1);
            IMAGE_TITLE = r1;
            PictureType r3 = new PictureType("SVGA", 2);
            SVGA = r3;
            PictureType r5 = new PictureType("H5", 3);
            H5 = r5;
            PictureType r7 = new PictureType("UNKOWN", 4);
            UNKOWN = r7;
            $VALUES = new PictureType[]{r0, r1, r3, r5, r7};
        }

        private PictureType(String r1, int r2) {
            super(r1, r2);
        }

        public static PictureType valueOf(String r1) {
            return (PictureType) Enum.valueOf(PictureType.class, r1);
        }

        public static PictureType[] values() {
            return (PictureType[]) $VALUES.clone();
        }
    }

    public static final enum ShowLogic extends Enum<ShowLogic> {
        private static final /* synthetic */ ShowLogic[] $VALUES = null;
        public static final ShowLogic ALWAYS = null;
        public static final ShowLogic NONE = null;
        public static final ShowLogic ONCE_PER_DAY = null;
        public static final ShowLogic ONLY_ONCE = null;

        static {
            ShowLogic r0 = new ShowLogic("ALWAYS", 0);
            ALWAYS = r0;
            ShowLogic r1 = new ShowLogic("ONLY_ONCE", 1);
            ONLY_ONCE = r1;
            ShowLogic r3 = new ShowLogic("ONCE_PER_DAY", 2);
            ONCE_PER_DAY = r3;
            ShowLogic r5 = new ShowLogic("NONE", 3);
            NONE = r5;
            $VALUES = new ShowLogic[]{r0, r1, r3, r5};
        }

        private ShowLogic(String r1, int r2) {
            super(r1, r2);
        }

        public static ShowLogic valueOf(String r1) {
            return (ShowLogic) Enum.valueOf(ShowLogic.class, r1);
        }

        public static ShowLogic[] values() {
            return (ShowLogic[]) $VALUES.clone();
        }
    }

    public ActivityAction() {
        this.activityType = ActivityType.NORMAL.type;
        this.linkType = LinkShowType.NOTHING;
        this.pictureType = PictureType.UNKOWN;
        this.tabIcon = "";
        this.privilegeBubbleText = "";
        this.disableTab = Boolean.FALSE;
        this.gameId = "";
        this.floatGameLabel = "";
    }

    private static ShowLogic convertShowLogic(int r1) {
        if (r1 != net.ihago.money.api.appconfigcenter.ShowLogic.Always.getValue()) goto L7;
        return ShowLogic.ALWAYS;
    L7:
        if (r1 != net.ihago.money.api.appconfigcenter.ShowLogic.OnlyFirst.getValue()) goto L11;
        return ShowLogic.ONLY_ONCE;
    L11:
        if (r1 != net.ihago.money.api.appconfigcenter.ShowLogic.FirstInDay.getValue()) goto L15;
        return ShowLogic.ONCE_PER_DAY;
    L15:
        return ShowLogic.NONE;
    }

    public static LinkShowType convertType(int r1) {
        LinkShowType r0 = LinkShowType.NEW_WINDOW;
        if (r1 != LinkStyle.StyleJump.getValue()) goto L6;
        return LinkShowType.NEW_WINDOW;
    L6:
        if (r1 != LinkStyle.StylePop.getValue()) goto L9;
        return LinkShowType.DIALOG;
    L9:
        if (r1 != LinkStyle.StyleApp.getValue()) goto L12;
        return LinkShowType.APP;
    L12:
        if (r1 != LinkStyle.StyleTransparentH5.getValue()) goto L15;
        return LinkShowType.TRANSPARENT_H5;
    L15:
        if (r1 != LinkStyle.StyleSpinach.getValue()) goto L18;
        return LinkShowType.FLOAT_WEB;
    L18:
        if (r1 != LinkStyle.StyleGameRoom.getValue()) goto L21;
        return LinkShowType.GAME_ROOM;
    L21:
        return LinkShowType.NOTHING;
    }

    public static ActivityAction from(@NonNull ActivityBannerInfo r3) {
        ActivityAction r0 = new ActivityAction();
        r0.id = r3.id.intValue();
        r0.refreshMinutes = r3.refresh_mins.intValue();
        r0.iconUrl = r3.pic_url;
        r0.backgroundUrl = r3.bg_url;
        r0.linkType = convertType(r3.link_style.intValue());
        r0.activityType = r3.type.intValue();
        r0.title = r3.title;
        r0.linkUrl = r3.link_url;
        if (r3.pic_type.intValue() != net.ihago.money.api.appconfigcenter.PictureType.DynamicPic.getValue()) goto L7;
        PictureType r1 = PictureType.SVGA;
    L5:
        r0.pictureType = r1;
    L12:
        r0.startTime = r3.start_time.longValue();
        r0.endTime = r3.end_time.longValue();
        r0.responseAt = System.currentTimeMillis();
        HashMap r2 = new HashMap(4);
        r0.actExtraInfos = r2;
        r2.putAll(r3.act_extra_infos);
        r0.width = r3.pic_width.intValue();
        r0.height = r3.pic_height.intValue();
        r0.hasShowRed = r3.has_red.booleanValue();
        r0.originType = r3.type.intValue();
        r0.windowScale = r3.window_scale.floatValue();
        r0.shakeStayRoomSeconds = r3.shake_stay_room_seconds.intValue();
        r0.shakeContinueType = r3.shake_continue_type.intValue();
        r0.shakeSvgaType = r3.shake_svga_type.intValue();
        r0.shakeSeconds = r3.shake_seconds.intValue();
        r0.countdownRemainSeconds = r3.countdown_remain_seconds.intValue();
        r0.lowEndUrl = r3.low_end_url;
        r0.showLogic = convertShowLogic(r3.show_logic.intValue());
        r0.tagName = r3.tag_name;
        r0.lowEndWidth = r3.low_end_width.intValue();
        r0.lowEndHeight = r3.low_end_height.intValue();
        r0.giftIds = r3.gift_ids;
        r0.tabIcon = r3.tab_icon;
        r0.privilegeBubbleText = r3.privilege_bubble_text;
        r0.disableTab = r3.disable_tab;
        r0.gameId = r3.game_id;
        r0.exclusionPlugins = r3.exclusion_plugins;
        r0.roomPluginType = r3.room_plugin_type.intValue();
        return r0;
    L7:
        if (r3.pic_type.intValue() != net.ihago.money.api.appconfigcenter.PictureType.StaticPic.getValue()) goto L10;
        r1 = PictureType.IMAGE;
        goto L5
    L10:
        if (r3.pic_type.intValue() != net.ihago.money.api.appconfigcenter.PictureType.EmbedH5.getValue()) goto L12;
        r1 = PictureType.H5;
        goto L5
    }

    public boolean isExpire() {
        if ((System.currentTimeMillis() - this.responseAt) <= ((this.refreshMinutes * 60) * 1000)) goto L5;
        return true;
    L5:
        return false;
    }

    public void spliceLinkUrl(String r2, String r3) {
        Uri.Builder r0 = Uri.parse(this.linkUrl).buildUpon();
        r0.appendQueryParameter(r2, r3);
        this.linkUrl = r0.toString();
    }

    public String toString() {
        return "ActivityAction{id=" + this.id + ", activityType=" + this.activityType + ", title='" + this.title + "', iconUrl='" + this.iconUrl + "', linkUrl='" + this.linkUrl + "', linkType=" + this.linkType + ", pictureType=" + this.pictureType + ", refreshMinutes=" + this.refreshMinutes + ", responseAt=" + this.responseAt + ", isExpire=" + isExpire() + ", actExtraInfos=" + this.actExtraInfos + ", width=" + this.width + ", height=" + this.height + ",countdown=" + this.countdownRemainSeconds + '}';
    }
}
