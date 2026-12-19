package com.yy.appbase.deeplink.data;

import android.net.Uri;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class DeepLinkParam extends LinkParamBean {
    public String activityId;
    public String coverImg;
    public String gameId;
    public int gameType;
    public String inviteCode;
    public String pageUrl;
    public String type;
    public long uid;
    public Uri uri;

    public DeepLinkParam() {
    }

    public String toString() {
        return "DeepLinkParam{gameId='" + this.gameId + "', activityId='" + this.activityId + "', gameType=" + this.gameType + ", pageUrl='" + this.pageUrl + "', uid=" + this.uid + ", inviteCode='" + this.inviteCode + "', coverImg='" + this.coverImg + "', type='" + this.type + "', uri=" + this.uri + ", businessId='" + this.businessId + "', isFirstLaunch=" + this.isFirstLaunch + '}';
    }
}
