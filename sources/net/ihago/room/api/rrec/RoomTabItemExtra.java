package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomTabItemExtra extends AndroidMessage<RoomTabItemExtra, Builder> {
    public static final ProtoAdapter<RoomTabItemExtra> ADAPTER = null;
    public static final Parcelable.Creator<RoomTabItemExtra> CREATOR = null;
    public static final Boolean DEFAULT_CHANNEL_IS_ONLINE = null;
    public static final String DEFAULT_CP_DECLARATION = "";
    public static final String DEFAULT_CP_H5_PRICE_JUMP_URL = "";
    public static final Boolean DEFAULT_IS_PAID_VIDEO = null;
    public static final String DEFAULT_NEARBY_AVATAR = "";
    public static final String DEFAULT_NEARBY_NICKNAME = "";
    public static final Long DEFAULT_NEARBY_SEX = null;
    public static final Long DEFAULT_NEARBY_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.V5RecReason#ADAPTER", tag = 9)
    public final V5RecReason act_event;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean channel_is_online;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cp_declaration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cp_h5_price_jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_paid_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String nearby_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String nearby_nickname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long nearby_sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long nearby_uid;

    public static final class Builder extends Message.Builder<RoomTabItemExtra, Builder> {
        public V5RecReason act_event;
        public boolean channel_is_online;
        public String cp_declaration;
        public String cp_h5_price_jump_url;
        public boolean is_paid_video;
        public String nearby_avatar;
        public String nearby_nickname;
        public long nearby_sex;
        public long nearby_uid;

        public Builder() {
        }

        public Builder act_event(V5RecReason r1) {
            this.act_event = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomTabItemExtra build() {
            return new RoomTabItemExtra(this.cp_declaration, Boolean.valueOf(this.channel_is_online), this.cp_h5_price_jump_url, Long.valueOf(this.nearby_uid), this.nearby_nickname, this.nearby_avatar, Long.valueOf(this.nearby_sex), Boolean.valueOf(this.is_paid_video), this.act_event, super.buildUnknownFields());
        }

        public Builder channel_is_online(Boolean r1) {
            this.channel_is_online = r1.booleanValue();
            return this;
        }

        public Builder cp_declaration(String r1) {
            this.cp_declaration = r1;
            return this;
        }

        public Builder cp_h5_price_jump_url(String r1) {
            this.cp_h5_price_jump_url = r1;
            return this;
        }

        public Builder is_paid_video(Boolean r1) {
            this.is_paid_video = r1.booleanValue();
            return this;
        }

        public Builder nearby_avatar(String r1) {
            this.nearby_avatar = r1;
            return this;
        }

        public Builder nearby_nickname(String r1) {
            this.nearby_nickname = r1;
            return this;
        }

        public Builder nearby_sex(Long r3) {
            this.nearby_sex = r3.longValue();
            return this;
        }

        public Builder nearby_uid(Long r3) {
            this.nearby_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomTabItemExtra> r0 = ProtoAdapter.newMessageAdapter(RoomTabItemExtra.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_CHANNEL_IS_ONLINE = r1;
        DEFAULT_NEARBY_UID = 0L;
        DEFAULT_NEARBY_SEX = 0L;
        DEFAULT_IS_PAID_VIDEO = r1;
    }

    public RoomTabItemExtra(String r12, Boolean r13, String r14, Long r15, String r16, String r17, Long r18, Boolean r19, V5RecReason r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public RoomTabItemExtra(String r2, Boolean r3, String r4, Long r5, String r6, String r7, Long r8, Boolean r9, V5RecReason r10, ByteString r11) {
        super(ADAPTER, r11);
        this.cp_declaration = r2;
        this.channel_is_online = r3;
        this.cp_h5_price_jump_url = r4;
        this.nearby_uid = r5;
        this.nearby_nickname = r6;
        this.nearby_avatar = r7;
        this.nearby_sex = r8;
        this.is_paid_video = r9;
        this.act_event = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomTabItemExtra) == true) goto L8;
        return false;
    L8:
        RoomTabItemExtra r6 = (RoomTabItemExtra) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.cp_declaration, r6.cp_declaration) == false) goto L29;
        if (Internal.equals(this.channel_is_online, r6.channel_is_online) == false) goto L29;
        if (Internal.equals(this.cp_h5_price_jump_url, r6.cp_h5_price_jump_url) == false) goto L29;
        if (Internal.equals(this.nearby_uid, r6.nearby_uid) == false) goto L29;
        if (Internal.equals(this.nearby_nickname, r6.nearby_nickname) == false) goto L29;
        if (Internal.equals(this.nearby_avatar, r6.nearby_avatar) == false) goto L29;
        if (Internal.equals(this.nearby_sex, r6.nearby_sex) == false) goto L29;
        if (Internal.equals(this.is_paid_video, r6.is_paid_video) == false) goto L29;
        if (Internal.equals(this.act_event, r6.act_event) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cp_declaration;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.channel_is_online;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cp_h5_price_jump_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.nearby_uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.nearby_nickname;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.nearby_avatar;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.nearby_sex;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.is_paid_video;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        V5RecReason r27 = this.act_event;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cp_declaration = this.cp_declaration;
        r0.channel_is_online = this.channel_is_online.booleanValue();
        r0.cp_h5_price_jump_url = this.cp_h5_price_jump_url;
        r0.nearby_uid = this.nearby_uid.longValue();
        r0.nearby_nickname = this.nearby_nickname;
        r0.nearby_avatar = this.nearby_avatar;
        r0.nearby_sex = this.nearby_sex.longValue();
        r0.is_paid_video = this.is_paid_video.booleanValue();
        r0.act_event = this.act_event;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
