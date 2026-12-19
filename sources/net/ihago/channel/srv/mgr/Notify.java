package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class Notify extends AndroidMessage<Notify, Builder> {
    public static final ProtoAdapter<Notify> ADAPTER = null;
    public static final Parcelable.Creator<Notify> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_GIFT_TRANS_TOKEN = "";
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyRemindPlayerEnter#ADAPTER", tag = 60)
    public final NotifyRemindPlayerEnter RemindPlayerEnter;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyAcceptJoinMic#ADAPTER", tag = 67)
    public final NotifyAcceptJoinMic accept_join_mic;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyBanned#ADAPTER", tag = 11)
    public final NotifyBanned banned;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyBgMusic#ADAPTER", tag = 54)
    public final NotifyBgMusic bg_music;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyChangeJoinMicType#ADAPTER", tag = 64)
    public final NotifyChangeJoinMicType change_join_mic_type;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyChangeJoinMode#ADAPTER", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final NotifyChangeJoinMode change_join_mode;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyChangeSeat#ADAPTER", tag = 37)
    public final NotifyChangeSeat change_seat;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyChannelLock#ADAPTER", tag = 42)
    public final NotifyChannelLock channel_lock;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyChannelRoomPartyEntry#ADAPTER", tag = 71)
    public final NotifyChannelRoomPartyEntry channel_room_party_entry;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyChannelUpgrade#ADAPTER", tag = 51)
    public final NotifyChannelUpgrade channel_upgrade;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cid;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyCloseJoinMic#ADAPTER", tag = 65)
    public final NotifyCloseJoinMic close_join_mic;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyCloseRoom#ADAPTER", tag = 72)
    public final NotifyCloseRoom close_room;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyEnter#ADAPTER", tag = 20)
    public final NotifyEnter enter;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyRadioStation#ADAPTER", tag = 48)
    public final NotifyRadioStation enter_radio;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyExecuteEnter#ADAPTER", tag = 47)
    public final NotifyExecuteEnter execute_enter;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyForbidAgeOpenCamera#ADAPTER", tag = ModuleDescriptor.MODULE_VERSION)
    public final NotifyForbidAgeOpenCamera forbid_age;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyForceLeave#ADAPTER", tag = 57)
    public final NotifyForceLeave force_leave;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyFreeSitdownApply#ADAPTER", tag = 79)
    public final NotifyFreeSitdownApply free_sitdown_apply;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyGameFinish#ADAPTER", tag = 45)
    public final NotifyGameFinish game_finish;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String gift_trans_token;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyGlobalLeave#ADAPTER", tag = 56)
    public final NotifyGlobalLeave global_leave;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyChannelBanned#ADAPTER", tag = 14)
    public final NotifyChannelBanned group_banned;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyInviteJoinMic#ADAPTER", tag = 66)
    public final NotifyInviteJoinMic invite_join_mic;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyJoinMicBalanceBelow#ADAPTER", tag = 77)
    public final NotifyJoinMicBalanceBelow join_mic_balance_below;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyJoinMicPriceChange#ADAPTER", tag = 78)
    public final NotifyJoinMicPriceChange join_mic_price_change;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyJoinMicQueue#ADAPTER", tag = 62)
    public final NotifyJoinMicQueue join_mic_queue;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyKickOff#ADAPTER", tag = 13)
    public final NotifyKickOff kick_off;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyKTVStatus#ADAPTER", tag = 50)
    public final NotifyKTVStatus ktv_status;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyLeave#ADAPTER", tag = 21)
    public final NotifyLeave leave;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyLoadPlugin#ADAPTER", tag = 16)
    public final NotifyLoadPlugin load_plugin;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyLockAllSeats#ADAPTER", tag = 59)
    public final NotifyLockAllSeats lock_all_seats;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyLockSeat#ADAPTER", tag = 35)
    public final NotifyLockSeat lock_seat;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyNewBackground#ADAPTER", tag = 39)
    public final NotifyNewBackground new_background;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyARGift#ADAPTER", tag = 61)
    public final NotifyARGift notify_ar_gift;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyOnlines#ADAPTER", tag = 10)
    public final NotifyOnlines onlines;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyOnlinesDisplay#ADAPTER", tag = 80)
    public final NotifyOnlinesDisplay onlines_display;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyOpenVoiceChat#ADAPTER", tag = 41)
    public final NotifyOpenVoiceChat open_voice_chat;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyProbe#ADAPTER", tag = 18)
    public final NotifyProbe probe;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyReady#ADAPTER", tag = 43)
    public final NotifyReady ready;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyReceiveMsg#ADAPTER", tag = 12)
    public final NotifyReceiveMsg receive_msg;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyRejectJoinMic#ADAPTER", tag = 68)
    public final NotifyRejectJoinMic reject_join_mic;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyRoomAnchorTextMsg#ADAPTER", tag = 69)
    public final NotifyRoomAnchorTextMsg room_anchor_msg;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySeat#ADAPTER", tag = 15)
    public final NotifySeat seat;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySeatPattern#ADAPTER", tag = 76)
    public final NotifySeatPattern seat_pattern;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySetBackground#ADAPTER", tag = 38)
    public final NotifySetBackground set_background;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySetMic#ADAPTER", tag = 36)
    public final NotifySetMic set_mic;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySetPartyBackground#ADAPTER", tag = 53)
    public final NotifySetPartyBackground set_party_background;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySetVideo#ADAPTER", tag = 58)
    public final NotifySetVideo set_video;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySitDown#ADAPTER", tag = 30)
    public final NotifySitDown sit_down;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySitDownPlzAccept#ADAPTER", tag = 33)
    public final NotifySitDownPlzAccept sit_down_plz_accept;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySitdownApplyListChange#ADAPTER", tag = 73)
    public final NotifySitdownApplyListChange sitdown_apply_list_change;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySitdownApplyResult#ADAPTER", tag = 74)
    public final NotifySitdownApplyResult sitdown_apply_result;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySitdownPlz#ADAPTER", tag = TJ.FLAG_FORCESSE2)
    public final NotifySitdownPlz sitdown_plz;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySitdownRemind#ADAPTER", tag = 75)
    public final NotifySitdownRemind sitdown_remind;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyStandUp#ADAPTER", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final NotifyStandUp stand_up;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyStandUpPlz#ADAPTER", tag = 34)
    public final NotifyStandUpPlz stand_up_plz;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyStartGame#ADAPTER", tag = 44)
    public final NotifyStartGame start_game;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyStartJoinMic#ADAPTER", tag = 63)
    public final NotifyStartJoinMic start_join_mic;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifySwitchLbs#ADAPTER", tag = 52)
    public final NotifySwitchLbs switch_lbs;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyUnlockSeat#ADAPTER", tag = BuildConfig.VERSION_CODE)
    public final NotifyUnlockSeat unlock_seat;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyUpdateBgMusicSetting#ADAPTER", tag = 55)
    public final NotifyUpdateBgMusicSetting update_music_setting;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> uris;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NotifyVideoStatus#ADAPTER", tag = 49)
    public final NotifyVideoStatus video_status;

    public static final class Builder extends Message.Builder<Notify, Builder> {
        public NotifyRemindPlayerEnter RemindPlayerEnter;
        public NotifyAcceptJoinMic accept_join_mic;
        public NotifyBanned banned;
        public NotifyBgMusic bg_music;
        public NotifyChangeJoinMicType change_join_mic_type;
        public NotifyChangeJoinMode change_join_mode;
        public NotifyChangeSeat change_seat;
        public NotifyChannelLock channel_lock;
        public NotifyChannelRoomPartyEntry channel_room_party_entry;
        public NotifyChannelUpgrade channel_upgrade;
        public String cid;
        public NotifyCloseJoinMic close_join_mic;
        public NotifyCloseRoom close_room;
        public NotifyEnter enter;
        public NotifyRadioStation enter_radio;
        public NotifyExecuteEnter execute_enter;
        public NotifyForbidAgeOpenCamera forbid_age;
        public NotifyForceLeave force_leave;
        public NotifyFreeSitdownApply free_sitdown_apply;
        public NotifyGameFinish game_finish;
        public String gift_trans_token;
        public NotifyGlobalLeave global_leave;
        public NotifyChannelBanned group_banned;
        public Header header;
        public NotifyInviteJoinMic invite_join_mic;
        public NotifyJoinMicBalanceBelow join_mic_balance_below;
        public NotifyJoinMicPriceChange join_mic_price_change;
        public NotifyJoinMicQueue join_mic_queue;
        public NotifyKickOff kick_off;
        public NotifyKTVStatus ktv_status;
        public NotifyLeave leave;
        public NotifyLoadPlugin load_plugin;
        public NotifyLockAllSeats lock_all_seats;
        public NotifyLockSeat lock_seat;
        public NotifyNewBackground new_background;
        public NotifyARGift notify_ar_gift;
        public NotifyOnlines onlines;
        public NotifyOnlinesDisplay onlines_display;
        public NotifyOpenVoiceChat open_voice_chat;
        public NotifyProbe probe;
        public NotifyReady ready;
        public NotifyReceiveMsg receive_msg;
        public NotifyRejectJoinMic reject_join_mic;
        public NotifyRoomAnchorTextMsg room_anchor_msg;
        public NotifySeat seat;
        public NotifySeatPattern seat_pattern;
        public NotifySetBackground set_background;
        public NotifySetMic set_mic;
        public NotifySetPartyBackground set_party_background;
        public NotifySetVideo set_video;
        public NotifySitDown sit_down;
        public NotifySitDownPlzAccept sit_down_plz_accept;
        public NotifySitdownApplyListChange sitdown_apply_list_change;
        public NotifySitdownApplyResult sitdown_apply_result;
        public NotifySitdownPlz sitdown_plz;
        public NotifySitdownRemind sitdown_remind;
        public NotifyStandUp stand_up;
        public NotifyStandUpPlz stand_up_plz;
        public NotifyStartGame start_game;
        public NotifyStartJoinMic start_join_mic;
        public NotifySwitchLbs switch_lbs;
        public NotifyUnlockSeat unlock_seat;
        public NotifyUpdateBgMusicSetting update_music_setting;
        public int uri;
        public List<Integer> uris;
        public NotifyVideoStatus video_status;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        public Builder RemindPlayerEnter(NotifyRemindPlayerEnter r1) {
            this.RemindPlayerEnter = r1;
            return this;
        }

        public Builder accept_join_mic(NotifyAcceptJoinMic r1) {
            this.accept_join_mic = r1;
            return this;
        }

        public Builder banned(NotifyBanned r1) {
            this.banned = r1;
            return this;
        }

        public Builder bg_music(NotifyBgMusic r1) {
            this.bg_music = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Notify build() {
            return new Notify(this, super.buildUnknownFields());
        }

        public Builder change_join_mic_type(NotifyChangeJoinMicType r1) {
            this.change_join_mic_type = r1;
            return this;
        }

        public Builder change_join_mode(NotifyChangeJoinMode r1) {
            this.change_join_mode = r1;
            return this;
        }

        public Builder change_seat(NotifyChangeSeat r1) {
            this.change_seat = r1;
            return this;
        }

        public Builder channel_lock(NotifyChannelLock r1) {
            this.channel_lock = r1;
            return this;
        }

        public Builder channel_room_party_entry(NotifyChannelRoomPartyEntry r1) {
            this.channel_room_party_entry = r1;
            return this;
        }

        public Builder channel_upgrade(NotifyChannelUpgrade r1) {
            this.channel_upgrade = r1;
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder close_join_mic(NotifyCloseJoinMic r1) {
            this.close_join_mic = r1;
            return this;
        }

        public Builder close_room(NotifyCloseRoom r1) {
            this.close_room = r1;
            return this;
        }

        public Builder enter(NotifyEnter r1) {
            this.enter = r1;
            return this;
        }

        public Builder enter_radio(NotifyRadioStation r1) {
            this.enter_radio = r1;
            return this;
        }

        public Builder execute_enter(NotifyExecuteEnter r1) {
            this.execute_enter = r1;
            return this;
        }

        public Builder forbid_age(NotifyForbidAgeOpenCamera r1) {
            this.forbid_age = r1;
            return this;
        }

        public Builder force_leave(NotifyForceLeave r1) {
            this.force_leave = r1;
            return this;
        }

        public Builder free_sitdown_apply(NotifyFreeSitdownApply r1) {
            this.free_sitdown_apply = r1;
            return this;
        }

        public Builder game_finish(NotifyGameFinish r1) {
            this.game_finish = r1;
            return this;
        }

        public Builder gift_trans_token(String r1) {
            this.gift_trans_token = r1;
            return this;
        }

        public Builder global_leave(NotifyGlobalLeave r1) {
            this.global_leave = r1;
            return this;
        }

        public Builder group_banned(NotifyChannelBanned r1) {
            this.group_banned = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder invite_join_mic(NotifyInviteJoinMic r1) {
            this.invite_join_mic = r1;
            return this;
        }

        public Builder join_mic_balance_below(NotifyJoinMicBalanceBelow r1) {
            this.join_mic_balance_below = r1;
            return this;
        }

        public Builder join_mic_price_change(NotifyJoinMicPriceChange r1) {
            this.join_mic_price_change = r1;
            return this;
        }

        public Builder join_mic_queue(NotifyJoinMicQueue r1) {
            this.join_mic_queue = r1;
            return this;
        }

        public Builder kick_off(NotifyKickOff r1) {
            this.kick_off = r1;
            return this;
        }

        public Builder ktv_status(NotifyKTVStatus r1) {
            this.ktv_status = r1;
            return this;
        }

        public Builder leave(NotifyLeave r1) {
            this.leave = r1;
            return this;
        }

        public Builder load_plugin(NotifyLoadPlugin r1) {
            this.load_plugin = r1;
            return this;
        }

        public Builder lock_all_seats(NotifyLockAllSeats r1) {
            this.lock_all_seats = r1;
            return this;
        }

        public Builder lock_seat(NotifyLockSeat r1) {
            this.lock_seat = r1;
            return this;
        }

        public Builder new_background(NotifyNewBackground r1) {
            this.new_background = r1;
            return this;
        }

        public Builder notify_ar_gift(NotifyARGift r1) {
            this.notify_ar_gift = r1;
            return this;
        }

        public Builder onlines(NotifyOnlines r1) {
            this.onlines = r1;
            return this;
        }

        public Builder onlines_display(NotifyOnlinesDisplay r1) {
            this.onlines_display = r1;
            return this;
        }

        public Builder open_voice_chat(NotifyOpenVoiceChat r1) {
            this.open_voice_chat = r1;
            return this;
        }

        public Builder probe(NotifyProbe r1) {
            this.probe = r1;
            return this;
        }

        public Builder ready(NotifyReady r1) {
            this.ready = r1;
            return this;
        }

        public Builder receive_msg(NotifyReceiveMsg r1) {
            this.receive_msg = r1;
            return this;
        }

        public Builder reject_join_mic(NotifyRejectJoinMic r1) {
            this.reject_join_mic = r1;
            return this;
        }

        public Builder room_anchor_msg(NotifyRoomAnchorTextMsg r1) {
            this.room_anchor_msg = r1;
            return this;
        }

        public Builder seat(NotifySeat r1) {
            this.seat = r1;
            return this;
        }

        public Builder seat_pattern(NotifySeatPattern r1) {
            this.seat_pattern = r1;
            return this;
        }

        public Builder set_background(NotifySetBackground r1) {
            this.set_background = r1;
            return this;
        }

        public Builder set_mic(NotifySetMic r1) {
            this.set_mic = r1;
            return this;
        }

        public Builder set_party_background(NotifySetPartyBackground r1) {
            this.set_party_background = r1;
            return this;
        }

        public Builder set_video(NotifySetVideo r1) {
            this.set_video = r1;
            return this;
        }

        public Builder sit_down(NotifySitDown r1) {
            this.sit_down = r1;
            return this;
        }

        public Builder sit_down_plz_accept(NotifySitDownPlzAccept r1) {
            this.sit_down_plz_accept = r1;
            return this;
        }

        public Builder sitdown_apply_list_change(NotifySitdownApplyListChange r1) {
            this.sitdown_apply_list_change = r1;
            return this;
        }

        public Builder sitdown_apply_result(NotifySitdownApplyResult r1) {
            this.sitdown_apply_result = r1;
            return this;
        }

        public Builder sitdown_plz(NotifySitdownPlz r1) {
            this.sitdown_plz = r1;
            return this;
        }

        public Builder sitdown_remind(NotifySitdownRemind r1) {
            this.sitdown_remind = r1;
            return this;
        }

        public Builder stand_up(NotifyStandUp r1) {
            this.stand_up = r1;
            return this;
        }

        public Builder stand_up_plz(NotifyStandUpPlz r1) {
            this.stand_up_plz = r1;
            return this;
        }

        public Builder start_game(NotifyStartGame r1) {
            this.start_game = r1;
            return this;
        }

        public Builder start_join_mic(NotifyStartJoinMic r1) {
            this.start_join_mic = r1;
            return this;
        }

        public Builder switch_lbs(NotifySwitchLbs r1) {
            this.switch_lbs = r1;
            return this;
        }

        public Builder unlock_seat(NotifyUnlockSeat r1) {
            this.unlock_seat = r1;
            return this;
        }

        public Builder update_music_setting(NotifyUpdateBgMusicSetting r1) {
            this.update_music_setting = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }

        public Builder video_status(NotifyVideoStatus r1) {
            this.video_status = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Notify> r0 = ProtoAdapter.newMessageAdapter(Notify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public Notify(Builder r2, ByteString r3) {
        super(ADAPTER, r3);
        this.header = r2.header;
        this.uri = Integer.valueOf(r2.uri);
        this.uris = Internal.immutableCopyOf("uris", r2.uris);
        this.cid = r2.cid;
        this.gift_trans_token = r2.gift_trans_token;
        this.onlines = r2.onlines;
        this.banned = r2.banned;
        this.receive_msg = r2.receive_msg;
        this.kick_off = r2.kick_off;
        this.group_banned = r2.group_banned;
        this.seat = r2.seat;
        this.load_plugin = r2.load_plugin;
        this.probe = r2.probe;
        this.change_join_mode = r2.change_join_mode;
        this.enter = r2.enter;
        this.leave = r2.leave;
        this.sit_down = r2.sit_down;
        this.stand_up = r2.stand_up;
        this.sitdown_plz = r2.sitdown_plz;
        this.sit_down_plz_accept = r2.sit_down_plz_accept;
        this.stand_up_plz = r2.stand_up_plz;
        this.lock_seat = r2.lock_seat;
        this.set_mic = r2.set_mic;
        this.change_seat = r2.change_seat;
        this.set_background = r2.set_background;
        this.new_background = r2.new_background;
        this.unlock_seat = r2.unlock_seat;
        this.open_voice_chat = r2.open_voice_chat;
        this.channel_lock = r2.channel_lock;
        this.ready = r2.ready;
        this.start_game = r2.start_game;
        this.game_finish = r2.game_finish;
        this.execute_enter = r2.execute_enter;
        this.enter_radio = r2.enter_radio;
        this.video_status = r2.video_status;
        this.ktv_status = r2.ktv_status;
        this.channel_upgrade = r2.channel_upgrade;
        this.switch_lbs = r2.switch_lbs;
        this.set_party_background = r2.set_party_background;
        this.bg_music = r2.bg_music;
        this.update_music_setting = r2.update_music_setting;
        this.global_leave = r2.global_leave;
        this.force_leave = r2.force_leave;
        this.set_video = r2.set_video;
        this.lock_all_seats = r2.lock_all_seats;
        this.RemindPlayerEnter = r2.RemindPlayerEnter;
        this.notify_ar_gift = r2.notify_ar_gift;
        this.join_mic_queue = r2.join_mic_queue;
        this.start_join_mic = r2.start_join_mic;
        this.change_join_mic_type = r2.change_join_mic_type;
        this.close_join_mic = r2.close_join_mic;
        this.invite_join_mic = r2.invite_join_mic;
        this.accept_join_mic = r2.accept_join_mic;
        this.reject_join_mic = r2.reject_join_mic;
        this.room_anchor_msg = r2.room_anchor_msg;
        this.forbid_age = r2.forbid_age;
        this.channel_room_party_entry = r2.channel_room_party_entry;
        this.close_room = r2.close_room;
        this.sitdown_apply_list_change = r2.sitdown_apply_list_change;
        this.sitdown_apply_result = r2.sitdown_apply_result;
        this.sitdown_remind = r2.sitdown_remind;
        this.seat_pattern = r2.seat_pattern;
        this.join_mic_balance_below = r2.join_mic_balance_below;
        this.join_mic_price_change = r2.join_mic_price_change;
        this.free_sitdown_apply = r2.free_sitdown_apply;
        this.onlines_display = r2.onlines_display;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Notify) == true) goto L8;
        return false;
    L8:
        Notify r6 = (Notify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L143:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L143;
        if (Internal.equals(this.uri, r6.uri) == false) goto L143;
        if (this.uris.equals(r6.uris) == false) goto L143;
        if (Internal.equals(this.cid, r6.cid) == false) goto L143;
        if (Internal.equals(this.gift_trans_token, r6.gift_trans_token) == false) goto L143;
        if (Internal.equals(this.onlines, r6.onlines) == false) goto L143;
        if (Internal.equals(this.banned, r6.banned) == false) goto L143;
        if (Internal.equals(this.receive_msg, r6.receive_msg) == false) goto L143;
        if (Internal.equals(this.kick_off, r6.kick_off) == false) goto L143;
        if (Internal.equals(this.group_banned, r6.group_banned) == false) goto L143;
        if (Internal.equals(this.seat, r6.seat) == false) goto L143;
        if (Internal.equals(this.load_plugin, r6.load_plugin) == false) goto L143;
        if (Internal.equals(this.probe, r6.probe) == false) goto L143;
        if (Internal.equals(this.change_join_mode, r6.change_join_mode) == false) goto L143;
        if (Internal.equals(this.enter, r6.enter) == false) goto L143;
        if (Internal.equals(this.leave, r6.leave) == false) goto L143;
        if (Internal.equals(this.sit_down, r6.sit_down) == false) goto L143;
        if (Internal.equals(this.stand_up, r6.stand_up) == false) goto L143;
        if (Internal.equals(this.sitdown_plz, r6.sitdown_plz) == false) goto L143;
        if (Internal.equals(this.sit_down_plz_accept, r6.sit_down_plz_accept) == false) goto L143;
        if (Internal.equals(this.stand_up_plz, r6.stand_up_plz) == false) goto L143;
        if (Internal.equals(this.lock_seat, r6.lock_seat) == false) goto L143;
        if (Internal.equals(this.set_mic, r6.set_mic) == false) goto L143;
        if (Internal.equals(this.change_seat, r6.change_seat) == false) goto L143;
        if (Internal.equals(this.set_background, r6.set_background) == false) goto L143;
        if (Internal.equals(this.new_background, r6.new_background) == false) goto L143;
        if (Internal.equals(this.unlock_seat, r6.unlock_seat) == false) goto L143;
        if (Internal.equals(this.open_voice_chat, r6.open_voice_chat) == false) goto L143;
        if (Internal.equals(this.channel_lock, r6.channel_lock) == false) goto L143;
        if (Internal.equals(this.ready, r6.ready) == false) goto L143;
        if (Internal.equals(this.start_game, r6.start_game) == false) goto L143;
        if (Internal.equals(this.game_finish, r6.game_finish) == false) goto L143;
        if (Internal.equals(this.execute_enter, r6.execute_enter) == false) goto L143;
        if (Internal.equals(this.enter_radio, r6.enter_radio) == false) goto L143;
        if (Internal.equals(this.video_status, r6.video_status) == false) goto L143;
        if (Internal.equals(this.ktv_status, r6.ktv_status) == false) goto L143;
        if (Internal.equals(this.channel_upgrade, r6.channel_upgrade) == false) goto L143;
        if (Internal.equals(this.switch_lbs, r6.switch_lbs) == false) goto L143;
        if (Internal.equals(this.set_party_background, r6.set_party_background) == false) goto L143;
        if (Internal.equals(this.bg_music, r6.bg_music) == false) goto L143;
        if (Internal.equals(this.update_music_setting, r6.update_music_setting) == false) goto L143;
        if (Internal.equals(this.global_leave, r6.global_leave) == false) goto L143;
        if (Internal.equals(this.force_leave, r6.force_leave) == false) goto L143;
        if (Internal.equals(this.set_video, r6.set_video) == false) goto L143;
        if (Internal.equals(this.lock_all_seats, r6.lock_all_seats) == false) goto L143;
        if (Internal.equals(this.RemindPlayerEnter, r6.RemindPlayerEnter) == false) goto L143;
        if (Internal.equals(this.notify_ar_gift, r6.notify_ar_gift) == false) goto L143;
        if (Internal.equals(this.join_mic_queue, r6.join_mic_queue) == false) goto L143;
        if (Internal.equals(this.start_join_mic, r6.start_join_mic) == false) goto L143;
        if (Internal.equals(this.change_join_mic_type, r6.change_join_mic_type) == false) goto L143;
        if (Internal.equals(this.close_join_mic, r6.close_join_mic) == false) goto L143;
        if (Internal.equals(this.invite_join_mic, r6.invite_join_mic) == false) goto L143;
        if (Internal.equals(this.accept_join_mic, r6.accept_join_mic) == false) goto L143;
        if (Internal.equals(this.reject_join_mic, r6.reject_join_mic) == false) goto L143;
        if (Internal.equals(this.room_anchor_msg, r6.room_anchor_msg) == false) goto L143;
        if (Internal.equals(this.forbid_age, r6.forbid_age) == false) goto L143;
        if (Internal.equals(this.channel_room_party_entry, r6.channel_room_party_entry) == false) goto L143;
        if (Internal.equals(this.close_room, r6.close_room) == false) goto L143;
        if (Internal.equals(this.sitdown_apply_list_change, r6.sitdown_apply_list_change) == false) goto L143;
        if (Internal.equals(this.sitdown_apply_result, r6.sitdown_apply_result) == false) goto L143;
        if (Internal.equals(this.sitdown_remind, r6.sitdown_remind) == false) goto L143;
        if (Internal.equals(this.seat_pattern, r6.seat_pattern) == false) goto L143;
        if (Internal.equals(this.join_mic_balance_below, r6.join_mic_balance_below) == false) goto L143;
        if (Internal.equals(this.join_mic_price_change, r6.join_mic_price_change) == false) goto L143;
        if (Internal.equals(this.free_sitdown_apply, r6.free_sitdown_apply) == false) goto L143;
        if (Internal.equals(this.onlines_display, r6.onlines_display) == false) goto L143;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L265;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.uris.hashCode()) * 37;
        String r9 = this.cid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.gift_trans_token;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        NotifyOnlines r15 = this.onlines;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        NotifyBanned r18 = this.banned;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        NotifyReceiveMsg r21 = this.receive_msg;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        NotifyKickOff r24 = this.kick_off;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        NotifyChannelBanned r27 = this.group_banned;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        NotifySeat r30 = this.seat;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        NotifyLoadPlugin r33 = this.load_plugin;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        NotifyProbe r36 = this.probe;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        NotifyChangeJoinMode r39 = this.change_join_mode;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        NotifyEnter r42 = this.enter;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        NotifyLeave r45 = this.leave;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        NotifySitDown r48 = this.sit_down;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        NotifyStandUp r51 = this.stand_up;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        NotifySitdownPlz r54 = this.sitdown_plz;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        NotifySitDownPlzAccept r57 = this.sit_down_plz_accept;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        NotifyStandUpPlz r60 = this.stand_up_plz;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        NotifyLockSeat r63 = this.lock_seat;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        NotifySetMic r66 = this.set_mic;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        NotifyChangeSeat r69 = this.change_seat;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        NotifySetBackground r72 = this.set_background;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        NotifyNewBackground r75 = this.new_background;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        NotifyUnlockSeat r78 = this.unlock_seat;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        NotifyOpenVoiceChat r81 = this.open_voice_chat;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        NotifyChannelLock r84 = this.channel_lock;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        NotifyReady r87 = this.ready;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (r86 + r88) * 37;
        NotifyStartGame r90 = this.start_game;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (r89 + r91) * 37;
        NotifyGameFinish r93 = this.game_finish;
        if (r93 == null) goto L127;
        int r94 = r93.hashCode();
    L128:
        int r95 = (r92 + r94) * 37;
        NotifyExecuteEnter r96 = this.execute_enter;
        if (r96 == null) goto L131;
        int r97 = r96.hashCode();
    L132:
        int r98 = (r95 + r97) * 37;
        NotifyRadioStation r99 = this.enter_radio;
        if (r99 == null) goto L135;
        int r100 = r99.hashCode();
    L136:
        int r101 = (r98 + r100) * 37;
        NotifyVideoStatus r102 = this.video_status;
        if (r102 == null) goto L139;
        int r103 = r102.hashCode();
    L140:
        int r104 = (r101 + r103) * 37;
        NotifyKTVStatus r105 = this.ktv_status;
        if (r105 == null) goto L143;
        int r106 = r105.hashCode();
    L144:
        int r107 = (r104 + r106) * 37;
        NotifyChannelUpgrade r108 = this.channel_upgrade;
        if (r108 == null) goto L147;
        int r109 = r108.hashCode();
    L148:
        int r110 = (r107 + r109) * 37;
        NotifySwitchLbs r111 = this.switch_lbs;
        if (r111 == null) goto L151;
        int r112 = r111.hashCode();
    L152:
        int r113 = (r110 + r112) * 37;
        NotifySetPartyBackground r114 = this.set_party_background;
        if (r114 == null) goto L155;
        int r115 = r114.hashCode();
    L156:
        int r116 = (r113 + r115) * 37;
        NotifyBgMusic r117 = this.bg_music;
        if (r117 == null) goto L159;
        int r118 = r117.hashCode();
    L160:
        int r119 = (r116 + r118) * 37;
        NotifyUpdateBgMusicSetting r120 = this.update_music_setting;
        if (r120 == null) goto L163;
        int r121 = r120.hashCode();
    L164:
        int r122 = (r119 + r121) * 37;
        NotifyGlobalLeave r123 = this.global_leave;
        if (r123 == null) goto L167;
        int r124 = r123.hashCode();
    L168:
        int r125 = (r122 + r124) * 37;
        NotifyForceLeave r126 = this.force_leave;
        if (r126 == null) goto L171;
        int r127 = r126.hashCode();
    L172:
        int r128 = (r125 + r127) * 37;
        NotifySetVideo r129 = this.set_video;
        if (r129 == null) goto L175;
        int r130 = r129.hashCode();
    L176:
        int r131 = (r128 + r130) * 37;
        NotifyLockAllSeats r132 = this.lock_all_seats;
        if (r132 == null) goto L179;
        int r133 = r132.hashCode();
    L180:
        int r134 = (r131 + r133) * 37;
        NotifyRemindPlayerEnter r135 = this.RemindPlayerEnter;
        if (r135 == null) goto L183;
        int r136 = r135.hashCode();
    L184:
        int r137 = (r134 + r136) * 37;
        NotifyARGift r138 = this.notify_ar_gift;
        if (r138 == null) goto L187;
        int r139 = r138.hashCode();
    L188:
        int r140 = (r137 + r139) * 37;
        NotifyJoinMicQueue r141 = this.join_mic_queue;
        if (r141 == null) goto L191;
        int r142 = r141.hashCode();
    L192:
        int r143 = (r140 + r142) * 37;
        NotifyStartJoinMic r144 = this.start_join_mic;
        if (r144 == null) goto L195;
        int r145 = r144.hashCode();
    L196:
        int r146 = (r143 + r145) * 37;
        NotifyChangeJoinMicType r147 = this.change_join_mic_type;
        if (r147 == null) goto L199;
        int r148 = r147.hashCode();
    L200:
        int r149 = (r146 + r148) * 37;
        NotifyCloseJoinMic r150 = this.close_join_mic;
        if (r150 == null) goto L203;
        int r151 = r150.hashCode();
    L204:
        int r152 = (r149 + r151) * 37;
        NotifyInviteJoinMic r153 = this.invite_join_mic;
        if (r153 == null) goto L207;
        int r154 = r153.hashCode();
    L208:
        int r155 = (r152 + r154) * 37;
        NotifyAcceptJoinMic r156 = this.accept_join_mic;
        if (r156 == null) goto L211;
        int r157 = r156.hashCode();
    L212:
        int r158 = (r155 + r157) * 37;
        NotifyRejectJoinMic r159 = this.reject_join_mic;
        if (r159 == null) goto L215;
        int r160 = r159.hashCode();
    L216:
        int r161 = (r158 + r160) * 37;
        NotifyRoomAnchorTextMsg r162 = this.room_anchor_msg;
        if (r162 == null) goto L219;
        int r163 = r162.hashCode();
    L220:
        int r164 = (r161 + r163) * 37;
        NotifyForbidAgeOpenCamera r165 = this.forbid_age;
        if (r165 == null) goto L223;
        int r166 = r165.hashCode();
    L224:
        int r167 = (r164 + r166) * 37;
        NotifyChannelRoomPartyEntry r168 = this.channel_room_party_entry;
        if (r168 == null) goto L227;
        int r169 = r168.hashCode();
    L228:
        int r170 = (r167 + r169) * 37;
        NotifyCloseRoom r171 = this.close_room;
        if (r171 == null) goto L231;
        int r172 = r171.hashCode();
    L232:
        int r173 = (r170 + r172) * 37;
        NotifySitdownApplyListChange r174 = this.sitdown_apply_list_change;
        if (r174 == null) goto L235;
        int r175 = r174.hashCode();
    L236:
        int r176 = (r173 + r175) * 37;
        NotifySitdownApplyResult r177 = this.sitdown_apply_result;
        if (r177 == null) goto L239;
        int r178 = r177.hashCode();
    L240:
        int r179 = (r176 + r178) * 37;
        NotifySitdownRemind r180 = this.sitdown_remind;
        if (r180 == null) goto L243;
        int r181 = r180.hashCode();
    L244:
        int r182 = (r179 + r181) * 37;
        NotifySeatPattern r183 = this.seat_pattern;
        if (r183 == null) goto L247;
        int r184 = r183.hashCode();
    L248:
        int r185 = (r182 + r184) * 37;
        NotifyJoinMicBalanceBelow r186 = this.join_mic_balance_below;
        if (r186 == null) goto L251;
        int r187 = r186.hashCode();
    L252:
        int r188 = (r185 + r187) * 37;
        NotifyJoinMicPriceChange r189 = this.join_mic_price_change;
        if (r189 == null) goto L255;
        int r190 = r189.hashCode();
    L256:
        int r191 = (r188 + r190) * 37;
        NotifyFreeSitdownApply r192 = this.free_sitdown_apply;
        if (r192 == null) goto L259;
        int r193 = r192.hashCode();
    L260:
        int r194 = (r191 + r193) * 37;
        NotifyOnlinesDisplay r195 = this.onlines_display;
        if (r195 == null) goto L263;
        r3 = r195.hashCode();
    L263:
        int r196 = r194 + r3;
        this.hashCode = r196;
        return r196;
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
    L265:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.uris = Internal.copyOf(this.uris);
        r0.cid = this.cid;
        r0.gift_trans_token = this.gift_trans_token;
        r0.onlines = this.onlines;
        r0.banned = this.banned;
        r0.receive_msg = this.receive_msg;
        r0.kick_off = this.kick_off;
        r0.group_banned = this.group_banned;
        r0.seat = this.seat;
        r0.load_plugin = this.load_plugin;
        r0.probe = this.probe;
        r0.change_join_mode = this.change_join_mode;
        r0.enter = this.enter;
        r0.leave = this.leave;
        r0.sit_down = this.sit_down;
        r0.stand_up = this.stand_up;
        r0.sitdown_plz = this.sitdown_plz;
        r0.sit_down_plz_accept = this.sit_down_plz_accept;
        r0.stand_up_plz = this.stand_up_plz;
        r0.lock_seat = this.lock_seat;
        r0.set_mic = this.set_mic;
        r0.change_seat = this.change_seat;
        r0.set_background = this.set_background;
        r0.new_background = this.new_background;
        r0.unlock_seat = this.unlock_seat;
        r0.open_voice_chat = this.open_voice_chat;
        r0.channel_lock = this.channel_lock;
        r0.ready = this.ready;
        r0.start_game = this.start_game;
        r0.game_finish = this.game_finish;
        r0.execute_enter = this.execute_enter;
        r0.enter_radio = this.enter_radio;
        r0.video_status = this.video_status;
        r0.ktv_status = this.ktv_status;
        r0.channel_upgrade = this.channel_upgrade;
        r0.switch_lbs = this.switch_lbs;
        r0.set_party_background = this.set_party_background;
        r0.bg_music = this.bg_music;
        r0.update_music_setting = this.update_music_setting;
        r0.global_leave = this.global_leave;
        r0.force_leave = this.force_leave;
        r0.set_video = this.set_video;
        r0.lock_all_seats = this.lock_all_seats;
        r0.RemindPlayerEnter = this.RemindPlayerEnter;
        r0.notify_ar_gift = this.notify_ar_gift;
        r0.join_mic_queue = this.join_mic_queue;
        r0.start_join_mic = this.start_join_mic;
        r0.change_join_mic_type = this.change_join_mic_type;
        r0.close_join_mic = this.close_join_mic;
        r0.invite_join_mic = this.invite_join_mic;
        r0.accept_join_mic = this.accept_join_mic;
        r0.reject_join_mic = this.reject_join_mic;
        r0.room_anchor_msg = this.room_anchor_msg;
        r0.forbid_age = this.forbid_age;
        r0.channel_room_party_entry = this.channel_room_party_entry;
        r0.close_room = this.close_room;
        r0.sitdown_apply_list_change = this.sitdown_apply_list_change;
        r0.sitdown_apply_result = this.sitdown_apply_result;
        r0.sitdown_remind = this.sitdown_remind;
        r0.seat_pattern = this.seat_pattern;
        r0.join_mic_balance_below = this.join_mic_balance_below;
        r0.join_mic_price_change = this.join_mic_price_change;
        r0.free_sitdown_apply = this.free_sitdown_apply;
        r0.onlines_display = this.onlines_display;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
