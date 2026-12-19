package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AnchorLevelInfo extends AndroidMessage<AnchorLevelInfo, Builder> {
    public static final ProtoAdapter<AnchorLevelInfo> ADAPTER = null;
    public static final Parcelable.Creator<AnchorLevelInfo> CREATOR = null;
    public static final String DEFAULT_ANCHOR_AVATAR = "";
    public static final String DEFAULT_ANCHOR_NICK = "";
    public static final Long DEFAULT_ANCHOR_UID = null;
    public static final String DEFAULT_LEVEL_ICON_BIG_GRAY = "";
    public static final String DEFAULT_LEVEL_ICON_BIG_HL = "";
    public static final String DEFAULT_LEVEL_ICON_BIG_HL_LEVEL = "";
    public static final String DEFAULT_LEVEL_ICON_MIDDLE = "";
    public static final String DEFAULT_LEVEL_ICON_MIDDLE_LEVEL = "";
    public static final String DEFAULT_LEVEL_ICON_MIDDLE_LEVEL_SMALL = "";
    public static final String DEFAULT_LEVEL_ICON_SMALL = "";
    public static final Integer DEFAULT_LEVEL_ID = null;
    public static final String DEFAULT_LEVEL_NAME = "";
    public static final Long DEFAULT_TOTAL_FANS = null;
    public static final Long DEFAULT_TOTAL_JINDOU = null;
    public static final Long DEFAULT_TOTAL_SECONDS = null;
    public static final Long DEFAULT_UPGRADE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String anchor_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String anchor_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long anchor_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String level_icon_big_gray;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String level_icon_big_hl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String level_icon_big_hl_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String level_icon_middle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String level_icon_middle_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String level_icon_middle_level_small;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String level_icon_small;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer level_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String level_name;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.ParentSimple#ADAPTER", tag = 13)
    public final ParentSimple parent_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long total_fans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long total_jindou;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long total_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long upgrade_time;

    public static final class Builder extends Message.Builder<AnchorLevelInfo, Builder> {
        public String anchor_avatar;
        public String anchor_nick;
        public long anchor_uid;
        public String level_icon_big_gray;
        public String level_icon_big_hl;
        public String level_icon_big_hl_level;
        public String level_icon_middle;
        public String level_icon_middle_level;
        public String level_icon_middle_level_small;
        public String level_icon_small;
        public int level_id;
        public String level_name;
        public ParentSimple parent_info;
        public long total_fans;
        public long total_jindou;
        public long total_seconds;
        public long upgrade_time;

        public Builder() {
        }

        public Builder anchor_avatar(String r1) {
            this.anchor_avatar = r1;
            return this;
        }

        public Builder anchor_nick(String r1) {
            this.anchor_nick = r1;
            return this;
        }

        public Builder anchor_uid(Long r3) {
            this.anchor_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AnchorLevelInfo build() {
            return new AnchorLevelInfo(this, super.buildUnknownFields());
        }

        public Builder level_icon_big_gray(String r1) {
            this.level_icon_big_gray = r1;
            return this;
        }

        public Builder level_icon_big_hl(String r1) {
            this.level_icon_big_hl = r1;
            return this;
        }

        public Builder level_icon_big_hl_level(String r1) {
            this.level_icon_big_hl_level = r1;
            return this;
        }

        public Builder level_icon_middle(String r1) {
            this.level_icon_middle = r1;
            return this;
        }

        public Builder level_icon_middle_level(String r1) {
            this.level_icon_middle_level = r1;
            return this;
        }

        public Builder level_icon_middle_level_small(String r1) {
            this.level_icon_middle_level_small = r1;
            return this;
        }

        public Builder level_icon_small(String r1) {
            this.level_icon_small = r1;
            return this;
        }

        public Builder level_id(Integer r1) {
            this.level_id = r1.intValue();
            return this;
        }

        public Builder level_name(String r1) {
            this.level_name = r1;
            return this;
        }

        public Builder parent_info(ParentSimple r1) {
            this.parent_info = r1;
            return this;
        }

        public Builder total_fans(Long r3) {
            this.total_fans = r3.longValue();
            return this;
        }

        public Builder total_jindou(Long r3) {
            this.total_jindou = r3.longValue();
            return this;
        }

        public Builder total_seconds(Long r3) {
            this.total_seconds = r3.longValue();
            return this;
        }

        public Builder upgrade_time(Long r3) {
            this.upgrade_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AnchorLevelInfo> r0 = ProtoAdapter.newMessageAdapter(AnchorLevelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ANCHOR_UID = 0L;
        DEFAULT_LEVEL_ID = 0;
        DEFAULT_UPGRADE_TIME = 0L;
        DEFAULT_TOTAL_SECONDS = 0L;
        DEFAULT_TOTAL_FANS = 0L;
        DEFAULT_TOTAL_JINDOU = 0L;
    }

    public AnchorLevelInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.anchor_uid = Long.valueOf(r3.anchor_uid);
        this.level_id = Integer.valueOf(r3.level_id);
        this.level_name = r3.level_name;
        this.level_icon_small = r3.level_icon_small;
        this.level_icon_middle = r3.level_icon_middle;
        this.level_icon_big_hl_level = r3.level_icon_big_hl_level;
        this.level_icon_big_hl = r3.level_icon_big_hl;
        this.level_icon_big_gray = r3.level_icon_big_gray;
        this.upgrade_time = Long.valueOf(r3.upgrade_time);
        this.total_seconds = Long.valueOf(r3.total_seconds);
        this.total_fans = Long.valueOf(r3.total_fans);
        this.total_jindou = Long.valueOf(r3.total_jindou);
        this.parent_info = r3.parent_info;
        this.anchor_avatar = r3.anchor_avatar;
        this.anchor_nick = r3.anchor_nick;
        this.level_icon_middle_level = r3.level_icon_middle_level;
        this.level_icon_middle_level_small = r3.level_icon_middle_level_small;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AnchorLevelInfo) == true) goto L8;
        return false;
    L8:
        AnchorLevelInfo r6 = (AnchorLevelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.anchor_uid, r6.anchor_uid) == false) goto L45;
        if (Internal.equals(this.level_id, r6.level_id) == false) goto L45;
        if (Internal.equals(this.level_name, r6.level_name) == false) goto L45;
        if (Internal.equals(this.level_icon_small, r6.level_icon_small) == false) goto L45;
        if (Internal.equals(this.level_icon_middle, r6.level_icon_middle) == false) goto L45;
        if (Internal.equals(this.level_icon_big_hl_level, r6.level_icon_big_hl_level) == false) goto L45;
        if (Internal.equals(this.level_icon_big_hl, r6.level_icon_big_hl) == false) goto L45;
        if (Internal.equals(this.level_icon_big_gray, r6.level_icon_big_gray) == false) goto L45;
        if (Internal.equals(this.upgrade_time, r6.upgrade_time) == false) goto L45;
        if (Internal.equals(this.total_seconds, r6.total_seconds) == false) goto L45;
        if (Internal.equals(this.total_fans, r6.total_fans) == false) goto L45;
        if (Internal.equals(this.total_jindou, r6.total_jindou) == false) goto L45;
        if (Internal.equals(this.parent_info, r6.parent_info) == false) goto L45;
        if (Internal.equals(this.anchor_avatar, r6.anchor_avatar) == false) goto L45;
        if (Internal.equals(this.anchor_nick, r6.anchor_nick) == false) goto L45;
        if (Internal.equals(this.level_icon_middle_level, r6.level_icon_middle_level) == false) goto L45;
        if (Internal.equals(this.level_icon_middle_level_small, r6.level_icon_middle_level_small) == false) goto L45;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L73;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.anchor_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.level_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.level_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.level_icon_small;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.level_icon_middle;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.level_icon_big_hl_level;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.level_icon_big_hl;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.level_icon_big_gray;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.upgrade_time;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.total_seconds;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.total_fans;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.total_jindou;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        ParentSimple r39 = this.parent_info;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.anchor_avatar;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.anchor_nick;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.level_icon_middle_level;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.level_icon_middle_level_small;
        if (r51 == null) goto L71;
        r3 = r51.hashCode();
    L71:
        int r52 = r50 + r3;
        this.hashCode = r52;
        return r52;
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
    L73:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.anchor_uid = this.anchor_uid.longValue();
        r0.level_id = this.level_id.intValue();
        r0.level_name = this.level_name;
        r0.level_icon_small = this.level_icon_small;
        r0.level_icon_middle = this.level_icon_middle;
        r0.level_icon_big_hl_level = this.level_icon_big_hl_level;
        r0.level_icon_big_hl = this.level_icon_big_hl;
        r0.level_icon_big_gray = this.level_icon_big_gray;
        r0.upgrade_time = this.upgrade_time.longValue();
        r0.total_seconds = this.total_seconds.longValue();
        r0.total_fans = this.total_fans.longValue();
        r0.total_jindou = this.total_jindou.longValue();
        r0.parent_info = this.parent_info;
        r0.anchor_avatar = this.anchor_avatar;
        r0.anchor_nick = this.anchor_nick;
        r0.level_icon_middle_level = this.level_icon_middle_level;
        r0.level_icon_middle_level_small = this.level_icon_middle_level_small;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
