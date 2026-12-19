package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTabChannelsReq extends AndroidMessage<GetTabChannelsReq, Builder> {
    public static final ProtoAdapter<GetTabChannelsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTabChannelsReq> CREATOR = null;
    public static final Boolean DEFAULT_AB_FRAME36 = null;
    public static final Boolean DEFAULT_BIG_STYLE = null;
    public static final String DEFAULT_CHANNEL = "";
    public static final String DEFAULT_FIXED_TOP_GAME_ID = "";
    public static final Double DEFAULT_LATITUDE = null;
    public static final Double DEFAULT_LONGITUDE = null;
    public static final Long DEFAULT_OFFSET = null;
    public static final Boolean DEFAULT_ONLY_VIDEO = null;
    public static final String DEFAULT_ROOM_COUNTRY = "";
    public static final Integer DEFAULT_ROOM_STYLE = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final Integer DEFAULT_TOP_TAB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 50)
    public final Boolean ab_frame36;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)
    public final Boolean big_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String channel;

    @WireField(adapter = "net.ihago.room.api.rrec.V5GangUpParam#ADAPTER", tag = 150)
    public final V5GangUpParam ext_gang_up;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String fixed_top_game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 11)
    public final Double latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 10)
    public final Double longitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean only_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 101)
    public final String room_country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 103)
    public final Integer room_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 100)
    public final Integer top_tab_type;

    public static final class Builder extends Message.Builder<GetTabChannelsReq, Builder> {
        public boolean ab_frame36;
        public boolean big_style;
        public String channel;
        public V5GangUpParam ext_gang_up;
        public String fixed_top_game_id;
        public double latitude;
        public double longitude;
        public long offset;
        public boolean only_video;
        public String room_country;
        public int room_style;
        public long tab_id;
        public int top_tab_type;

        public Builder() {
        }

        public Builder ab_frame36(Boolean r1) {
            this.ab_frame36 = r1.booleanValue();
            return this;
        }

        public Builder big_style(Boolean r1) {
            this.big_style = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabChannelsReq build() {
            return new GetTabChannelsReq(Long.valueOf(this.tab_id), Long.valueOf(this.offset), Boolean.valueOf(this.only_video), Double.valueOf(this.longitude), Double.valueOf(this.latitude), this.channel, this.fixed_top_game_id, Boolean.valueOf(this.ab_frame36), Integer.valueOf(this.top_tab_type), this.room_country, Boolean.valueOf(this.big_style), Integer.valueOf(this.room_style), this.ext_gang_up, super.buildUnknownFields());
        }

        public Builder channel(String r1) {
            this.channel = r1;
            return this;
        }

        public Builder ext_gang_up(V5GangUpParam r1) {
            this.ext_gang_up = r1;
            return this;
        }

        public Builder fixed_top_game_id(String r1) {
            this.fixed_top_game_id = r1;
            return this;
        }

        public Builder latitude(Double r3) {
            this.latitude = r3.doubleValue();
            return this;
        }

        public Builder longitude(Double r3) {
            this.longitude = r3.doubleValue();
            return this;
        }

        public Builder offset(Long r3) {
            this.offset = r3.longValue();
            return this;
        }

        public Builder only_video(Boolean r1) {
            this.only_video = r1.booleanValue();
            return this;
        }

        public Builder room_country(String r1) {
            this.room_country = r1;
            return this;
        }

        public Builder room_style(Integer r1) {
            this.room_style = r1.intValue();
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder top_tab_type(Integer r1) {
            this.top_tab_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetTabChannelsReq> r0 = ProtoAdapter.newMessageAdapter(GetTabChannelsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_ID = 0L;
        DEFAULT_OFFSET = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ONLY_VIDEO = r1;
        Double r2 = Double.valueOf(0.0d);
        DEFAULT_LONGITUDE = r2;
        DEFAULT_LATITUDE = r2;
        DEFAULT_AB_FRAME36 = r1;
        DEFAULT_TOP_TAB_TYPE = 0;
        DEFAULT_BIG_STYLE = r1;
        DEFAULT_ROOM_STYLE = 0;
    }

    public GetTabChannelsReq(Long r16, Long r17, Boolean r18, Double r19, Double r20, String r21, String r22, Boolean r23, Integer r24, String r25, Boolean r26, Integer r27, V5GangUpParam r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public GetTabChannelsReq(Long r2, Long r3, Boolean r4, Double r5, Double r6, String r7, String r8, Boolean r9, Integer r10, String r11, Boolean r12, Integer r13, V5GangUpParam r14, ByteString r15) {
        super(ADAPTER, r15);
        this.tab_id = r2;
        this.offset = r3;
        this.only_video = r4;
        this.longitude = r5;
        this.latitude = r6;
        this.channel = r7;
        this.fixed_top_game_id = r8;
        this.ab_frame36 = r9;
        this.top_tab_type = r10;
        this.room_country = r11;
        this.big_style = r12;
        this.room_style = r13;
        this.ext_gang_up = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabChannelsReq) == true) goto L8;
        return false;
    L8:
        GetTabChannelsReq r6 = (GetTabChannelsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L37;
        if (Internal.equals(this.offset, r6.offset) == false) goto L37;
        if (Internal.equals(this.only_video, r6.only_video) == false) goto L37;
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L37;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L37;
        if (Internal.equals(this.channel, r6.channel) == false) goto L37;
        if (Internal.equals(this.fixed_top_game_id, r6.fixed_top_game_id) == false) goto L37;
        if (Internal.equals(this.ab_frame36, r6.ab_frame36) == false) goto L37;
        if (Internal.equals(this.top_tab_type, r6.top_tab_type) == false) goto L37;
        if (Internal.equals(this.room_country, r6.room_country) == false) goto L37;
        if (Internal.equals(this.big_style, r6.big_style) == false) goto L37;
        if (Internal.equals(this.room_style, r6.room_style) == false) goto L37;
        if (Internal.equals(this.ext_gang_up, r6.ext_gang_up) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tab_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.offset;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.only_video;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Double r12 = this.longitude;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Double r15 = this.latitude;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.channel;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.fixed_top_game_id;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.ab_frame36;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.top_tab_type;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.room_country;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.big_style;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.room_style;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        V5GangUpParam r39 = this.ext_gang_up;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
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
    L57:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tab_id = this.tab_id.longValue();
        r0.offset = this.offset.longValue();
        r0.only_video = this.only_video.booleanValue();
        r0.longitude = this.longitude.doubleValue();
        r0.latitude = this.latitude.doubleValue();
        r0.channel = this.channel;
        r0.fixed_top_game_id = this.fixed_top_game_id;
        r0.ab_frame36 = this.ab_frame36.booleanValue();
        r0.top_tab_type = this.top_tab_type.intValue();
        r0.room_country = this.room_country;
        r0.big_style = this.big_style.booleanValue();
        r0.room_style = this.room_style.intValue();
        r0.ext_gang_up = this.ext_gang_up;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
