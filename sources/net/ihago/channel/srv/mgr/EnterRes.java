package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import biz.ChannelMember;
import biz.MediaToken;
import biz.PluginInfo;
import biz.SeatUser;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import net.ihago.channel.srv.paidshow.PaidStatus;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EnterRes extends AndroidMessage<EnterRes, Builder> {
    public static final ProtoAdapter<EnterRes> ADAPTER = null;
    public static final Parcelable.Creator<EnterRes> CREATOR = null;
    public static final Boolean DEFAULT_ALL_VIDEO_SEATS_LOCKED = null;
    public static final Long DEFAULT_BG_MUSIC_UID = null;
    public static final String DEFAULT_DISBAND_TRY_CID = "";
    public static final Boolean DEFAULT_FORBID_AGE = null;
    public static final String DEFAULT_GIFT_TRANS_TOKEN = "";
    public static final String DEFAULT_LIGHT_AFFECT = "";
    public static final String DEFAULT_MIDDLEWARE_INFO = "";
    public static final Boolean DEFAULT_OLD = null;
    public static final Integer DEFAULT_ONLINES = null;
    public static final Boolean DEFAULT_RADIO_RTC = null;
    public static final Integer DEFAULT_SEAT_PATTERN = null;
    public static final Long DEFAULT_SHOW_UID = null;
    public static final String DEFAULT_TAG_ID = "";
    public static final Integer DEFAULT_TOP_ONLINES = null;
    public static final Boolean DEFAULT_UPGRADE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 65)
    public final Boolean all_video_seats_locked;

    @WireField(adapter = "net.ihago.channel.srv.mgr.Background#ADAPTER", tag = BuildConfig.VERSION_CODE)
    public final Background background;

    @WireField(adapter = "net.ihago.channel.srv.mgr.BanInfo#ADAPTER", tag = 41)
    public final BanInfo ban_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 63)
    public final Long bg_music_uid;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 10)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 53)
    public final String disband_try_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = ModuleDescriptor.MODULE_VERSION)
    public final Boolean forbid_age;

    @WireField(adapter = "net.ihago.channel.srv.mgr.GameContext#ADAPTER", tag = 52)
    public final GameContext game_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 73)
    public final String gift_trans_token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 68)
    public final String light_affect;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 51)
    public final List<Long> master_uids;

    @WireField(adapter = "biz.MediaToken#ADAPTER", tag = 12)
    public final MediaToken media_token;

    @WireField(adapter = "biz.ChannelMember#ADAPTER", tag = 50)
    public final ChannelMember member;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 64)
    public final String middleware_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 60)
    public final Boolean old;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer onlines;

    @WireField(adapter = "net.ihago.channel.srv.mgr.EnterInfo#ADAPTER", tag = 66)
    public final EnterInfo open_game;

    @WireField(adapter = "net.ihago.channel.srv.paidshow.PaidStatus#ADAPTER", tag = 75)
    public final PaidStatus paid_show_status;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 20)
    public final PluginInfo plugin_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 71)
    public final Boolean radio_rtc;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 74)
    public final Integer seat_pattern;

    @WireField(adapter = "biz.SeatUser#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<SeatUser> seat_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 67)
    public final Long show_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 54)
    public final String tag_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 61)
    public final Integer top_onlines;

    @WireField(adapter = "net.ihago.channel.srv.mgr.TransEnterInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 72)
    public final List<TransEnterInfo> trans_info;

    @WireField(adapter = "net.ihago.channel.srv.mgr.TranscodeList#ADAPTER", tag = 15)
    public final TranscodeList transcode_list;

    @WireField(adapter = "net.ihago.channel.srv.mgr.TranscodeList#ADAPTER", tag = 14)
    public final TranscodeList transcode_options;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 62)
    public final Boolean upgrade;

    @WireField(adapter = "net.ihago.channel.srv.mgr.UserARGift#ADAPTER", label = WireField.Label.REPEATED, tag = 69)
    public final List<UserARGift> users_ar_gift;

    public static final class Builder extends Message.Builder<EnterRes, Builder> {
        public boolean all_video_seats_locked;
        public Background background;
        public BanInfo ban_info;
        public long bg_music_uid;
        public CInfo cinfo;
        public String disband_try_cid;
        public boolean forbid_age;
        public GameContext game_ctx;
        public String gift_trans_token;
        public String light_affect;
        public List<Long> master_uids;
        public MediaToken media_token;
        public ChannelMember member;
        public String middleware_info;
        public boolean old;
        public int onlines;
        public EnterInfo open_game;
        public PaidStatus paid_show_status;
        public PluginInfo plugin_info;
        public boolean radio_rtc;
        public Result result;
        public int seat_pattern;
        public List<SeatUser> seat_users;
        public long show_uid;
        public String tag_id;
        public int top_onlines;
        public List<TransEnterInfo> trans_info;
        public TranscodeList transcode_list;
        public TranscodeList transcode_options;
        public boolean upgrade;
        public List<UserARGift> users_ar_gift;

        public Builder() {
            this.seat_users = Internal.newMutableList();
            this.master_uids = Internal.newMutableList();
            this.users_ar_gift = Internal.newMutableList();
            this.trans_info = Internal.newMutableList();
        }

        public Builder all_video_seats_locked(Boolean r1) {
            this.all_video_seats_locked = r1.booleanValue();
            return this;
        }

        public Builder background(Background r1) {
            this.background = r1;
            return this;
        }

        public Builder ban_info(BanInfo r1) {
            this.ban_info = r1;
            return this;
        }

        public Builder bg_music_uid(Long r3) {
            this.bg_music_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EnterRes build() {
            return new EnterRes(this, super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder disband_try_cid(String r1) {
            this.disband_try_cid = r1;
            return this;
        }

        public Builder forbid_age(Boolean r1) {
            this.forbid_age = r1.booleanValue();
            return this;
        }

        public Builder game_ctx(GameContext r1) {
            this.game_ctx = r1;
            return this;
        }

        public Builder gift_trans_token(String r1) {
            this.gift_trans_token = r1;
            return this;
        }

        public Builder light_affect(String r1) {
            this.light_affect = r1;
            return this;
        }

        public Builder master_uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.master_uids = r1;
            return this;
        }

        public Builder media_token(MediaToken r1) {
            this.media_token = r1;
            return this;
        }

        public Builder member(ChannelMember r1) {
            this.member = r1;
            return this;
        }

        public Builder middleware_info(String r1) {
            this.middleware_info = r1;
            return this;
        }

        public Builder old(Boolean r1) {
            this.old = r1.booleanValue();
            return this;
        }

        public Builder onlines(Integer r1) {
            this.onlines = r1.intValue();
            return this;
        }

        public Builder open_game(EnterInfo r1) {
            this.open_game = r1;
            return this;
        }

        public Builder paid_show_status(PaidStatus r1) {
            this.paid_show_status = r1;
            return this;
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
            return this;
        }

        public Builder radio_rtc(Boolean r1) {
            this.radio_rtc = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder seat_pattern(Integer r1) {
            this.seat_pattern = r1.intValue();
            return this;
        }

        public Builder seat_users(List<SeatUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.seat_users = r1;
            return this;
        }

        public Builder show_uid(Long r3) {
            this.show_uid = r3.longValue();
            return this;
        }

        public Builder tag_id(String r1) {
            this.tag_id = r1;
            return this;
        }

        public Builder top_onlines(Integer r1) {
            this.top_onlines = r1.intValue();
            return this;
        }

        public Builder trans_info(List<TransEnterInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.trans_info = r1;
            return this;
        }

        public Builder transcode_list(TranscodeList r1) {
            this.transcode_list = r1;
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

        public Builder users_ar_gift(List<UserARGift> r1) {
            Internal.checkElementsNotNull(r1);
            this.users_ar_gift = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<EnterRes> r0 = ProtoAdapter.newMessageAdapter(EnterRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINES = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_OLD = r1;
        DEFAULT_TOP_ONLINES = 0;
        DEFAULT_UPGRADE = r1;
        DEFAULT_BG_MUSIC_UID = 0L;
        DEFAULT_ALL_VIDEO_SEATS_LOCKED = r1;
        DEFAULT_SHOW_UID = 0L;
        DEFAULT_FORBID_AGE = r1;
        DEFAULT_RADIO_RTC = r1;
        DEFAULT_SEAT_PATTERN = 0;
    }

    public EnterRes(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r3.result;
        this.cinfo = r3.cinfo;
        this.seat_users = Internal.immutableCopyOf("seat_users", r3.seat_users);
        this.media_token = r3.media_token;
        this.onlines = Integer.valueOf(r3.onlines);
        this.transcode_options = r3.transcode_options;
        this.transcode_list = r3.transcode_list;
        this.plugin_info = r3.plugin_info;
        this.background = r3.background;
        this.ban_info = r3.ban_info;
        this.member = r3.member;
        this.master_uids = Internal.immutableCopyOf("master_uids", r3.master_uids);
        this.game_ctx = r3.game_ctx;
        this.disband_try_cid = r3.disband_try_cid;
        this.tag_id = r3.tag_id;
        this.old = Boolean.valueOf(r3.old);
        this.top_onlines = Integer.valueOf(r3.top_onlines);
        this.upgrade = Boolean.valueOf(r3.upgrade);
        this.bg_music_uid = Long.valueOf(r3.bg_music_uid);
        this.middleware_info = r3.middleware_info;
        this.all_video_seats_locked = Boolean.valueOf(r3.all_video_seats_locked);
        this.open_game = r3.open_game;
        this.show_uid = Long.valueOf(r3.show_uid);
        this.light_affect = r3.light_affect;
        this.users_ar_gift = Internal.immutableCopyOf("users_ar_gift", r3.users_ar_gift);
        this.forbid_age = Boolean.valueOf(r3.forbid_age);
        this.radio_rtc = Boolean.valueOf(r3.radio_rtc);
        this.trans_info = Internal.immutableCopyOf("trans_info", r3.trans_info);
        this.gift_trans_token = r3.gift_trans_token;
        this.seat_pattern = Integer.valueOf(r3.seat_pattern);
        this.paid_show_status = r3.paid_show_status;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EnterRes) == true) goto L8;
        return false;
    L8:
        EnterRes r6 = (EnterRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L73:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L73;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L73;
        if (this.seat_users.equals(r6.seat_users) == false) goto L73;
        if (Internal.equals(this.media_token, r6.media_token) == false) goto L73;
        if (Internal.equals(this.onlines, r6.onlines) == false) goto L73;
        if (Internal.equals(this.transcode_options, r6.transcode_options) == false) goto L73;
        if (Internal.equals(this.transcode_list, r6.transcode_list) == false) goto L73;
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L73;
        if (Internal.equals(this.background, r6.background) == false) goto L73;
        if (Internal.equals(this.ban_info, r6.ban_info) == false) goto L73;
        if (Internal.equals(this.member, r6.member) == false) goto L73;
        if (this.master_uids.equals(r6.master_uids) == false) goto L73;
        if (Internal.equals(this.game_ctx, r6.game_ctx) == false) goto L73;
        if (Internal.equals(this.disband_try_cid, r6.disband_try_cid) == false) goto L73;
        if (Internal.equals(this.tag_id, r6.tag_id) == false) goto L73;
        if (Internal.equals(this.old, r6.old) == false) goto L73;
        if (Internal.equals(this.top_onlines, r6.top_onlines) == false) goto L73;
        if (Internal.equals(this.upgrade, r6.upgrade) == false) goto L73;
        if (Internal.equals(this.bg_music_uid, r6.bg_music_uid) == false) goto L73;
        if (Internal.equals(this.middleware_info, r6.middleware_info) == false) goto L73;
        if (Internal.equals(this.all_video_seats_locked, r6.all_video_seats_locked) == false) goto L73;
        if (Internal.equals(this.open_game, r6.open_game) == false) goto L73;
        if (Internal.equals(this.show_uid, r6.show_uid) == false) goto L73;
        if (Internal.equals(this.light_affect, r6.light_affect) == false) goto L73;
        if (this.users_ar_gift.equals(r6.users_ar_gift) == false) goto L73;
        if (Internal.equals(this.forbid_age, r6.forbid_age) == false) goto L73;
        if (Internal.equals(this.radio_rtc, r6.radio_rtc) == false) goto L73;
        if (this.trans_info.equals(r6.trans_info) == false) goto L73;
        if (Internal.equals(this.gift_trans_token, r6.gift_trans_token) == false) goto L73;
        if (Internal.equals(this.seat_pattern, r6.seat_pattern) == false) goto L73;
        if (Internal.equals(this.paid_show_status, r6.paid_show_status) == false) goto L73;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L113;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CInfo r6 = this.cinfo;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.seat_users.hashCode()) * 37;
        MediaToken r9 = this.media_token;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.onlines;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        TranscodeList r15 = this.transcode_options;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        TranscodeList r18 = this.transcode_list;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        PluginInfo r21 = this.plugin_info;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Background r24 = this.background;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        BanInfo r27 = this.ban_info;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        ChannelMember r30 = this.member;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (((r29 + r31) * 37) + this.master_uids.hashCode()) * 37;
        GameContext r33 = this.game_ctx;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.disband_try_cid;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.tag_id;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Boolean r42 = this.old;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Integer r45 = this.top_onlines;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Boolean r48 = this.upgrade;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Long r51 = this.bg_music_uid;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        String r54 = this.middleware_info;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Boolean r57 = this.all_video_seats_locked;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        EnterInfo r60 = this.open_game;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Long r63 = this.show_uid;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        String r66 = this.light_affect;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (((r65 + r67) * 37) + this.users_ar_gift.hashCode()) * 37;
        Boolean r69 = this.forbid_age;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        Boolean r72 = this.radio_rtc;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (((r71 + r73) * 37) + this.trans_info.hashCode()) * 37;
        String r75 = this.gift_trans_token;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        Integer r78 = this.seat_pattern;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        PaidStatus r81 = this.paid_show_status;
        if (r81 == null) goto L111;
        r3 = r81.hashCode();
    L111:
        int r82 = r80 + r3;
        this.hashCode = r82;
        return r82;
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
    L113:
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
        r0.cinfo = this.cinfo;
        r0.seat_users = Internal.copyOf(this.seat_users);
        r0.media_token = this.media_token;
        r0.onlines = this.onlines.intValue();
        r0.transcode_options = this.transcode_options;
        r0.transcode_list = this.transcode_list;
        r0.plugin_info = this.plugin_info;
        r0.background = this.background;
        r0.ban_info = this.ban_info;
        r0.member = this.member;
        r0.master_uids = Internal.copyOf(this.master_uids);
        r0.game_ctx = this.game_ctx;
        r0.disband_try_cid = this.disband_try_cid;
        r0.tag_id = this.tag_id;
        r0.old = this.old.booleanValue();
        r0.top_onlines = this.top_onlines.intValue();
        r0.upgrade = this.upgrade.booleanValue();
        r0.bg_music_uid = this.bg_music_uid.longValue();
        r0.middleware_info = this.middleware_info;
        r0.all_video_seats_locked = this.all_video_seats_locked.booleanValue();
        r0.open_game = this.open_game;
        r0.show_uid = this.show_uid.longValue();
        r0.light_affect = this.light_affect;
        r0.users_ar_gift = Internal.copyOf(this.users_ar_gift);
        r0.forbid_age = this.forbid_age.booleanValue();
        r0.radio_rtc = this.radio_rtc.booleanValue();
        r0.trans_info = Internal.copyOf(this.trans_info);
        r0.gift_trans_token = this.gift_trans_token;
        r0.seat_pattern = this.seat_pattern.intValue();
        r0.paid_show_status = this.paid_show_status;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
