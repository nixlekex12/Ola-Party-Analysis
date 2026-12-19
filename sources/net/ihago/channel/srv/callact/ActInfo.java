package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ActInfo extends AndroidMessage<ActInfo, Builder> {
    public static final ProtoAdapter<ActInfo> ADAPTER = null;
    public static final Parcelable.Creator<ActInfo> CREATOR = null;
    public static final String DEFAULT_ACT_ID = "";
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_COVER = "";
    public static final Long DEFAULT_CREATE_AT = null;
    public static final String DEFAULT_DESC = "";
    public static final Long DEFAULT_END_AT = null;
    public static final Boolean DEFAULT_IS_ALLOW_GUEST = null;
    public static final Boolean DEFAULT_IS_ILLEGAL = null;
    public static final Boolean DEFAULT_IS_OFFICIAL = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_START_AT = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final String DEFAULT_THEME_ID = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String act_id;

    @WireField(adapter = "net.ihago.channel.srv.callact.AwardConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 16)
    public final List<AwardConfig> award_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long create_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long end_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean is_allow_guest;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean is_illegal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean is_official;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long start_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<ActInfo, Builder> {
        public String act_id;
        public List<AwardConfig> award_config;
        public String cid;
        public String cover;
        public long create_at;
        public String desc;
        public long end_at;
        public boolean is_allow_guest;
        public boolean is_illegal;
        public boolean is_official;
        public String jump_url;
        public String name;
        public long start_at;
        public int status;
        public String theme_id;
        public long uid;

        public Builder() {
            this.award_config = Internal.newMutableList();
        }

        public Builder act_id(String r1) {
            this.act_id = r1;
            return this;
        }

        public Builder award_config(List<AwardConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.award_config = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActInfo build() {
            return new ActInfo(this, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder create_at(Long r3) {
            this.create_at = r3.longValue();
            return this;
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder end_at(Long r3) {
            this.end_at = r3.longValue();
            return this;
        }

        public Builder is_allow_guest(Boolean r1) {
            this.is_allow_guest = r1.booleanValue();
            return this;
        }

        public Builder is_illegal(Boolean r1) {
            this.is_illegal = r1.booleanValue();
            return this;
        }

        public Builder is_official(Boolean r1) {
            this.is_official = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder start_at(Long r3) {
            this.start_at = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ActInfo> r0 = ProtoAdapter.newMessageAdapter(ActInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_STATUS = 0;
        DEFAULT_START_AT = 0L;
        DEFAULT_END_AT = 0L;
        DEFAULT_CREATE_AT = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_ALLOW_GUEST = r1;
        DEFAULT_IS_ILLEGAL = r1;
        DEFAULT_IS_OFFICIAL = r1;
    }

    public ActInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.act_id = r3.act_id;
        this.cid = r3.cid;
        this.uid = Long.valueOf(r3.uid);
        this.name = r3.name;
        this.desc = r3.desc;
        this.cover = r3.cover;
        this.status = Integer.valueOf(r3.status);
        this.start_at = Long.valueOf(r3.start_at);
        this.end_at = Long.valueOf(r3.end_at);
        this.create_at = Long.valueOf(r3.create_at);
        this.jump_url = r3.jump_url;
        this.is_allow_guest = Boolean.valueOf(r3.is_allow_guest);
        this.theme_id = r3.theme_id;
        this.is_illegal = Boolean.valueOf(r3.is_illegal);
        this.is_official = Boolean.valueOf(r3.is_official);
        this.award_config = Internal.immutableCopyOf("award_config", r3.award_config);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActInfo) == true) goto L8;
        return false;
    L8:
        ActInfo r6 = (ActInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.act_id, r6.act_id) == false) goto L43;
        if (Internal.equals(this.cid, r6.cid) == false) goto L43;
        if (Internal.equals(this.uid, r6.uid) == false) goto L43;
        if (Internal.equals(this.name, r6.name) == false) goto L43;
        if (Internal.equals(this.desc, r6.desc) == false) goto L43;
        if (Internal.equals(this.cover, r6.cover) == false) goto L43;
        if (Internal.equals(this.status, r6.status) == false) goto L43;
        if (Internal.equals(this.start_at, r6.start_at) == false) goto L43;
        if (Internal.equals(this.end_at, r6.end_at) == false) goto L43;
        if (Internal.equals(this.create_at, r6.create_at) == false) goto L43;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L43;
        if (Internal.equals(this.is_allow_guest, r6.is_allow_guest) == false) goto L43;
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L43;
        if (Internal.equals(this.is_illegal, r6.is_illegal) == false) goto L43;
        if (Internal.equals(this.is_official, r6.is_official) == false) goto L43;
        if (this.award_config.equals(r6.award_config) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.act_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.desc;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.cover;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.status;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.start_at;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.end_at;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.create_at;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.jump_url;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Boolean r36 = this.is_allow_guest;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.theme_id;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Boolean r42 = this.is_illegal;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Boolean r45 = this.is_official;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = ((r44 + r3) * 37) + this.award_config.hashCode();
        this.hashCode = r46;
        return r46;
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
    L65:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.act_id = this.act_id;
        r0.cid = this.cid;
        r0.uid = this.uid.longValue();
        r0.name = this.name;
        r0.desc = this.desc;
        r0.cover = this.cover;
        r0.status = this.status.intValue();
        r0.start_at = this.start_at.longValue();
        r0.end_at = this.end_at.longValue();
        r0.create_at = this.create_at.longValue();
        r0.jump_url = this.jump_url;
        r0.is_allow_guest = this.is_allow_guest.booleanValue();
        r0.theme_id = this.theme_id;
        r0.is_illegal = this.is_illegal.booleanValue();
        r0.is_official = this.is_official.booleanValue();
        r0.award_config = Internal.copyOf(this.award_config);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
