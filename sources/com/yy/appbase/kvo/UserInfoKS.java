package com.yy.appbase.kvo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import biz.EUserType;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.db.orm.bean.KvoDbBean;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.g;
import io.objectbox.annotation.Convert;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.Transient;
import java.util.List;
import net.ihago.uinfo.api.uinfo.ESexType;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class UserInfoKS extends KvoDbBean {
    public static final int FEMALE = 0;

    @Deprecated
    public static final String Kvo_locationTude = "locationTude";
    public static final int MALE = 0;

    @Deprecated
    public static final String kvo_scene = "scene";

    @Nullable
    @KvoFieldAnnotation(name = "album")
    @Convert
    public List<String> album;

    @KvoFieldAnnotation(name = "atype")
    public long atype;

    @SerializedName("avatar")
    @KvoFieldAnnotation(name = "avatar")
    public String avatar;

    @KvoFieldAnnotation(name = "avatar3d")
    public String avatar3d;

    @SerializedName("birthday")
    @KvoFieldAnnotation(name = "birthday")
    public String birthday;

    @KvoFieldAnnotation(name = "certification")
    public String certification;

    @KvoFieldAnnotation(name = "city")
    public String city;

    @KvoFieldAnnotation(name = "country")
    public String country;

    @KvoFieldAnnotation(name = "finishAll")
    public String finishAll;

    @KvoFieldAnnotation(name = "firstLoginTime")
    public long firstLoginTime;

    @KvoFieldAnnotation(name = "flatBit")
    public long flatBit;

    @Transient
    public boolean hasUpdatedFromServer;

    @SerializedName("hide_location")
    @KvoFieldAnnotation(name = "hideLocation")
    public long hideLocation;

    @SerializedName("hide_recomm")
    @KvoFieldAnnotation(name = "hideRecomm")
    public long hideRecomm;

    @SerializedName("hn")
    @KvoFieldAnnotation(name = "hn")
    public long hn;

    @SerializedName("hometown")
    @KvoFieldAnnotation(name = "hometown")
    public String hometown;

    @SerializedName("job")
    @KvoFieldAnnotation(name = "job")
    public String job;

    @KvoFieldAnnotation(name = "label")
    public String label;

    @KvoFieldAnnotation(name = "lastLastLoginTime")
    public long lastLastLoginTime;

    @SerializedName("last_login_location")
    @KvoFieldAnnotation(name = "lastLoginLocation")
    public String lastLoginLocation;

    @KvoFieldAnnotation(name = "lastModifyGenderTime")
    public long lastModifyGenderTime;

    @SerializedName("location_tude")
    @KvoFieldAnnotation(name = Kvo_locationTude)
    @Deprecated
    public String locationTude;

    @NonNull
    @SerializedName("nick")
    @KvoFieldAnnotation(name = "nick")
    public String nick;

    @KvoFieldAnnotation(name = "om")
    public long om;

    @KvoFieldAnnotation(name = "ovid")
    public long ovid;

    @KvoFieldAnnotation(name = "Kvo_reg_source")
    public Integer regSource;

    @KvoFieldAnnotation(name = "region")
    public String region;

    @KvoFieldAnnotation(name = kvo_scene)
    @Deprecated
    public String scene;

    @SerializedName("sex")
    @KvoFieldAnnotation(name = "sex")
    public int sex;

    @KvoFieldAnnotation(name = "shadowUid")
    public long shadowUid;

    @Nullable
    @KvoFieldAnnotation(name = "shot3d")
    public String shot3d;

    @SerializedName("sign")
    @KvoFieldAnnotation(name = "sign")
    public String sign;

    @SerializedName("uid")
    @Index
    @KvoFieldAnnotation(name = "uid")
    public long uid;

    @KvoFieldAnnotation(name = "updateType")
    public long updateType;

    @KvoFieldAnnotation(name = "userType")
    public int userType;

    @KvoFieldAnnotation(name = "ver")
    public long ver;

    @SerializedName("vid")
    @KvoFieldAnnotation(name = "vid")
    public long vid;

    @KvoFieldAnnotation(name = "vlv")
    public long vlv;

    static {
        FEMALE = ESexType.ESTFemale.getValue();
        MALE = ESexType.ESTMale.getValue();
    }

    UserInfoKS() {
        this.avatar = "";
        this.country = "";
        this.birthday = "";
        this.nick = "";
        this.sign = "";
        this.hometown = "";
        this.lastLoginLocation = "";
        this.locationTude = "";
        this.certification = "";
        this.label = "";
        this.city = "";
        this.userType = EUserType.USER_NORMAL.getValue();
        this.ver = 0;
        this.updateType = -1;
        this.flatBit = 0;
        this.avatar3d = "";
        this.scene = "";
        this.shot3d = "";
        this.lastModifyGenderTime = 0;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L15:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L15;
        if (this.uid == ((UserInfoKS) r7).uid) goto L16;
        return false;
    L16:
        return true;
    }

    public int hashCode() {
        long r0 = this.uid;
        return (int) (r0 ^ (r0 >>> 32));
    }

    public boolean isLoadFinish() {
        return "finish".equals(this.finishAll);
    }

    public String toString() {
        if (g.e() == true) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append("UserInfoKS{uid=");
        r0.append(this.uid);
        r0.append("}");
    L6:
        return r0.toString();
    L7:
        r0 = new StringBuilder();
        r0.append("UserInfoKS{uid=");
        r0.append(this.uid);
        r0.append(", vid=");
        r0.append(this.vid);
        r0.append(", avatar='");
        r0.append(this.avatar);
        r0.append('\'');
        r0.append(", country='");
        r0.append(this.country);
        r0.append('\'');
        r0.append(", birthday='");
        r0.append(this.birthday);
        r0.append('\'');
        r0.append(", nick='");
        r0.append(this.nick);
        r0.append('\'');
        r0.append(", sex=");
        r0.append(this.sex);
        r0.append(", sign='");
        r0.append(this.sign);
        r0.append('\'');
        r0.append(", vlv=");
        r0.append(this.vlv);
        r0.append(", ovid=");
        r0.append(this.ovid);
        r0.append(", hometown='");
        r0.append(this.hometown);
        r0.append('\'');
        r0.append(", om=");
        r0.append(this.om);
        r0.append(", firstLoginTime=");
        r0.append(this.firstLoginTime);
        r0.append(", lastLastLoginTime=");
        r0.append(this.lastLastLoginTime);
        r0.append(", region='");
        r0.append(this.region);
        r0.append('\'');
        r0.append(", lastLoginLocation='");
        r0.append(this.lastLoginLocation);
        r0.append('\'');
        r0.append(", job='");
        r0.append(this.job);
        r0.append('\'');
        r0.append(", hn=");
        r0.append(this.hn);
        r0.append(", hideLocation=");
        r0.append(this.hideLocation);
        r0.append(", hideRecomm=");
        r0.append(this.hideRecomm);
        r0.append(", atype=");
        r0.append(this.atype);
        r0.append(", locationTude='");
        r0.append(this.locationTude);
        r0.append('\'');
        r0.append(", certification='");
        r0.append(this.certification);
        r0.append('\'');
        r0.append(", shadowUid=");
        r0.append(this.shadowUid);
        r0.append(", label='");
        r0.append(this.label);
        r0.append('\'');
        r0.append(", finishAll='");
        r0.append(this.finishAll);
        r0.append('\'');
        r0.append(", city='");
        r0.append(this.city);
        r0.append('\'');
        r0.append(", ver=");
        r0.append(this.ver);
        r0.append(", album=");
        r0.append(this.album);
        r0.append(", updateType=");
        r0.append(this.updateType);
        r0.append(", flatBit=");
        r0.append(this.flatBit);
        r0.append(", avatar3d=");
        r0.append(this.avatar3d);
        r0.append(", scene=");
        r0.append(this.scene);
        r0.append(", shot3d=");
        r0.append(this.shot3d);
        r0.append(", lastModifyGenderTime=");
        r0.append(this.lastModifyGenderTime);
        r0.append('}');
        goto L6
    }
}
