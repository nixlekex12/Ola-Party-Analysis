package com.yy.hiyo.im.session.model;

import androidx.databinding.Bindable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.DontProguardClass;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class SearchFriend extends androidx.databinding.a implements com.yy.hiyo.im.session.ui.adapter.e, com.yy.hiyo.im.session.base.interfaces.d {

    @SerializedName("city")
    private String address;

    @SerializedName("avatar")
    private String avatarUrl;
    com.yy.base.event.kvo.helper.a binder;

    @SerializedName("birthday")
    private String birthday;
    private String contactNick;
    private String distance;
    private boolean facebookTag;
    private String from;
    private int fromTag;
    private int fromType;
    private boolean isFromIm;

    @SerializedName("nick")
    private String name;

    @Expose(deserialize = false, serialize = false)
    private transient RelationInfo relation;

    @SerializedName("sex")
    private int sex;

    @SerializedName("uid")
    private long uid;

    @SerializedName("vid")
    private long vid;
    private int viewState;

    @Retention(RetentionPolicy.SOURCE)
    @interface ViewState {
    }

    public SearchFriend() {
        this.binder = new com.yy.base.event.kvo.helper.a(this);
        this.viewState = 0;
        this.isFromIm = false;
    }

    @Bindable
    public String getAddress() {
        return this.address;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.d
    @Bindable
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.d
    @Bindable
    public String getBirthday() {
        return this.birthday;
    }

    @Bindable
    public String getContactNick() {
        return this.contactNick;
    }

    @Bindable
    public String getDistance() {
        return this.distance;
    }

    @Bindable
    public String getFrom() {
        return this.from;
    }

    @Bindable
    public int getFromTag() {
        return this.fromTag;
    }

    public int getFromType() {
        return this.fromType;
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.e
    public int getListViewType() {
        return 0;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.d
    @Bindable
    public String getName() {
        return this.name;
    }

    public RelationInfo getRelation() {
        return this.relation;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.d
    @Bindable
    public int getSex() {
        return this.sex;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.d
    @Bindable
    public long getUid() {
        return this.uid;
    }

    @Bindable
    public long getVid() {
        return this.vid;
    }

    @Bindable
    public int getViewState() {
        return this.viewState;
    }

    @Bindable
    public boolean isFacebookTag() {
        return this.facebookTag;
    }

    public boolean isFromIm() {
        return this.isFromIm;
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class)
    public void onNameEvent(com.yy.base.event.kvo.b r2) {
        setName((String) r2.n(""));
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public void onStateEvent(com.yy.base.event.kvo.b r1) {
        if (this.relation.isFollow() == false) goto L7;
        int r2 = 1;
    L5:
        setViewState(r2);
        return;
    L7:
        if (this.relation.isFriend() == false) goto L9;
        r2 = 5;
        goto L5
    L9:
        r2 = 0;
        goto L5
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class)
    public void onViewEvent(com.yy.base.event.kvo.b r2) {
        setAvatarUrl((String) r2.n(""));
    }

    public void setAddress(String r1) {
        this.address = r1;
        notifyPropertyChanged(3);
    }

    public void setAvatarUrl(String r1) {
        this.avatarUrl = r1;
        notifyPropertyChanged(5);
    }

    public void setBirthday(String r1) {
        this.birthday = r1;
        notifyPropertyChanged(10);
    }

    public void setContactNick(String r1) {
        this.contactNick = r1;
        notifyPropertyChanged(12);
    }

    public void setDistance(String r1) {
        this.distance = r1;
        notifyPropertyChanged(17);
    }

    public void setFacebookTag(boolean r1) {
        this.facebookTag = r1;
        notifyPropertyChanged(19);
    }

    public void setFrom(String r1) {
        this.from = r1;
        notifyPropertyChanged(20);
    }

    public void setFromIm(boolean r1) {
        this.isFromIm = r1;
    }

    public void setFromTag(int r1) {
        this.fromTag = r1;
        notifyPropertyChanged(22);
    }

    public void setFromType(int r1) {
        this.fromType = r1;
    }

    public void setName(String r1) {
        this.name = r1;
        notifyPropertyChanged(29);
    }

    public void setRelation(RelationInfo r1) {
        this.relation = r1;
        com.yy.base.event.kvo.a.c(r1, this);
    }

    public void setSex(int r1) {
        this.sex = r1;
        notifyPropertyChanged(41);
    }

    public void setUid(long r1) {
        this.uid = r1;
        notifyPropertyChanged(56);
    }

    public void setVid(long r1) {
        this.vid = r1;
        notifyPropertyChanged(62);
    }

    public void setViewState(int r1) {
        this.viewState = r1;
        notifyPropertyChanged(63);
    }
}
