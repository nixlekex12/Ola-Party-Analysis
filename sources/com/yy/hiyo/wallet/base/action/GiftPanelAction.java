package com.yy.hiyo.wallet.base.action;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.util.HashMap;
import net.ihago.money.api.appconfigcenter.GiftPanelBannerInfo;
import net.ihago.money.api.appconfigcenter.PictureType;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public class GiftPanelAction extends ActivityAction {
    public GiftPanelAction() {
    }

    public static GiftPanelAction from(@NonNull GiftPanelBannerInfo r3) {
        GiftPanelAction r0 = new GiftPanelAction();
        r0.refreshMinutes = r3.refresh_mins.intValue();
        r0.id = r3.id.intValue();
        r0.iconUrl = r3.pic_url;
        r0.linkType = ActivityAction.convertType(r3.link_style.intValue());
        r0.activityType = r3.type.intValue();
        r0.title = r3.title;
        r0.linkUrl = r3.link_url;
        r0.isH5BigPage = r3.is_big_page.booleanValue();
        if (r3.pic_type.intValue() != PictureType.DynamicPic.getValue()) goto L5;
        ActivityAction.PictureType r1 = ActivityAction.PictureType.SVGA;
    L6:
        r0.pictureType = r1;
        r0.responseAt = System.currentTimeMillis();
        HashMap r2 = new HashMap(4);
        r0.actExtraInfos = r2;
        r2.putAll(r3.act_extra_infos);
        r0.originType = r3.type.intValue();
        return r0;
    L5:
        r1 = ActivityAction.PictureType.IMAGE;
        goto L6
    }
}
