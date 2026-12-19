package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.PluginInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.channel.srv.paidshow.ConfigInfo;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ShowInfo extends AndroidMessage<ShowInfo, Builder> {
    public static final ProtoAdapter<ShowInfo> ADAPTER = null;
    public static final Parcelable.Creator<ShowInfo> CREATOR = null;
    public static final String DEFAULT_CHANNEL_CID = "";
    public static final String DEFAULT_COVER_VIDEO = "";
    public static final String DEFAULT_COVER_VIDEO_IMG = "";
    public static final Integer DEFAULT_ENTER_MODE = null;
    public static final Integer DEFAULT_LOCK_ENTER_MODE = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_NEW_SEAT_PATTERN = null;
    public static final Boolean DEFAULT_NOT_SHOW_IN_PUBLIC = null;
    public static final String DEFAULT_PASSWORD = "";
    public static final Boolean DEFAULT_PRIVATE_ = null;
    public static final String DEFAULT_ROOM_AVATAR = "";
    public static final String DEFAULT_ROOM_CID = "";
    public static final Long DEFAULT_SEAT_PATTERN = null;
    public static final Integer DEFAULT_SHOW_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String channel_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String cover_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String cover_video_img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer enter_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer lock_enter_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer new_seat_pattern;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 16)
    public final Boolean not_show_in_public;

    @WireField(adapter = "net.ihago.channel.srv.paidshow.ConfigInfo#ADAPTER", tag = 15)
    public final ConfigInfo paid_show_conf;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String password;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 3)
    public final PluginInfo plugin_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean private_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String room_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String room_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long seat_pattern;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer show_type;

    public static final class Builder extends Message.Builder<ShowInfo, Builder> {
        public String channel_cid;
        public String cover_video;
        public String cover_video_img;
        public int enter_mode;
        public int lock_enter_mode;
        public String name;
        public int new_seat_pattern;
        public boolean not_show_in_public;
        public ConfigInfo paid_show_conf;
        public String password;
        public PluginInfo plugin_info;
        public boolean private_;
        public String room_avatar;
        public String room_cid;
        public long seat_pattern;
        public int show_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ShowInfo build() {
            return new ShowInfo(this, super.buildUnknownFields());
        }

        public Builder channel_cid(String r1) {
            this.channel_cid = r1;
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

        public Builder enter_mode(Integer r1) {
            this.enter_mode = r1.intValue();
            return this;
        }

        public Builder lock_enter_mode(Integer r1) {
            this.lock_enter_mode = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder new_seat_pattern(Integer r1) {
            this.new_seat_pattern = r1.intValue();
            return this;
        }

        public Builder not_show_in_public(Boolean r1) {
            this.not_show_in_public = r1.booleanValue();
            return this;
        }

        public Builder paid_show_conf(ConfigInfo r1) {
            this.paid_show_conf = r1;
            return this;
        }

        public Builder password(String r1) {
            this.password = r1;
            return this;
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
            return this;
        }

        public Builder private_(Boolean r1) {
            this.private_ = r1.booleanValue();
            return this;
        }

        public Builder room_avatar(String r1) {
            this.room_avatar = r1;
            return this;
        }

        public Builder room_cid(String r1) {
            this.room_cid = r1;
            return this;
        }

        public Builder seat_pattern(Long r3) {
            this.seat_pattern = r3.longValue();
            return this;
        }

        public Builder show_type(Integer r1) {
            this.show_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ShowInfo> r0 = ProtoAdapter.newMessageAdapter(ShowInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOW_TYPE = 0;
        DEFAULT_ENTER_MODE = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_PRIVATE_ = r1;
        DEFAULT_LOCK_ENTER_MODE = 0;
        DEFAULT_SEAT_PATTERN = 0L;
        DEFAULT_NEW_SEAT_PATTERN = 0;
        DEFAULT_NOT_SHOW_IN_PUBLIC = r1;
    }

    public ShowInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.show_type = Integer.valueOf(r3.show_type);
        this.name = r3.name;
        this.plugin_info = r3.plugin_info;
        this.enter_mode = Integer.valueOf(r3.enter_mode);
        this.channel_cid = r3.channel_cid;
        this.room_cid = r3.room_cid;
        this.private_ = Boolean.valueOf(r3.private_);
        this.lock_enter_mode = Integer.valueOf(r3.lock_enter_mode);
        this.password = r3.password;
        this.room_avatar = r3.room_avatar;
        this.cover_video = r3.cover_video;
        this.cover_video_img = r3.cover_video_img;
        this.seat_pattern = Long.valueOf(r3.seat_pattern);
        this.new_seat_pattern = Integer.valueOf(r3.new_seat_pattern);
        this.paid_show_conf = r3.paid_show_conf;
        this.not_show_in_public = Boolean.valueOf(r3.not_show_in_public);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShowInfo) == true) goto L8;
        return false;
    L8:
        ShowInfo r6 = (ShowInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.show_type, r6.show_type) == false) goto L43;
        if (Internal.equals(this.name, r6.name) == false) goto L43;
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L43;
        if (Internal.equals(this.enter_mode, r6.enter_mode) == false) goto L43;
        if (Internal.equals(this.channel_cid, r6.channel_cid) == false) goto L43;
        if (Internal.equals(this.room_cid, r6.room_cid) == false) goto L43;
        if (Internal.equals(this.private_, r6.private_) == false) goto L43;
        if (Internal.equals(this.lock_enter_mode, r6.lock_enter_mode) == false) goto L43;
        if (Internal.equals(this.password, r6.password) == false) goto L43;
        if (Internal.equals(this.room_avatar, r6.room_avatar) == false) goto L43;
        if (Internal.equals(this.cover_video, r6.cover_video) == false) goto L43;
        if (Internal.equals(this.cover_video_img, r6.cover_video_img) == false) goto L43;
        if (Internal.equals(this.seat_pattern, r6.seat_pattern) == false) goto L43;
        if (Internal.equals(this.new_seat_pattern, r6.new_seat_pattern) == false) goto L43;
        if (Internal.equals(this.paid_show_conf, r6.paid_show_conf) == false) goto L43;
        if (Internal.equals(this.not_show_in_public, r6.not_show_in_public) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.show_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        PluginInfo r9 = this.plugin_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.enter_mode;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.channel_cid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.room_cid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.private_;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.lock_enter_mode;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.password;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.room_avatar;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.cover_video;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.cover_video_img;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.seat_pattern;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Integer r42 = this.new_seat_pattern;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        ConfigInfo r45 = this.paid_show_conf;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Boolean r48 = this.not_show_in_public;
        if (r48 == null) goto L67;
        r3 = r48.hashCode();
    L67:
        int r49 = r47 + r3;
        this.hashCode = r49;
        return r49;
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
    L69:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.show_type = this.show_type.intValue();
        r0.name = this.name;
        r0.plugin_info = this.plugin_info;
        r0.enter_mode = this.enter_mode.intValue();
        r0.channel_cid = this.channel_cid;
        r0.room_cid = this.room_cid;
        r0.private_ = this.private_.booleanValue();
        r0.lock_enter_mode = this.lock_enter_mode.intValue();
        r0.password = this.password;
        r0.room_avatar = this.room_avatar;
        r0.cover_video = this.cover_video;
        r0.cover_video_img = this.cover_video_img;
        r0.seat_pattern = this.seat_pattern.longValue();
        r0.new_seat_pattern = this.new_seat_pattern.intValue();
        r0.paid_show_conf = this.paid_show_conf;
        r0.not_show_in_public = this.not_show_in_public.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
