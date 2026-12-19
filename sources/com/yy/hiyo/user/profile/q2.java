package com.yy.hiyo.user.profile;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import biz.UserInfo;
import com.yy.appbase.data.UserInfoBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.lb;
import com.yy.hiyo.user.profile.sevice.ProfileListBean;
import ikxd.pkgame.TeammateInfo;
import java.util.HashMap;
import net.ihago.base.srv.strategy.DiscoverUser;
import net.ihago.bbs.srv.mgr.LikeItem;

/* JADX INFO: loaded from: classes9.dex */
public class q2 {
    static boolean a;

    static {
    }

    public static UserInfoKS a(@Nullable UserInfo r15, @NonNull UserInfoKS r16) {
        if (r15 != null) goto L5;
    L57:
        return r16;
    L5:
        if (r15.ver.longValue() < r16.ver) goto L57;
        r16.setValue("vid", r15.vid);
        r16.setValue("nick", r15.nick);
        if (com.yy.appbase.account.b.n() == r15.uid.longValue()) goto L10;
    L36:
        r16.setValue("flatBit", r15.flag_bit);
    L37:
        r16.setValue("sex", Integer.valueOf(r15.sex.intValue()));
        r16.setValue("avatar", g(r15.avatar));
        r16.setValue("birthday", g(r15.birthday));
        r16.setValue("sign", g(r15.sign));
        r16.setValue("lastLoginLocation", g(r15.last_login_location));
        r16.setValue(UserInfoKS.Kvo_locationTude, g(r15.location_tude));
        r16.setValue("hideLocation", r15.hide_location);
        r16.setValue("hideRecomm", r15.hide_recomm);
        r16.setValue("hn", r15.hn);
        r16.setValue("hometown", g(r15.hometown));
        r16.setValue("job", g(r15.job));
        r16.setValue("atype", r15.atype);
        r16.setValue("finishAll", "finish");
        r16.setValue("om", r15.on_micro);
        r16.setValue("firstLoginTime", r15.first_login_time);
        r16.setValue("lastLastLoginTime", r15.last_last_login_time);
        r16.setValue("userType", r15.utype);
        if (TextUtils.isEmpty(r15.country) == true) goto L40;
        r16.setValue("country", g(r15.country));
    L40:
        r16.setValue("vlv", r15.vlv);
        r16.setValue("ovid", r15.ovid);
        if (TextUtils.isEmpty(r15.region) == true) goto L43;
        r16.setValue("region", g(r15.region));
    L43:
        r16.setValue("label", com.yy.base.utils.json.a.o(r15.label_ids));
        if (com.yy.base.utils.r.f(r15.certifications) == false) goto L46;
        String r1 = "[]";
    L47:
        r16.setValue("certification", r1);
        r16.setValue("ver", r15.ver);
        r16.setValue("updateType", r15.update_type);
        if (TextUtils.isEmpty(r15.avatar3d) == true) goto L51;
        r16.setValue("avatar3d", r15.avatar3d);
    L51:
        if (TextUtils.isEmpty(r15.avatar_scene) == true) goto L54;
        r16.setValue(UserInfoKS.kvo_scene, r15.avatar_scene);
    L54:
        if (TextUtils.isEmpty(r15.scene3d) == true) goto L56;
        r16.setValue("shot3d", r15.scene3d);
    L56:
        r16.setValue("Kvo_reg_source", r15.reg_source);
        r16.setValue("lastModifyGenderTime", r15.sex_update_time);
        goto L57
    L46:
        r1 = com.yy.base.utils.json.a.o(r15.certifications);
        goto L47
    L10:
        if (r15.update_type.longValue() == 1) goto L36;
        if (((r15.flag_bit.longValue() >> 9) & 1) != 0) goto L21;
        if (((r15.flag_bit.longValue() >> 8) & 1) != 1) goto L21;
        if (a == true) goto L21;
        a = true;
        r16.setValue("flatBit", Long.valueOf((r15.flag_bit.longValue() & (-32513)) | 32512));
        com.yy.appbase.service.g0 r2 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r2 == null) goto L35;
        r2.mD(r16, true, true, -1, new HashMap(), null);
    L35:
        com.yy.base.utils.d1.u("auto_set_3d_switch_" + com.yy.appbase.account.b.n(), true);
    L21:
        if (((r15.flag_bit.longValue() >> 9) & 1) == 0) goto L23;
    L34:
        r16.setValue("flatBit", r15.flag_bit);
        goto L35
    L23:
        if (a == true) goto L34;
        if (com.yy.base.utils.d1.g("auto_set_3d_switch_" + com.yy.appbase.account.b.n(), false) == true) goto L34;
        a = true;
        long r3 = r15.flag_bit.longValue();
        long r4 = 32256 | r3;
        lb.a r10 = lb.b;
        if (r10.j() == false) goto L29;
    L30:
        r4 = ((511 & r3) | (((r3 >> 9) & 33) << 9)) | ((r3 >> 15) << 15);
    L31:
        r16.setValue("flatBit", Long.valueOf(r4));
        com.yy.appbase.service.g0 r5 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r5 == null) goto L35;
        r5.rs(r16, r4, null);
        goto L35
    L29:
        if (r10.k() == false) goto L31;
        goto L30
    }

    public static UserInfoKS b(@NonNull ProfileListBean.ProfileListUserItem r5, @NonNull UserInfoKS r6) {
        if (r5.ver.longValue() > r6.ver) goto L5;
        return r6;
    L5:
        Long r0 = r5.vid;
        if (r0 == null) goto L8;
        r6.setValue("vid", r0);
    L8:
        Long r1 = r5.sex;
        if (r1 == null) goto L11;
        r6.setValue("sex", Integer.valueOf(r1.intValue()));
    L11:
        String r2 = r5.nick;
        if (r2 == null) goto L14;
        r6.setValue("nick", r2);
    L14:
        String r3 = r5.avatar;
        if (r3 == null) goto L17;
        r6.setValue("avatar", r3);
    L17:
        String r4 = r5.sign;
        if (r4 == null) goto L20;
        r6.setValue("sign", r4);
    L20:
        String r7 = r5.hometown;
        if (r7 == null) goto L23;
        r6.setValue("hometown", r7);
    L23:
        String r8 = r5.job;
        if (r8 == null) goto L26;
        r6.setValue("job", r8);
    L26:
        Long r9 = r5.hn;
        if (r9 == null) goto L29;
        r6.setValue("hn", r9);
    L29:
        String r10 = r5.birthday;
        if (r10 == null) goto L32;
        r6.setValue("birthday", r10);
    L32:
        Long r11 = r5.ver;
        if (r11 == null) goto L35;
        r6.setValue("ver", r11);
    L35:
        Long r12 = r5.updateType;
        if (r12 == null) goto L38;
        r6.setValue("updateType", r12);
    L38:
        String r13 = r5.locationTude;
        if (r13 == null) goto L41;
        r6.setValue(UserInfoKS.Kvo_locationTude, r13);
    L41:
        Long r14 = r5.hideRecomm;
        if (r14 == null) goto L44;
        r6.setValue("hideRecomm", r14);
    L44:
        Long r15 = r5.om;
        if (r15 == null) goto L47;
        r6.setValue("om", r15);
    L47:
        String r16 = r5.lastLoginLocation;
        if (r16 == null) goto L50;
        r6.setValue("lastLoginLocation", r16);
    L50:
        Long r17 = r5.hideLocation;
        if (r17 == null) goto L53;
        r6.setValue("hideLocation", r17);
    L53:
        Long r18 = r5.atype;
        if (r18 == null) goto L56;
        r6.setValue("atype", r18);
    L56:
        return r6;
    }

    public static UserInfoKS c(@Nullable DiscoverUser r5, @NonNull UserInfoKS r6) {
        if (r5 != null) goto L5;
        return r6;
    L5:
        if (r6.uid == com.yy.appbase.account.b.n()) goto L7;
    L9:
        r6.setValue("nick", r5.user_info.nick);
        r6.setValue("avatar", r5.user_info.avatar);
        r6.setValue("sex", Integer.valueOf(r5.user_info.sex.intValue()));
        r6.setValue("birthday", r5.user_info.birthday);
        if (TextUtils.isEmpty(r5.user_info.country) == true) goto L13;
        r6.setValue("country", r5.user_info.country);
    L13:
        if (TextUtils.isEmpty(r5.user_info.region) == true) goto L15;
        r6.setValue("region", r5.user_info.region);
    L15:
        return r6;
    L7:
        if (r6.hasUpdatedFromServer == false) goto L9;
        return r6;
    }

    public static UserInfoKS d(@Nullable net.ihago.bbs.srv.mgr.DiscoverUser r5, @NonNull UserInfoKS r6) {
        if (r5 != null) goto L5;
        return r6;
    L5:
        if (r6.uid == com.yy.appbase.account.b.n()) goto L7;
    L9:
        r6.setValue("nick", r5.user.nick);
        r6.setValue("avatar", r5.user.avatar);
        r6.setValue("sex", Integer.valueOf(r5.user.sex.intValue()));
        r6.setValue("birthday", r5.user.birthday);
        if (TextUtils.isEmpty(r5.user.country) == true) goto L13;
        r6.setValue("country", r5.user.country);
    L13:
        if (TextUtils.isEmpty(r5.user.region) == true) goto L15;
        r6.setValue("region", r5.user.region);
    L15:
        return r6;
    L7:
        if (r6.hasUpdatedFromServer == false) goto L9;
        return r6;
    }

    public static UserInfoKS e(@Nullable LikeItem r5, @NonNull UserInfoKS r6) {
        if (r5 != null) goto L5;
        return r6;
    L5:
        if (r6.uid != com.yy.appbase.account.b.n()) goto L10;
        if (r6.hasUpdatedFromServer == false) goto L10;
        return r6;
    L10:
        if (TextUtils.isEmpty(r6.nick) == false) goto L13;
        r6.setValue("nick", r5.liked_user.nick);
    L13:
        if (TextUtils.isEmpty(r6.avatar) == false) goto L16;
        r6.setValue("avatar", g(r5.liked_user.avatar));
    L16:
        if (r6.hasUpdatedFromServer == true) goto L19;
        r6.setValue("sex", Integer.valueOf(r5.liked_user.sex.intValue()));
    L19:
        if (TextUtils.isEmpty(r6.birthday) == false) goto L21;
        r6.setValue("birthday", r5.liked_user.birthday);
    L21:
        return r6;
    }

    public static void f(@Nullable UserInfoBean r2, @NonNull UserInfoKS r3) {
        if (r2 == null) goto L11;
        r3.setValue("uid", Long.valueOf(r2.getUid()));
        r3.setValue("vid", Long.valueOf(r2.getVid()));
        r3.setValue("shadowUid", Long.valueOf(r2.getShadowUid()));
        r3.setValue("nick", r2.getNick());
        r3.setValue("sex", Integer.valueOf(r2.getSex()));
        r3.setValue("avatar", r2.getAvatar());
        r3.setValue("birthday", r2.getBirthday());
        r3.setValue("sign", r2.getSign());
        r3.setValue("lastLoginLocation", r2.getLastLoginLocation());
        r3.setValue(UserInfoKS.Kvo_locationTude, r2.getLocationTude());
        r3.setValue("hideLocation", Long.valueOf(r2.getHideLocation()));
        r3.setValue("hideRecomm", Long.valueOf(r2.getHideRecomm()));
        r3.setValue("hn", Long.valueOf(r2.getHn()));
        r3.setValue("hometown", r2.getHometown());
        r3.setValue("job", r2.getJob());
        r3.setValue("atype", Long.valueOf(r2.getAtype()));
        r3.setValue("finishAll", "finish");
        r3.setValue("om", Long.valueOf(r2.getOm()));
        r3.setValue("firstLoginTime", Long.valueOf(r2.getFirstLoginTime()));
        r3.setValue("lastLastLoginTime", Long.valueOf(r2.getLastLastLoginTime()));
        if (TextUtils.isEmpty(r2.getCountry()) == true) goto L6;
        r3.setValue("country", r2.getCountry());
    L6:
        r3.setValue("vlv", Long.valueOf(r2.getVlv()));
        r3.setValue("ovid", Long.valueOf(r2.getOvid()));
        if (TextUtils.isEmpty(r2.getRegion()) == true) goto L9;
        r3.setValue("region", r2.getRegion());
    L9:
        r3.setValue("certification", r2.getCertification());
        r3.setValue("label", r2.getLabel());
        r3.setValue("city", r2.getCity());
        r3.setValue("ver", Long.valueOf(r2.getUserVer()));
        r3.setValue("album", r2.getAlbum());
        r3.setValue("updateType", Integer.valueOf(r2.getUpdateType()));
        return;
    }

    @NonNull
    private static String g(@Nullable String r0) {
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public static UserInfoKS h(@Nullable TeammateInfo r5, UserInfoKS r6) {
        if (r5 != null) goto L5;
        return r6;
    L5:
        if (r6.uid == com.yy.appbase.account.b.n()) goto L7;
    L9:
        r6.setValue("nick", r5.nick);
        r6.setValue("sex", Integer.valueOf(r5.sex.intValue()));
        r6.setValue("avatar", r5.avatar);
        return r6;
    L7:
        if (r6.hasUpdatedFromServer == false) goto L9;
        return r6;
    }

    public static UserInfoKS i(@Nullable UserInfoKS r2, @NonNull UserInfoKS r3) {
        if (r2 != null) goto L4;
        return r3;
    L4:
        r3.setValue("vid", Long.valueOf(r2.vid));
        r3.setValue("shadowUid", Long.valueOf(r2.shadowUid));
        r3.setValue("nick", r2.nick);
        r3.setValue("sex", Integer.valueOf(r2.sex));
        r3.setValue("avatar", r2.avatar);
        r3.setValue("birthday", r2.birthday);
        r3.setValue("sign", r2.sign);
        r3.setValue("lastLoginLocation", r2.lastLoginLocation);
        r3.setValue(UserInfoKS.Kvo_locationTude, r2.locationTude);
        r3.setValue("hideRecomm", Long.valueOf(r2.hideRecomm));
        r3.setValue("hn", Long.valueOf(r2.hn));
        r3.setValue("album", r2.album);
        r3.setValue("hideLocation", Long.valueOf(r2.hideLocation));
        r3.setValue("hometown", r2.hometown);
        r3.setValue("job", r2.job);
        r3.setValue("atype", Long.valueOf(r2.atype));
        r3.setValue("finishAll", r2.finishAll);
        r3.setValue("om", Long.valueOf(r2.om));
        r3.setValue("firstLoginTime", Long.valueOf(r2.firstLoginTime));
        r3.setValue("userType", Integer.valueOf(r2.userType));
        r3.setValue("lastLastLoginTime", Long.valueOf(r2.lastLastLoginTime));
        if (TextUtils.isEmpty(r2.country) == true) goto L7;
        r3.setValue("country", r2.country);
    L7:
        r3.setValue("vlv", Long.valueOf(r2.vlv));
        r3.setValue("ovid", Long.valueOf(r2.ovid));
        if (TextUtils.isEmpty(r2.region) == true) goto L10;
        r3.setValue("region", r2.region);
    L10:
        r3.setValue("certification", r2.certification);
        r3.setValue("label", r2.label);
        r3.setValue("city", r2.city);
        r3.setValue("ver", Long.valueOf(r2.ver));
        r3.setValue("updateType", Long.valueOf(r2.updateType));
        r3.setValue("flatBit", Long.valueOf(r2.flatBit));
        r3.setValue("Kvo_reg_source", r2.regSource);
        return r3;
    }
}
