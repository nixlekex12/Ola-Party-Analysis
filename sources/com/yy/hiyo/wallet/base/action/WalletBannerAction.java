package com.yy.hiyo.wallet.base.action;

import androidx.annotation.NonNull;
import net.ihago.money.api.appconfigcenter.PictureType;
import net.ihago.money.api.appconfigcenter.WalletBannerInfo;

/* JADX INFO: loaded from: classes9.dex */
public class WalletBannerAction extends ActivityAction {
    public WalletBannerAction() {
    }

    public static WalletBannerAction from(@NonNull WalletBannerInfo r3) {
        WalletBannerAction r0 = new WalletBannerAction();
        r0.id = r3.id.intValue();
        r0.iconUrl = r3.pic_url;
        r0.linkType = ActivityAction.convertType(r3.link_style.intValue());
        r0.activityType = r3.type.intValue();
        r0.title = r3.title;
        r0.linkUrl = r3.link_url;
        if (r3.pic_type.intValue() != PictureType.DynamicPic.getValue()) goto L6;
        ActivityAction.PictureType r1 = ActivityAction.PictureType.SVGA;
    L9:
        r0.pictureType = r1;
        r0.responseAt = System.currentTimeMillis();
        r0.originType = r3.type.intValue();
        r0.windowScale = r3.window_scale.floatValue();
        return r0;
    L6:
        if (r3.pic_type.intValue() != PictureType.EmbedH5.getValue()) goto L8;
        r1 = ActivityAction.PictureType.H5;
        goto L9
    L8:
        r1 = ActivityAction.PictureType.IMAGE;
        goto L9
    }
}
