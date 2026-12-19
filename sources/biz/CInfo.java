package biz;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import net.ihago.base.tag.Tag;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class CInfo extends AndroidMessage<CInfo, Builder> {
    public static final ProtoAdapter<CInfo> ADAPTER = null;
    public static final Parcelable.Creator<CInfo> CREATOR = null;
    public static final String DEFAULT_APP_NAME = "";
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_BACKGROUND_IMG = "";
    public static final String DEFAULT_BULLETIN = "";
    public static final Integer DEFAULT_CAROUSEL_TYPE = null;
    public static final Integer DEFAULT_CHANNEL_SHOW_PERMIT = null;
    public static final Integer DEFAULT_CHANNEL_TYPE = null;
    public static final Integer DEFAULT_CHANNEL_VOICE_ENTER_MODE = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_CITY = "";
    public static final Boolean DEFAULT_CLOSE_RECOM = null;
    public static final String DEFAULT_COUNTRY = "";
    public static final String DEFAULT_COVER_VIDEO = "";
    public static final Integer DEFAULT_COVER_VIDEO_AUDIT = null;
    public static final Long DEFAULT_COVER_VIDEO_CT = null;
    public static final String DEFAULT_COVER_VIDEO_IMG = "";
    public static final Long DEFAULT_COVER_VIDEO_UT = null;
    public static final Long DEFAULT_CREATED_TIME = null;
    public static final Long DEFAULT_CREATOR = null;
    public static final Integer DEFAULT_CURRENT_BG_THEMEID = null;
    public static final Long DEFAULT_DISBAND_EXPIRE_SECOND = null;
    public static final Integer DEFAULT_ENTER_MODE = null;
    public static final Integer DEFAULT_FIRST_TYPE = null;
    public static final Integer DEFAULT_GUEST_SPEAK_LIMIT = null;
    public static final Boolean DEFAULT_HIDDEN_CHANNEL_NICK = null;
    public static final Boolean DEFAULT_HIDE = null;
    public static final String DEFAULT_HIGH_ACTIVE_TITLE = "";
    public static final String DEFAULT_INDIE_GAMEID = "";
    public static final String DEFAULT_INTRO = "";
    public static final Boolean DEFAULT_IS_CITY = null;
    public static final Boolean DEFAULT_IS_PRIVATE = null;
    public static final Long DEFAULT_JOIN_ACTIVE_DAYS = null;
    public static final Long DEFAULT_JOIN_ACTIVE_TIME = null;
    public static final Boolean DEFAULT_JOIN_CONDITION_OR = null;
    public static final Long DEFAULT_JOIN_MIC_AVERAGE_TIME = null;
    public static final Integer DEFAULT_JOIN_MODE = null;
    public static final Long DEFAULT_JOIN_PAY_LEVEL = null;
    public static final String DEFAULT_LANG = "";
    public static final String DEFAULT_LAST_PASS_COVER_VIDEO = "";
    public static final String DEFAULT_LAST_PASS_COVER_VIDEO_IMG = "";
    public static final String DEFAULT_LIGHT_EFFECT = "";
    public static final String DEFAULT_LOCATION = "";
    public static final String DEFAULT_LOCATION_TUDE = "";
    public static final Integer DEFAULT_LOCK_ENTER_MODE = null;
    public static final String DEFAULT_LOW_ACTIVE_TITLE = "";
    public static final Integer DEFAULT_MASTER_PLAY_BGM = null;
    public static final String DEFAULT_MID_ACTIVE_TITLE = "";
    public static final String DEFAULT_NAME = "";
    public static final Boolean DEFAULT_NOT_AUTO_INVITE_MICRO = null;
    public static final Long DEFAULT_NOT_RECOMMEND_EXPIRE_SECOND = null;
    public static final Boolean DEFAULT_NOT_SHOW_IN_PUBLIC = null;
    public static final Boolean DEFAULT_OFFICAL = null;
    public static final Long DEFAULT_OWNER = null;
    public static final Integer DEFAULT_PARTY_BG = null;
    public static final Long DEFAULT_PARTY_COUNT_LIMIT = null;
    public static final String DEFAULT_PASSWORD = "";
    public static final Integer DEFAULT_PIC_SEND_MOD = null;
    public static final String DEFAULT_PID = "";
    public static final Integer DEFAULT_POST_OPER_ROLE = null;
    public static final Integer DEFAULT_POST_SYNC_CONTENT = null;
    public static final Integer DEFAULT_POST_SYNC_ROLE = null;
    public static final Boolean DEFAULT_RELATE = null;
    public static final String DEFAULT_ROOM_AVATAR = "";
    public static final Integer DEFAULT_ROOM_SHOW_TYPE = null;
    public static final Integer DEFAULT_SCENE_TYPE = null;
    public static final Integer DEFAULT_SECOND_TYPE = null;
    public static final Boolean DEFAULT_SHOW_CHANNEL_TITLE = null;
    public static final String DEFAULT_SOURCE = "";
    public static final Integer DEFAULT_SPEAK_MODE = null;
    public static final String DEFAULT_THEME_ID = "";
    public static final Long DEFAULT_UPDATE_TIME = null;
    public static final Integer DEFAULT_VERSION = null;
    public static final Integer DEFAULT_VOICE_MODE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String app_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 43)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 115)
    public final String background_img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String bulletin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 125)
    public final Integer carousel_type;

    @WireField(adapter = "biz.CCuteInfo#ADAPTER", tag = 11)
    public final CCuteInfo ccute_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 103)
    public final Integer channel_show_permit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer channel_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 34)
    public final Integer channel_voice_enter_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 63)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 82)
    public final Boolean close_recom;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 138)
    public final List<Long> co_founders;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 62)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 118)
    public final String cover_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 120)
    public final Integer cover_video_audit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 121)
    public final Long cover_video_ct;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 119)
    public final String cover_video_img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 122)
    public final Long cover_video_ut;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long created_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 41)
    public final Integer current_bg_themeid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 50)
    public final Long disband_expire_second;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Integer enter_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = LocationRequest.PRIORITY_LOW_POWER)
    public final Integer first_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 35)
    public final Integer guest_speak_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 110)
    public final Boolean hidden_channel_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 101)
    public final Boolean hide;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 112)
    public final String high_active_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 109)
    public final String indie_gameid;

    @WireField(adapter = "biz.CInterregion#ADAPTER", tag = 81)
    public final CInterregion inter_region;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 133)
    public final String intro;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 60)
    public final Boolean is_city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean is_private;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 135)
    public final Long join_active_days;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 85)
    public final Long join_active_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 137)
    public final Boolean join_condition_or;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 136)
    public final Long join_mic_average_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = TJ.FLAG_FORCESSE2)
    public final Integer join_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 84)
    public final Long join_pay_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 123)
    public final String last_pass_cover_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 124)
    public final String last_pass_cover_video_img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 108)
    public final String light_effect;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 64)
    public final String location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 61)
    public final String location_tude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = ModuleDescriptor.MODULE_VERSION)
    public final Integer lock_enter_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 114)
    public final String low_active_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 83)
    public final Integer master_play_bgm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 113)
    public final String mid_active_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 117)
    public final Boolean not_auto_invite_micro;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 51)
    public final Long not_recommend_expire_second;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 139)
    public final Boolean not_show_in_public;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean offical;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 71)
    public final Integer party_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 131)
    public final Long party_count_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String password;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 130)
    public final Integer pic_send_mod;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String pid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 68)
    public final Integer post_oper_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 66)
    public final Integer post_sync_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 65)
    public final Integer post_sync_role;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", tag = 67)
    public final Tag post_sync_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)
    public final Boolean relate;

    @WireField(adapter = "biz.RoleLimit#ADAPTER", tag = 90)
    public final RoleLimit role_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 107)
    public final String room_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 106)
    public final Integer room_show_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 134)
    public final Integer scene_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = LocationRequest.PRIORITY_NO_POWER)
    public final Integer second_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 111)
    public final Boolean show_channel_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 80)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 30)
    public final Integer speak_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = BuildConfig.VERSION_CODE)
    public final List<Integer> tag_types;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", label = WireField.Label.REPEATED, tag = 42)
    public final List<Tag> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 116)
    public final String theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 44)
    public final Integer version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 33)
    public final Integer voice_mode;

    public static final class Builder extends Message.Builder<CInfo, Builder> {
        public String app_name;
        public String avatar;
        public String background_img;
        public String bulletin;
        public int carousel_type;
        public CCuteInfo ccute_info;
        public int channel_show_permit;
        public int channel_type;
        public int channel_voice_enter_mode;
        public String cid;
        public String city;
        public boolean close_recom;
        public List<Long> co_founders;
        public String country;
        public String cover_video;
        public int cover_video_audit;
        public long cover_video_ct;
        public String cover_video_img;
        public long cover_video_ut;
        public long created_time;
        public long creator;
        public int current_bg_themeid;
        public long disband_expire_second;
        public int enter_mode;
        public int first_type;
        public int guest_speak_limit;
        public boolean hidden_channel_nick;
        public boolean hide;
        public String high_active_title;
        public String indie_gameid;
        public CInterregion inter_region;
        public String intro;
        public boolean is_city;
        public boolean is_private;
        public long join_active_days;
        public long join_active_time;
        public boolean join_condition_or;
        public long join_mic_average_time;
        public int join_mode;
        public long join_pay_level;
        public String lang;
        public String last_pass_cover_video;
        public String last_pass_cover_video_img;
        public String light_effect;
        public String location;
        public String location_tude;
        public int lock_enter_mode;
        public String low_active_title;
        public int master_play_bgm;
        public String mid_active_title;
        public String name;
        public boolean not_auto_invite_micro;
        public long not_recommend_expire_second;
        public boolean not_show_in_public;
        public boolean offical;
        public long owner;
        public int party_bg;
        public long party_count_limit;
        public String password;
        public int pic_send_mod;
        public String pid;
        public int post_oper_role;
        public int post_sync_content;
        public int post_sync_role;
        public Tag post_sync_tag;
        public boolean relate;
        public RoleLimit role_limit;
        public String room_avatar;
        public int room_show_type;
        public int scene_type;
        public int second_type;
        public boolean show_channel_title;
        public String source;
        public int speak_mode;
        public List<Integer> tag_types;
        public List<Tag> tags;
        public String theme_id;
        public long update_time;
        public int version;
        public int voice_mode;

        public Builder() {
            this.tag_types = Internal.newMutableList();
            this.tags = Internal.newMutableList();
            this.co_founders = Internal.newMutableList();
        }

        public Builder app_name(String r1) {
            this.app_name = r1;
            return this;
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        public Builder background_img(String r1) {
            this.background_img = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public CInfo build() {
            return new CInfo(this, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder bulletin(String r1) {
            this.bulletin = r1;
            return this;
        }

        public Builder carousel_type(Integer r1) {
            this.carousel_type = r1.intValue();
            return this;
        }

        public Builder ccute_info(CCuteInfo r1) {
            this.ccute_info = r1;
            return this;
        }

        public Builder channel_show_permit(Integer r1) {
            this.channel_show_permit = r1.intValue();
            return this;
        }

        public Builder channel_type(Integer r1) {
            this.channel_type = r1.intValue();
            return this;
        }

        public Builder channel_voice_enter_mode(Integer r1) {
            this.channel_voice_enter_mode = r1.intValue();
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder close_recom(Boolean r1) {
            this.close_recom = r1.booleanValue();
            return this;
        }

        public Builder co_founders(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.co_founders = r1;
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder cover_video(String r1) {
            this.cover_video = r1;
            return this;
        }

        public Builder cover_video_audit(Integer r1) {
            this.cover_video_audit = r1.intValue();
            return this;
        }

        public Builder cover_video_ct(Long r3) {
            this.cover_video_ct = r3.longValue();
            return this;
        }

        public Builder cover_video_img(String r1) {
            this.cover_video_img = r1;
            return this;
        }

        public Builder cover_video_ut(Long r3) {
            this.cover_video_ut = r3.longValue();
            return this;
        }

        public Builder created_time(Long r3) {
            this.created_time = r3.longValue();
            return this;
        }

        public Builder creator(Long r3) {
            this.creator = r3.longValue();
            return this;
        }

        public Builder current_bg_themeid(Integer r1) {
            this.current_bg_themeid = r1.intValue();
            return this;
        }

        public Builder disband_expire_second(Long r3) {
            this.disband_expire_second = r3.longValue();
            return this;
        }

        public Builder enter_mode(Integer r1) {
            this.enter_mode = r1.intValue();
            return this;
        }

        public Builder first_type(Integer r1) {
            this.first_type = r1.intValue();
            return this;
        }

        public Builder guest_speak_limit(Integer r1) {
            this.guest_speak_limit = r1.intValue();
            return this;
        }

        public Builder hidden_channel_nick(Boolean r1) {
            this.hidden_channel_nick = r1.booleanValue();
            return this;
        }

        public Builder hide(Boolean r1) {
            this.hide = r1.booleanValue();
            return this;
        }

        public Builder high_active_title(String r1) {
            this.high_active_title = r1;
            return this;
        }

        public Builder indie_gameid(String r1) {
            this.indie_gameid = r1;
            return this;
        }

        public Builder inter_region(CInterregion r1) {
            this.inter_region = r1;
            return this;
        }

        public Builder intro(String r1) {
            this.intro = r1;
            return this;
        }

        public Builder is_city(Boolean r1) {
            this.is_city = r1.booleanValue();
            return this;
        }

        public Builder is_private(Boolean r1) {
            this.is_private = r1.booleanValue();
            return this;
        }

        public Builder join_active_days(Long r3) {
            this.join_active_days = r3.longValue();
            return this;
        }

        public Builder join_active_time(Long r3) {
            this.join_active_time = r3.longValue();
            return this;
        }

        public Builder join_condition_or(Boolean r1) {
            this.join_condition_or = r1.booleanValue();
            return this;
        }

        public Builder join_mic_average_time(Long r3) {
            this.join_mic_average_time = r3.longValue();
            return this;
        }

        public Builder join_mode(Integer r1) {
            this.join_mode = r1.intValue();
            return this;
        }

        public Builder join_pay_level(Long r3) {
            this.join_pay_level = r3.longValue();
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder last_pass_cover_video(String r1) {
            this.last_pass_cover_video = r1;
            return this;
        }

        public Builder last_pass_cover_video_img(String r1) {
            this.last_pass_cover_video_img = r1;
            return this;
        }

        public Builder light_effect(String r1) {
            this.light_effect = r1;
            return this;
        }

        public Builder location(String r1) {
            this.location = r1;
            return this;
        }

        public Builder location_tude(String r1) {
            this.location_tude = r1;
            return this;
        }

        public Builder lock_enter_mode(Integer r1) {
            this.lock_enter_mode = r1.intValue();
            return this;
        }

        public Builder low_active_title(String r1) {
            this.low_active_title = r1;
            return this;
        }

        public Builder master_play_bgm(Integer r1) {
            this.master_play_bgm = r1.intValue();
            return this;
        }

        public Builder mid_active_title(String r1) {
            this.mid_active_title = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder not_auto_invite_micro(Boolean r1) {
            this.not_auto_invite_micro = r1.booleanValue();
            return this;
        }

        public Builder not_recommend_expire_second(Long r3) {
            this.not_recommend_expire_second = r3.longValue();
            return this;
        }

        public Builder not_show_in_public(Boolean r1) {
            this.not_show_in_public = r1.booleanValue();
            return this;
        }

        public Builder offical(Boolean r1) {
            this.offical = r1.booleanValue();
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder party_bg(Integer r1) {
            this.party_bg = r1.intValue();
            return this;
        }

        public Builder party_count_limit(Long r3) {
            this.party_count_limit = r3.longValue();
            return this;
        }

        public Builder password(String r1) {
            this.password = r1;
            return this;
        }

        public Builder pic_send_mod(Integer r1) {
            this.pic_send_mod = r1.intValue();
            return this;
        }

        public Builder pid(String r1) {
            this.pid = r1;
            return this;
        }

        public Builder post_oper_role(Integer r1) {
            this.post_oper_role = r1.intValue();
            return this;
        }

        public Builder post_sync_content(Integer r1) {
            this.post_sync_content = r1.intValue();
            return this;
        }

        public Builder post_sync_role(Integer r1) {
            this.post_sync_role = r1.intValue();
            return this;
        }

        public Builder post_sync_tag(Tag r1) {
            this.post_sync_tag = r1;
            return this;
        }

        public Builder relate(Boolean r1) {
            this.relate = r1.booleanValue();
            return this;
        }

        public Builder role_limit(RoleLimit r1) {
            this.role_limit = r1;
            return this;
        }

        public Builder room_avatar(String r1) {
            this.room_avatar = r1;
            return this;
        }

        public Builder room_show_type(Integer r1) {
            this.room_show_type = r1.intValue();
            return this;
        }

        public Builder scene_type(Integer r1) {
            this.scene_type = r1.intValue();
            return this;
        }

        public Builder second_type(Integer r1) {
            this.second_type = r1.intValue();
            return this;
        }

        public Builder show_channel_title(Boolean r1) {
            this.show_channel_title = r1.booleanValue();
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder speak_mode(Integer r1) {
            this.speak_mode = r1.intValue();
            return this;
        }

        public Builder tag_types(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.tag_types = r1;
            return this;
        }

        public Builder tags(List<Tag> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }

        public Builder voice_mode(Integer r1) {
            this.voice_mode = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CInfo> r0 = ProtoAdapter.newMessageAdapter(CInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CREATOR = 0L;
        DEFAULT_OWNER = 0L;
        DEFAULT_CREATED_TIME = 0L;
        DEFAULT_CHANNEL_TYPE = 0;
        DEFAULT_UPDATE_TIME = 0L;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_IS_PRIVATE = r2;
        DEFAULT_OFFICAL = r2;
        DEFAULT_SPEAK_MODE = 0;
        DEFAULT_ENTER_MODE = 0;
        DEFAULT_JOIN_MODE = 0;
        DEFAULT_VOICE_MODE = 0;
        DEFAULT_CHANNEL_VOICE_ENTER_MODE = 0;
        DEFAULT_GUEST_SPEAK_LIMIT = 0;
        DEFAULT_CURRENT_BG_THEMEID = 0;
        DEFAULT_VERSION = 0;
        DEFAULT_DISBAND_EXPIRE_SECOND = 0L;
        DEFAULT_NOT_RECOMMEND_EXPIRE_SECOND = 0L;
        DEFAULT_IS_CITY = r2;
        DEFAULT_POST_SYNC_ROLE = 0;
        DEFAULT_POST_SYNC_CONTENT = 0;
        DEFAULT_POST_OPER_ROLE = 0;
        DEFAULT_LOCK_ENTER_MODE = 0;
        DEFAULT_PARTY_BG = 0;
        DEFAULT_CLOSE_RECOM = r2;
        DEFAULT_MASTER_PLAY_BGM = 0;
        DEFAULT_JOIN_PAY_LEVEL = 0L;
        DEFAULT_JOIN_ACTIVE_TIME = 0L;
        DEFAULT_HIDE = r2;
        DEFAULT_RELATE = r2;
        DEFAULT_CHANNEL_SHOW_PERMIT = 0;
        DEFAULT_FIRST_TYPE = 0;
        DEFAULT_SECOND_TYPE = 0;
        DEFAULT_ROOM_SHOW_TYPE = 0;
        DEFAULT_HIDDEN_CHANNEL_NICK = r2;
        DEFAULT_SHOW_CHANNEL_TITLE = r2;
        DEFAULT_NOT_AUTO_INVITE_MICRO = r2;
        DEFAULT_COVER_VIDEO_AUDIT = 0;
        DEFAULT_COVER_VIDEO_CT = 0L;
        DEFAULT_COVER_VIDEO_UT = 0L;
        DEFAULT_CAROUSEL_TYPE = 0;
        DEFAULT_PIC_SEND_MOD = 0;
        DEFAULT_PARTY_COUNT_LIMIT = 0L;
        DEFAULT_SCENE_TYPE = 0;
        DEFAULT_JOIN_ACTIVE_DAYS = 0L;
        DEFAULT_JOIN_MIC_AVERAGE_TIME = 0L;
        DEFAULT_JOIN_CONDITION_OR = r2;
        DEFAULT_NOT_SHOW_IN_PUBLIC = r2;
    }

    public CInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r3.cid;
        this.pid = r3.pid;
        this.creator = Long.valueOf(r3.creator);
        this.owner = Long.valueOf(r3.owner);
        this.name = r3.name;
        this.bulletin = r3.bulletin;
        this.lang = r3.lang;
        this.created_time = Long.valueOf(r3.created_time);
        this.ccute_info = r3.ccute_info;
        this.channel_type = Integer.valueOf(r3.channel_type);
        this.update_time = Long.valueOf(r3.update_time);
        this.app_name = r3.app_name;
        this.is_private = Boolean.valueOf(r3.is_private);
        this.offical = Boolean.valueOf(r3.offical);
        this.password = r3.password;
        this.speak_mode = Integer.valueOf(r3.speak_mode);
        this.enter_mode = Integer.valueOf(r3.enter_mode);
        this.join_mode = Integer.valueOf(r3.join_mode);
        this.voice_mode = Integer.valueOf(r3.voice_mode);
        this.channel_voice_enter_mode = Integer.valueOf(r3.channel_voice_enter_mode);
        this.guest_speak_limit = Integer.valueOf(r3.guest_speak_limit);
        this.tag_types = Internal.immutableCopyOf("tag_types", r3.tag_types);
        this.current_bg_themeid = Integer.valueOf(r3.current_bg_themeid);
        this.tags = Internal.immutableCopyOf("tags", r3.tags);
        this.avatar = r3.avatar;
        this.version = Integer.valueOf(r3.version);
        this.disband_expire_second = Long.valueOf(r3.disband_expire_second);
        this.not_recommend_expire_second = Long.valueOf(r3.not_recommend_expire_second);
        this.is_city = Boolean.valueOf(r3.is_city);
        this.location_tude = r3.location_tude;
        this.country = r3.country;
        this.city = r3.city;
        this.location = r3.location;
        this.post_sync_role = Integer.valueOf(r3.post_sync_role);
        this.post_sync_content = Integer.valueOf(r3.post_sync_content);
        this.post_sync_tag = r3.post_sync_tag;
        this.post_oper_role = Integer.valueOf(r3.post_oper_role);
        this.lock_enter_mode = Integer.valueOf(r3.lock_enter_mode);
        this.party_bg = Integer.valueOf(r3.party_bg);
        this.source = r3.source;
        this.inter_region = r3.inter_region;
        this.close_recom = Boolean.valueOf(r3.close_recom);
        this.master_play_bgm = Integer.valueOf(r3.master_play_bgm);
        this.join_pay_level = Long.valueOf(r3.join_pay_level);
        this.join_active_time = Long.valueOf(r3.join_active_time);
        this.role_limit = r3.role_limit;
        this.hide = Boolean.valueOf(r3.hide);
        this.relate = Boolean.valueOf(r3.relate);
        this.channel_show_permit = Integer.valueOf(r3.channel_show_permit);
        this.first_type = Integer.valueOf(r3.first_type);
        this.second_type = Integer.valueOf(r3.second_type);
        this.room_show_type = Integer.valueOf(r3.room_show_type);
        this.room_avatar = r3.room_avatar;
        this.light_effect = r3.light_effect;
        this.indie_gameid = r3.indie_gameid;
        this.hidden_channel_nick = Boolean.valueOf(r3.hidden_channel_nick);
        this.show_channel_title = Boolean.valueOf(r3.show_channel_title);
        this.high_active_title = r3.high_active_title;
        this.mid_active_title = r3.mid_active_title;
        this.low_active_title = r3.low_active_title;
        this.background_img = r3.background_img;
        this.theme_id = r3.theme_id;
        this.not_auto_invite_micro = Boolean.valueOf(r3.not_auto_invite_micro);
        this.cover_video = r3.cover_video;
        this.cover_video_img = r3.cover_video_img;
        this.cover_video_audit = Integer.valueOf(r3.cover_video_audit);
        this.cover_video_ct = Long.valueOf(r3.cover_video_ct);
        this.cover_video_ut = Long.valueOf(r3.cover_video_ut);
        this.last_pass_cover_video = r3.last_pass_cover_video;
        this.last_pass_cover_video_img = r3.last_pass_cover_video_img;
        this.carousel_type = Integer.valueOf(r3.carousel_type);
        this.pic_send_mod = Integer.valueOf(r3.pic_send_mod);
        this.party_count_limit = Long.valueOf(r3.party_count_limit);
        this.intro = r3.intro;
        this.scene_type = Integer.valueOf(r3.scene_type);
        this.join_active_days = Long.valueOf(r3.join_active_days);
        this.join_mic_average_time = Long.valueOf(r3.join_mic_average_time);
        this.join_condition_or = Boolean.valueOf(r3.join_condition_or);
        this.co_founders = Internal.immutableCopyOf("co_founders", r3.co_founders);
        this.not_show_in_public = Boolean.valueOf(r3.not_show_in_public);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CInfo) == true) goto L8;
        return false;
    L8:
        CInfo r6 = (CInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L171:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L171;
        if (Internal.equals(this.pid, r6.pid) == false) goto L171;
        if (Internal.equals(this.creator, r6.creator) == false) goto L171;
        if (Internal.equals(this.owner, r6.owner) == false) goto L171;
        if (Internal.equals(this.name, r6.name) == false) goto L171;
        if (Internal.equals(this.bulletin, r6.bulletin) == false) goto L171;
        if (Internal.equals(this.lang, r6.lang) == false) goto L171;
        if (Internal.equals(this.created_time, r6.created_time) == false) goto L171;
        if (Internal.equals(this.ccute_info, r6.ccute_info) == false) goto L171;
        if (Internal.equals(this.channel_type, r6.channel_type) == false) goto L171;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L171;
        if (Internal.equals(this.app_name, r6.app_name) == false) goto L171;
        if (Internal.equals(this.is_private, r6.is_private) == false) goto L171;
        if (Internal.equals(this.offical, r6.offical) == false) goto L171;
        if (Internal.equals(this.password, r6.password) == false) goto L171;
        if (Internal.equals(this.speak_mode, r6.speak_mode) == false) goto L171;
        if (Internal.equals(this.enter_mode, r6.enter_mode) == false) goto L171;
        if (Internal.equals(this.join_mode, r6.join_mode) == false) goto L171;
        if (Internal.equals(this.voice_mode, r6.voice_mode) == false) goto L171;
        if (Internal.equals(this.channel_voice_enter_mode, r6.channel_voice_enter_mode) == false) goto L171;
        if (Internal.equals(this.guest_speak_limit, r6.guest_speak_limit) == false) goto L171;
        if (this.tag_types.equals(r6.tag_types) == false) goto L171;
        if (Internal.equals(this.current_bg_themeid, r6.current_bg_themeid) == false) goto L171;
        if (this.tags.equals(r6.tags) == false) goto L171;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L171;
        if (Internal.equals(this.version, r6.version) == false) goto L171;
        if (Internal.equals(this.disband_expire_second, r6.disband_expire_second) == false) goto L171;
        if (Internal.equals(this.not_recommend_expire_second, r6.not_recommend_expire_second) == false) goto L171;
        if (Internal.equals(this.is_city, r6.is_city) == false) goto L171;
        if (Internal.equals(this.location_tude, r6.location_tude) == false) goto L171;
        if (Internal.equals(this.country, r6.country) == false) goto L171;
        if (Internal.equals(this.city, r6.city) == false) goto L171;
        if (Internal.equals(this.location, r6.location) == false) goto L171;
        if (Internal.equals(this.post_sync_role, r6.post_sync_role) == false) goto L171;
        if (Internal.equals(this.post_sync_content, r6.post_sync_content) == false) goto L171;
        if (Internal.equals(this.post_sync_tag, r6.post_sync_tag) == false) goto L171;
        if (Internal.equals(this.post_oper_role, r6.post_oper_role) == false) goto L171;
        if (Internal.equals(this.lock_enter_mode, r6.lock_enter_mode) == false) goto L171;
        if (Internal.equals(this.party_bg, r6.party_bg) == false) goto L171;
        if (Internal.equals(this.source, r6.source) == false) goto L171;
        if (Internal.equals(this.inter_region, r6.inter_region) == false) goto L171;
        if (Internal.equals(this.close_recom, r6.close_recom) == false) goto L171;
        if (Internal.equals(this.master_play_bgm, r6.master_play_bgm) == false) goto L171;
        if (Internal.equals(this.join_pay_level, r6.join_pay_level) == false) goto L171;
        if (Internal.equals(this.join_active_time, r6.join_active_time) == false) goto L171;
        if (Internal.equals(this.role_limit, r6.role_limit) == false) goto L171;
        if (Internal.equals(this.hide, r6.hide) == false) goto L171;
        if (Internal.equals(this.relate, r6.relate) == false) goto L171;
        if (Internal.equals(this.channel_show_permit, r6.channel_show_permit) == false) goto L171;
        if (Internal.equals(this.first_type, r6.first_type) == false) goto L171;
        if (Internal.equals(this.second_type, r6.second_type) == false) goto L171;
        if (Internal.equals(this.room_show_type, r6.room_show_type) == false) goto L171;
        if (Internal.equals(this.room_avatar, r6.room_avatar) == false) goto L171;
        if (Internal.equals(this.light_effect, r6.light_effect) == false) goto L171;
        if (Internal.equals(this.indie_gameid, r6.indie_gameid) == false) goto L171;
        if (Internal.equals(this.hidden_channel_nick, r6.hidden_channel_nick) == false) goto L171;
        if (Internal.equals(this.show_channel_title, r6.show_channel_title) == false) goto L171;
        if (Internal.equals(this.high_active_title, r6.high_active_title) == false) goto L171;
        if (Internal.equals(this.mid_active_title, r6.mid_active_title) == false) goto L171;
        if (Internal.equals(this.low_active_title, r6.low_active_title) == false) goto L171;
        if (Internal.equals(this.background_img, r6.background_img) == false) goto L171;
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L171;
        if (Internal.equals(this.not_auto_invite_micro, r6.not_auto_invite_micro) == false) goto L171;
        if (Internal.equals(this.cover_video, r6.cover_video) == false) goto L171;
        if (Internal.equals(this.cover_video_img, r6.cover_video_img) == false) goto L171;
        if (Internal.equals(this.cover_video_audit, r6.cover_video_audit) == false) goto L171;
        if (Internal.equals(this.cover_video_ct, r6.cover_video_ct) == false) goto L171;
        if (Internal.equals(this.cover_video_ut, r6.cover_video_ut) == false) goto L171;
        if (Internal.equals(this.last_pass_cover_video, r6.last_pass_cover_video) == false) goto L171;
        if (Internal.equals(this.last_pass_cover_video_img, r6.last_pass_cover_video_img) == false) goto L171;
        if (Internal.equals(this.carousel_type, r6.carousel_type) == false) goto L171;
        if (Internal.equals(this.pic_send_mod, r6.pic_send_mod) == false) goto L171;
        if (Internal.equals(this.party_count_limit, r6.party_count_limit) == false) goto L171;
        if (Internal.equals(this.intro, r6.intro) == false) goto L171;
        if (Internal.equals(this.scene_type, r6.scene_type) == false) goto L171;
        if (Internal.equals(this.join_active_days, r6.join_active_days) == false) goto L171;
        if (Internal.equals(this.join_mic_average_time, r6.join_mic_average_time) == false) goto L171;
        if (Internal.equals(this.join_condition_or, r6.join_condition_or) == false) goto L171;
        if (this.co_founders.equals(r6.co_founders) == false) goto L171;
        if (Internal.equals(this.not_show_in_public, r6.not_show_in_public) == false) goto L171;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L313;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.pid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.creator;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.owner;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.bulletin;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.lang;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.created_time;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        CCuteInfo r27 = this.ccute_info;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.channel_type;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.update_time;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.app_name;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.is_private;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Boolean r42 = this.offical;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.password;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Integer r48 = this.speak_mode;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Integer r51 = this.enter_mode;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Integer r54 = this.join_mode;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Integer r57 = this.voice_mode;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        Integer r60 = this.channel_voice_enter_mode;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Integer r63 = this.guest_speak_limit;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (((r62 + r64) * 37) + this.tag_types.hashCode()) * 37;
        Integer r66 = this.current_bg_themeid;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (((r65 + r67) * 37) + this.tags.hashCode()) * 37;
        String r69 = this.avatar;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        Integer r72 = this.version;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        Long r75 = this.disband_expire_second;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        Long r78 = this.not_recommend_expire_second;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        Boolean r81 = this.is_city;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        String r84 = this.location_tude;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        String r87 = this.country;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (r86 + r88) * 37;
        String r90 = this.city;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (r89 + r91) * 37;
        String r93 = this.location;
        if (r93 == null) goto L127;
        int r94 = r93.hashCode();
    L128:
        int r95 = (r92 + r94) * 37;
        Integer r96 = this.post_sync_role;
        if (r96 == null) goto L131;
        int r97 = r96.hashCode();
    L132:
        int r98 = (r95 + r97) * 37;
        Integer r99 = this.post_sync_content;
        if (r99 == null) goto L135;
        int r100 = r99.hashCode();
    L136:
        int r101 = (r98 + r100) * 37;
        Tag r102 = this.post_sync_tag;
        if (r102 == null) goto L139;
        int r103 = r102.hashCode();
    L140:
        int r104 = (r101 + r103) * 37;
        Integer r105 = this.post_oper_role;
        if (r105 == null) goto L143;
        int r106 = r105.hashCode();
    L144:
        int r107 = (r104 + r106) * 37;
        Integer r108 = this.lock_enter_mode;
        if (r108 == null) goto L147;
        int r109 = r108.hashCode();
    L148:
        int r110 = (r107 + r109) * 37;
        Integer r111 = this.party_bg;
        if (r111 == null) goto L151;
        int r112 = r111.hashCode();
    L152:
        int r113 = (r110 + r112) * 37;
        String r114 = this.source;
        if (r114 == null) goto L155;
        int r115 = r114.hashCode();
    L156:
        int r116 = (r113 + r115) * 37;
        CInterregion r117 = this.inter_region;
        if (r117 == null) goto L159;
        int r118 = r117.hashCode();
    L160:
        int r119 = (r116 + r118) * 37;
        Boolean r120 = this.close_recom;
        if (r120 == null) goto L163;
        int r121 = r120.hashCode();
    L164:
        int r122 = (r119 + r121) * 37;
        Integer r123 = this.master_play_bgm;
        if (r123 == null) goto L167;
        int r124 = r123.hashCode();
    L168:
        int r125 = (r122 + r124) * 37;
        Long r126 = this.join_pay_level;
        if (r126 == null) goto L171;
        int r127 = r126.hashCode();
    L172:
        int r128 = (r125 + r127) * 37;
        Long r129 = this.join_active_time;
        if (r129 == null) goto L175;
        int r130 = r129.hashCode();
    L176:
        int r131 = (r128 + r130) * 37;
        RoleLimit r132 = this.role_limit;
        if (r132 == null) goto L179;
        int r133 = r132.hashCode();
    L180:
        int r134 = (r131 + r133) * 37;
        Boolean r135 = this.hide;
        if (r135 == null) goto L183;
        int r136 = r135.hashCode();
    L184:
        int r137 = (r134 + r136) * 37;
        Boolean r138 = this.relate;
        if (r138 == null) goto L187;
        int r139 = r138.hashCode();
    L188:
        int r140 = (r137 + r139) * 37;
        Integer r141 = this.channel_show_permit;
        if (r141 == null) goto L191;
        int r142 = r141.hashCode();
    L192:
        int r143 = (r140 + r142) * 37;
        Integer r144 = this.first_type;
        if (r144 == null) goto L195;
        int r145 = r144.hashCode();
    L196:
        int r146 = (r143 + r145) * 37;
        Integer r147 = this.second_type;
        if (r147 == null) goto L199;
        int r148 = r147.hashCode();
    L200:
        int r149 = (r146 + r148) * 37;
        Integer r150 = this.room_show_type;
        if (r150 == null) goto L203;
        int r151 = r150.hashCode();
    L204:
        int r152 = (r149 + r151) * 37;
        String r153 = this.room_avatar;
        if (r153 == null) goto L207;
        int r154 = r153.hashCode();
    L208:
        int r155 = (r152 + r154) * 37;
        String r156 = this.light_effect;
        if (r156 == null) goto L211;
        int r157 = r156.hashCode();
    L212:
        int r158 = (r155 + r157) * 37;
        String r159 = this.indie_gameid;
        if (r159 == null) goto L215;
        int r160 = r159.hashCode();
    L216:
        int r161 = (r158 + r160) * 37;
        Boolean r162 = this.hidden_channel_nick;
        if (r162 == null) goto L219;
        int r163 = r162.hashCode();
    L220:
        int r164 = (r161 + r163) * 37;
        Boolean r165 = this.show_channel_title;
        if (r165 == null) goto L223;
        int r166 = r165.hashCode();
    L224:
        int r167 = (r164 + r166) * 37;
        String r168 = this.high_active_title;
        if (r168 == null) goto L227;
        int r169 = r168.hashCode();
    L228:
        int r170 = (r167 + r169) * 37;
        String r171 = this.mid_active_title;
        if (r171 == null) goto L231;
        int r172 = r171.hashCode();
    L232:
        int r173 = (r170 + r172) * 37;
        String r174 = this.low_active_title;
        if (r174 == null) goto L235;
        int r175 = r174.hashCode();
    L236:
        int r176 = (r173 + r175) * 37;
        String r177 = this.background_img;
        if (r177 == null) goto L239;
        int r178 = r177.hashCode();
    L240:
        int r179 = (r176 + r178) * 37;
        String r180 = this.theme_id;
        if (r180 == null) goto L243;
        int r181 = r180.hashCode();
    L244:
        int r182 = (r179 + r181) * 37;
        Boolean r183 = this.not_auto_invite_micro;
        if (r183 == null) goto L247;
        int r184 = r183.hashCode();
    L248:
        int r185 = (r182 + r184) * 37;
        String r186 = this.cover_video;
        if (r186 == null) goto L251;
        int r187 = r186.hashCode();
    L252:
        int r188 = (r185 + r187) * 37;
        String r189 = this.cover_video_img;
        if (r189 == null) goto L255;
        int r190 = r189.hashCode();
    L256:
        int r191 = (r188 + r190) * 37;
        Integer r192 = this.cover_video_audit;
        if (r192 == null) goto L259;
        int r193 = r192.hashCode();
    L260:
        int r194 = (r191 + r193) * 37;
        Long r195 = this.cover_video_ct;
        if (r195 == null) goto L263;
        int r196 = r195.hashCode();
    L264:
        int r197 = (r194 + r196) * 37;
        Long r198 = this.cover_video_ut;
        if (r198 == null) goto L267;
        int r199 = r198.hashCode();
    L268:
        int r200 = (r197 + r199) * 37;
        String r201 = this.last_pass_cover_video;
        if (r201 == null) goto L271;
        int r202 = r201.hashCode();
    L272:
        int r203 = (r200 + r202) * 37;
        String r204 = this.last_pass_cover_video_img;
        if (r204 == null) goto L275;
        int r205 = r204.hashCode();
    L276:
        int r206 = (r203 + r205) * 37;
        Integer r207 = this.carousel_type;
        if (r207 == null) goto L279;
        int r208 = r207.hashCode();
    L280:
        int r209 = (r206 + r208) * 37;
        Integer r210 = this.pic_send_mod;
        if (r210 == null) goto L283;
        int r211 = r210.hashCode();
    L284:
        int r212 = (r209 + r211) * 37;
        Long r213 = this.party_count_limit;
        if (r213 == null) goto L287;
        int r214 = r213.hashCode();
    L288:
        int r215 = (r212 + r214) * 37;
        String r216 = this.intro;
        if (r216 == null) goto L291;
        int r217 = r216.hashCode();
    L292:
        int r218 = (r215 + r217) * 37;
        Integer r219 = this.scene_type;
        if (r219 == null) goto L295;
        int r220 = r219.hashCode();
    L296:
        int r221 = (r218 + r220) * 37;
        Long r222 = this.join_active_days;
        if (r222 == null) goto L299;
        int r223 = r222.hashCode();
    L300:
        int r224 = (r221 + r223) * 37;
        Long r225 = this.join_mic_average_time;
        if (r225 == null) goto L303;
        int r226 = r225.hashCode();
    L304:
        int r227 = (r224 + r226) * 37;
        Boolean r228 = this.join_condition_or;
        if (r228 == null) goto L307;
        int r229 = r228.hashCode();
    L308:
        int r230 = (((r227 + r229) * 37) + this.co_founders.hashCode()) * 37;
        Boolean r231 = this.not_show_in_public;
        if (r231 == null) goto L311;
        r3 = r231.hashCode();
    L311:
        int r232 = r230 + r3;
        this.hashCode = r232;
        return r232;
    L307:
        r229 = 0;
        goto L308
    L303:
        r226 = 0;
        goto L304
    L299:
        r223 = 0;
        goto L300
    L295:
        r220 = 0;
        goto L296
    L291:
        r217 = 0;
        goto L292
    L287:
        r214 = 0;
        goto L288
    L283:
        r211 = 0;
        goto L284
    L279:
        r208 = 0;
        goto L280
    L275:
        r205 = 0;
        goto L276
    L271:
        r202 = 0;
        goto L272
    L267:
        r199 = 0;
        goto L268
    L263:
        r196 = 0;
        goto L264
    L259:
        r193 = 0;
        goto L260
    L255:
        r190 = 0;
        goto L256
    L251:
        r187 = 0;
        goto L252
    L247:
        r184 = 0;
        goto L248
    L243:
        r181 = 0;
        goto L244
    L239:
        r178 = 0;
        goto L240
    L235:
        r175 = 0;
        goto L236
    L231:
        r172 = 0;
        goto L232
    L227:
        r169 = 0;
        goto L228
    L223:
        r166 = 0;
        goto L224
    L219:
        r163 = 0;
        goto L220
    L215:
        r160 = 0;
        goto L216
    L211:
        r157 = 0;
        goto L212
    L207:
        r154 = 0;
        goto L208
    L203:
        r151 = 0;
        goto L204
    L199:
        r148 = 0;
        goto L200
    L195:
        r145 = 0;
        goto L196
    L191:
        r142 = 0;
        goto L192
    L187:
        r139 = 0;
        goto L188
    L183:
        r136 = 0;
        goto L184
    L179:
        r133 = 0;
        goto L180
    L175:
        r130 = 0;
        goto L176
    L171:
        r127 = 0;
        goto L172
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
    L313:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.pid = this.pid;
        r0.creator = this.creator.longValue();
        r0.owner = this.owner.longValue();
        r0.name = this.name;
        r0.bulletin = this.bulletin;
        r0.lang = this.lang;
        r0.created_time = this.created_time.longValue();
        r0.ccute_info = this.ccute_info;
        r0.channel_type = this.channel_type.intValue();
        r0.update_time = this.update_time.longValue();
        r0.app_name = this.app_name;
        r0.is_private = this.is_private.booleanValue();
        r0.offical = this.offical.booleanValue();
        r0.password = this.password;
        r0.speak_mode = this.speak_mode.intValue();
        r0.enter_mode = this.enter_mode.intValue();
        r0.join_mode = this.join_mode.intValue();
        r0.voice_mode = this.voice_mode.intValue();
        r0.channel_voice_enter_mode = this.channel_voice_enter_mode.intValue();
        r0.guest_speak_limit = this.guest_speak_limit.intValue();
        r0.tag_types = Internal.copyOf(this.tag_types);
        r0.current_bg_themeid = this.current_bg_themeid.intValue();
        r0.tags = Internal.copyOf(this.tags);
        r0.avatar = this.avatar;
        r0.version = this.version.intValue();
        r0.disband_expire_second = this.disband_expire_second.longValue();
        r0.not_recommend_expire_second = this.not_recommend_expire_second.longValue();
        r0.is_city = this.is_city.booleanValue();
        r0.location_tude = this.location_tude;
        r0.country = this.country;
        r0.city = this.city;
        r0.location = this.location;
        r0.post_sync_role = this.post_sync_role.intValue();
        r0.post_sync_content = this.post_sync_content.intValue();
        r0.post_sync_tag = this.post_sync_tag;
        r0.post_oper_role = this.post_oper_role.intValue();
        r0.lock_enter_mode = this.lock_enter_mode.intValue();
        r0.party_bg = this.party_bg.intValue();
        r0.source = this.source;
        r0.inter_region = this.inter_region;
        r0.close_recom = this.close_recom.booleanValue();
        r0.master_play_bgm = this.master_play_bgm.intValue();
        r0.join_pay_level = this.join_pay_level.longValue();
        r0.join_active_time = this.join_active_time.longValue();
        r0.role_limit = this.role_limit;
        r0.hide = this.hide.booleanValue();
        r0.relate = this.relate.booleanValue();
        r0.channel_show_permit = this.channel_show_permit.intValue();
        r0.first_type = this.first_type.intValue();
        r0.second_type = this.second_type.intValue();
        r0.room_show_type = this.room_show_type.intValue();
        r0.room_avatar = this.room_avatar;
        r0.light_effect = this.light_effect;
        r0.indie_gameid = this.indie_gameid;
        r0.hidden_channel_nick = this.hidden_channel_nick.booleanValue();
        r0.show_channel_title = this.show_channel_title.booleanValue();
        r0.high_active_title = this.high_active_title;
        r0.mid_active_title = this.mid_active_title;
        r0.low_active_title = this.low_active_title;
        r0.background_img = this.background_img;
        r0.theme_id = this.theme_id;
        r0.not_auto_invite_micro = this.not_auto_invite_micro.booleanValue();
        r0.cover_video = this.cover_video;
        r0.cover_video_img = this.cover_video_img;
        r0.cover_video_audit = this.cover_video_audit.intValue();
        r0.cover_video_ct = this.cover_video_ct.longValue();
        r0.cover_video_ut = this.cover_video_ut.longValue();
        r0.last_pass_cover_video = this.last_pass_cover_video;
        r0.last_pass_cover_video_img = this.last_pass_cover_video_img;
        r0.carousel_type = this.carousel_type.intValue();
        r0.pic_send_mod = this.pic_send_mod.intValue();
        r0.party_count_limit = this.party_count_limit.longValue();
        r0.intro = this.intro;
        r0.scene_type = this.scene_type.intValue();
        r0.join_active_days = this.join_active_days.longValue();
        r0.join_mic_average_time = this.join_mic_average_time.longValue();
        r0.join_condition_or = this.join_condition_or.booleanValue();
        r0.co_founders = Internal.copyOf(this.co_founders);
        r0.not_show_in_public = this.not_show_in_public.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
