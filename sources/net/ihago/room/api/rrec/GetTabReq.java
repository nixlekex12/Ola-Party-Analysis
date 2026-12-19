package net.ihago.room.api.rrec;

import android.os.Parcelable;
import biz.ClientHardware;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTabReq extends AndroidMessage<GetTabReq, Builder> {
    public static final ProtoAdapter<GetTabReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTabReq> CREATOR = null;
    public static final Boolean DEFAULT_AB_FRAME36 = null;
    public static final String DEFAULT_CHANNEL = "";
    public static final String DEFAULT_CITY = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final Boolean DEFAULT_DEEP_LINK = null;
    public static final Integer DEFAULT_DEEP_LINK_CAT = null;
    public static final Long DEFAULT_FIRST_CITY_TIME = null;
    public static final Boolean DEFAULT_FIRST_ENTER_CHANNEL_LIST = null;
    public static final Long DEFAULT_FIRUSETIME = null;
    public static final String DEFAULT_FIXED_TOP_GAME_ID = "";
    public static final Double DEFAULT_LATITUDE = null;
    public static final Double DEFAULT_LONGITUDE = null;
    public static final Boolean DEFAULT_NEED_FRIENDS = null;
    public static final String DEFAULT_RAW_DEEP_LINK = "";
    public static final String DEFAULT_ROOM_COUNTRY = "";
    public static final Integer DEFAULT_ROOM_STYLE = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final Integer DEFAULT_TOP_TAB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 50)
    public final Boolean ab_frame36;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 60)
    public final Boolean deep_link;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 61)
    public final Integer deep_link_cat;

    @WireField(adapter = "net.ihago.room.api.rrec.DeepLinkParam#ADAPTER", tag = 62)
    public final DeepLinkParam deep_link_param;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 18)
    public final List<String> enter_fixed_cid;

    @WireField(adapter = "net.ihago.room.api.rrec.V5GangUpParam#ADAPTER", tag = 150)
    public final V5GangUpParam ext_gang_up;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long firUseTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long first_city_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 16)
    public final Boolean first_enter_channel_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String fixed_top_game_id;

    @WireField(adapter = "biz.ClientHardware#ADAPTER", tag = 3)
    public final ClientHardware hardware;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 11)
    public final Double latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 10)
    public final Double longitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 17)
    public final Boolean need_friends;

    @WireField(adapter = "net.ihago.room.api.rrec.NewDeepLinkParam#ADAPTER", tag = 63)
    public final NewDeepLinkParam new_deep_link_param;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ModuleDescriptor.MODULE_VERSION)
    public final String raw_deep_link;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 101)
    public final String room_country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)
    public final Integer room_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 100)
    public final Integer top_tab_type;

    public static final class Builder extends Message.Builder<GetTabReq, Builder> {
        public boolean ab_frame36;
        public String channel;
        public String city;
        public String country;
        public boolean deep_link;
        public int deep_link_cat;
        public DeepLinkParam deep_link_param;
        public List<String> enter_fixed_cid;
        public V5GangUpParam ext_gang_up;
        public long firUseTime;
        public long first_city_time;
        public boolean first_enter_channel_list;
        public String fixed_top_game_id;
        public ClientHardware hardware;
        public double latitude;
        public double longitude;
        public boolean need_friends;
        public NewDeepLinkParam new_deep_link_param;
        public String raw_deep_link;
        public String room_country;
        public int room_style;
        public long tab_id;
        public int top_tab_type;

        public Builder() {
            this.enter_fixed_cid = Internal.newMutableList();
        }

        public Builder ab_frame36(Boolean r1) {
            this.ab_frame36 = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabReq build() {
            return new GetTabReq(this, super.buildUnknownFields());
        }

        public Builder channel(String r1) {
            this.channel = r1;
            return this;
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder deep_link(Boolean r1) {
            this.deep_link = r1.booleanValue();
            return this;
        }

        public Builder deep_link_cat(Integer r1) {
            this.deep_link_cat = r1.intValue();
            return this;
        }

        public Builder deep_link_param(DeepLinkParam r1) {
            this.deep_link_param = r1;
            return this;
        }

        public Builder enter_fixed_cid(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.enter_fixed_cid = r1;
            return this;
        }

        public Builder ext_gang_up(V5GangUpParam r1) {
            this.ext_gang_up = r1;
            return this;
        }

        public Builder firUseTime(Long r3) {
            this.firUseTime = r3.longValue();
            return this;
        }

        public Builder first_city_time(Long r3) {
            this.first_city_time = r3.longValue();
            return this;
        }

        public Builder first_enter_channel_list(Boolean r1) {
            this.first_enter_channel_list = r1.booleanValue();
            return this;
        }

        public Builder fixed_top_game_id(String r1) {
            this.fixed_top_game_id = r1;
            return this;
        }

        public Builder hardware(ClientHardware r1) {
            this.hardware = r1;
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

        public Builder need_friends(Boolean r1) {
            this.need_friends = r1.booleanValue();
            return this;
        }

        public Builder new_deep_link_param(NewDeepLinkParam r1) {
            this.new_deep_link_param = r1;
            return this;
        }

        public Builder raw_deep_link(String r1) {
            this.raw_deep_link = r1;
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
        ProtoAdapter<GetTabReq> r0 = ProtoAdapter.newMessageAdapter(GetTabReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_ID = 0L;
        DEFAULT_FIRUSETIME = 0L;
        Double r1 = Double.valueOf(0.0d);
        DEFAULT_LONGITUDE = r1;
        DEFAULT_LATITUDE = r1;
        DEFAULT_FIRST_CITY_TIME = 0L;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_FIRST_ENTER_CHANNEL_LIST = r2;
        DEFAULT_NEED_FRIENDS = r2;
        DEFAULT_AB_FRAME36 = r2;
        DEFAULT_DEEP_LINK = r2;
        DEFAULT_DEEP_LINK_CAT = 0;
        DEFAULT_TOP_TAB_TYPE = 0;
        DEFAULT_ROOM_STYLE = 0;
    }

    public GetTabReq(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tab_id = Long.valueOf(r3.tab_id);
        this.firUseTime = Long.valueOf(r3.firUseTime);
        this.hardware = r3.hardware;
        this.longitude = Double.valueOf(r3.longitude);
        this.latitude = Double.valueOf(r3.latitude);
        this.country = r3.country;
        this.city = r3.city;
        this.first_city_time = Long.valueOf(r3.first_city_time);
        this.channel = r3.channel;
        this.first_enter_channel_list = Boolean.valueOf(r3.first_enter_channel_list);
        this.need_friends = Boolean.valueOf(r3.need_friends);
        this.enter_fixed_cid = Internal.immutableCopyOf("enter_fixed_cid", r3.enter_fixed_cid);
        this.fixed_top_game_id = r3.fixed_top_game_id;
        this.ab_frame36 = Boolean.valueOf(r3.ab_frame36);
        this.deep_link = Boolean.valueOf(r3.deep_link);
        this.deep_link_cat = Integer.valueOf(r3.deep_link_cat);
        this.deep_link_param = r3.deep_link_param;
        this.new_deep_link_param = r3.new_deep_link_param;
        this.raw_deep_link = r3.raw_deep_link;
        this.top_tab_type = Integer.valueOf(r3.top_tab_type);
        this.room_country = r3.room_country;
        this.room_style = Integer.valueOf(r3.room_style);
        this.ext_gang_up = r3.ext_gang_up;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabReq) == true) goto L8;
        return false;
    L8:
        GetTabReq r6 = (GetTabReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L57:
        return false;
    L11:
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L57;
        if (Internal.equals(this.firUseTime, r6.firUseTime) == false) goto L57;
        if (Internal.equals(this.hardware, r6.hardware) == false) goto L57;
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L57;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L57;
        if (Internal.equals(this.country, r6.country) == false) goto L57;
        if (Internal.equals(this.city, r6.city) == false) goto L57;
        if (Internal.equals(this.first_city_time, r6.first_city_time) == false) goto L57;
        if (Internal.equals(this.channel, r6.channel) == false) goto L57;
        if (Internal.equals(this.first_enter_channel_list, r6.first_enter_channel_list) == false) goto L57;
        if (Internal.equals(this.need_friends, r6.need_friends) == false) goto L57;
        if (this.enter_fixed_cid.equals(r6.enter_fixed_cid) == false) goto L57;
        if (Internal.equals(this.fixed_top_game_id, r6.fixed_top_game_id) == false) goto L57;
        if (Internal.equals(this.ab_frame36, r6.ab_frame36) == false) goto L57;
        if (Internal.equals(this.deep_link, r6.deep_link) == false) goto L57;
        if (Internal.equals(this.deep_link_cat, r6.deep_link_cat) == false) goto L57;
        if (Internal.equals(this.deep_link_param, r6.deep_link_param) == false) goto L57;
        if (Internal.equals(this.new_deep_link_param, r6.new_deep_link_param) == false) goto L57;
        if (Internal.equals(this.raw_deep_link, r6.raw_deep_link) == false) goto L57;
        if (Internal.equals(this.top_tab_type, r6.top_tab_type) == false) goto L57;
        if (Internal.equals(this.room_country, r6.room_country) == false) goto L57;
        if (Internal.equals(this.room_style, r6.room_style) == false) goto L57;
        if (Internal.equals(this.ext_gang_up, r6.ext_gang_up) == false) goto L57;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L93;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tab_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.firUseTime;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ClientHardware r9 = this.hardware;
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
        String r18 = this.country;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.city;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.first_city_time;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.channel;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Boolean r30 = this.first_enter_channel_list;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.need_friends;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (((r32 + r34) * 37) + this.enter_fixed_cid.hashCode()) * 37;
        String r36 = this.fixed_top_game_id;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.ab_frame36;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Boolean r42 = this.deep_link;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Integer r45 = this.deep_link_cat;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        DeepLinkParam r48 = this.deep_link_param;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        NewDeepLinkParam r51 = this.new_deep_link_param;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        String r54 = this.raw_deep_link;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Integer r57 = this.top_tab_type;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        String r60 = this.room_country;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Integer r63 = this.room_style;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        V5GangUpParam r66 = this.ext_gang_up;
        if (r66 == null) goto L91;
        r3 = r66.hashCode();
    L91:
        int r67 = r65 + r3;
        this.hashCode = r67;
        return r67;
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
    L93:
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
        r0.firUseTime = this.firUseTime.longValue();
        r0.hardware = this.hardware;
        r0.longitude = this.longitude.doubleValue();
        r0.latitude = this.latitude.doubleValue();
        r0.country = this.country;
        r0.city = this.city;
        r0.first_city_time = this.first_city_time.longValue();
        r0.channel = this.channel;
        r0.first_enter_channel_list = this.first_enter_channel_list.booleanValue();
        r0.need_friends = this.need_friends.booleanValue();
        r0.enter_fixed_cid = Internal.copyOf(this.enter_fixed_cid);
        r0.fixed_top_game_id = this.fixed_top_game_id;
        r0.ab_frame36 = this.ab_frame36.booleanValue();
        r0.deep_link = this.deep_link.booleanValue();
        r0.deep_link_cat = this.deep_link_cat.intValue();
        r0.deep_link_param = this.deep_link_param;
        r0.new_deep_link_param = this.new_deep_link_param;
        r0.raw_deep_link = this.raw_deep_link;
        r0.top_tab_type = this.top_tab_type.intValue();
        r0.room_country = this.room_country;
        r0.room_style = this.room_style.intValue();
        r0.ext_gang_up = this.ext_gang_up;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
