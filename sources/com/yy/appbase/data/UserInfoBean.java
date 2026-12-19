package com.yy.appbase.data;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.r;
import io.objectbox.annotation.Convert;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.Transient;
import io.objectbox.annotation.Uid;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
@Deprecated
public class UserInfoBean implements b {

    @Transient
    int ageLevel;

    @Convert
    List<String> album;
    long atype;
    String avatar;
    String birthday;
    String certification;

    @Transient
    List<String> certifications;
    String city;
    String country;
    String extend;
    String extendMap;
    long firstLoginTime;

    @Transient
    @Deprecated
    boolean hasUpdatedFromServer;
    int height;
    long hn;
    String hometown;

    @Id
    long id;

    @Transient
    boolean isLiked;
    String job;
    String label;
    long lastLastLoginTime;

    @Transient
    long lastUpdateTime;

    @SerializedName("account_type")
    @Uid
    String mAccountType;

    @SerializedName("bind_account")
    @Uid
    String mBindAccount;

    @SerializedName("block_time")
    @Transient
    long mBlockTime;

    @SerializedName("hide_location")
    @Uid
    long mHideLocation;

    @SerializedName("hide_recomm")
    @Uid
    long mHideRecomm;

    @SerializedName("labels")
    @Transient
    List<Integer> mLabels;

    @SerializedName("last_login_location")
    @Uid
    String mLastLoginLocation;

    @SerializedName("location_city")
    @Transient
    String mLocationCity;

    @SerializedName("location_tude")
    @Transient
    String mLocationTude;

    @SerializedName("sex_mutable")
    @Uid
    int mSexMutable;

    @SerializedName(HiAnalyticsConstant.BI_KEY_UPDATE_TYPE)
    int mUpdateType;
    String nick;
    long om;
    long ovid;
    String province;
    String region;
    int relationship;
    int sex;

    @Transient
    long shadowUid;
    String sign;

    @Index
    long uid;
    long ver;
    long vid;
    long vlv;
    int weight;
    long zodiac;

    public UserInfoBean() {
    }

    @Override // com.yy.appbase.data.b
    public boolean canDelete() {
        if (this.uid == com.yy.appbase.account.b.n()) goto L5;
        return true;
    L5:
        return false;
    }

    public String getAccountType() {
        return this.mAccountType;
    }

    public List<String> getAlbum() {
        return this.album;
    }

    public long getAtype() {
        return this.atype;
    }

    public String getAvatar() {
        String r0 = this.avatar;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public String getBirthday() {
        String r0 = this.birthday;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public String getCertification() {
        return this.certification;
    }

    public List<String> getCertifications() {
        return this.certifications;
    }

    public String getCity() {
        return this.city;
    }

    public String getCountry() {
        return this.country;
    }

    public long getFirstLoginTime() {
        return this.firstLoginTime;
    }

    public int getHeight() {
        return this.height;
    }

    public long getHideLocation() {
        return this.mHideLocation;
    }

    public long getHideRecomm() {
        return this.mHideRecomm;
    }

    public long getHn() {
        return this.hn;
    }

    public String getHometown() {
        return this.hometown;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return Long.valueOf(this.uid);
    }

    public String getJob() {
        return this.job;
    }

    public String getLabel() {
        return this.label;
    }

    public List<Integer> getLabels() {
        return this.mLabels;
    }

    public long getLastLastLoginTime() {
        return this.lastLastLoginTime;
    }

    public String getLastLoginLocation() {
        return this.mLastLoginLocation;
    }

    @Deprecated
    public String getLocationTude() {
        return this.mLocationTude;
    }

    @Override // com.yy.appbase.data.b
    public long getLongIndex() {
        return this.uid;
    }

    @Override // com.yy.appbase.data.b
    public int getMaxStoreNum() {
        return 300;
    }

    public String getNick() {
        String r0 = this.nick;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public long getOm() {
        return this.om;
    }

    public long getOvid() {
        return this.ovid;
    }

    public String getProvince() {
        return this.province;
    }

    public String getRegion() {
        if (r.e(this.region) == true) goto L7;
        return this.region;
    L7:
        return q.a(this.uid);
    }

    public int getRelationship() {
        return this.relationship;
    }

    public int getSex() {
        return this.sex;
    }

    public long getShadowUid() {
        return this.shadowUid;
    }

    public String getSign() {
        return this.sign;
    }

    public long getUid() {
        return this.uid;
    }

    public int getUpdateType() {
        return this.mUpdateType;
    }

    public long getUserVer() {
        return this.ver;
    }

    public long getVer() {
        return this.ver;
    }

    public long getVid() {
        return this.vid;
    }

    public long getVlv() {
        return this.vlv;
    }

    public int getWeight() {
        return this.weight;
    }

    public long getZodiac() {
        return this.zodiac;
    }

    @Deprecated
    public boolean hasUpdatedFromServer() {
        return this.hasUpdatedFromServer;
    }

    public boolean isLiked() {
        return this.isLiked;
    }

    public void setAccountType(String r1) {
        this.mAccountType = r1;
    }

    public void setAlbum(List<String> r1) {
        this.album = r1;
    }

    public void setAtype(long r1) {
        this.atype = r1;
    }

    public void setAvatar(String r1) {
        this.avatar = r1;
    }

    public void setBirthday(String r1) {
        this.birthday = r1;
    }

    public void setCertification(String r1) {
        this.certification = r1;
    }

    public void setCertifications(List<String> r1) {
        this.certifications = r1;
    }

    public void setCity(String r1) {
        this.city = r1;
    }

    public void setCountry(String r1) {
        this.country = r1;
    }

    public void setFirstLoginTime(long r1) {
        this.firstLoginTime = r1;
    }

    @Deprecated
    public void setHasUpdatedFromServer(boolean r1) {
        this.hasUpdatedFromServer = r1;
    }

    public void setHeight(int r1) {
        this.height = r1;
    }

    public void setHideLocation(long r1) {
        this.mHideLocation = r1;
    }

    public void setHideRecomm(long r1) {
        this.mHideRecomm = r1;
    }

    public void setHn(long r1) {
        this.hn = r1;
    }

    public void setHometown(String r1) {
        this.hometown = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public void setJob(String r1) {
        this.job = r1;
    }

    public void setLabel(String r1) {
        this.label = r1;
    }

    public void setLabels(List<Integer> r1) {
        this.mLabels = r1;
    }

    public void setLastLastLoginTime(long r1) {
        this.lastLastLoginTime = r1;
    }

    public void setLastLoginLocation(String r1) {
        this.mLastLoginLocation = r1;
    }

    public void setLiked(boolean r1) {
        this.isLiked = r1;
    }

    public void setLocalSex(int r1) {
        if (r1 < 0) goto L5;
        setSex(r1);
        return;
    }

    @Deprecated
    public void setLocationTude(String r1) {
        this.mLocationTude = r1;
    }

    public void setNick(String r1) {
        this.nick = r1;
    }

    public void setOm(long r1) {
        this.om = r1;
    }

    public void setOvid(long r1) {
        this.ovid = r1;
    }

    public void setProvince(String r1) {
        this.province = r1;
    }

    public void setRegion(String r1) {
        this.region = r1;
    }

    public void setRelationship(int r1) {
        this.relationship = r1;
    }

    public void setSex(int r1) {
        this.sex = r1;
    }

    public void setShadowUid(long r1) {
        this.shadowUid = r1;
    }

    public void setSign(String r1) {
        this.sign = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }

    public void setUpdateType(int r1) {
        this.mUpdateType = r1;
    }

    public void setVer(long r1) {
        this.ver = r1;
    }

    public void setVid(long r1) {
        this.vid = r1;
    }

    public void setVlv(long r1) {
        this.vlv = r1;
    }

    public void setWeight(int r1) {
        this.weight = r1;
    }

    public void setZodiac(long r1) {
        this.zodiac = r1;
    }

    public String toString() {
        return "UserInfoBean{id=" + this.id + ", uid=" + this.uid + ", vid=" + this.vid + ", avatar='" + this.avatar + "', weight=" + this.weight + ", height=" + this.height + ", country='" + this.country + "', province='" + this.province + "', city='" + this.city + "', zodiac=" + this.zodiac + ", birthday='" + this.birthday + "', nick='" + this.nick + "', sex=" + this.sex + ", sign='" + this.sign + "', mSexMutable=" + this.mSexMutable + ", mBindAccount='" + this.mBindAccount + "', mAccountType='" + this.mAccountType + "', relationship=" + this.relationship + ", mLastLoginLocation='" + this.mLastLoginLocation + "', mLocationTude='" + this.mLocationTude + "', mLocationCity='" + this.mLocationCity + "', mHideLocation=" + this.mHideLocation + ", mHideRecomm=" + this.mHideRecomm + ", hn=" + this.hn + ", firstLoginTime=" + this.firstLoginTime + ", lastLastLoginTime=" + this.lastLastLoginTime + ", vlv=" + this.vlv + ", ovid=" + this.ovid + ", album=" + this.album + ", extend='" + this.extend + "', extendMap='" + this.extendMap + "', hometown='" + this.hometown + "', job='" + this.job + "', ver=" + this.ver + ", atype=" + this.atype + ", om=" + this.om + ", mBlockTime=" + this.mBlockTime + ", isLiked=" + this.isLiked + ", hasUpdatedFromServer=" + this.hasUpdatedFromServer + ", lastUpdateTime=" + this.lastUpdateTime + ", mUpdateType=" + this.mUpdateType + ", ageLevel=" + this.ageLevel + ", region='" + this.region + "', mLabels=" + this.mLabels + ", label='" + this.label + "', certifications=" + this.certifications + ", certification='" + this.certification + "', shadowUid=" + this.shadowUid + '}';
    }
}
