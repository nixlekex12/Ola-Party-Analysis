package biz;

import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class UserInfo extends AndroidMessage<UserInfo, Builder> {
    public static final ProtoAdapter<UserInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserInfo> CREATOR = null;
    public static final Integer DEFAULT_ACCOUNT_SOURCE = null;
    public static final String DEFAULT_APP_NAME = "";
    public static final String DEFAULT_APP_VER = "";
    public static final Long DEFAULT_ATYPE = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_AVATAR3D = "";
    public static final String DEFAULT_AVATAR_SCENE = "";
    public static final String DEFAULT_BIRTHDAY = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final Long DEFAULT_DAVATAR = null;
    public static final String DEFAULT_DEVICE = "";
    public static final Long DEFAULT_FIRST_LOGIN_TIME = null;
    public static final Long DEFAULT_FIX = null;
    public static final Long DEFAULT_FLAG_BIT = null;
    public static final Long DEFAULT_HIDE_LOCATION = null;
    public static final Long DEFAULT_HIDE_RECOMM = null;
    public static final Long DEFAULT_HN = null;
    public static final String DEFAULT_HOMETOWN = "";
    public static final String DEFAULT_IMO = "";
    public static final String DEFAULT_JOB = "";
    public static final Long DEFAULT_LAST_LAST_LOGIN_TIME = null;
    public static final String DEFAULT_LAST_LOGIN_LOCATION = "";
    public static final Long DEFAULT_LAST_LOGIN_TIME = null;
    public static final String DEFAULT_LOCATION_TUDE = "";
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_ON_MICRO = null;
    public static final String DEFAULT_OS_TYPE = "";
    public static final Long DEFAULT_OVID = null;
    public static final String DEFAULT_REGION = "";
    public static final Long DEFAULT_REGISTER_TIME = null;
    public static final Integer DEFAULT_REG_SOURCE = null;
    public static final String DEFAULT_SCENE3D = "";
    public static final Long DEFAULT_SEX = null;
    public static final Long DEFAULT_SEX_UPDATE_TIME = null;
    public static final String DEFAULT_SIGN = "";
    public static final Integer DEFAULT_STATUS = null;
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_UPDATE_TYPE = null;
    public static final Integer DEFAULT_UTYPE = null;
    public static final Long DEFAULT_VER = null;
    public static final Long DEFAULT_VID = null;
    public static final Long DEFAULT_VLV = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer account_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String app_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String app_ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 103)
    public final Long atype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final String avatar3d;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final String avatar_scene;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String birthday;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 23)
    public final List<String> certifications;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 101)
    public final Long davatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String device;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9999)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 201)
    public final Long first_login_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 106)
    public final Long fix;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 116)
    public final Long flag_bit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)
    public final Long hide_location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = LocationRequest.PRIORITY_LOW_POWER)
    public final Long hide_recomm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 107)
    public final Long hn;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String hometown;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String imo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String job;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final List<Integer> label_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 110)
    public final Long last_last_login_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String last_login_location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 202)
    public final Long last_login_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String location_tude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 109)
    public final Long on_micro;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String os_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Long ovid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final Integer reg_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String region;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 203)
    public final Long register_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final String scene3d;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.HMS_IS_SPOOF)
    public final Long sex_update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String sign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 24)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = LocationRequest.PRIORITY_NO_POWER)
    public final Long update_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 30)
    public final Integer utype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 108)
    public final Long ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long vid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long vlv;

    public static final class Builder extends Message.Builder<UserInfo, Builder> {
        public int account_source;
        public String app_name;
        public String app_ver;
        public long atype;
        public String avatar;
        public String avatar3d;
        public String avatar_scene;
        public String birthday;
        public List<String> certifications;
        public String country;
        public long davatar;
        public String device;
        public Map<String, String> ext;
        public long first_login_time;
        public long fix;
        public long flag_bit;
        public long hide_location;
        public long hide_recomm;
        public long hn;
        public String hometown;
        public String imo;
        public String job;
        public List<Integer> label_ids;
        public long last_last_login_time;
        public String last_login_location;
        public long last_login_time;
        public String location_tude;
        public String nick;
        public long on_micro;
        public String os_type;
        public long ovid;
        public int reg_source;
        public String region;
        public long register_time;
        public String scene3d;
        public long sex;
        public long sex_update_time;
        public String sign;
        public int status;
        public long uid;
        public long update_type;
        public int utype;
        public long ver;
        public long vid;
        public long vlv;

        public Builder() {
            this.label_ids = Internal.newMutableList();
            this.certifications = Internal.newMutableList();
            this.ext = Internal.newMutableMap();
        }

        public Builder account_source(Integer r1) {
            this.account_source = r1.intValue();
            return this;
        }

        public Builder app_name(String r1) {
            this.app_name = r1;
            return this;
        }

        public Builder app_ver(String r1) {
            this.app_ver = r1;
            return this;
        }

        public Builder atype(Long r3) {
            this.atype = r3.longValue();
            return this;
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        public Builder avatar3d(String r1) {
            this.avatar3d = r1;
            return this;
        }

        public Builder avatar_scene(String r1) {
            this.avatar_scene = r1;
            return this;
        }

        public Builder birthday(String r1) {
            this.birthday = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public UserInfo build() {
            return new UserInfo(this, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder certifications(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.certifications = r1;
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder davatar(Long r3) {
            this.davatar = r3.longValue();
            return this;
        }

        public Builder device(String r1) {
            this.device = r1;
            return this;
        }

        public Builder ext(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.ext = r1;
            return this;
        }

        public Builder first_login_time(Long r3) {
            this.first_login_time = r3.longValue();
            return this;
        }

        public Builder fix(Long r3) {
            this.fix = r3.longValue();
            return this;
        }

        public Builder flag_bit(Long r3) {
            this.flag_bit = r3.longValue();
            return this;
        }

        public Builder hide_location(Long r3) {
            this.hide_location = r3.longValue();
            return this;
        }

        public Builder hide_recomm(Long r3) {
            this.hide_recomm = r3.longValue();
            return this;
        }

        public Builder hn(Long r3) {
            this.hn = r3.longValue();
            return this;
        }

        public Builder hometown(String r1) {
            this.hometown = r1;
            return this;
        }

        public Builder imo(String r1) {
            this.imo = r1;
            return this;
        }

        public Builder job(String r1) {
            this.job = r1;
            return this;
        }

        public Builder label_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.label_ids = r1;
            return this;
        }

        public Builder last_last_login_time(Long r3) {
            this.last_last_login_time = r3.longValue();
            return this;
        }

        public Builder last_login_location(String r1) {
            this.last_login_location = r1;
            return this;
        }

        public Builder last_login_time(Long r3) {
            this.last_login_time = r3.longValue();
            return this;
        }

        public Builder location_tude(String r1) {
            this.location_tude = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder on_micro(Long r3) {
            this.on_micro = r3.longValue();
            return this;
        }

        public Builder os_type(String r1) {
            this.os_type = r1;
            return this;
        }

        public Builder ovid(Long r3) {
            this.ovid = r3.longValue();
            return this;
        }

        public Builder reg_source(Integer r1) {
            this.reg_source = r1.intValue();
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }

        public Builder register_time(Long r3) {
            this.register_time = r3.longValue();
            return this;
        }

        public Builder scene3d(String r1) {
            this.scene3d = r1;
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }

        public Builder sex_update_time(Long r3) {
            this.sex_update_time = r3.longValue();
            return this;
        }

        public Builder sign(String r1) {
            this.sign = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder update_type(Long r3) {
            this.update_type = r3.longValue();
            return this;
        }

        public Builder utype(Integer r1) {
            this.utype = r1.intValue();
            return this;
        }

        public Builder ver(Long r3) {
            this.ver = r3.longValue();
            return this;
        }

        public Builder vid(Long r3) {
            this.vid = r3.longValue();
            return this;
        }

        public Builder vlv(Long r3) {
            this.vlv = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserInfo> r0 = ProtoAdapter.newMessageAdapter(UserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_VID = 0L;
        DEFAULT_SEX = 0L;
        DEFAULT_VLV = 0L;
        DEFAULT_OVID = 0L;
        DEFAULT_ACCOUNT_SOURCE = 0;
        DEFAULT_STATUS = 0;
        DEFAULT_REG_SOURCE = 0;
        DEFAULT_SEX_UPDATE_TIME = 0L;
        DEFAULT_UTYPE = 0;
        DEFAULT_DAVATAR = 0L;
        DEFAULT_HIDE_LOCATION = 0L;
        DEFAULT_ATYPE = 0L;
        DEFAULT_HIDE_RECOMM = 0L;
        DEFAULT_UPDATE_TYPE = 0L;
        DEFAULT_FIX = 0L;
        DEFAULT_HN = 0L;
        DEFAULT_VER = 0L;
        DEFAULT_ON_MICRO = 0L;
        DEFAULT_LAST_LAST_LOGIN_TIME = 0L;
        DEFAULT_FLAG_BIT = 0L;
        DEFAULT_FIRST_LOGIN_TIME = 0L;
        DEFAULT_LAST_LOGIN_TIME = 0L;
        DEFAULT_REGISTER_TIME = 0L;
    }

    public UserInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = Long.valueOf(r3.uid);
        this.vid = Long.valueOf(r3.vid);
        this.sex = Long.valueOf(r3.sex);
        this.nick = r3.nick;
        this.avatar = r3.avatar;
        this.birthday = r3.birthday;
        this.sign = r3.sign;
        this.last_login_location = r3.last_login_location;
        this.location_tude = r3.location_tude;
        this.hometown = r3.hometown;
        this.job = r3.job;
        this.device = r3.device;
        this.os_type = r3.os_type;
        this.app_ver = r3.app_ver;
        this.app_name = r3.app_name;
        this.country = r3.country;
        this.imo = r3.imo;
        this.vlv = Long.valueOf(r3.vlv);
        this.ovid = Long.valueOf(r3.ovid);
        this.account_source = Integer.valueOf(r3.account_source);
        this.region = r3.region;
        this.label_ids = Internal.immutableCopyOf("label_ids", r3.label_ids);
        this.certifications = Internal.immutableCopyOf("certifications", r3.certifications);
        this.status = Integer.valueOf(r3.status);
        this.avatar3d = r3.avatar3d;
        this.avatar_scene = r3.avatar_scene;
        this.scene3d = r3.scene3d;
        this.reg_source = Integer.valueOf(r3.reg_source);
        this.sex_update_time = Long.valueOf(r3.sex_update_time);
        this.utype = Integer.valueOf(r3.utype);
        this.davatar = Long.valueOf(r3.davatar);
        this.hide_location = Long.valueOf(r3.hide_location);
        this.atype = Long.valueOf(r3.atype);
        this.hide_recomm = Long.valueOf(r3.hide_recomm);
        this.update_type = Long.valueOf(r3.update_type);
        this.fix = Long.valueOf(r3.fix);
        this.hn = Long.valueOf(r3.hn);
        this.ver = Long.valueOf(r3.ver);
        this.on_micro = Long.valueOf(r3.on_micro);
        this.last_last_login_time = Long.valueOf(r3.last_last_login_time);
        this.flag_bit = Long.valueOf(r3.flag_bit);
        this.first_login_time = Long.valueOf(r3.first_login_time);
        this.last_login_time = Long.valueOf(r3.last_login_time);
        this.register_time = Long.valueOf(r3.register_time);
        this.ext = Internal.immutableCopyOf("ext", r3.ext);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserInfo) == true) goto L8;
        return false;
    L8:
        UserInfo r6 = (UserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L101:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L101;
        if (Internal.equals(this.vid, r6.vid) == false) goto L101;
        if (Internal.equals(this.sex, r6.sex) == false) goto L101;
        if (Internal.equals(this.nick, r6.nick) == false) goto L101;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L101;
        if (Internal.equals(this.birthday, r6.birthday) == false) goto L101;
        if (Internal.equals(this.sign, r6.sign) == false) goto L101;
        if (Internal.equals(this.last_login_location, r6.last_login_location) == false) goto L101;
        if (Internal.equals(this.location_tude, r6.location_tude) == false) goto L101;
        if (Internal.equals(this.hometown, r6.hometown) == false) goto L101;
        if (Internal.equals(this.job, r6.job) == false) goto L101;
        if (Internal.equals(this.device, r6.device) == false) goto L101;
        if (Internal.equals(this.os_type, r6.os_type) == false) goto L101;
        if (Internal.equals(this.app_ver, r6.app_ver) == false) goto L101;
        if (Internal.equals(this.app_name, r6.app_name) == false) goto L101;
        if (Internal.equals(this.country, r6.country) == false) goto L101;
        if (Internal.equals(this.imo, r6.imo) == false) goto L101;
        if (Internal.equals(this.vlv, r6.vlv) == false) goto L101;
        if (Internal.equals(this.ovid, r6.ovid) == false) goto L101;
        if (Internal.equals(this.account_source, r6.account_source) == false) goto L101;
        if (Internal.equals(this.region, r6.region) == false) goto L101;
        if (this.label_ids.equals(r6.label_ids) == false) goto L101;
        if (this.certifications.equals(r6.certifications) == false) goto L101;
        if (Internal.equals(this.status, r6.status) == false) goto L101;
        if (Internal.equals(this.avatar3d, r6.avatar3d) == false) goto L101;
        if (Internal.equals(this.avatar_scene, r6.avatar_scene) == false) goto L101;
        if (Internal.equals(this.scene3d, r6.scene3d) == false) goto L101;
        if (Internal.equals(this.reg_source, r6.reg_source) == false) goto L101;
        if (Internal.equals(this.sex_update_time, r6.sex_update_time) == false) goto L101;
        if (Internal.equals(this.utype, r6.utype) == false) goto L101;
        if (Internal.equals(this.davatar, r6.davatar) == false) goto L101;
        if (Internal.equals(this.hide_location, r6.hide_location) == false) goto L101;
        if (Internal.equals(this.atype, r6.atype) == false) goto L101;
        if (Internal.equals(this.hide_recomm, r6.hide_recomm) == false) goto L101;
        if (Internal.equals(this.update_type, r6.update_type) == false) goto L101;
        if (Internal.equals(this.fix, r6.fix) == false) goto L101;
        if (Internal.equals(this.hn, r6.hn) == false) goto L101;
        if (Internal.equals(this.ver, r6.ver) == false) goto L101;
        if (Internal.equals(this.on_micro, r6.on_micro) == false) goto L101;
        if (Internal.equals(this.last_last_login_time, r6.last_last_login_time) == false) goto L101;
        if (Internal.equals(this.flag_bit, r6.flag_bit) == false) goto L101;
        if (Internal.equals(this.first_login_time, r6.first_login_time) == false) goto L101;
        if (Internal.equals(this.last_login_time, r6.last_login_time) == false) goto L101;
        if (Internal.equals(this.register_time, r6.register_time) == false) goto L101;
        if (this.ext.equals(r6.ext) == false) goto L101;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L173;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.vid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.sex;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.avatar;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.birthday;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.sign;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.last_login_location;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.location_tude;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.hometown;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.job;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.device;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.os_type;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.app_ver;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.app_name;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.country;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.imo;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Long r54 = this.vlv;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Long r57 = this.ovid;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        Integer r60 = this.account_source;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        String r63 = this.region;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (((((r62 + r64) * 37) + this.label_ids.hashCode()) * 37) + this.certifications.hashCode()) * 37;
        Integer r66 = this.status;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        String r69 = this.avatar3d;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        String r72 = this.avatar_scene;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        String r75 = this.scene3d;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        Integer r78 = this.reg_source;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        Long r81 = this.sex_update_time;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        Integer r84 = this.utype;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        Long r87 = this.davatar;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (r86 + r88) * 37;
        Long r90 = this.hide_location;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (r89 + r91) * 37;
        Long r93 = this.atype;
        if (r93 == null) goto L127;
        int r94 = r93.hashCode();
    L128:
        int r95 = (r92 + r94) * 37;
        Long r96 = this.hide_recomm;
        if (r96 == null) goto L131;
        int r97 = r96.hashCode();
    L132:
        int r98 = (r95 + r97) * 37;
        Long r99 = this.update_type;
        if (r99 == null) goto L135;
        int r100 = r99.hashCode();
    L136:
        int r101 = (r98 + r100) * 37;
        Long r102 = this.fix;
        if (r102 == null) goto L139;
        int r103 = r102.hashCode();
    L140:
        int r104 = (r101 + r103) * 37;
        Long r105 = this.hn;
        if (r105 == null) goto L143;
        int r106 = r105.hashCode();
    L144:
        int r107 = (r104 + r106) * 37;
        Long r108 = this.ver;
        if (r108 == null) goto L147;
        int r109 = r108.hashCode();
    L148:
        int r110 = (r107 + r109) * 37;
        Long r111 = this.on_micro;
        if (r111 == null) goto L151;
        int r112 = r111.hashCode();
    L152:
        int r113 = (r110 + r112) * 37;
        Long r114 = this.last_last_login_time;
        if (r114 == null) goto L155;
        int r115 = r114.hashCode();
    L156:
        int r116 = (r113 + r115) * 37;
        Long r117 = this.flag_bit;
        if (r117 == null) goto L159;
        int r118 = r117.hashCode();
    L160:
        int r119 = (r116 + r118) * 37;
        Long r120 = this.first_login_time;
        if (r120 == null) goto L163;
        int r121 = r120.hashCode();
    L164:
        int r122 = (r119 + r121) * 37;
        Long r123 = this.last_login_time;
        if (r123 == null) goto L167;
        int r124 = r123.hashCode();
    L168:
        int r125 = (r122 + r124) * 37;
        Long r126 = this.register_time;
        if (r126 == null) goto L171;
        r3 = r126.hashCode();
    L171:
        int r127 = ((r125 + r3) * 37) + this.ext.hashCode();
        this.hashCode = r127;
        return r127;
    L167:
        r124 = 0;
        goto L168
    L163:
        r121 = 0;
        goto L164
    L159:
        r118 = 0;
        goto L160
    L155:
        r115 = 0;
        goto L156
    L151:
        r112 = 0;
        goto L152
    L147:
        r109 = 0;
        goto L148
    L143:
        r106 = 0;
        goto L144
    L139:
        r103 = 0;
        goto L140
    L135:
        r100 = 0;
        goto L136
    L131:
        r97 = 0;
        goto L132
    L127:
        r94 = 0;
        goto L128
    L123:
        r91 = 0;
        goto L124
    L119:
        r88 = 0;
        goto L120
    L115:
        r85 = 0;
        goto L116
    L111:
        r82 = 0;
        goto L112
    L107:
        r79 = 0;
        goto L108
    L103:
        r76 = 0;
        goto L104
    L99:
        r73 = 0;
        goto L100
    L95:
        r70 = 0;
        goto L96
    L91:
        r67 = 0;
        goto L92
    L87:
        r64 = 0;
        goto L88
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
    L71:
        r52 = 0;
        goto L72
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L173:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.vid = this.vid.longValue();
        r0.sex = this.sex.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.birthday = this.birthday;
        r0.sign = this.sign;
        r0.last_login_location = this.last_login_location;
        r0.location_tude = this.location_tude;
        r0.hometown = this.hometown;
        r0.job = this.job;
        r0.device = this.device;
        r0.os_type = this.os_type;
        r0.app_ver = this.app_ver;
        r0.app_name = this.app_name;
        r0.country = this.country;
        r0.imo = this.imo;
        r0.vlv = this.vlv.longValue();
        r0.ovid = this.ovid.longValue();
        r0.account_source = this.account_source.intValue();
        r0.region = this.region;
        r0.label_ids = Internal.copyOf(this.label_ids);
        r0.certifications = Internal.copyOf(this.certifications);
        r0.status = this.status.intValue();
        r0.avatar3d = this.avatar3d;
        r0.avatar_scene = this.avatar_scene;
        r0.scene3d = this.scene3d;
        r0.reg_source = this.reg_source.intValue();
        r0.sex_update_time = this.sex_update_time.longValue();
        r0.utype = this.utype.intValue();
        r0.davatar = this.davatar.longValue();
        r0.hide_location = this.hide_location.longValue();
        r0.atype = this.atype.longValue();
        r0.hide_recomm = this.hide_recomm.longValue();
        r0.update_type = this.update_type.longValue();
        r0.fix = this.fix.longValue();
        r0.hn = this.hn.longValue();
        r0.ver = this.ver.longValue();
        r0.on_micro = this.on_micro.longValue();
        r0.last_last_login_time = this.last_last_login_time.longValue();
        r0.flag_bit = this.flag_bit.longValue();
        r0.first_login_time = this.first_login_time.longValue();
        r0.last_login_time = this.last_login_time.longValue();
        r0.register_time = this.register_time.longValue();
        r0.ext = Internal.copyOf(this.ext);
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
