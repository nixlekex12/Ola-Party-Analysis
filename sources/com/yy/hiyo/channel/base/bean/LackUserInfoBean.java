package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class LackUserInfoBean {

    @SerializedName("age")
    private boolean age;

    @SerializedName("avatar")
    private boolean avatar;

    @SerializedName("sex")
    private boolean sex;

    public LackUserInfoBean() {
    }

    public final boolean getAge() {
        return this.age;
    }

    public final boolean getAvatar() {
        return this.avatar;
    }

    public final boolean getSex() {
        return this.sex;
    }

    public final void setAge(boolean r1) {
        this.age = r1;
    }

    public final void setAvatar(boolean r1) {
        this.avatar = r1;
    }

    public final void setSex(boolean r1) {
        this.sex = r1;
    }

    public final boolean unCompleted() {
        if (this.sex == false) goto L5;
    L10:
        return true;
    L5:
        if (this.age == true) goto L10;
        if (this.avatar == true) goto L10;
        return false;
    }
}
