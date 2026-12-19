package com.yy.hiyo.wallet.base.action;

import androidx.annotation.NonNull;
import net.ihago.money.api.appconfigcenter.PictureType;
import net.ihago.money.api.appconfigcenter.RoomRightBannerInfo;
import net.ihago.money.api.appconfigcenter.ShowLogic;

/* JADX INFO: loaded from: classes9.dex */
public class RoomActivityAction extends ActivityAction {
    public boolean isUpdateSize;

    public RoomActivityAction() {
        this.isUpdateSize = true;
    }

    public static RoomActivityAction from(@NonNull ActivityAction r3) {
        RoomActivityAction r0 = new RoomActivityAction();
        r0.refreshMinutes = r3.refreshMinutes;
        r0.id = r3.id;
        r0.iconUrl = r3.iconUrl;
        r0.linkType = r3.linkType;
        r0.activityType = r3.activityType;
        r0.title = r3.title;
        r0.linkUrl = r3.linkUrl;
        r0.showLogic = r3.showLogic;
        r0.pictureType = r3.pictureType;
        r0.responseAt = System.currentTimeMillis();
        r0.startTime = r3.startTime;
        r0.endTime = r3.endTime;
        r0.width = r3.width;
        r0.height = r3.height;
        r0.windowScale = r3.windowScale;
        r0.originType = r3.originType;
        r0.lowEndUrl = r3.lowEndUrl;
        r0.tabIcon = r3.tabIcon;
        r0.privilegeBubbleText = r3.privilegeBubbleText;
        r0.giftIds = r3.giftIds;
        r0.disableTab = r3.disableTab;
        return r0;
    }

    public static RoomActivityAction from(@NonNull RoomRightBannerInfo r3) {
        RoomActivityAction r0 = new RoomActivityAction();
        r0.refreshMinutes = r3.refresh_mins.intValue();
        r0.id = r3.id.intValue();
        r0.iconUrl = r3.pic_url;
        r0.linkType = ActivityAction.convertType(r3.link_style.intValue());
        r0.activityType = r3.type.intValue();
        r0.title = r3.title;
        r0.linkUrl = r3.link_url;
        if (r3.show_logic.intValue() != ShowLogic.Always.getValue()) goto L6;
        ActivityAction.ShowLogic r1 = ActivityAction.ShowLogic.ALWAYS;
    L12:
        r0.showLogic = r1;
        if (r3.pic_type.intValue() != PictureType.DynamicPic.getValue()) goto L17;
        ActivityAction.PictureType r2 = ActivityAction.PictureType.SVGA;
    L15:
        r0.pictureType = r2;
    L22:
        r0.responseAt = System.currentTimeMillis();
        r0.startTime = r3.start_time.longValue();
        r0.endTime = r3.end_time.longValue();
        r0.width = r3.pic_width.intValue();
        r0.height = r3.pic_height.intValue();
        r0.windowScale = r3.window_scale.floatValue();
        r0.originType = r3.type.intValue();
        r0.lowEndUrl = r3.low_end_url;
        r0.tabIcon = r3.tab_icon;
        r0.privilegeBubbleText = r3.privilege_bubble_text;
        r0.giftIds = r3.gift_ids;
        r0.disableTab = r3.disable_tab;
        r0.gameId = r3.game_id;
        return r0;
    L17:
        if (r3.pic_type.intValue() != PictureType.StaticPic.getValue()) goto L20;
        r2 = ActivityAction.PictureType.IMAGE;
        goto L15
    L20:
        if (r3.pic_type.intValue() != PictureType.EmbedH5.getValue()) goto L22;
        r2 = ActivityAction.PictureType.H5;
        goto L15
    L6:
        if (r3.show_logic.intValue() != ShowLogic.OnlyFirst.getValue()) goto L9;
        r1 = ActivityAction.ShowLogic.ONLY_ONCE;
        goto L12
    L9:
        if (r3.show_logic.intValue() != ShowLogic.FirstInDay.getValue()) goto L11;
        r1 = ActivityAction.ShowLogic.ONCE_PER_DAY;
        goto L12
    L11:
        r1 = ActivityAction.ShowLogic.NONE;
        goto L12
    }

    public boolean equals(Object r7) {
        if ((r7 instanceof RoomActivityAction) == true) goto L6;
        return false;
    L6:
        if (((RoomActivityAction) r7).id != this.id) goto L9;
        return true;
    L9:
        return false;
    }
}
