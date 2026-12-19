package com.yy.hiyo.im.session.bean;

import com.yy.base.utils.DontProguardClass;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class OfficialAccountSessionBean implements Serializable {
    String imgUrl;
    int jumpType;
    String jumpUrl;
    String msgId;
    String ownerId;
    String said;
    int satype;
    String text;

    public static class a {
    }

    public OfficialAccountSessionBean(a r1) {
        throw null;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public int getJumpType() {
        return this.jumpType;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getSaid() {
        return this.said;
    }

    public int getSatype() {
        return this.satype;
    }

    public String getText() {
        return this.text;
    }
}
