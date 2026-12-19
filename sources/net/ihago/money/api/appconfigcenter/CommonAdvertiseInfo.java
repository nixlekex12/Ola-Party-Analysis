package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommonAdvertiseInfo extends AndroidMessage<CommonAdvertiseInfo, Builder> {
    public static final ProtoAdapter<CommonAdvertiseInfo> ADAPTER = null;
    public static final Parcelable.Creator<CommonAdvertiseInfo> CREATOR = null;
    public static final Integer DEFAULT_AD_GROUP_ID = null;
    public static final Boolean DEFAULT_CAN_CLOSE = null;
    public static final Integer DEFAULT_CONF_ID = null;
    public static final Integer DEFAULT_FIRST_REQ = null;
    public static final Integer DEFAULT_GAME_MINS = null;
    public static final Integer DEFAULT_LINE_NO = null;
    public static final Integer DEFAULT_LOCATION_TYPE = null;
    public static final Integer DEFAULT_REQ_INTERVAL = null;
    public static final Integer DEFAULT_SHOW_TIMES = null;
    public static final String DEFAULT_UI_SCHEMA = "";
    public static final Long DEFAULT_UPDATE_TIME = null;
    public static final String DEFAULT_URL = "";
    public static final Integer DEFAULT_WIN_STREAK_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.AdvertiseDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<AdvertiseDetail> ad_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer ad_group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 13)
    public final List<String> cache_gameids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean can_close;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer conf_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer first_req;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer game_mins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer line_no;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer location_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer req_interval;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer show_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String ui_schema;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer win_streak_times;

    public static final class Builder extends Message.Builder<CommonAdvertiseInfo, Builder> {
        public List<AdvertiseDetail> ad_details;
        public int ad_group_id;
        public List<String> cache_gameids;
        public boolean can_close;
        public int conf_id;
        public int first_req;
        public int game_mins;
        public int line_no;
        public int location_type;
        public int req_interval;
        public int show_times;
        public String ui_schema;
        public long update_time;
        public String url;
        public int win_streak_times;

        public Builder() {
            this.ad_details = Internal.newMutableList();
            this.cache_gameids = Internal.newMutableList();
        }

        public Builder ad_details(List<AdvertiseDetail> r1) {
            Internal.checkElementsNotNull(r1);
            this.ad_details = r1;
            return this;
        }

        public Builder ad_group_id(Integer r1) {
            this.ad_group_id = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommonAdvertiseInfo build() {
            return new CommonAdvertiseInfo(Long.valueOf(this.update_time), Integer.valueOf(this.location_type), Integer.valueOf(this.first_req), Integer.valueOf(this.req_interval), Integer.valueOf(this.show_times), this.ui_schema, Integer.valueOf(this.line_no), Integer.valueOf(this.game_mins), Boolean.valueOf(this.can_close), this.ad_details, Integer.valueOf(this.conf_id), this.cache_gameids, Integer.valueOf(this.ad_group_id), Integer.valueOf(this.win_streak_times), this.url, super.buildUnknownFields());
        }

        public Builder cache_gameids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cache_gameids = r1;
            return this;
        }

        public Builder can_close(Boolean r1) {
            this.can_close = r1.booleanValue();
            return this;
        }

        public Builder conf_id(Integer r1) {
            this.conf_id = r1.intValue();
            return this;
        }

        public Builder first_req(Integer r1) {
            this.first_req = r1.intValue();
            return this;
        }

        public Builder game_mins(Integer r1) {
            this.game_mins = r1.intValue();
            return this;
        }

        public Builder line_no(Integer r1) {
            this.line_no = r1.intValue();
            return this;
        }

        public Builder location_type(Integer r1) {
            this.location_type = r1.intValue();
            return this;
        }

        public Builder req_interval(Integer r1) {
            this.req_interval = r1.intValue();
            return this;
        }

        public Builder show_times(Integer r1) {
            this.show_times = r1.intValue();
            return this;
        }

        public Builder ui_schema(String r1) {
            this.ui_schema = r1;
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder win_streak_times(Integer r1) {
            this.win_streak_times = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CommonAdvertiseInfo> r0 = ProtoAdapter.newMessageAdapter(CommonAdvertiseInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UPDATE_TIME = 0L;
        DEFAULT_LOCATION_TYPE = 0;
        DEFAULT_FIRST_REQ = 0;
        DEFAULT_REQ_INTERVAL = 0;
        DEFAULT_SHOW_TIMES = 0;
        DEFAULT_LINE_NO = 0;
        DEFAULT_GAME_MINS = 0;
        DEFAULT_CAN_CLOSE = Boolean.FALSE;
        DEFAULT_CONF_ID = 0;
        DEFAULT_AD_GROUP_ID = 0;
        DEFAULT_WIN_STREAK_TIMES = 0;
    }

    public CommonAdvertiseInfo(Long r18, Integer r19, Integer r20, Integer r21, Integer r22, String r23, Integer r24, Integer r25, Boolean r26, List<AdvertiseDetail> r27, Integer r28, List<String> r29, Integer r30, Integer r31, String r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public CommonAdvertiseInfo(Long r4, Integer r5, Integer r6, Integer r7, Integer r8, String r9, Integer r10, Integer r11, Boolean r12, List<AdvertiseDetail> r13, Integer r14, List<String> r15, Integer r16, Integer r17, String r18, ByteString r19) {
        super(ADAPTER, r19);
        this.update_time = r4;
        this.location_type = r5;
        this.first_req = r6;
        this.req_interval = r7;
        this.show_times = r8;
        this.ui_schema = r9;
        this.line_no = r10;
        this.game_mins = r11;
        this.can_close = r12;
        this.ad_details = Internal.immutableCopyOf("ad_details", r13);
        this.conf_id = r14;
        this.cache_gameids = Internal.immutableCopyOf("cache_gameids", r15);
        this.ad_group_id = r16;
        this.win_streak_times = r17;
        this.url = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommonAdvertiseInfo) == true) goto L8;
        return false;
    L8:
        CommonAdvertiseInfo r6 = (CommonAdvertiseInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L41;
        if (Internal.equals(this.location_type, r6.location_type) == false) goto L41;
        if (Internal.equals(this.first_req, r6.first_req) == false) goto L41;
        if (Internal.equals(this.req_interval, r6.req_interval) == false) goto L41;
        if (Internal.equals(this.show_times, r6.show_times) == false) goto L41;
        if (Internal.equals(this.ui_schema, r6.ui_schema) == false) goto L41;
        if (Internal.equals(this.line_no, r6.line_no) == false) goto L41;
        if (Internal.equals(this.game_mins, r6.game_mins) == false) goto L41;
        if (Internal.equals(this.can_close, r6.can_close) == false) goto L41;
        if (this.ad_details.equals(r6.ad_details) == false) goto L41;
        if (Internal.equals(this.conf_id, r6.conf_id) == false) goto L41;
        if (this.cache_gameids.equals(r6.cache_gameids) == false) goto L41;
        if (Internal.equals(this.ad_group_id, r6.ad_group_id) == false) goto L41;
        if (Internal.equals(this.win_streak_times, r6.win_streak_times) == false) goto L41;
        if (Internal.equals(this.url, r6.url) == false) goto L41;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.update_time;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.location_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.first_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.req_interval;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.show_times;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.ui_schema;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.line_no;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.game_mins;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.can_close;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this.ad_details.hashCode()) * 37;
        Integer r30 = this.conf_id;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (((r29 + r31) * 37) + this.cache_gameids.hashCode()) * 37;
        Integer r33 = this.ad_group_id;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.win_streak_times;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.url;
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
        r0.update_time = this.update_time.longValue();
        r0.location_type = this.location_type.intValue();
        r0.first_req = this.first_req.intValue();
        r0.req_interval = this.req_interval.intValue();
        r0.show_times = this.show_times.intValue();
        r0.ui_schema = this.ui_schema;
        r0.line_no = this.line_no.intValue();
        r0.game_mins = this.game_mins.intValue();
        r0.can_close = this.can_close.booleanValue();
        r0.ad_details = Internal.copyOf(this.ad_details);
        r0.conf_id = this.conf_id.intValue();
        r0.cache_gameids = Internal.copyOf(this.cache_gameids);
        r0.ad_group_id = this.ad_group_id.intValue();
        r0.win_streak_times = this.win_streak_times.intValue();
        r0.url = this.url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
