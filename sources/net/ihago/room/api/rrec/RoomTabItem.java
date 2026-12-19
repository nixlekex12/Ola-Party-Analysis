package net.ihago.room.api.rrec;

import android.os.Parcelable;
import biz.CInfo;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomTabItem extends AndroidMessage<RoomTabItem, Builder> {
    public static final ProtoAdapter<RoomTabItem> ADAPTER = null;
    public static final Parcelable.Creator<RoomTabItem> CREATOR = null;
    public static final Long DEFAULT_ALL_GAME_SEAT_NUM = null;
    public static final Long DEFAULT_ALL_PLAYER_NUM = null;
    public static final Long DEFAULT_ALL_SEAT_NUM = null;
    public static final String DEFAULT_ANCHOR_AVATAR = "";
    public static final String DEFAULT_AVATAR3D = "";
    public static final String DEFAULT_BACKUP_COVER = "";
    public static final Boolean DEFAULT_BIG_STYLE = null;
    public static final String DEFAULT_BIRTHDAY = "";
    public static final Integer DEFAULT_BIZ_STRATEGY_TYPE = null;
    public static final Integer DEFAULT_CARD_LABEL_ICON = null;
    public static final String DEFAULT_CARD_LABEL_MSG = "";
    public static final Integer DEFAULT_CAROUSEL_COVER_STYLE = null;
    public static final String DEFAULT_CAROUSEL_ICON_URL = "";
    public static final Integer DEFAULT_CAT_ID = null;
    public static final String DEFAULT_CITY = "";
    public static final String DEFAULT_CITY_ICON = "";
    public static final Long DEFAULT_CLOSED_SEAT_NUM = null;
    public static final Long DEFAULT_CMEMBER_JOINED = null;
    public static final Long DEFAULT_CMEMBER_TOTAL = null;
    public static final Long DEFAULT_CONTENT_TAG_ID = null;
    public static final String DEFAULT_CONTENT_TAG_NAME = "";
    public static final String DEFAULT_COUNTRY_CODE = "";
    public static final String DEFAULT_COVER = "";
    public static final String DEFAULT_COVER_VIDEO = "";
    public static final String DEFAULT_CURRENT_BG_URL = "";
    public static final Integer DEFAULT_DEEP_LINK_LABEL = null;
    public static final Long DEFAULT_DIST = null;
    public static final Long DEFAULT_DURATION = null;
    public static final String DEFAULT_ENTRANCE_ICON_MSG = "";
    public static final String DEFAULT_ENTRANCE_ICON_URL = "";
    public static final EventTracking DEFAULT_EVENT_TRACKING_ID = null;
    public static final Integer DEFAULT_FREE_SEAT_NUM = null;
    public static final String DEFAULT_FRIEND_MSG = "";
    public static final String DEFAULT_GAMEID = "";
    public static final String DEFAULT_GAME_CHANNEL_BACKGROUND_PIC = "";
    public static final Integer DEFAULT_GAME_CONVENE_STATUS = null;
    public static final String DEFAULT_GAME_ITEM_BACKGROUND_PIC = "";
    public static final String DEFAULT_GAME_ITEM_HEAD_PIC = "";
    public static final Integer DEFAULT_GAME_STATUS = null;
    public static final String DEFAULT_ID = "";
    public static final Boolean DEFAULT_IS_CITY = null;
    public static final Boolean DEFAULT_IS_FIXED_CHANNEL = null;
    public static final Boolean DEFAULT_IS_FOLLOWED = null;
    public static final Boolean DEFAULT_IS_JOINED = null;
    public static final Boolean DEFAULT_IS_RAND_RP = null;
    public static final Boolean DEFAULT_IS_SAME_STATE = null;
    public static final Boolean DEFAULT_IS_SUPERIOR_CAROUSEL_ANCHOR = null;
    public static final Integer DEFAULT_JOIN_MIC_STATUS = null;
    public static final Integer DEFAULT_KTV_AV_MODE = null;
    public static final RLabel DEFAULT_LABEL = null;
    public static final String DEFAULT_LANG = "";
    public static final String DEFAULT_LOCATION_PROVINCE = "";
    public static final String DEFAULT_LOCATION_TUDE = "";
    public static final Long DEFAULT_LOCKED_SEAT_NUM = null;
    public static final Boolean DEFAULT_MIC_CONNECTED = null;
    public static final String DEFAULT_MIC_CONNECTED_AVATAR = "";
    public static final Long DEFAULT_MIC_CONNECTED_UID = null;
    public static final String DEFAULT_MIDDLEWARE_INFO = "";
    public static final Long DEFAULT_MODE = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_NEW_LABEL = null;
    public static final String DEFAULT_NICK_NAME = "";
    public static final Long DEFAULT_ON_GAME_SEAT_NUM = null;
    public static final Long DEFAULT_ON_SEAT_NUM = null;
    public static final Long DEFAULT_OWNER = null;
    public static final String DEFAULT_OWNER_COUNTRY = "";
    public static final Boolean DEFAULT_OWNER_IN_ROOM = null;
    public static final Boolean DEFAULT_PAID_MODE = null;
    public static final Boolean DEFAULT_PKING = null;
    public static final Long DEFAULT_PLAYER_NUM = null;
    public static final Integer DEFAULT_PLUGIN_LABEL_ICON = null;
    public static final String DEFAULT_PLUGIN_LABEL_MSG = "";
    public static final Integer DEFAULT_PLUGIN_TYPE = null;
    public static final Integer DEFAULT_POSITION = null;
    public static final Integer DEFAULT_RADIO_RTC = null;
    public static final Long DEFAULT_RECOM_TAG_ID = null;
    public static final String DEFAULT_REGION = "";
    public static final Integer DEFAULT_ROOM_STYLE = null;
    public static final Long DEFAULT_SEX = null;
    public static final Boolean DEFAULT_SHARING_GANGUP_SCREEN = null;
    public static final Long DEFAULT_SHOW_PLAYER_NUM = null;
    public static final String DEFAULT_SONG = "";
    public static final String DEFAULT_SVGA_BG_URL = "";
    public static final String DEFAULT_TEXT = "";
    public static final Integer DEFAULT_TEXT_LABEL = null;
    public static final String DEFAULT_URL = "";
    public static final Long DEFAULT_V5_LABEL_ID = null;
    public static final String DEFAULT_VCID = "";
    public static final Integer DEFAULT_VERSION = null;
    public static final Boolean DEFAULT_VIDEO = null;
    public static final String DEFAULT_VIDEO_COVER = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _event_tracking_id_value;
    private int _label_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 83)
    public final Long all_game_seat_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = TJ.FLAG_FORCESSE2)
    public final Long all_player_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 79)
    public final Long all_seat_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 69)
    public final String anchor_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 18)
    public final List<String> avartars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 404)
    public final String avatar3d;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 81)
    public final List<String> avatar_on_game_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 403)
    public final String backup_cover;

    @WireField(adapter = "net.ihago.room.api.rrec.BBSTag#ADAPTER", label = WireField.Label.REPEATED, tag = 36)
    public final List<BBSTag> bbs_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)
    public final Boolean big_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 49)
    public final String birthday;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 73)
    public final Integer biz_strategy_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 61)
    public final List<String> boys_avatar_on_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 35)
    public final Integer card_label_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 33)
    public final String card_label_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 180)
    public final Integer carousel_cover_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 135)
    public final String carousel_icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 86)
    public final Integer cat_id;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 101)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String city_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 88)
    public final Long closed_seat_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 63)
    public final List<String> cmember_avatars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 59)
    public final Long cmember_joined;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 58)
    public final Long cmember_total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 46)
    public final Long content_tag_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 47)
    public final String content_tag_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 45)
    public final String country_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 34)
    public final List<String> cover_avatars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 75)
    public final String cover_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 190)
    public final String current_bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 103)
    public final Integer deep_link_label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long dist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 191)
    public final Long duration;

    @WireField(adapter = "net.ihago.room.api.rrec.EnterInfo#ADAPTER", tag = 48)
    public final EnterInfo enter_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 52)
    public final String entrance_icon_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 51)
    public final String entrance_icon_url;

    @WireField(adapter = "net.ihago.room.api.rrec.EventTracking#ADAPTER", tag = CrashConfig.DEFAULT_MAX_NO_OF_LINES)
    public final EventTracking event_tracking_id;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItemExtra#ADAPTER", tag = 210)
    public final RoomTabItemExtra extra;

    @WireField(adapter = "net.ihago.room.api.rrec.FamilyUserInfo#ADAPTER", tag = LocationRequest.PRIORITY_LOW_POWER)
    public final FamilyUserInfo family_user;

    @WireField(adapter = "net.ihago.room.api.rrec.FollowUser#ADAPTER", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final FollowUser follow_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 41)
    public final Integer free_seat_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String friend_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 76)
    public final String game_channel_background_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 77)
    public final Integer game_convene_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 68)
    public final String game_item_background_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 67)
    public final String game_item_head_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 405)
    public final List<Integer> game_play_plugins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = BuildConfig.VERSION_CODE)
    public final Integer game_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String gameid;

    @WireField(adapter = "net.ihago.room.api.rrec.GangupRoomInfo#ADAPTER", tag = 140)
    public final GangupRoomInfo gangup_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 62)
    public final List<String> girls_avatar_on_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 43)
    public final Boolean is_city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 64)
    public final Boolean is_fixed_channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean is_followed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final Boolean is_joined;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean is_rand_rp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 90)
    public final Boolean is_same_state;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 181)
    public final Boolean is_superior_carousel_anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = ModuleDescriptor.MODULE_VERSION)
    public final Integer join_mic_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 120)
    public final Integer ktv_av_mode;

    @WireField(adapter = "net.ihago.room.api.rrec.RLabel#ADAPTER", tag = 9)
    public final RLabel label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 150)
    public final String location_province;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 39)
    public final String location_tude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 89)
    public final Long locked_seat_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 78)
    public final List<String> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 54)
    public final Boolean mic_connected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 56)
    public final String mic_connected_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 55)
    public final Long mic_connected_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 66)
    public final String middleware_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 80)
    public final List<String> msg_avatars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 30)
    public final Integer new_label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String nick_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 82)
    public final Long on_game_seat_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 65)
    public final Long on_seat_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.HMS_IS_SPOOF)
    public final String owner_country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 60)
    public final Boolean owner_in_room;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 85)
    public final Boolean paid_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 74)
    public final Boolean pking;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long player_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 38)
    public final Integer plugin_label_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 37)
    public final String plugin_label_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer plugin_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final Integer position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 87)
    public final Integer radio_rtc;

    @WireField(adapter = "net.ihago.room.api.rrec.V5RecReason#ADAPTER", tag = 400)
    public final V5RecReason rec_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 53)
    public final Long recom_tag_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 44)
    public final String region;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 130)
    public final Integer room_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 50)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 300)
    public final Boolean sharing_gangup_screen;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 71)
    public final Long show_player_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String song;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 402)
    public final String svga_bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 17)
    public final List<Integer> tag_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 57)
    public final Integer text_label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 84)
    public final List<Long> uid_on_game_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    @WireField(adapter = "net.ihago.room.api.rrec.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 72)
    public final List<UserInfo> user_on_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 401)
    public final Long v5_label_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final String vcid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 42)
    public final Integer version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final Boolean video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final String video_cover;

    public static final class Builder extends Message.Builder<RoomTabItem, Builder> {
        private int _event_tracking_id_value;
        private int _label_value;
        public long all_game_seat_num;
        public long all_player_num;
        public long all_seat_num;
        public String anchor_avatar;
        public List<String> avartars;
        public String avatar3d;
        public List<String> avatar_on_game_seat;
        public String backup_cover;
        public List<BBSTag> bbs_tag;
        public boolean big_style;
        public String birthday;
        public int biz_strategy_type;
        public List<String> boys_avatar_on_seat;
        public int card_label_icon;
        public String card_label_msg;
        public int carousel_cover_style;
        public String carousel_icon_url;
        public int cat_id;
        public CInfo cinfo;
        public String city;
        public String city_icon;
        public long closed_seat_num;
        public List<String> cmember_avatars;
        public long cmember_joined;
        public long cmember_total;
        public long content_tag_id;
        public String content_tag_name;
        public String country_code;
        public String cover;
        public List<String> cover_avatars;
        public String cover_video;
        public String current_bg_url;
        public int deep_link_label;
        public long dist;
        public long duration;
        public EnterInfo enter_info;
        public String entrance_icon_msg;
        public String entrance_icon_url;
        public EventTracking event_tracking_id;
        public RoomTabItemExtra extra;
        public FamilyUserInfo family_user;
        public FollowUser follow_user;
        public int free_seat_num;
        public String friend_msg;
        public String game_channel_background_pic;
        public int game_convene_status;
        public String game_item_background_pic;
        public String game_item_head_pic;
        public List<Integer> game_play_plugins;
        public int game_status;
        public String gameid;
        public GangupRoomInfo gangup_info;
        public List<String> girls_avatar_on_seat;
        public String id;
        public boolean is_city;
        public boolean is_fixed_channel;
        public boolean is_followed;
        public boolean is_joined;
        public boolean is_rand_rp;
        public boolean is_same_state;
        public boolean is_superior_carousel_anchor;
        public int join_mic_status;
        public int ktv_av_mode;
        public RLabel label;
        public String lang;
        public String location_province;
        public String location_tude;
        public long locked_seat_num;
        public List<String> messages;
        public boolean mic_connected;
        public String mic_connected_avatar;
        public long mic_connected_uid;
        public String middleware_info;
        public long mode;
        public List<String> msg_avatars;
        public String name;
        public int new_label;
        public String nick_name;
        public long on_game_seat_num;
        public long on_seat_num;
        public long owner;
        public String owner_country;
        public boolean owner_in_room;
        public boolean paid_mode;
        public boolean pking;
        public long player_num;
        public int plugin_label_icon;
        public String plugin_label_msg;
        public int plugin_type;
        public int position;
        public int radio_rtc;
        public V5RecReason rec_reason;
        public long recom_tag_id;
        public String region;
        public int room_style;
        public long sex;
        public boolean sharing_gangup_screen;
        public long show_player_num;
        public String song;
        public String svga_bg_url;
        public List<Integer> tag_ids;
        public List<String> tags;
        public String text;
        public int text_label;
        public List<Long> uid_on_game_seat;
        public String url;
        public List<UserInfo> user_on_seat;
        public long v5_label_id;
        public String vcid;
        public int version;
        public boolean video;
        public String video_cover;

        public Builder() {
            this.tags = Internal.newMutableList();
            this.tag_ids = Internal.newMutableList();
            this.avartars = Internal.newMutableList();
            this.cover_avatars = Internal.newMutableList();
            this.bbs_tag = Internal.newMutableList();
            this.boys_avatar_on_seat = Internal.newMutableList();
            this.girls_avatar_on_seat = Internal.newMutableList();
            this.cmember_avatars = Internal.newMutableList();
            this.user_on_seat = Internal.newMutableList();
            this.messages = Internal.newMutableList();
            this.msg_avatars = Internal.newMutableList();
            this.avatar_on_game_seat = Internal.newMutableList();
            this.uid_on_game_seat = Internal.newMutableList();
            this.game_play_plugins = Internal.newMutableList();
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._label_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._label_value = r1;
            return r1;
        }

        static /* synthetic */ int access$100(Builder r0) {
            return r0._event_tracking_id_value;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._event_tracking_id_value = r1;
            return r1;
        }

        public Builder all_game_seat_num(Long r3) {
            this.all_game_seat_num = r3.longValue();
            return this;
        }

        public Builder all_player_num(Long r3) {
            this.all_player_num = r3.longValue();
            return this;
        }

        public Builder all_seat_num(Long r3) {
            this.all_seat_num = r3.longValue();
            return this;
        }

        public Builder anchor_avatar(String r1) {
            this.anchor_avatar = r1;
            return this;
        }

        public Builder avartars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.avartars = r1;
            return this;
        }

        public Builder avatar3d(String r1) {
            this.avatar3d = r1;
            return this;
        }

        public Builder avatar_on_game_seat(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.avatar_on_game_seat = r1;
            return this;
        }

        public Builder backup_cover(String r1) {
            this.backup_cover = r1;
            return this;
        }

        public Builder bbs_tag(List<BBSTag> r1) {
            Internal.checkElementsNotNull(r1);
            this.bbs_tag = r1;
            return this;
        }

        public Builder big_style(Boolean r1) {
            this.big_style = r1.booleanValue();
            return this;
        }

        public Builder birthday(String r1) {
            this.birthday = r1;
            return this;
        }

        public Builder biz_strategy_type(Integer r1) {
            this.biz_strategy_type = r1.intValue();
            return this;
        }

        public Builder boys_avatar_on_seat(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.boys_avatar_on_seat = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomTabItem build() {
            return new RoomTabItem(this, super.buildUnknownFields());
        }

        public Builder card_label_icon(Integer r1) {
            this.card_label_icon = r1.intValue();
            return this;
        }

        public Builder card_label_msg(String r1) {
            this.card_label_msg = r1;
            return this;
        }

        public Builder carousel_cover_style(Integer r1) {
            this.carousel_cover_style = r1.intValue();
            return this;
        }

        public Builder carousel_icon_url(String r1) {
            this.carousel_icon_url = r1;
            return this;
        }

        public Builder cat_id(Integer r1) {
            this.cat_id = r1.intValue();
            return this;
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder city_icon(String r1) {
            this.city_icon = r1;
            return this;
        }

        public Builder closed_seat_num(Long r3) {
            this.closed_seat_num = r3.longValue();
            return this;
        }

        public Builder cmember_avatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cmember_avatars = r1;
            return this;
        }

        public Builder cmember_joined(Long r3) {
            this.cmember_joined = r3.longValue();
            return this;
        }

        public Builder cmember_total(Long r3) {
            this.cmember_total = r3.longValue();
            return this;
        }

        public Builder content_tag_id(Long r3) {
            this.content_tag_id = r3.longValue();
            return this;
        }

        public Builder content_tag_name(String r1) {
            this.content_tag_name = r1;
            return this;
        }

        public Builder country_code(String r1) {
            this.country_code = r1;
            return this;
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder cover_avatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cover_avatars = r1;
            return this;
        }

        public Builder cover_video(String r1) {
            this.cover_video = r1;
            return this;
        }

        public Builder current_bg_url(String r1) {
            this.current_bg_url = r1;
            return this;
        }

        public Builder deep_link_label(Integer r1) {
            this.deep_link_label = r1.intValue();
            return this;
        }

        public Builder dist(Long r3) {
            this.dist = r3.longValue();
            return this;
        }

        public Builder duration(Long r3) {
            this.duration = r3.longValue();
            return this;
        }

        public Builder enter_info(EnterInfo r1) {
            this.enter_info = r1;
            return this;
        }

        public Builder entrance_icon_msg(String r1) {
            this.entrance_icon_msg = r1;
            return this;
        }

        public Builder entrance_icon_url(String r1) {
            this.entrance_icon_url = r1;
            return this;
        }

        public Builder event_tracking_id(EventTracking r2) {
            this.event_tracking_id = r2;
            if (r2 == EventTracking.UNRECOGNIZED) goto L5;
            this._event_tracking_id_value = r2.getValue();
        L5:
            return this;
        }

        public Builder extra(RoomTabItemExtra r1) {
            this.extra = r1;
            return this;
        }

        public Builder family_user(FamilyUserInfo r1) {
            this.family_user = r1;
            return this;
        }

        public Builder follow_user(FollowUser r1) {
            this.follow_user = r1;
            return this;
        }

        public Builder free_seat_num(Integer r1) {
            this.free_seat_num = r1.intValue();
            return this;
        }

        public Builder friend_msg(String r1) {
            this.friend_msg = r1;
            return this;
        }

        public Builder game_channel_background_pic(String r1) {
            this.game_channel_background_pic = r1;
            return this;
        }

        public Builder game_convene_status(Integer r1) {
            this.game_convene_status = r1.intValue();
            return this;
        }

        public Builder game_item_background_pic(String r1) {
            this.game_item_background_pic = r1;
            return this;
        }

        public Builder game_item_head_pic(String r1) {
            this.game_item_head_pic = r1;
            return this;
        }

        public Builder game_play_plugins(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_play_plugins = r1;
            return this;
        }

        public Builder game_status(Integer r1) {
            this.game_status = r1.intValue();
            return this;
        }

        public Builder gameid(String r1) {
            this.gameid = r1;
            return this;
        }

        public Builder gangup_info(GangupRoomInfo r1) {
            this.gangup_info = r1;
            return this;
        }

        public Builder girls_avatar_on_seat(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.girls_avatar_on_seat = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder is_city(Boolean r1) {
            this.is_city = r1.booleanValue();
            return this;
        }

        public Builder is_fixed_channel(Boolean r1) {
            this.is_fixed_channel = r1.booleanValue();
            return this;
        }

        public Builder is_followed(Boolean r1) {
            this.is_followed = r1.booleanValue();
            return this;
        }

        public Builder is_joined(Boolean r1) {
            this.is_joined = r1.booleanValue();
            return this;
        }

        public Builder is_rand_rp(Boolean r1) {
            this.is_rand_rp = r1.booleanValue();
            return this;
        }

        public Builder is_same_state(Boolean r1) {
            this.is_same_state = r1.booleanValue();
            return this;
        }

        public Builder is_superior_carousel_anchor(Boolean r1) {
            this.is_superior_carousel_anchor = r1.booleanValue();
            return this;
        }

        public Builder join_mic_status(Integer r1) {
            this.join_mic_status = r1.intValue();
            return this;
        }

        public Builder ktv_av_mode(Integer r1) {
            this.ktv_av_mode = r1.intValue();
            return this;
        }

        public Builder label(RLabel r2) {
            this.label = r2;
            if (r2 == RLabel.UNRECOGNIZED) goto L5;
            this._label_value = r2.getValue();
        L5:
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder location_province(String r1) {
            this.location_province = r1;
            return this;
        }

        public Builder location_tude(String r1) {
            this.location_tude = r1;
            return this;
        }

        public Builder locked_seat_num(Long r3) {
            this.locked_seat_num = r3.longValue();
            return this;
        }

        public Builder messages(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.messages = r1;
            return this;
        }

        public Builder mic_connected(Boolean r1) {
            this.mic_connected = r1.booleanValue();
            return this;
        }

        public Builder mic_connected_avatar(String r1) {
            this.mic_connected_avatar = r1;
            return this;
        }

        public Builder mic_connected_uid(Long r3) {
            this.mic_connected_uid = r3.longValue();
            return this;
        }

        public Builder middleware_info(String r1) {
            this.middleware_info = r1;
            return this;
        }

        public Builder mode(Long r3) {
            this.mode = r3.longValue();
            return this;
        }

        public Builder msg_avatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.msg_avatars = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder new_label(Integer r1) {
            this.new_label = r1.intValue();
            return this;
        }

        public Builder nick_name(String r1) {
            this.nick_name = r1;
            return this;
        }

        public Builder on_game_seat_num(Long r3) {
            this.on_game_seat_num = r3.longValue();
            return this;
        }

        public Builder on_seat_num(Long r3) {
            this.on_seat_num = r3.longValue();
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder owner_country(String r1) {
            this.owner_country = r1;
            return this;
        }

        public Builder owner_in_room(Boolean r1) {
            this.owner_in_room = r1.booleanValue();
            return this;
        }

        public Builder paid_mode(Boolean r1) {
            this.paid_mode = r1.booleanValue();
            return this;
        }

        public Builder pking(Boolean r1) {
            this.pking = r1.booleanValue();
            return this;
        }

        public Builder player_num(Long r3) {
            this.player_num = r3.longValue();
            return this;
        }

        public Builder plugin_label_icon(Integer r1) {
            this.plugin_label_icon = r1.intValue();
            return this;
        }

        public Builder plugin_label_msg(String r1) {
            this.plugin_label_msg = r1;
            return this;
        }

        public Builder plugin_type(Integer r1) {
            this.plugin_type = r1.intValue();
            return this;
        }

        public Builder position(Integer r1) {
            this.position = r1.intValue();
            return this;
        }

        public Builder radio_rtc(Integer r1) {
            this.radio_rtc = r1.intValue();
            return this;
        }

        public Builder rec_reason(V5RecReason r1) {
            this.rec_reason = r1;
            return this;
        }

        public Builder recom_tag_id(Long r3) {
            this.recom_tag_id = r3.longValue();
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }

        public Builder room_style(Integer r1) {
            this.room_style = r1.intValue();
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }

        public Builder sharing_gangup_screen(Boolean r1) {
            this.sharing_gangup_screen = r1.booleanValue();
            return this;
        }

        public Builder show_player_num(Long r3) {
            this.show_player_num = r3.longValue();
            return this;
        }

        public Builder song(String r1) {
            this.song = r1;
            return this;
        }

        public Builder svga_bg_url(String r1) {
            this.svga_bg_url = r1;
            return this;
        }

        public Builder tag_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.tag_ids = r1;
            return this;
        }

        public Builder tags(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }

        public Builder text_label(Integer r1) {
            this.text_label = r1.intValue();
            return this;
        }

        public Builder uid_on_game_seat(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uid_on_game_seat = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder user_on_seat(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_on_seat = r1;
            return this;
        }

        public Builder v5_label_id(Long r3) {
            this.v5_label_id = r3.longValue();
            return this;
        }

        public Builder vcid(String r1) {
            this.vcid = r1;
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }

        public Builder video(Boolean r1) {
            this.video = r1.booleanValue();
            return this;
        }

        public Builder video_cover(String r1) {
            this.video_cover = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomTabItem> r0 = ProtoAdapter.newMessageAdapter(RoomTabItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OWNER = 0L;
        DEFAULT_PLAYER_NUM = 0L;
        DEFAULT_MODE = 0L;
        DEFAULT_LABEL = RLabel.NoneLabel;
        DEFAULT_DIST = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_FOLLOWED = r1;
        DEFAULT_IS_RAND_RP = r1;
        DEFAULT_PLUGIN_TYPE = 0;
        DEFAULT_IS_JOINED = r1;
        DEFAULT_VIDEO = r1;
        DEFAULT_POSITION = 0;
        DEFAULT_NEW_LABEL = 0;
        DEFAULT_ALL_PLAYER_NUM = 0L;
        DEFAULT_CARD_LABEL_ICON = 0;
        DEFAULT_PLUGIN_LABEL_ICON = 0;
        DEFAULT_GAME_STATUS = 0;
        DEFAULT_FREE_SEAT_NUM = 0;
        DEFAULT_VERSION = 0;
        DEFAULT_IS_CITY = r1;
        DEFAULT_CONTENT_TAG_ID = 0L;
        DEFAULT_SEX = 0L;
        DEFAULT_RECOM_TAG_ID = 0L;
        DEFAULT_MIC_CONNECTED = r1;
        DEFAULT_MIC_CONNECTED_UID = 0L;
        DEFAULT_TEXT_LABEL = 0;
        DEFAULT_CMEMBER_TOTAL = 0L;
        DEFAULT_CMEMBER_JOINED = 0L;
        DEFAULT_OWNER_IN_ROOM = r1;
        DEFAULT_IS_FIXED_CHANNEL = r1;
        DEFAULT_ON_SEAT_NUM = 0L;
        DEFAULT_JOIN_MIC_STATUS = 0;
        DEFAULT_SHOW_PLAYER_NUM = 0L;
        DEFAULT_BIZ_STRATEGY_TYPE = 0;
        DEFAULT_PKING = r1;
        DEFAULT_GAME_CONVENE_STATUS = 0;
        DEFAULT_ALL_SEAT_NUM = 0L;
        DEFAULT_ON_GAME_SEAT_NUM = 0L;
        DEFAULT_ALL_GAME_SEAT_NUM = 0L;
        DEFAULT_PAID_MODE = r1;
        DEFAULT_CAT_ID = 0;
        DEFAULT_RADIO_RTC = 0;
        DEFAULT_CLOSED_SEAT_NUM = 0L;
        DEFAULT_LOCKED_SEAT_NUM = 0L;
        DEFAULT_IS_SAME_STATE = r1;
        DEFAULT_BIG_STYLE = r1;
        DEFAULT_DEEP_LINK_LABEL = 0;
        DEFAULT_KTV_AV_MODE = 0;
        DEFAULT_ROOM_STYLE = 0;
        DEFAULT_CAROUSEL_COVER_STYLE = 0;
        DEFAULT_IS_SUPERIOR_CAROUSEL_ANCHOR = r1;
        DEFAULT_DURATION = 0L;
        DEFAULT_EVENT_TRACKING_ID = EventTracking.EVENT_TRACKING_UNSPECIFIED;
        DEFAULT_SHARING_GANGUP_SCREEN = r1;
        DEFAULT_V5_LABEL_ID = 0L;
    }

    public RoomTabItem(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._label_value = DEFAULT_LABEL.getValue();
        this._event_tracking_id_value = DEFAULT_EVENT_TRACKING_ID.getValue();
        this.id = r3.id;
        this.owner = Long.valueOf(r3.owner);
        this.url = r3.url;
        this.name = r3.name;
        this.tags = Internal.immutableCopyOf("tags", r3.tags);
        this.player_num = Long.valueOf(r3.player_num);
        this.mode = Long.valueOf(r3.mode);
        this.gameid = r3.gameid;
        this.label = r3.label;
        this._label_value = Builder.access$000(r3);
        this.song = r3.song;
        this.nick_name = r3.nick_name;
        this.dist = Long.valueOf(r3.dist);
        this.is_followed = Boolean.valueOf(r3.is_followed);
        this.is_rand_rp = Boolean.valueOf(r3.is_rand_rp);
        this.lang = r3.lang;
        this.plugin_type = Integer.valueOf(r3.plugin_type);
        this.tag_ids = Internal.immutableCopyOf("tag_ids", r3.tag_ids);
        this.avartars = Internal.immutableCopyOf("avartars", r3.avartars);
        this.follow_user = r3.follow_user;
        this.city = r3.city;
        this.city_icon = r3.city_icon;
        this.friend_msg = r3.friend_msg;
        this.text = r3.text;
        this.vcid = r3.vcid;
        this.is_joined = Boolean.valueOf(r3.is_joined);
        this.video = Boolean.valueOf(r3.video);
        this.video_cover = r3.video_cover;
        this.position = Integer.valueOf(r3.position);
        this.owner_country = r3.owner_country;
        this.new_label = Integer.valueOf(r3.new_label);
        this.cover = r3.cover;
        this.all_player_num = Long.valueOf(r3.all_player_num);
        this.card_label_msg = r3.card_label_msg;
        this.cover_avatars = Internal.immutableCopyOf("cover_avatars", r3.cover_avatars);
        this.card_label_icon = Integer.valueOf(r3.card_label_icon);
        this.bbs_tag = Internal.immutableCopyOf("bbs_tag", r3.bbs_tag);
        this.plugin_label_msg = r3.plugin_label_msg;
        this.plugin_label_icon = Integer.valueOf(r3.plugin_label_icon);
        this.location_tude = r3.location_tude;
        this.game_status = Integer.valueOf(r3.game_status);
        this.free_seat_num = Integer.valueOf(r3.free_seat_num);
        this.version = Integer.valueOf(r3.version);
        this.is_city = Boolean.valueOf(r3.is_city);
        this.region = r3.region;
        this.country_code = r3.country_code;
        this.content_tag_id = Long.valueOf(r3.content_tag_id);
        this.content_tag_name = r3.content_tag_name;
        this.enter_info = r3.enter_info;
        this.birthday = r3.birthday;
        this.sex = Long.valueOf(r3.sex);
        this.entrance_icon_url = r3.entrance_icon_url;
        this.entrance_icon_msg = r3.entrance_icon_msg;
        this.recom_tag_id = Long.valueOf(r3.recom_tag_id);
        this.mic_connected = Boolean.valueOf(r3.mic_connected);
        this.mic_connected_uid = Long.valueOf(r3.mic_connected_uid);
        this.mic_connected_avatar = r3.mic_connected_avatar;
        this.text_label = Integer.valueOf(r3.text_label);
        this.cmember_total = Long.valueOf(r3.cmember_total);
        this.cmember_joined = Long.valueOf(r3.cmember_joined);
        this.owner_in_room = Boolean.valueOf(r3.owner_in_room);
        this.boys_avatar_on_seat = Internal.immutableCopyOf("boys_avatar_on_seat", r3.boys_avatar_on_seat);
        this.girls_avatar_on_seat = Internal.immutableCopyOf("girls_avatar_on_seat", r3.girls_avatar_on_seat);
        this.cmember_avatars = Internal.immutableCopyOf("cmember_avatars", r3.cmember_avatars);
        this.is_fixed_channel = Boolean.valueOf(r3.is_fixed_channel);
        this.on_seat_num = Long.valueOf(r3.on_seat_num);
        this.middleware_info = r3.middleware_info;
        this.game_item_head_pic = r3.game_item_head_pic;
        this.game_item_background_pic = r3.game_item_background_pic;
        this.anchor_avatar = r3.anchor_avatar;
        this.join_mic_status = Integer.valueOf(r3.join_mic_status);
        this.show_player_num = Long.valueOf(r3.show_player_num);
        this.user_on_seat = Internal.immutableCopyOf("user_on_seat", r3.user_on_seat);
        this.biz_strategy_type = Integer.valueOf(r3.biz_strategy_type);
        this.pking = Boolean.valueOf(r3.pking);
        this.cover_video = r3.cover_video;
        this.game_channel_background_pic = r3.game_channel_background_pic;
        this.game_convene_status = Integer.valueOf(r3.game_convene_status);
        this.messages = Internal.immutableCopyOf("messages", r3.messages);
        this.all_seat_num = Long.valueOf(r3.all_seat_num);
        this.msg_avatars = Internal.immutableCopyOf("msg_avatars", r3.msg_avatars);
        this.avatar_on_game_seat = Internal.immutableCopyOf("avatar_on_game_seat", r3.avatar_on_game_seat);
        this.on_game_seat_num = Long.valueOf(r3.on_game_seat_num);
        this.all_game_seat_num = Long.valueOf(r3.all_game_seat_num);
        this.uid_on_game_seat = Internal.immutableCopyOf("uid_on_game_seat", r3.uid_on_game_seat);
        this.paid_mode = Boolean.valueOf(r3.paid_mode);
        this.cat_id = Integer.valueOf(r3.cat_id);
        this.radio_rtc = Integer.valueOf(r3.radio_rtc);
        this.closed_seat_num = Long.valueOf(r3.closed_seat_num);
        this.locked_seat_num = Long.valueOf(r3.locked_seat_num);
        this.is_same_state = Boolean.valueOf(r3.is_same_state);
        this.cinfo = r3.cinfo;
        this.big_style = Boolean.valueOf(r3.big_style);
        this.deep_link_label = Integer.valueOf(r3.deep_link_label);
        this.family_user = r3.family_user;
        this.ktv_av_mode = Integer.valueOf(r3.ktv_av_mode);
        this.room_style = Integer.valueOf(r3.room_style);
        this.carousel_icon_url = r3.carousel_icon_url;
        this.gangup_info = r3.gangup_info;
        this.location_province = r3.location_province;
        this.carousel_cover_style = Integer.valueOf(r3.carousel_cover_style);
        this.is_superior_carousel_anchor = Boolean.valueOf(r3.is_superior_carousel_anchor);
        this.current_bg_url = r3.current_bg_url;
        this.duration = Long.valueOf(r3.duration);
        this.event_tracking_id = r3.event_tracking_id;
        this._event_tracking_id_value = Builder.access$100(r3);
        this.extra = r3.extra;
        this.sharing_gangup_screen = Boolean.valueOf(r3.sharing_gangup_screen);
        this.rec_reason = r3.rec_reason;
        this.v5_label_id = Long.valueOf(r3.v5_label_id);
        this.svga_bg_url = r3.svga_bg_url;
        this.backup_cover = r3.backup_cover;
        this.avatar3d = r3.avatar3d;
        this.game_play_plugins = Internal.immutableCopyOf("game_play_plugins", r3.game_play_plugins);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomTabItem) == true) goto L8;
        return false;
    L8:
        RoomTabItem r6 = (RoomTabItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L239:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L239;
        if (Internal.equals(this.owner, r6.owner) == false) goto L239;
        if (Internal.equals(this.url, r6.url) == false) goto L239;
        if (Internal.equals(this.name, r6.name) == false) goto L239;
        if (this.tags.equals(r6.tags) == false) goto L239;
        if (Internal.equals(this.player_num, r6.player_num) == false) goto L239;
        if (Internal.equals(this.mode, r6.mode) == false) goto L239;
        if (Internal.equals(this.gameid, r6.gameid) == false) goto L239;
        if (Internal.equals(this.label, r6.label) == false) goto L239;
        if (Internal.equals(Integer.valueOf(this._label_value), Integer.valueOf(r6._label_value)) == false) goto L239;
        if (Internal.equals(this.song, r6.song) == false) goto L239;
        if (Internal.equals(this.nick_name, r6.nick_name) == false) goto L239;
        if (Internal.equals(this.dist, r6.dist) == false) goto L239;
        if (Internal.equals(this.is_followed, r6.is_followed) == false) goto L239;
        if (Internal.equals(this.is_rand_rp, r6.is_rand_rp) == false) goto L239;
        if (Internal.equals(this.lang, r6.lang) == false) goto L239;
        if (Internal.equals(this.plugin_type, r6.plugin_type) == false) goto L239;
        if (this.tag_ids.equals(r6.tag_ids) == false) goto L239;
        if (this.avartars.equals(r6.avartars) == false) goto L239;
        if (Internal.equals(this.follow_user, r6.follow_user) == false) goto L239;
        if (Internal.equals(this.city, r6.city) == false) goto L239;
        if (Internal.equals(this.city_icon, r6.city_icon) == false) goto L239;
        if (Internal.equals(this.friend_msg, r6.friend_msg) == false) goto L239;
        if (Internal.equals(this.text, r6.text) == false) goto L239;
        if (Internal.equals(this.vcid, r6.vcid) == false) goto L239;
        if (Internal.equals(this.is_joined, r6.is_joined) == false) goto L239;
        if (Internal.equals(this.video, r6.video) == false) goto L239;
        if (Internal.equals(this.video_cover, r6.video_cover) == false) goto L239;
        if (Internal.equals(this.position, r6.position) == false) goto L239;
        if (Internal.equals(this.owner_country, r6.owner_country) == false) goto L239;
        if (Internal.equals(this.new_label, r6.new_label) == false) goto L239;
        if (Internal.equals(this.cover, r6.cover) == false) goto L239;
        if (Internal.equals(this.all_player_num, r6.all_player_num) == false) goto L239;
        if (Internal.equals(this.card_label_msg, r6.card_label_msg) == false) goto L239;
        if (this.cover_avatars.equals(r6.cover_avatars) == false) goto L239;
        if (Internal.equals(this.card_label_icon, r6.card_label_icon) == false) goto L239;
        if (this.bbs_tag.equals(r6.bbs_tag) == false) goto L239;
        if (Internal.equals(this.plugin_label_msg, r6.plugin_label_msg) == false) goto L239;
        if (Internal.equals(this.plugin_label_icon, r6.plugin_label_icon) == false) goto L239;
        if (Internal.equals(this.location_tude, r6.location_tude) == false) goto L239;
        if (Internal.equals(this.game_status, r6.game_status) == false) goto L239;
        if (Internal.equals(this.free_seat_num, r6.free_seat_num) == false) goto L239;
        if (Internal.equals(this.version, r6.version) == false) goto L239;
        if (Internal.equals(this.is_city, r6.is_city) == false) goto L239;
        if (Internal.equals(this.region, r6.region) == false) goto L239;
        if (Internal.equals(this.country_code, r6.country_code) == false) goto L239;
        if (Internal.equals(this.content_tag_id, r6.content_tag_id) == false) goto L239;
        if (Internal.equals(this.content_tag_name, r6.content_tag_name) == false) goto L239;
        if (Internal.equals(this.enter_info, r6.enter_info) == false) goto L239;
        if (Internal.equals(this.birthday, r6.birthday) == false) goto L239;
        if (Internal.equals(this.sex, r6.sex) == false) goto L239;
        if (Internal.equals(this.entrance_icon_url, r6.entrance_icon_url) == false) goto L239;
        if (Internal.equals(this.entrance_icon_msg, r6.entrance_icon_msg) == false) goto L239;
        if (Internal.equals(this.recom_tag_id, r6.recom_tag_id) == false) goto L239;
        if (Internal.equals(this.mic_connected, r6.mic_connected) == false) goto L239;
        if (Internal.equals(this.mic_connected_uid, r6.mic_connected_uid) == false) goto L239;
        if (Internal.equals(this.mic_connected_avatar, r6.mic_connected_avatar) == false) goto L239;
        if (Internal.equals(this.text_label, r6.text_label) == false) goto L239;
        if (Internal.equals(this.cmember_total, r6.cmember_total) == false) goto L239;
        if (Internal.equals(this.cmember_joined, r6.cmember_joined) == false) goto L239;
        if (Internal.equals(this.owner_in_room, r6.owner_in_room) == false) goto L239;
        if (this.boys_avatar_on_seat.equals(r6.boys_avatar_on_seat) == false) goto L239;
        if (this.girls_avatar_on_seat.equals(r6.girls_avatar_on_seat) == false) goto L239;
        if (this.cmember_avatars.equals(r6.cmember_avatars) == false) goto L239;
        if (Internal.equals(this.is_fixed_channel, r6.is_fixed_channel) == false) goto L239;
        if (Internal.equals(this.on_seat_num, r6.on_seat_num) == false) goto L239;
        if (Internal.equals(this.middleware_info, r6.middleware_info) == false) goto L239;
        if (Internal.equals(this.game_item_head_pic, r6.game_item_head_pic) == false) goto L239;
        if (Internal.equals(this.game_item_background_pic, r6.game_item_background_pic) == false) goto L239;
        if (Internal.equals(this.anchor_avatar, r6.anchor_avatar) == false) goto L239;
        if (Internal.equals(this.join_mic_status, r6.join_mic_status) == false) goto L239;
        if (Internal.equals(this.show_player_num, r6.show_player_num) == false) goto L239;
        if (this.user_on_seat.equals(r6.user_on_seat) == false) goto L239;
        if (Internal.equals(this.biz_strategy_type, r6.biz_strategy_type) == false) goto L239;
        if (Internal.equals(this.pking, r6.pking) == false) goto L239;
        if (Internal.equals(this.cover_video, r6.cover_video) == false) goto L239;
        if (Internal.equals(this.game_channel_background_pic, r6.game_channel_background_pic) == false) goto L239;
        if (Internal.equals(this.game_convene_status, r6.game_convene_status) == false) goto L239;
        if (this.messages.equals(r6.messages) == false) goto L239;
        if (Internal.equals(this.all_seat_num, r6.all_seat_num) == false) goto L239;
        if (this.msg_avatars.equals(r6.msg_avatars) == false) goto L239;
        if (this.avatar_on_game_seat.equals(r6.avatar_on_game_seat) == false) goto L239;
        if (Internal.equals(this.on_game_seat_num, r6.on_game_seat_num) == false) goto L239;
        if (Internal.equals(this.all_game_seat_num, r6.all_game_seat_num) == false) goto L239;
        if (this.uid_on_game_seat.equals(r6.uid_on_game_seat) == false) goto L239;
        if (Internal.equals(this.paid_mode, r6.paid_mode) == false) goto L239;
        if (Internal.equals(this.cat_id, r6.cat_id) == false) goto L239;
        if (Internal.equals(this.radio_rtc, r6.radio_rtc) == false) goto L239;
        if (Internal.equals(this.closed_seat_num, r6.closed_seat_num) == false) goto L239;
        if (Internal.equals(this.locked_seat_num, r6.locked_seat_num) == false) goto L239;
        if (Internal.equals(this.is_same_state, r6.is_same_state) == false) goto L239;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L239;
        if (Internal.equals(this.big_style, r6.big_style) == false) goto L239;
        if (Internal.equals(this.deep_link_label, r6.deep_link_label) == false) goto L239;
        if (Internal.equals(this.family_user, r6.family_user) == false) goto L239;
        if (Internal.equals(this.ktv_av_mode, r6.ktv_av_mode) == false) goto L239;
        if (Internal.equals(this.room_style, r6.room_style) == false) goto L239;
        if (Internal.equals(this.carousel_icon_url, r6.carousel_icon_url) == false) goto L239;
        if (Internal.equals(this.gangup_info, r6.gangup_info) == false) goto L239;
        if (Internal.equals(this.location_province, r6.location_province) == false) goto L239;
        if (Internal.equals(this.carousel_cover_style, r6.carousel_cover_style) == false) goto L239;
        if (Internal.equals(this.is_superior_carousel_anchor, r6.is_superior_carousel_anchor) == false) goto L239;
        if (Internal.equals(this.current_bg_url, r6.current_bg_url) == false) goto L239;
        if (Internal.equals(this.duration, r6.duration) == false) goto L239;
        if (Internal.equals(this.event_tracking_id, r6.event_tracking_id) == false) goto L239;
        if (Internal.equals(Integer.valueOf(this._event_tracking_id_value), Integer.valueOf(r6._event_tracking_id_value)) == false) goto L239;
        if (Internal.equals(this.extra, r6.extra) == false) goto L239;
        if (Internal.equals(this.sharing_gangup_screen, r6.sharing_gangup_screen) == false) goto L239;
        if (Internal.equals(this.rec_reason, r6.rec_reason) == false) goto L239;
        if (Internal.equals(this.v5_label_id, r6.v5_label_id) == false) goto L239;
        if (Internal.equals(this.svga_bg_url, r6.svga_bg_url) == false) goto L239;
        if (Internal.equals(this.backup_cover, r6.backup_cover) == false) goto L239;
        if (Internal.equals(this.avatar3d, r6.avatar3d) == false) goto L239;
        if (this.game_play_plugins.equals(r6.game_play_plugins) == false) goto L239;
        return true;
    }

    public final int getEvent_tracking_idValue() {
        return this._event_tracking_id_value;
    }

    public final int getLabelValue() {
        return this._label_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L397;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.owner;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.tags.hashCode()) * 37;
        Long r15 = this.player_num;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.mode;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.gameid;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        RLabel r24 = this.label;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this._label_value) * 37;
        String r27 = this.song;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.nick_name;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.dist;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Boolean r36 = this.is_followed;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.is_rand_rp;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.lang;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Integer r45 = this.plugin_type;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (((((r44 + r46) * 37) + this.tag_ids.hashCode()) * 37) + this.avartars.hashCode()) * 37;
        FollowUser r48 = this.follow_user;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.city;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        String r54 = this.city_icon;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        String r57 = this.friend_msg;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        String r60 = this.text;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        String r63 = this.vcid;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Boolean r66 = this.is_joined;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Boolean r69 = this.video;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        String r72 = this.video_cover;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        Integer r75 = this.position;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        String r78 = this.owner_country;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        Integer r81 = this.new_label;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        String r84 = this.cover;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        Long r87 = this.all_player_num;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (r86 + r88) * 37;
        String r90 = this.card_label_msg;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (((r89 + r91) * 37) + this.cover_avatars.hashCode()) * 37;
        Integer r93 = this.card_label_icon;
        if (r93 == null) goto L127;
        int r94 = r93.hashCode();
    L128:
        int r95 = (((r92 + r94) * 37) + this.bbs_tag.hashCode()) * 37;
        String r96 = this.plugin_label_msg;
        if (r96 == null) goto L131;
        int r97 = r96.hashCode();
    L132:
        int r98 = (r95 + r97) * 37;
        Integer r99 = this.plugin_label_icon;
        if (r99 == null) goto L135;
        int r100 = r99.hashCode();
    L136:
        int r101 = (r98 + r100) * 37;
        String r102 = this.location_tude;
        if (r102 == null) goto L139;
        int r103 = r102.hashCode();
    L140:
        int r104 = (r101 + r103) * 37;
        Integer r105 = this.game_status;
        if (r105 == null) goto L143;
        int r106 = r105.hashCode();
    L144:
        int r107 = (r104 + r106) * 37;
        Integer r108 = this.free_seat_num;
        if (r108 == null) goto L147;
        int r109 = r108.hashCode();
    L148:
        int r110 = (r107 + r109) * 37;
        Integer r111 = this.version;
        if (r111 == null) goto L151;
        int r112 = r111.hashCode();
    L152:
        int r113 = (r110 + r112) * 37;
        Boolean r114 = this.is_city;
        if (r114 == null) goto L155;
        int r115 = r114.hashCode();
    L156:
        int r116 = (r113 + r115) * 37;
        String r117 = this.region;
        if (r117 == null) goto L159;
        int r118 = r117.hashCode();
    L160:
        int r119 = (r116 + r118) * 37;
        String r120 = this.country_code;
        if (r120 == null) goto L163;
        int r121 = r120.hashCode();
    L164:
        int r122 = (r119 + r121) * 37;
        Long r123 = this.content_tag_id;
        if (r123 == null) goto L167;
        int r124 = r123.hashCode();
    L168:
        int r125 = (r122 + r124) * 37;
        String r126 = this.content_tag_name;
        if (r126 == null) goto L171;
        int r127 = r126.hashCode();
    L172:
        int r128 = (r125 + r127) * 37;
        EnterInfo r129 = this.enter_info;
        if (r129 == null) goto L175;
        int r130 = r129.hashCode();
    L176:
        int r131 = (r128 + r130) * 37;
        String r132 = this.birthday;
        if (r132 == null) goto L179;
        int r133 = r132.hashCode();
    L180:
        int r134 = (r131 + r133) * 37;
        Long r135 = this.sex;
        if (r135 == null) goto L183;
        int r136 = r135.hashCode();
    L184:
        int r137 = (r134 + r136) * 37;
        String r138 = this.entrance_icon_url;
        if (r138 == null) goto L187;
        int r139 = r138.hashCode();
    L188:
        int r140 = (r137 + r139) * 37;
        String r141 = this.entrance_icon_msg;
        if (r141 == null) goto L191;
        int r142 = r141.hashCode();
    L192:
        int r143 = (r140 + r142) * 37;
        Long r144 = this.recom_tag_id;
        if (r144 == null) goto L195;
        int r145 = r144.hashCode();
    L196:
        int r146 = (r143 + r145) * 37;
        Boolean r147 = this.mic_connected;
        if (r147 == null) goto L199;
        int r148 = r147.hashCode();
    L200:
        int r149 = (r146 + r148) * 37;
        Long r150 = this.mic_connected_uid;
        if (r150 == null) goto L203;
        int r151 = r150.hashCode();
    L204:
        int r152 = (r149 + r151) * 37;
        String r153 = this.mic_connected_avatar;
        if (r153 == null) goto L207;
        int r154 = r153.hashCode();
    L208:
        int r155 = (r152 + r154) * 37;
        Integer r156 = this.text_label;
        if (r156 == null) goto L211;
        int r157 = r156.hashCode();
    L212:
        int r158 = (r155 + r157) * 37;
        Long r159 = this.cmember_total;
        if (r159 == null) goto L215;
        int r160 = r159.hashCode();
    L216:
        int r161 = (r158 + r160) * 37;
        Long r162 = this.cmember_joined;
        if (r162 == null) goto L219;
        int r163 = r162.hashCode();
    L220:
        int r164 = (r161 + r163) * 37;
        Boolean r165 = this.owner_in_room;
        if (r165 == null) goto L223;
        int r166 = r165.hashCode();
    L224:
        int r167 = (((((((r164 + r166) * 37) + this.boys_avatar_on_seat.hashCode()) * 37) + this.girls_avatar_on_seat.hashCode()) * 37) + this.cmember_avatars.hashCode()) * 37;
        Boolean r168 = this.is_fixed_channel;
        if (r168 == null) goto L227;
        int r169 = r168.hashCode();
    L228:
        int r170 = (r167 + r169) * 37;
        Long r171 = this.on_seat_num;
        if (r171 == null) goto L231;
        int r172 = r171.hashCode();
    L232:
        int r173 = (r170 + r172) * 37;
        String r174 = this.middleware_info;
        if (r174 == null) goto L235;
        int r175 = r174.hashCode();
    L236:
        int r176 = (r173 + r175) * 37;
        String r177 = this.game_item_head_pic;
        if (r177 == null) goto L239;
        int r178 = r177.hashCode();
    L240:
        int r179 = (r176 + r178) * 37;
        String r180 = this.game_item_background_pic;
        if (r180 == null) goto L243;
        int r181 = r180.hashCode();
    L244:
        int r182 = (r179 + r181) * 37;
        String r183 = this.anchor_avatar;
        if (r183 == null) goto L247;
        int r184 = r183.hashCode();
    L248:
        int r185 = (r182 + r184) * 37;
        Integer r186 = this.join_mic_status;
        if (r186 == null) goto L251;
        int r187 = r186.hashCode();
    L252:
        int r188 = (r185 + r187) * 37;
        Long r189 = this.show_player_num;
        if (r189 == null) goto L255;
        int r190 = r189.hashCode();
    L256:
        int r191 = (((r188 + r190) * 37) + this.user_on_seat.hashCode()) * 37;
        Integer r192 = this.biz_strategy_type;
        if (r192 == null) goto L259;
        int r193 = r192.hashCode();
    L260:
        int r194 = (r191 + r193) * 37;
        Boolean r195 = this.pking;
        if (r195 == null) goto L263;
        int r196 = r195.hashCode();
    L264:
        int r197 = (r194 + r196) * 37;
        String r198 = this.cover_video;
        if (r198 == null) goto L267;
        int r199 = r198.hashCode();
    L268:
        int r200 = (r197 + r199) * 37;
        String r201 = this.game_channel_background_pic;
        if (r201 == null) goto L271;
        int r202 = r201.hashCode();
    L272:
        int r203 = (r200 + r202) * 37;
        Integer r204 = this.game_convene_status;
        if (r204 == null) goto L275;
        int r205 = r204.hashCode();
    L276:
        int r206 = (((r203 + r205) * 37) + this.messages.hashCode()) * 37;
        Long r207 = this.all_seat_num;
        if (r207 == null) goto L279;
        int r208 = r207.hashCode();
    L280:
        int r209 = (((((r206 + r208) * 37) + this.msg_avatars.hashCode()) * 37) + this.avatar_on_game_seat.hashCode()) * 37;
        Long r210 = this.on_game_seat_num;
        if (r210 == null) goto L283;
        int r211 = r210.hashCode();
    L284:
        int r212 = (r209 + r211) * 37;
        Long r213 = this.all_game_seat_num;
        if (r213 == null) goto L287;
        int r214 = r213.hashCode();
    L288:
        int r215 = (((r212 + r214) * 37) + this.uid_on_game_seat.hashCode()) * 37;
        Boolean r216 = this.paid_mode;
        if (r216 == null) goto L291;
        int r217 = r216.hashCode();
    L292:
        int r218 = (r215 + r217) * 37;
        Integer r219 = this.cat_id;
        if (r219 == null) goto L295;
        int r220 = r219.hashCode();
    L296:
        int r221 = (r218 + r220) * 37;
        Integer r222 = this.radio_rtc;
        if (r222 == null) goto L299;
        int r223 = r222.hashCode();
    L300:
        int r224 = (r221 + r223) * 37;
        Long r225 = this.closed_seat_num;
        if (r225 == null) goto L303;
        int r226 = r225.hashCode();
    L304:
        int r227 = (r224 + r226) * 37;
        Long r228 = this.locked_seat_num;
        if (r228 == null) goto L307;
        int r229 = r228.hashCode();
    L308:
        int r230 = (r227 + r229) * 37;
        Boolean r231 = this.is_same_state;
        if (r231 == null) goto L311;
        int r232 = r231.hashCode();
    L312:
        int r233 = (r230 + r232) * 37;
        CInfo r234 = this.cinfo;
        if (r234 == null) goto L315;
        int r235 = r234.hashCode();
    L316:
        int r236 = (r233 + r235) * 37;
        Boolean r237 = this.big_style;
        if (r237 == null) goto L319;
        int r238 = r237.hashCode();
    L320:
        int r239 = (r236 + r238) * 37;
        Integer r240 = this.deep_link_label;
        if (r240 == null) goto L323;
        int r241 = r240.hashCode();
    L324:
        int r242 = (r239 + r241) * 37;
        FamilyUserInfo r243 = this.family_user;
        if (r243 == null) goto L327;
        int r244 = r243.hashCode();
    L328:
        int r245 = (r242 + r244) * 37;
        Integer r246 = this.ktv_av_mode;
        if (r246 == null) goto L331;
        int r247 = r246.hashCode();
    L332:
        int r248 = (r245 + r247) * 37;
        Integer r249 = this.room_style;
        if (r249 == null) goto L335;
        int r250 = r249.hashCode();
    L336:
        int r251 = (r248 + r250) * 37;
        String r252 = this.carousel_icon_url;
        if (r252 == null) goto L339;
        int r253 = r252.hashCode();
    L340:
        int r254 = (r251 + r253) * 37;
        GangupRoomInfo r255 = this.gangup_info;
        if (r255 == null) goto L343;
        int r256 = r255.hashCode();
    L344:
        int r257 = (r254 + r256) * 37;
        String r258 = this.location_province;
        if (r258 == null) goto L347;
        int r259 = r258.hashCode();
    L348:
        int r260 = (r257 + r259) * 37;
        Integer r261 = this.carousel_cover_style;
        if (r261 == null) goto L351;
        int r262 = r261.hashCode();
    L352:
        int r263 = (r260 + r262) * 37;
        Boolean r264 = this.is_superior_carousel_anchor;
        if (r264 == null) goto L355;
        int r265 = r264.hashCode();
    L356:
        int r266 = (r263 + r265) * 37;
        String r267 = this.current_bg_url;
        if (r267 == null) goto L359;
        int r268 = r267.hashCode();
    L360:
        int r269 = (r266 + r268) * 37;
        Long r270 = this.duration;
        if (r270 == null) goto L363;
        int r271 = r270.hashCode();
    L364:
        int r272 = (r269 + r271) * 37;
        EventTracking r273 = this.event_tracking_id;
        if (r273 == null) goto L367;
        int r274 = r273.hashCode();
    L368:
        int r275 = (((r272 + r274) * 37) + this._event_tracking_id_value) * 37;
        RoomTabItemExtra r276 = this.extra;
        if (r276 == null) goto L371;
        int r277 = r276.hashCode();
    L372:
        int r278 = (r275 + r277) * 37;
        Boolean r279 = this.sharing_gangup_screen;
        if (r279 == null) goto L375;
        int r280 = r279.hashCode();
    L376:
        int r281 = (r278 + r280) * 37;
        V5RecReason r282 = this.rec_reason;
        if (r282 == null) goto L379;
        int r283 = r282.hashCode();
    L380:
        int r284 = (r281 + r283) * 37;
        Long r285 = this.v5_label_id;
        if (r285 == null) goto L383;
        int r286 = r285.hashCode();
    L384:
        int r287 = (r284 + r286) * 37;
        String r288 = this.svga_bg_url;
        if (r288 == null) goto L387;
        int r289 = r288.hashCode();
    L388:
        int r290 = (r287 + r289) * 37;
        String r291 = this.backup_cover;
        if (r291 == null) goto L391;
        int r292 = r291.hashCode();
    L392:
        int r293 = (r290 + r292) * 37;
        String r294 = this.avatar3d;
        if (r294 == null) goto L395;
        r3 = r294.hashCode();
    L395:
        int r295 = ((r293 + r3) * 37) + this.game_play_plugins.hashCode();
        this.hashCode = r295;
        return r295;
    L391:
        r292 = 0;
        goto L392
    L387:
        r289 = 0;
        goto L388
    L383:
        r286 = 0;
        goto L384
    L379:
        r283 = 0;
        goto L380
    L375:
        r280 = 0;
        goto L376
    L371:
        r277 = 0;
        goto L372
    L367:
        r274 = 0;
        goto L368
    L363:
        r271 = 0;
        goto L364
    L359:
        r268 = 0;
        goto L360
    L355:
        r265 = 0;
        goto L356
    L351:
        r262 = 0;
        goto L352
    L347:
        r259 = 0;
        goto L348
    L343:
        r256 = 0;
        goto L344
    L339:
        r253 = 0;
        goto L340
    L335:
        r250 = 0;
        goto L336
    L331:
        r247 = 0;
        goto L332
    L327:
        r244 = 0;
        goto L328
    L323:
        r241 = 0;
        goto L324
    L319:
        r238 = 0;
        goto L320
    L315:
        r235 = 0;
        goto L316
    L311:
        r232 = 0;
        goto L312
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
    L397:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.owner = this.owner.longValue();
        r0.url = this.url;
        r0.name = this.name;
        r0.tags = Internal.copyOf(this.tags);
        r0.player_num = this.player_num.longValue();
        r0.mode = this.mode.longValue();
        r0.gameid = this.gameid;
        r0.label = this.label;
        Builder.access$002(r0, this._label_value);
        r0.song = this.song;
        r0.nick_name = this.nick_name;
        r0.dist = this.dist.longValue();
        r0.is_followed = this.is_followed.booleanValue();
        r0.is_rand_rp = this.is_rand_rp.booleanValue();
        r0.lang = this.lang;
        r0.plugin_type = this.plugin_type.intValue();
        r0.tag_ids = Internal.copyOf(this.tag_ids);
        r0.avartars = Internal.copyOf(this.avartars);
        r0.follow_user = this.follow_user;
        r0.city = this.city;
        r0.city_icon = this.city_icon;
        r0.friend_msg = this.friend_msg;
        r0.text = this.text;
        r0.vcid = this.vcid;
        r0.is_joined = this.is_joined.booleanValue();
        r0.video = this.video.booleanValue();
        r0.video_cover = this.video_cover;
        r0.position = this.position.intValue();
        r0.owner_country = this.owner_country;
        r0.new_label = this.new_label.intValue();
        r0.cover = this.cover;
        r0.all_player_num = this.all_player_num.longValue();
        r0.card_label_msg = this.card_label_msg;
        r0.cover_avatars = Internal.copyOf(this.cover_avatars);
        r0.card_label_icon = this.card_label_icon.intValue();
        r0.bbs_tag = Internal.copyOf(this.bbs_tag);
        r0.plugin_label_msg = this.plugin_label_msg;
        r0.plugin_label_icon = this.plugin_label_icon.intValue();
        r0.location_tude = this.location_tude;
        r0.game_status = this.game_status.intValue();
        r0.free_seat_num = this.free_seat_num.intValue();
        r0.version = this.version.intValue();
        r0.is_city = this.is_city.booleanValue();
        r0.region = this.region;
        r0.country_code = this.country_code;
        r0.content_tag_id = this.content_tag_id.longValue();
        r0.content_tag_name = this.content_tag_name;
        r0.enter_info = this.enter_info;
        r0.birthday = this.birthday;
        r0.sex = this.sex.longValue();
        r0.entrance_icon_url = this.entrance_icon_url;
        r0.entrance_icon_msg = this.entrance_icon_msg;
        r0.recom_tag_id = this.recom_tag_id.longValue();
        r0.mic_connected = this.mic_connected.booleanValue();
        r0.mic_connected_uid = this.mic_connected_uid.longValue();
        r0.mic_connected_avatar = this.mic_connected_avatar;
        r0.text_label = this.text_label.intValue();
        r0.cmember_total = this.cmember_total.longValue();
        r0.cmember_joined = this.cmember_joined.longValue();
        r0.owner_in_room = this.owner_in_room.booleanValue();
        r0.boys_avatar_on_seat = Internal.copyOf(this.boys_avatar_on_seat);
        r0.girls_avatar_on_seat = Internal.copyOf(this.girls_avatar_on_seat);
        r0.cmember_avatars = Internal.copyOf(this.cmember_avatars);
        r0.is_fixed_channel = this.is_fixed_channel.booleanValue();
        r0.on_seat_num = this.on_seat_num.longValue();
        r0.middleware_info = this.middleware_info;
        r0.game_item_head_pic = this.game_item_head_pic;
        r0.game_item_background_pic = this.game_item_background_pic;
        r0.anchor_avatar = this.anchor_avatar;
        r0.join_mic_status = this.join_mic_status.intValue();
        r0.show_player_num = this.show_player_num.longValue();
        r0.user_on_seat = Internal.copyOf(this.user_on_seat);
        r0.biz_strategy_type = this.biz_strategy_type.intValue();
        r0.pking = this.pking.booleanValue();
        r0.cover_video = this.cover_video;
        r0.game_channel_background_pic = this.game_channel_background_pic;
        r0.game_convene_status = this.game_convene_status.intValue();
        r0.messages = Internal.copyOf(this.messages);
        r0.all_seat_num = this.all_seat_num.longValue();
        r0.msg_avatars = Internal.copyOf(this.msg_avatars);
        r0.avatar_on_game_seat = Internal.copyOf(this.avatar_on_game_seat);
        r0.on_game_seat_num = this.on_game_seat_num.longValue();
        r0.all_game_seat_num = this.all_game_seat_num.longValue();
        r0.uid_on_game_seat = Internal.copyOf(this.uid_on_game_seat);
        r0.paid_mode = this.paid_mode.booleanValue();
        r0.cat_id = this.cat_id.intValue();
        r0.radio_rtc = this.radio_rtc.intValue();
        r0.closed_seat_num = this.closed_seat_num.longValue();
        r0.locked_seat_num = this.locked_seat_num.longValue();
        r0.is_same_state = this.is_same_state.booleanValue();
        r0.cinfo = this.cinfo;
        r0.big_style = this.big_style.booleanValue();
        r0.deep_link_label = this.deep_link_label.intValue();
        r0.family_user = this.family_user;
        r0.ktv_av_mode = this.ktv_av_mode.intValue();
        r0.room_style = this.room_style.intValue();
        r0.carousel_icon_url = this.carousel_icon_url;
        r0.gangup_info = this.gangup_info;
        r0.location_province = this.location_province;
        r0.carousel_cover_style = this.carousel_cover_style.intValue();
        r0.is_superior_carousel_anchor = this.is_superior_carousel_anchor.booleanValue();
        r0.current_bg_url = this.current_bg_url;
        r0.duration = this.duration.longValue();
        r0.event_tracking_id = this.event_tracking_id;
        Builder.access$102(r0, this._event_tracking_id_value);
        r0.extra = this.extra;
        r0.sharing_gangup_screen = this.sharing_gangup_screen.booleanValue();
        r0.rec_reason = this.rec_reason;
        r0.v5_label_id = this.v5_label_id.longValue();
        r0.svga_bg_url = this.svga_bg_url;
        r0.backup_cover = this.backup_cover;
        r0.avatar3d = this.avatar3d;
        r0.game_play_plugins = Internal.copyOf(this.game_play_plugins);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
