package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetActivityBannerInfoReq extends AndroidMessage<GetActivityBannerInfoReq, Builder> {
    public static final ProtoAdapter<GetActivityBannerInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetActivityBannerInfoReq> CREATOR = null;
    public static final Boolean DEFAULT_APP_FILTER_TIME = null;
    public static final Integer DEFAULT_CHANNEL_ROLE = null;
    public static final String DEFAULT_CURRENT_GID = "";
    public static final Boolean DEFAULT_DISABLE_CHECK_RECHARGE = null;
    public static final Integer DEFAULT_LOCATION = null;
    public static final Boolean DEFAULT_MULTI_INFOS = null;
    public static final String DEFAULT_PLUGIN_GID = "";
    public static final Integer DEFAULT_PLUGIN_SUB_TYPE = null;
    public static final Integer DEFAULT_PLUGIN_TYPE = null;
    public static final Integer DEFAULT_ROOM_ROLE = null;
    public static final String DEFAULT_ROOM_TAG = "";
    public static final String DEFAULT_ROOM_TAG_ID = "";
    public static final ERoomType DEFAULT_ROOM_TYPE = null;
    public static final Integer DEFAULT_SEAT = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final String DEFAULT_TOP_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _room_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean app_filter_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer channel_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String current_gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean disable_check_recharge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean multi_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String plugin_gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer plugin_sub_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer plugin_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer room_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String room_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String room_tag_id;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.ERoomType#ADAPTER", tag = 7)
    public final ERoomType room_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String top_id;

    public static final class Builder extends Message.Builder<GetActivityBannerInfoReq, Builder> {
        private int _room_type_value;
        public boolean app_filter_time;
        public int channel_role;
        public String current_gid;
        public boolean disable_check_recharge;
        public int location;
        public boolean multi_infos;
        public String plugin_gid;
        public int plugin_sub_type;
        public int plugin_type;
        public int room_role;
        public String room_tag;
        public String room_tag_id;
        public ERoomType room_type;
        public int seat;
        public long sequence;
        public String top_id;

        public Builder() {
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._room_type_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._room_type_value = r1;
            return r1;
        }

        public Builder app_filter_time(Boolean r1) {
            this.app_filter_time = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetActivityBannerInfoReq build() {
            return new GetActivityBannerInfoReq(this, super.buildUnknownFields());
        }

        public Builder channel_role(Integer r1) {
            this.channel_role = r1.intValue();
            return this;
        }

        public Builder current_gid(String r1) {
            this.current_gid = r1;
            return this;
        }

        public Builder disable_check_recharge(Boolean r1) {
            this.disable_check_recharge = r1.booleanValue();
            return this;
        }

        public Builder location(Integer r1) {
            this.location = r1.intValue();
            return this;
        }

        public Builder multi_infos(Boolean r1) {
            this.multi_infos = r1.booleanValue();
            return this;
        }

        public Builder plugin_gid(String r1) {
            this.plugin_gid = r1;
            return this;
        }

        public Builder plugin_sub_type(Integer r1) {
            this.plugin_sub_type = r1.intValue();
            return this;
        }

        public Builder plugin_type(Integer r1) {
            this.plugin_type = r1.intValue();
            return this;
        }

        public Builder room_role(Integer r1) {
            this.room_role = r1.intValue();
            return this;
        }

        public Builder room_tag(String r1) {
            this.room_tag = r1;
            return this;
        }

        public Builder room_tag_id(String r1) {
            this.room_tag_id = r1;
            return this;
        }

        public Builder room_type(ERoomType r2) {
            this.room_type = r2;
            if (r2 == ERoomType.UNRECOGNIZED) goto L5;
            this._room_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder top_id(String r1) {
            this.top_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetActivityBannerInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetActivityBannerInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_LOCATION = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_MULTI_INFOS = r1;
        DEFAULT_APP_FILTER_TIME = r1;
        DEFAULT_ROOM_TYPE = ERoomType.ERTRoom;
        DEFAULT_ROOM_ROLE = 0;
        DEFAULT_SEAT = 0;
        DEFAULT_PLUGIN_TYPE = 0;
        DEFAULT_PLUGIN_SUB_TYPE = 0;
        DEFAULT_CHANNEL_ROLE = 0;
        DEFAULT_DISABLE_CHECK_RECHARGE = r1;
    }

    public GetActivityBannerInfoReq(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._room_type_value = DEFAULT_ROOM_TYPE.getValue();
        this.sequence = Long.valueOf(r3.sequence);
        this.room_tag = r3.room_tag;
        this.location = Integer.valueOf(r3.location);
        this.room_tag_id = r3.room_tag_id;
        this.multi_infos = Boolean.valueOf(r3.multi_infos);
        this.app_filter_time = Boolean.valueOf(r3.app_filter_time);
        this.room_type = r3.room_type;
        this._room_type_value = Builder.access$000(r3);
        this.room_role = Integer.valueOf(r3.room_role);
        this.top_id = r3.top_id;
        this.seat = Integer.valueOf(r3.seat);
        this.plugin_type = Integer.valueOf(r3.plugin_type);
        this.plugin_sub_type = Integer.valueOf(r3.plugin_sub_type);
        this.channel_role = Integer.valueOf(r3.channel_role);
        this.plugin_gid = r3.plugin_gid;
        this.current_gid = r3.current_gid;
        this.disable_check_recharge = Boolean.valueOf(r3.disable_check_recharge);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetActivityBannerInfoReq) == true) goto L8;
        return false;
    L8:
        GetActivityBannerInfoReq r6 = (GetActivityBannerInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L45;
        if (Internal.equals(this.room_tag, r6.room_tag) == false) goto L45;
        if (Internal.equals(this.location, r6.location) == false) goto L45;
        if (Internal.equals(this.room_tag_id, r6.room_tag_id) == false) goto L45;
        if (Internal.equals(this.multi_infos, r6.multi_infos) == false) goto L45;
        if (Internal.equals(this.app_filter_time, r6.app_filter_time) == false) goto L45;
        if (Internal.equals(this.room_type, r6.room_type) == false) goto L45;
        if (Internal.equals(Integer.valueOf(this._room_type_value), Integer.valueOf(r6._room_type_value)) == false) goto L45;
        if (Internal.equals(this.room_role, r6.room_role) == false) goto L45;
        if (Internal.equals(this.top_id, r6.top_id) == false) goto L45;
        if (Internal.equals(this.seat, r6.seat) == false) goto L45;
        if (Internal.equals(this.plugin_type, r6.plugin_type) == false) goto L45;
        if (Internal.equals(this.plugin_sub_type, r6.plugin_sub_type) == false) goto L45;
        if (Internal.equals(this.channel_role, r6.channel_role) == false) goto L45;
        if (Internal.equals(this.plugin_gid, r6.plugin_gid) == false) goto L45;
        if (Internal.equals(this.current_gid, r6.current_gid) == false) goto L45;
        if (Internal.equals(this.disable_check_recharge, r6.disable_check_recharge) == false) goto L45;
        return true;
    }

    public final int getRoom_typeValue() {
        return this._room_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.room_tag;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.location;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.room_tag_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.multi_infos;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.app_filter_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        ERoomType r21 = this.room_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this._room_type_value) * 37;
        Integer r24 = this.room_role;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.top_id;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.seat;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.plugin_type;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.plugin_sub_type;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.channel_role;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.plugin_gid;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.current_gid;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Boolean r48 = this.disable_check_recharge;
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
        r0.sequence = this.sequence.longValue();
        r0.room_tag = this.room_tag;
        r0.location = this.location.intValue();
        r0.room_tag_id = this.room_tag_id;
        r0.multi_infos = this.multi_infos.booleanValue();
        r0.app_filter_time = this.app_filter_time.booleanValue();
        r0.room_type = this.room_type;
        Builder.access$002(r0, this._room_type_value);
        r0.room_role = this.room_role.intValue();
        r0.top_id = this.top_id;
        r0.seat = this.seat.intValue();
        r0.plugin_type = this.plugin_type.intValue();
        r0.plugin_sub_type = this.plugin_sub_type.intValue();
        r0.channel_role = this.channel_role.intValue();
        r0.plugin_gid = this.plugin_gid;
        r0.current_gid = this.current_gid;
        r0.disable_check_recharge = this.disable_check_recharge.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
