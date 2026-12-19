package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final Integer DEFAULT_BASE_MSG_MAX_LENGTH = null;
    public static final Boolean DEFAULT_CAN_DIY_PUSH = null;
    public static final Boolean DEFAULT_CAN_GUEST_INPUT = null;
    public static final Boolean DEFAULT_CAN_SHARE_SCREEN = null;
    public static final Boolean DEFAULT_CHANGE_BASE = null;
    public static final Boolean DEFAULT_CHANGE_VOICE_ROOM = null;
    public static final Integer DEFAULT_CHAT_MSG_MAX_LENGTH = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_CREATE_MULTI_VIDEO = null;
    public static final Boolean DEFAULT_FORBID_BASE_GUEST_EMOJI = null;
    public static final Boolean DEFAULT_FORBID_BASE_GUEST_GIF = null;
    public static final Boolean DEFAULT_FORBID_BASE_GUEST_IMAGE = null;
    public static final Boolean DEFAULT_FORBID_BASE_GUEST_JOIN_VOICE = null;
    public static final Boolean DEFAULT_FORBID_BASE_GUEST_PKGAME = null;
    public static final Boolean DEFAULT_FORBID_VOICE_GUEST_EMOJI = null;
    public static final Boolean DEFAULT_GRAY_CHANNEL = null;
    public static final Long DEFAULT_GUEST_LIMIT = null;
    public static final Boolean DEFAULT_IS_BGI_SETTING = null;
    public static final Boolean DEFAULT_IS_RADIO_RTC = null;
    public static final Long DEFAULT_MAX_CHANNEL = null;
    public static final Boolean DEFAULT_MODIFY_ROOM_AVATAR_PERMIT = null;
    public static final Long DEFAULT_ONLINE_LIMIT = null;
    public static final Boolean DEFAULT_OWNER_ONMICRO_FIRST = null;
    public static final Integer DEFAULT_RESULT_CONDITION_MIN = null;
    public static final String DEFAULT_ROOMID = "";
    public static final Long DEFAULT_SEND_LIMIT = null;
    public static final Boolean DEFAULT_SHOW_ALBUM = null;
    public static final Boolean DEFAULT_SHOW_BASIC_ACTIVITY_MEDAL = null;
    public static final Boolean DEFAULT_SHOW_BASIC_GRADE_MEDAL = null;
    public static final Boolean DEFAULT_SHOW_CAMERA = null;
    public static final Boolean DEFAULT_SHOW_POTENTIAL_TAB = null;
    public static final Boolean DEFAULT_SHOW_VIDEO = null;
    public static final String DEFAULT_SUB_ROOM = "";
    public static final Boolean DEFAULT_UPGRADE = null;
    public static final Boolean DEFAULT_VIDEO_LOW_END = null;
    public static final Boolean DEFAULT_VIDEO_PERMIT = null;
    public static final Boolean DEFAULT_VOICE_CHAT = null;
    public static final Long DEFAULT_VOICE_GUEST_LIMIT = null;
    public static final Long DEFAULT_VOICE_SEND_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 37)
    public final List<Long> ban_time_selects;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 41)
    public final Integer base_msg_max_length;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 55)
    public final Boolean can_diy_push;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 30)
    public final Boolean can_guest_input;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 63)
    public final Boolean can_share_screen;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final Boolean change_base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Boolean change_voice_room;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 42)
    public final Integer chat_msg_max_length;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 51)
    public final Boolean create_multi_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = TJ.FLAG_FORCESSE2)
    public final Boolean forbid_base_guest_emoji;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Boolean forbid_base_guest_gif;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 33)
    public final Boolean forbid_base_guest_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 35)
    public final Boolean forbid_base_guest_join_voice;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 34)
    public final Boolean forbid_base_guest_pkgame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 36)
    public final Boolean forbid_voice_guest_emoji;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 17)
    public final Boolean gray_channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long guest_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 54)
    public final Boolean is_bgi_setting;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 61)
    public final Boolean is_radio_rtc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long max_channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 62)
    public final Boolean modify_room_avatar_permit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long online_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final Boolean owner_onmicro_first;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final Integer result_condition_min;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Map<Integer, Long> role_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 16)
    public final List<String> room_bg_colors;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String roomid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long send_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean show_album;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.HMS_IS_SPOOF)
    public final Boolean show_basic_activity_medal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final Boolean show_basic_grade_medal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean show_camera;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 64)
    public final Boolean show_potential_tab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 56)
    public final Boolean show_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 50)
    public final String sub_room;

    @WireField(adapter = "net.ihago.channel.srv.mgr.TranscodeList#ADAPTER", tag = 60)
    public final TranscodeList transcode_options;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = BuildConfig.VERSION_CODE)
    public final Boolean upgrade;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 52)
    public final Boolean video_low_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 53)
    public final Boolean video_permit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean voice_chat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 24)
    public final Long voice_guest_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long voice_send_limit;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public List<Long> ban_time_selects;
        public int base_msg_max_length;
        public boolean can_diy_push;
        public boolean can_guest_input;
        public boolean can_share_screen;
        public boolean change_base;
        public boolean change_voice_room;
        public int chat_msg_max_length;
        public String cid;
        public boolean create_multi_video;
        public boolean forbid_base_guest_emoji;
        public boolean forbid_base_guest_gif;
        public boolean forbid_base_guest_image;
        public boolean forbid_base_guest_join_voice;
        public boolean forbid_base_guest_pkgame;
        public boolean forbid_voice_guest_emoji;
        public boolean gray_channel;
        public long guest_limit;
        public boolean is_bgi_setting;
        public boolean is_radio_rtc;
        public long max_channel;
        public boolean modify_room_avatar_permit;
        public long online_limit;
        public boolean owner_onmicro_first;
        public Result result;
        public int result_condition_min;
        public Map<Integer, Long> role_limit;
        public List<String> room_bg_colors;
        public String roomid;
        public long send_limit;
        public boolean show_album;
        public boolean show_basic_activity_medal;
        public boolean show_basic_grade_medal;
        public boolean show_camera;
        public boolean show_potential_tab;
        public boolean show_video;
        public String sub_room;
        public TranscodeList transcode_options;
        public boolean upgrade;
        public boolean video_low_end;
        public boolean video_permit;
        public boolean voice_chat;
        public long voice_guest_limit;
        public long voice_send_limit;

        public Builder() {
            this.role_limit = Internal.newMutableMap();
            this.room_bg_colors = Internal.newMutableList();
            this.ban_time_selects = Internal.newMutableList();
        }

        public Builder ban_time_selects(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.ban_time_selects = r1;
            return this;
        }

        public Builder base_msg_max_length(Integer r1) {
            this.base_msg_max_length = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this, super.buildUnknownFields());
        }

        public Builder can_diy_push(Boolean r1) {
            this.can_diy_push = r1.booleanValue();
            return this;
        }

        public Builder can_guest_input(Boolean r1) {
            this.can_guest_input = r1.booleanValue();
            return this;
        }

        public Builder can_share_screen(Boolean r1) {
            this.can_share_screen = r1.booleanValue();
            return this;
        }

        public Builder change_base(Boolean r1) {
            this.change_base = r1.booleanValue();
            return this;
        }

        public Builder change_voice_room(Boolean r1) {
            this.change_voice_room = r1.booleanValue();
            return this;
        }

        public Builder chat_msg_max_length(Integer r1) {
            this.chat_msg_max_length = r1.intValue();
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder create_multi_video(Boolean r1) {
            this.create_multi_video = r1.booleanValue();
            return this;
        }

        public Builder forbid_base_guest_emoji(Boolean r1) {
            this.forbid_base_guest_emoji = r1.booleanValue();
            return this;
        }

        public Builder forbid_base_guest_gif(Boolean r1) {
            this.forbid_base_guest_gif = r1.booleanValue();
            return this;
        }

        public Builder forbid_base_guest_image(Boolean r1) {
            this.forbid_base_guest_image = r1.booleanValue();
            return this;
        }

        public Builder forbid_base_guest_join_voice(Boolean r1) {
            this.forbid_base_guest_join_voice = r1.booleanValue();
            return this;
        }

        public Builder forbid_base_guest_pkgame(Boolean r1) {
            this.forbid_base_guest_pkgame = r1.booleanValue();
            return this;
        }

        public Builder forbid_voice_guest_emoji(Boolean r1) {
            this.forbid_voice_guest_emoji = r1.booleanValue();
            return this;
        }

        public Builder gray_channel(Boolean r1) {
            this.gray_channel = r1.booleanValue();
            return this;
        }

        public Builder guest_limit(Long r3) {
            this.guest_limit = r3.longValue();
            return this;
        }

        public Builder is_bgi_setting(Boolean r1) {
            this.is_bgi_setting = r1.booleanValue();
            return this;
        }

        public Builder is_radio_rtc(Boolean r1) {
            this.is_radio_rtc = r1.booleanValue();
            return this;
        }

        public Builder max_channel(Long r3) {
            this.max_channel = r3.longValue();
            return this;
        }

        public Builder modify_room_avatar_permit(Boolean r1) {
            this.modify_room_avatar_permit = r1.booleanValue();
            return this;
        }

        public Builder online_limit(Long r3) {
            this.online_limit = r3.longValue();
            return this;
        }

        public Builder owner_onmicro_first(Boolean r1) {
            this.owner_onmicro_first = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder result_condition_min(Integer r1) {
            this.result_condition_min = r1.intValue();
            return this;
        }

        public Builder role_limit(Map<Integer, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.role_limit = r1;
            return this;
        }

        public Builder room_bg_colors(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.room_bg_colors = r1;
            return this;
        }

        public Builder roomid(String r1) {
            this.roomid = r1;
            return this;
        }

        public Builder send_limit(Long r3) {
            this.send_limit = r3.longValue();
            return this;
        }

        public Builder show_album(Boolean r1) {
            this.show_album = r1.booleanValue();
            return this;
        }

        public Builder show_basic_activity_medal(Boolean r1) {
            this.show_basic_activity_medal = r1.booleanValue();
            return this;
        }

        public Builder show_basic_grade_medal(Boolean r1) {
            this.show_basic_grade_medal = r1.booleanValue();
            return this;
        }

        public Builder show_camera(Boolean r1) {
            this.show_camera = r1.booleanValue();
            return this;
        }

        public Builder show_potential_tab(Boolean r1) {
            this.show_potential_tab = r1.booleanValue();
            return this;
        }

        public Builder show_video(Boolean r1) {
            this.show_video = r1.booleanValue();
            return this;
        }

        public Builder sub_room(String r1) {
            this.sub_room = r1;
            return this;
        }

        public Builder transcode_options(TranscodeList r1) {
            this.transcode_options = r1;
            return this;
        }

        public Builder upgrade(Boolean r1) {
            this.upgrade = r1.booleanValue();
            return this;
        }

        public Builder video_low_end(Boolean r1) {
            this.video_low_end = r1.booleanValue();
            return this;
        }

        public Builder video_permit(Boolean r1) {
            this.video_permit = r1.booleanValue();
            return this;
        }

        public Builder voice_chat(Boolean r1) {
            this.voice_chat = r1.booleanValue();
            return this;
        }

        public Builder voice_guest_limit(Long r3) {
            this.voice_guest_limit = r3.longValue();
            return this;
        }

        public Builder voice_send_limit(Long r3) {
            this.voice_send_limit = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MAX_CHANNEL = 0L;
        DEFAULT_SEND_LIMIT = 0L;
        DEFAULT_GUEST_LIMIT = 0L;
        DEFAULT_ONLINE_LIMIT = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_VOICE_CHAT = r1;
        DEFAULT_GRAY_CHANNEL = r1;
        DEFAULT_SHOW_ALBUM = r1;
        DEFAULT_SHOW_CAMERA = r1;
        DEFAULT_CHANGE_VOICE_ROOM = r1;
        DEFAULT_VOICE_SEND_LIMIT = 0L;
        DEFAULT_VOICE_GUEST_LIMIT = 0L;
        DEFAULT_RESULT_CONDITION_MIN = 0;
        DEFAULT_OWNER_ONMICRO_FIRST = r1;
        DEFAULT_CHANGE_BASE = r1;
        DEFAULT_SHOW_BASIC_GRADE_MEDAL = r1;
        DEFAULT_SHOW_BASIC_ACTIVITY_MEDAL = r1;
        DEFAULT_CAN_GUEST_INPUT = r1;
        DEFAULT_FORBID_BASE_GUEST_GIF = r1;
        DEFAULT_FORBID_BASE_GUEST_EMOJI = r1;
        DEFAULT_FORBID_BASE_GUEST_IMAGE = r1;
        DEFAULT_FORBID_BASE_GUEST_PKGAME = r1;
        DEFAULT_FORBID_BASE_GUEST_JOIN_VOICE = r1;
        DEFAULT_FORBID_VOICE_GUEST_EMOJI = r1;
        DEFAULT_UPGRADE = r1;
        DEFAULT_BASE_MSG_MAX_LENGTH = 0;
        DEFAULT_CHAT_MSG_MAX_LENGTH = 0;
        DEFAULT_CREATE_MULTI_VIDEO = r1;
        DEFAULT_VIDEO_LOW_END = r1;
        DEFAULT_VIDEO_PERMIT = r1;
        DEFAULT_IS_BGI_SETTING = r1;
        DEFAULT_CAN_DIY_PUSH = r1;
        DEFAULT_SHOW_VIDEO = r1;
        DEFAULT_IS_RADIO_RTC = r1;
        DEFAULT_MODIFY_ROOM_AVATAR_PERMIT = r1;
        DEFAULT_CAN_SHARE_SCREEN = r1;
        DEFAULT_SHOW_POTENTIAL_TAB = r1;
    }

    public GetConfigRes(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r3.result;
        this.max_channel = Long.valueOf(r3.max_channel);
        this.send_limit = Long.valueOf(r3.send_limit);
        this.guest_limit = Long.valueOf(r3.guest_limit);
        this.online_limit = Long.valueOf(r3.online_limit);
        this.role_limit = Internal.immutableCopyOf("role_limit", r3.role_limit);
        this.voice_chat = Boolean.valueOf(r3.voice_chat);
        this.room_bg_colors = Internal.immutableCopyOf("room_bg_colors", r3.room_bg_colors);
        this.gray_channel = Boolean.valueOf(r3.gray_channel);
        this.cid = r3.cid;
        this.roomid = r3.roomid;
        this.show_album = Boolean.valueOf(r3.show_album);
        this.show_camera = Boolean.valueOf(r3.show_camera);
        this.change_voice_room = Boolean.valueOf(r3.change_voice_room);
        this.voice_send_limit = Long.valueOf(r3.voice_send_limit);
        this.voice_guest_limit = Long.valueOf(r3.voice_guest_limit);
        this.result_condition_min = Integer.valueOf(r3.result_condition_min);
        this.owner_onmicro_first = Boolean.valueOf(r3.owner_onmicro_first);
        this.change_base = Boolean.valueOf(r3.change_base);
        this.show_basic_grade_medal = Boolean.valueOf(r3.show_basic_grade_medal);
        this.show_basic_activity_medal = Boolean.valueOf(r3.show_basic_activity_medal);
        this.can_guest_input = Boolean.valueOf(r3.can_guest_input);
        this.forbid_base_guest_gif = Boolean.valueOf(r3.forbid_base_guest_gif);
        this.forbid_base_guest_emoji = Boolean.valueOf(r3.forbid_base_guest_emoji);
        this.forbid_base_guest_image = Boolean.valueOf(r3.forbid_base_guest_image);
        this.forbid_base_guest_pkgame = Boolean.valueOf(r3.forbid_base_guest_pkgame);
        this.forbid_base_guest_join_voice = Boolean.valueOf(r3.forbid_base_guest_join_voice);
        this.forbid_voice_guest_emoji = Boolean.valueOf(r3.forbid_voice_guest_emoji);
        this.ban_time_selects = Internal.immutableCopyOf("ban_time_selects", r3.ban_time_selects);
        this.upgrade = Boolean.valueOf(r3.upgrade);
        this.base_msg_max_length = Integer.valueOf(r3.base_msg_max_length);
        this.chat_msg_max_length = Integer.valueOf(r3.chat_msg_max_length);
        this.sub_room = r3.sub_room;
        this.create_multi_video = Boolean.valueOf(r3.create_multi_video);
        this.video_low_end = Boolean.valueOf(r3.video_low_end);
        this.video_permit = Boolean.valueOf(r3.video_permit);
        this.is_bgi_setting = Boolean.valueOf(r3.is_bgi_setting);
        this.can_diy_push = Boolean.valueOf(r3.can_diy_push);
        this.show_video = Boolean.valueOf(r3.show_video);
        this.transcode_options = r3.transcode_options;
        this.is_radio_rtc = Boolean.valueOf(r3.is_radio_rtc);
        this.modify_room_avatar_permit = Boolean.valueOf(r3.modify_room_avatar_permit);
        this.can_share_screen = Boolean.valueOf(r3.can_share_screen);
        this.show_potential_tab = Boolean.valueOf(r3.show_potential_tab);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L99:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L99;
        if (Internal.equals(this.max_channel, r6.max_channel) == false) goto L99;
        if (Internal.equals(this.send_limit, r6.send_limit) == false) goto L99;
        if (Internal.equals(this.guest_limit, r6.guest_limit) == false) goto L99;
        if (Internal.equals(this.online_limit, r6.online_limit) == false) goto L99;
        if (this.role_limit.equals(r6.role_limit) == false) goto L99;
        if (Internal.equals(this.voice_chat, r6.voice_chat) == false) goto L99;
        if (this.room_bg_colors.equals(r6.room_bg_colors) == false) goto L99;
        if (Internal.equals(this.gray_channel, r6.gray_channel) == false) goto L99;
        if (Internal.equals(this.cid, r6.cid) == false) goto L99;
        if (Internal.equals(this.roomid, r6.roomid) == false) goto L99;
        if (Internal.equals(this.show_album, r6.show_album) == false) goto L99;
        if (Internal.equals(this.show_camera, r6.show_camera) == false) goto L99;
        if (Internal.equals(this.change_voice_room, r6.change_voice_room) == false) goto L99;
        if (Internal.equals(this.voice_send_limit, r6.voice_send_limit) == false) goto L99;
        if (Internal.equals(this.voice_guest_limit, r6.voice_guest_limit) == false) goto L99;
        if (Internal.equals(this.result_condition_min, r6.result_condition_min) == false) goto L99;
        if (Internal.equals(this.owner_onmicro_first, r6.owner_onmicro_first) == false) goto L99;
        if (Internal.equals(this.change_base, r6.change_base) == false) goto L99;
        if (Internal.equals(this.show_basic_grade_medal, r6.show_basic_grade_medal) == false) goto L99;
        if (Internal.equals(this.show_basic_activity_medal, r6.show_basic_activity_medal) == false) goto L99;
        if (Internal.equals(this.can_guest_input, r6.can_guest_input) == false) goto L99;
        if (Internal.equals(this.forbid_base_guest_gif, r6.forbid_base_guest_gif) == false) goto L99;
        if (Internal.equals(this.forbid_base_guest_emoji, r6.forbid_base_guest_emoji) == false) goto L99;
        if (Internal.equals(this.forbid_base_guest_image, r6.forbid_base_guest_image) == false) goto L99;
        if (Internal.equals(this.forbid_base_guest_pkgame, r6.forbid_base_guest_pkgame) == false) goto L99;
        if (Internal.equals(this.forbid_base_guest_join_voice, r6.forbid_base_guest_join_voice) == false) goto L99;
        if (Internal.equals(this.forbid_voice_guest_emoji, r6.forbid_voice_guest_emoji) == false) goto L99;
        if (this.ban_time_selects.equals(r6.ban_time_selects) == false) goto L99;
        if (Internal.equals(this.upgrade, r6.upgrade) == false) goto L99;
        if (Internal.equals(this.base_msg_max_length, r6.base_msg_max_length) == false) goto L99;
        if (Internal.equals(this.chat_msg_max_length, r6.chat_msg_max_length) == false) goto L99;
        if (Internal.equals(this.sub_room, r6.sub_room) == false) goto L99;
        if (Internal.equals(this.create_multi_video, r6.create_multi_video) == false) goto L99;
        if (Internal.equals(this.video_low_end, r6.video_low_end) == false) goto L99;
        if (Internal.equals(this.video_permit, r6.video_permit) == false) goto L99;
        if (Internal.equals(this.is_bgi_setting, r6.is_bgi_setting) == false) goto L99;
        if (Internal.equals(this.can_diy_push, r6.can_diy_push) == false) goto L99;
        if (Internal.equals(this.show_video, r6.show_video) == false) goto L99;
        if (Internal.equals(this.transcode_options, r6.transcode_options) == false) goto L99;
        if (Internal.equals(this.is_radio_rtc, r6.is_radio_rtc) == false) goto L99;
        if (Internal.equals(this.modify_room_avatar_permit, r6.modify_room_avatar_permit) == false) goto L99;
        if (Internal.equals(this.can_share_screen, r6.can_share_screen) == false) goto L99;
        if (Internal.equals(this.show_potential_tab, r6.show_potential_tab) == false) goto L99;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L169;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.max_channel;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.send_limit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.guest_limit;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.online_limit;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.role_limit.hashCode()) * 37;
        Boolean r18 = this.voice_chat;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.room_bg_colors.hashCode()) * 37;
        Boolean r21 = this.gray_channel;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.cid;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.roomid;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Boolean r30 = this.show_album;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.show_camera;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Boolean r36 = this.change_voice_room;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.voice_send_limit;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.voice_guest_limit;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Integer r45 = this.result_condition_min;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Boolean r48 = this.owner_onmicro_first;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Boolean r51 = this.change_base;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Boolean r54 = this.show_basic_grade_medal;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Boolean r57 = this.show_basic_activity_medal;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        Boolean r60 = this.can_guest_input;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Boolean r63 = this.forbid_base_guest_gif;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Boolean r66 = this.forbid_base_guest_emoji;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Boolean r69 = this.forbid_base_guest_image;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        Boolean r72 = this.forbid_base_guest_pkgame;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        Boolean r75 = this.forbid_base_guest_join_voice;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        Boolean r78 = this.forbid_voice_guest_emoji;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (((r77 + r79) * 37) + this.ban_time_selects.hashCode()) * 37;
        Boolean r81 = this.upgrade;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        Integer r84 = this.base_msg_max_length;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        Integer r87 = this.chat_msg_max_length;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (r86 + r88) * 37;
        String r90 = this.sub_room;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (r89 + r91) * 37;
        Boolean r93 = this.create_multi_video;
        if (r93 == null) goto L127;
        int r94 = r93.hashCode();
    L128:
        int r95 = (r92 + r94) * 37;
        Boolean r96 = this.video_low_end;
        if (r96 == null) goto L131;
        int r97 = r96.hashCode();
    L132:
        int r98 = (r95 + r97) * 37;
        Boolean r99 = this.video_permit;
        if (r99 == null) goto L135;
        int r100 = r99.hashCode();
    L136:
        int r101 = (r98 + r100) * 37;
        Boolean r102 = this.is_bgi_setting;
        if (r102 == null) goto L139;
        int r103 = r102.hashCode();
    L140:
        int r104 = (r101 + r103) * 37;
        Boolean r105 = this.can_diy_push;
        if (r105 == null) goto L143;
        int r106 = r105.hashCode();
    L144:
        int r107 = (r104 + r106) * 37;
        Boolean r108 = this.show_video;
        if (r108 == null) goto L147;
        int r109 = r108.hashCode();
    L148:
        int r110 = (r107 + r109) * 37;
        TranscodeList r111 = this.transcode_options;
        if (r111 == null) goto L151;
        int r112 = r111.hashCode();
    L152:
        int r113 = (r110 + r112) * 37;
        Boolean r114 = this.is_radio_rtc;
        if (r114 == null) goto L155;
        int r115 = r114.hashCode();
    L156:
        int r116 = (r113 + r115) * 37;
        Boolean r117 = this.modify_room_avatar_permit;
        if (r117 == null) goto L159;
        int r118 = r117.hashCode();
    L160:
        int r119 = (r116 + r118) * 37;
        Boolean r120 = this.can_share_screen;
        if (r120 == null) goto L163;
        int r121 = r120.hashCode();
    L164:
        int r122 = (r119 + r121) * 37;
        Boolean r123 = this.show_potential_tab;
        if (r123 == null) goto L167;
        r3 = r123.hashCode();
    L167:
        int r124 = r122 + r3;
        this.hashCode = r124;
        return r124;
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
    L169:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.max_channel = this.max_channel.longValue();
        r0.send_limit = this.send_limit.longValue();
        r0.guest_limit = this.guest_limit.longValue();
        r0.online_limit = this.online_limit.longValue();
        r0.role_limit = Internal.copyOf(this.role_limit);
        r0.voice_chat = this.voice_chat.booleanValue();
        r0.room_bg_colors = Internal.copyOf(this.room_bg_colors);
        r0.gray_channel = this.gray_channel.booleanValue();
        r0.cid = this.cid;
        r0.roomid = this.roomid;
        r0.show_album = this.show_album.booleanValue();
        r0.show_camera = this.show_camera.booleanValue();
        r0.change_voice_room = this.change_voice_room.booleanValue();
        r0.voice_send_limit = this.voice_send_limit.longValue();
        r0.voice_guest_limit = this.voice_guest_limit.longValue();
        r0.result_condition_min = this.result_condition_min.intValue();
        r0.owner_onmicro_first = this.owner_onmicro_first.booleanValue();
        r0.change_base = this.change_base.booleanValue();
        r0.show_basic_grade_medal = this.show_basic_grade_medal.booleanValue();
        r0.show_basic_activity_medal = this.show_basic_activity_medal.booleanValue();
        r0.can_guest_input = this.can_guest_input.booleanValue();
        r0.forbid_base_guest_gif = this.forbid_base_guest_gif.booleanValue();
        r0.forbid_base_guest_emoji = this.forbid_base_guest_emoji.booleanValue();
        r0.forbid_base_guest_image = this.forbid_base_guest_image.booleanValue();
        r0.forbid_base_guest_pkgame = this.forbid_base_guest_pkgame.booleanValue();
        r0.forbid_base_guest_join_voice = this.forbid_base_guest_join_voice.booleanValue();
        r0.forbid_voice_guest_emoji = this.forbid_voice_guest_emoji.booleanValue();
        r0.ban_time_selects = Internal.copyOf(this.ban_time_selects);
        r0.upgrade = this.upgrade.booleanValue();
        r0.base_msg_max_length = this.base_msg_max_length.intValue();
        r0.chat_msg_max_length = this.chat_msg_max_length.intValue();
        r0.sub_room = this.sub_room;
        r0.create_multi_video = this.create_multi_video.booleanValue();
        r0.video_low_end = this.video_low_end.booleanValue();
        r0.video_permit = this.video_permit.booleanValue();
        r0.is_bgi_setting = this.is_bgi_setting.booleanValue();
        r0.can_diy_push = this.can_diy_push.booleanValue();
        r0.show_video = this.show_video.booleanValue();
        r0.transcode_options = this.transcode_options;
        r0.is_radio_rtc = this.is_radio_rtc.booleanValue();
        r0.modify_room_avatar_permit = this.modify_room_avatar_permit.booleanValue();
        r0.can_share_screen = this.can_share_screen.booleanValue();
        r0.show_potential_tab = this.show_potential_tab.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
