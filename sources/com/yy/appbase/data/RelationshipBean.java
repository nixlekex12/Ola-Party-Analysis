package com.yy.appbase.data;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class RelationshipBean {

    @SerializedName("friend_status")
    public int mFriendStatus;
    public long uid;

    public RelationshipBean() {
    }
}
