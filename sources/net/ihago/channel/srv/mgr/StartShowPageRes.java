package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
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
import net.ihago.channel.srv.paidshow.StepsConf;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StartShowPageRes extends AndroidMessage<StartShowPageRes, Builder> {
    public static final ProtoAdapter<StartShowPageRes> ADAPTER = null;
    public static final Parcelable.Creator<StartShowPageRes> CREATOR = null;
    public static final Long DEFAULT_CHAT_CURRENT_SEAT_PATTERN = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_COVER_VIDEO = "";
    public static final String DEFAULT_COVER_VIDEO_IMG = "";
    public static final Boolean DEFAULT_IS_COVER_AUDIT = null;
    public static final Integer DEFAULT_MAX_CHANNEL_COUNT = null;
    public static final Integer DEFAULT_MAX_SHOW_CHANNEL_COUNT = null;
    public static final Integer DEFAULT_MOD_CNAME_LIMIT_TIME = null;
    public static final Boolean DEFAULT_ONLY_LIVE = null;
    public static final Boolean DEFAULT_PERMIT_CHAT = null;
    public static final Boolean DEFAULT_PERMIT_MULTIVIDEO = null;
    public static final Boolean DEFAULT_PERMIT_RADIO_AUDIO = null;
    public static final Boolean DEFAULT_PERMIT_RADIO_VIDEO = null;
    public static final Boolean DEFAULT_PERMIT_SHARE_SCREEN = null;
    public static final String DEFAULT_ROOM_AVATAR = "";
    public static final String DEFAULT_ROOM_AVATAR_25D = "";
    public static final String DEFAULT_ROOM_AVATAR_3D_PARTY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final Long chat_current_seat_pattern;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final List<Long> chat_seat_patterns;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String cover_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String cover_video_img;

    @WireField(adapter = "net.ihago.channel.srv.mgr.SeatPatternInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 30)
    public final List<SeatPatternInfo> current_seat_patterns;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Boolean is_cover_audit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer max_channel_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer max_show_channel_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer mod_cname_limit_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean only_live;

    @WireField(adapter = "net.ihago.channel.srv.paidshow.StepsConf#ADAPTER", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final StepsConf paid_show_steps;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean permit_chat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean permit_multivideo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean permit_radio_audio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean permit_radio_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Boolean permit_share_screen;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final String room_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final String room_avatar_25d;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final String room_avatar_3d_party;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 23)
    public final List<Integer> tabs;

    @WireField(adapter = "net.ihago.channel.srv.mgr.SeatPatternInfo#ADAPTER", label = WireField.Label.REPEATED, tag = AvailableCode.HMS_IS_SPOOF)
    public final List<SeatPatternInfo> usable_seat_patterns;

    public static final class Builder extends Message.Builder<StartShowPageRes, Builder> {
        public long chat_current_seat_pattern;
        public List<Long> chat_seat_patterns;
        public String cid;
        public String cover_video;
        public String cover_video_img;
        public List<SeatPatternInfo> current_seat_patterns;
        public boolean is_cover_audit;
        public int max_channel_count;
        public int max_show_channel_count;
        public int mod_cname_limit_time;
        public boolean only_live;
        public StepsConf paid_show_steps;
        public boolean permit_chat;
        public boolean permit_multivideo;
        public boolean permit_radio_audio;
        public boolean permit_radio_video;
        public boolean permit_share_screen;
        public Result result;
        public String room_avatar;
        public String room_avatar_25d;
        public String room_avatar_3d_party;
        public List<Integer> tabs;
        public List<SeatPatternInfo> usable_seat_patterns;

        public Builder() {
            this.tabs = Internal.newMutableList();
            this.chat_seat_patterns = Internal.newMutableList();
            this.usable_seat_patterns = Internal.newMutableList();
            this.current_seat_patterns = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StartShowPageRes build() {
            return new StartShowPageRes(this, super.buildUnknownFields());
        }

        public Builder chat_current_seat_pattern(Long r3) {
            this.chat_current_seat_pattern = r3.longValue();
            return this;
        }

        public Builder chat_seat_patterns(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.chat_seat_patterns = r1;
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cover_video(String r1) {
            this.cover_video = r1;
            return this;
        }

        public Builder cover_video_img(String r1) {
            this.cover_video_img = r1;
            return this;
        }

        public Builder current_seat_patterns(List<SeatPatternInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.current_seat_patterns = r1;
            return this;
        }

        public Builder is_cover_audit(Boolean r1) {
            this.is_cover_audit = r1.booleanValue();
            return this;
        }

        public Builder max_channel_count(Integer r1) {
            this.max_channel_count = r1.intValue();
            return this;
        }

        public Builder max_show_channel_count(Integer r1) {
            this.max_show_channel_count = r1.intValue();
            return this;
        }

        public Builder mod_cname_limit_time(Integer r1) {
            this.mod_cname_limit_time = r1.intValue();
            return this;
        }

        public Builder only_live(Boolean r1) {
            this.only_live = r1.booleanValue();
            return this;
        }

        public Builder paid_show_steps(StepsConf r1) {
            this.paid_show_steps = r1;
            return this;
        }

        public Builder permit_chat(Boolean r1) {
            this.permit_chat = r1.booleanValue();
            return this;
        }

        public Builder permit_multivideo(Boolean r1) {
            this.permit_multivideo = r1.booleanValue();
            return this;
        }

        public Builder permit_radio_audio(Boolean r1) {
            this.permit_radio_audio = r1.booleanValue();
            return this;
        }

        public Builder permit_radio_video(Boolean r1) {
            this.permit_radio_video = r1.booleanValue();
            return this;
        }

        public Builder permit_share_screen(Boolean r1) {
            this.permit_share_screen = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_avatar(String r1) {
            this.room_avatar = r1;
            return this;
        }

        public Builder room_avatar_25d(String r1) {
            this.room_avatar_25d = r1;
            return this;
        }

        public Builder room_avatar_3d_party(String r1) {
            this.room_avatar_3d_party = r1;
            return this;
        }

        public Builder tabs(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.tabs = r1;
            return this;
        }

        public Builder usable_seat_patterns(List<SeatPatternInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.usable_seat_patterns = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<StartShowPageRes> r0 = ProtoAdapter.newMessageAdapter(StartShowPageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_PERMIT_MULTIVIDEO = r1;
        DEFAULT_PERMIT_RADIO_AUDIO = r1;
        DEFAULT_PERMIT_RADIO_VIDEO = r1;
        DEFAULT_PERMIT_CHAT = r1;
        DEFAULT_MAX_CHANNEL_COUNT = 0;
        DEFAULT_MAX_SHOW_CHANNEL_COUNT = 0;
        DEFAULT_IS_COVER_AUDIT = r1;
        DEFAULT_MOD_CNAME_LIMIT_TIME = 0;
        DEFAULT_ONLY_LIVE = r1;
        DEFAULT_PERMIT_SHARE_SCREEN = r1;
        DEFAULT_CHAT_CURRENT_SEAT_PATTERN = 0L;
    }

    public StartShowPageRes(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r3.result;
        this.permit_multivideo = Boolean.valueOf(r3.permit_multivideo);
        this.permit_radio_audio = Boolean.valueOf(r3.permit_radio_audio);
        this.permit_radio_video = Boolean.valueOf(r3.permit_radio_video);
        this.permit_chat = Boolean.valueOf(r3.permit_chat);
        this.max_channel_count = Integer.valueOf(r3.max_channel_count);
        this.cid = r3.cid;
        this.max_show_channel_count = Integer.valueOf(r3.max_show_channel_count);
        this.cover_video = r3.cover_video;
        this.cover_video_img = r3.cover_video_img;
        this.is_cover_audit = Boolean.valueOf(r3.is_cover_audit);
        this.mod_cname_limit_time = Integer.valueOf(r3.mod_cname_limit_time);
        this.only_live = Boolean.valueOf(r3.only_live);
        this.permit_share_screen = Boolean.valueOf(r3.permit_share_screen);
        this.tabs = Internal.immutableCopyOf("tabs", r3.tabs);
        this.room_avatar = r3.room_avatar;
        this.room_avatar_3d_party = r3.room_avatar_3d_party;
        this.room_avatar_25d = r3.room_avatar_25d;
        this.chat_seat_patterns = Internal.immutableCopyOf("chat_seat_patterns", r3.chat_seat_patterns);
        this.chat_current_seat_pattern = Long.valueOf(r3.chat_current_seat_pattern);
        this.usable_seat_patterns = Internal.immutableCopyOf("usable_seat_patterns", r3.usable_seat_patterns);
        this.current_seat_patterns = Internal.immutableCopyOf("current_seat_patterns", r3.current_seat_patterns);
        this.paid_show_steps = r3.paid_show_steps;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StartShowPageRes) == true) goto L8;
        return false;
    L8:
        StartShowPageRes r6 = (StartShowPageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L57:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L57;
        if (Internal.equals(this.permit_multivideo, r6.permit_multivideo) == false) goto L57;
        if (Internal.equals(this.permit_radio_audio, r6.permit_radio_audio) == false) goto L57;
        if (Internal.equals(this.permit_radio_video, r6.permit_radio_video) == false) goto L57;
        if (Internal.equals(this.permit_chat, r6.permit_chat) == false) goto L57;
        if (Internal.equals(this.max_channel_count, r6.max_channel_count) == false) goto L57;
        if (Internal.equals(this.cid, r6.cid) == false) goto L57;
        if (Internal.equals(this.max_show_channel_count, r6.max_show_channel_count) == false) goto L57;
        if (Internal.equals(this.cover_video, r6.cover_video) == false) goto L57;
        if (Internal.equals(this.cover_video_img, r6.cover_video_img) == false) goto L57;
        if (Internal.equals(this.is_cover_audit, r6.is_cover_audit) == false) goto L57;
        if (Internal.equals(this.mod_cname_limit_time, r6.mod_cname_limit_time) == false) goto L57;
        if (Internal.equals(this.only_live, r6.only_live) == false) goto L57;
        if (Internal.equals(this.permit_share_screen, r6.permit_share_screen) == false) goto L57;
        if (this.tabs.equals(r6.tabs) == false) goto L57;
        if (Internal.equals(this.room_avatar, r6.room_avatar) == false) goto L57;
        if (Internal.equals(this.room_avatar_3d_party, r6.room_avatar_3d_party) == false) goto L57;
        if (Internal.equals(this.room_avatar_25d, r6.room_avatar_25d) == false) goto L57;
        if (this.chat_seat_patterns.equals(r6.chat_seat_patterns) == false) goto L57;
        if (Internal.equals(this.chat_current_seat_pattern, r6.chat_current_seat_pattern) == false) goto L57;
        if (this.usable_seat_patterns.equals(r6.usable_seat_patterns) == false) goto L57;
        if (this.current_seat_patterns.equals(r6.current_seat_patterns) == false) goto L57;
        if (Internal.equals(this.paid_show_steps, r6.paid_show_steps) == false) goto L57;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L81;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.permit_multivideo;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.permit_radio_audio;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.permit_radio_video;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.permit_chat;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.max_channel_count;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.cid;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.max_show_channel_count;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.cover_video;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.cover_video_img;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.is_cover_audit;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.mod_cname_limit_time;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.only_live;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Boolean r42 = this.permit_share_screen;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (((r41 + r43) * 37) + this.tabs.hashCode()) * 37;
        String r45 = this.room_avatar;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.room_avatar_3d_party;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.room_avatar_25d;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (((r50 + r52) * 37) + this.chat_seat_patterns.hashCode()) * 37;
        Long r54 = this.chat_current_seat_pattern;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (((((r53 + r55) * 37) + this.usable_seat_patterns.hashCode()) * 37) + this.current_seat_patterns.hashCode()) * 37;
        StepsConf r57 = this.paid_show_steps;
        if (r57 == null) goto L79;
        r3 = r57.hashCode();
    L79:
        int r58 = r56 + r3;
        this.hashCode = r58;
        return r58;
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
    L81:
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
        r0.permit_multivideo = this.permit_multivideo.booleanValue();
        r0.permit_radio_audio = this.permit_radio_audio.booleanValue();
        r0.permit_radio_video = this.permit_radio_video.booleanValue();
        r0.permit_chat = this.permit_chat.booleanValue();
        r0.max_channel_count = this.max_channel_count.intValue();
        r0.cid = this.cid;
        r0.max_show_channel_count = this.max_show_channel_count.intValue();
        r0.cover_video = this.cover_video;
        r0.cover_video_img = this.cover_video_img;
        r0.is_cover_audit = this.is_cover_audit.booleanValue();
        r0.mod_cname_limit_time = this.mod_cname_limit_time.intValue();
        r0.only_live = this.only_live.booleanValue();
        r0.permit_share_screen = this.permit_share_screen.booleanValue();
        r0.tabs = Internal.copyOf(this.tabs);
        r0.room_avatar = this.room_avatar;
        r0.room_avatar_3d_party = this.room_avatar_3d_party;
        r0.room_avatar_25d = this.room_avatar_25d;
        r0.chat_seat_patterns = Internal.copyOf(this.chat_seat_patterns);
        r0.chat_current_seat_pattern = this.chat_current_seat_pattern.longValue();
        r0.usable_seat_patterns = Internal.copyOf(this.usable_seat_patterns);
        r0.current_seat_patterns = Internal.copyOf(this.current_seat_patterns);
        r0.paid_show_steps = this.paid_show_steps;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
