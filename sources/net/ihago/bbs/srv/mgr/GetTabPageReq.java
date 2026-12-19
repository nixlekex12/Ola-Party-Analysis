package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Page;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTabPageReq extends AndroidMessage<GetTabPageReq, Builder> {
    public static final ProtoAdapter<GetTabPageReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTabPageReq> CREATOR = null;
    public static final Integer DEFAULT_AGE = null;
    public static final Integer DEFAULT_BBS_SHOW_TAG = null;
    public static final String DEFAULT_CITY = "";
    public static final String DEFAULT_DEEPLINK = "";
    public static final Integer DEFAULT_FOLLOW_TAB_AB = null;
    public static final Long DEFAULT_FROM_TYPE = null;
    public static final Boolean DEFAULT_ISNEWSQUAREUPPER = null;
    public static final Boolean DEFAULT_ISNEWUSER = null;
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    public static final Integer DEFAULT_MARKTYPE = null;
    public static final Long DEFAULT_MY_SEX = null;
    public static final String DEFAULT_POST_ID = "";
    public static final Boolean DEFAULT_PRE_LOAD = null;
    public static final Long DEFAULT_SEX = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Integer age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 30)
    public final Integer bbs_show_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String deeplink;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 33)
    public final Integer follow_tab_ab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long from_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean isNewSquareUpper;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean isNewUser;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 6)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float lng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer markType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long my_sex;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = TJ.FLAG_FORCESSE2)
    public final String post_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean pre_load;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long sex;

    public static final class Builder extends Message.Builder<GetTabPageReq, Builder> {
        public int age;
        public int bbs_show_tag;
        public String city;
        public String deeplink;
        public int follow_tab_ab;
        public long from_type;
        public boolean isNewSquareUpper;
        public boolean isNewUser;
        public float lat;
        public float lng;
        public int markType;
        public long my_sex;
        public Page page;
        public String post_id;
        public boolean pre_load;
        public long sex;

        public Builder() {
        }

        public Builder age(Integer r1) {
            this.age = r1.intValue();
            return this;
        }

        public Builder bbs_show_tag(Integer r1) {
            this.bbs_show_tag = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabPageReq build() {
            return new GetTabPageReq(this, super.buildUnknownFields());
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder deeplink(String r1) {
            this.deeplink = r1;
            return this;
        }

        public Builder follow_tab_ab(Integer r1) {
            this.follow_tab_ab = r1.intValue();
            return this;
        }

        public Builder from_type(Long r3) {
            this.from_type = r3.longValue();
            return this;
        }

        public Builder isNewSquareUpper(Boolean r1) {
            this.isNewSquareUpper = r1.booleanValue();
            return this;
        }

        public Builder isNewUser(Boolean r1) {
            this.isNewUser = r1.booleanValue();
            return this;
        }

        public Builder lat(Float r1) {
            this.lat = r1.floatValue();
            return this;
        }

        public Builder lng(Float r1) {
            this.lng = r1.floatValue();
            return this;
        }

        public Builder markType(Integer r1) {
            this.markType = r1.intValue();
            return this;
        }

        public Builder my_sex(Long r3) {
            this.my_sex = r3.longValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }

        public Builder pre_load(Boolean r1) {
            this.pre_load = r1.booleanValue();
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetTabPageReq> r0 = ProtoAdapter.newMessageAdapter(GetTabPageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MARKTYPE = 0;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_ISNEWUSER = r2;
        DEFAULT_PRE_LOAD = r2;
        DEFAULT_ISNEWSQUAREUPPER = r2;
        DEFAULT_SEX = 0L;
        DEFAULT_FROM_TYPE = 0L;
        DEFAULT_MY_SEX = 0L;
        DEFAULT_BBS_SHOW_TAG = 0;
        DEFAULT_AGE = 0;
        DEFAULT_FOLLOW_TAB_AB = 0;
    }

    public GetTabPageReq(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.markType = Integer.valueOf(r3.markType);
        this.page = r3.page;
        this.lng = Float.valueOf(r3.lng);
        this.lat = Float.valueOf(r3.lat);
        this.isNewUser = Boolean.valueOf(r3.isNewUser);
        this.city = r3.city;
        this.pre_load = Boolean.valueOf(r3.pre_load);
        this.deeplink = r3.deeplink;
        this.isNewSquareUpper = Boolean.valueOf(r3.isNewSquareUpper);
        this.sex = Long.valueOf(r3.sex);
        this.from_type = Long.valueOf(r3.from_type);
        this.my_sex = Long.valueOf(r3.my_sex);
        this.bbs_show_tag = Integer.valueOf(r3.bbs_show_tag);
        this.age = Integer.valueOf(r3.age);
        this.post_id = r3.post_id;
        this.follow_tab_ab = Integer.valueOf(r3.follow_tab_ab);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabPageReq) == true) goto L8;
        return false;
    L8:
        GetTabPageReq r6 = (GetTabPageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.markType, r6.markType) == false) goto L43;
        if (Internal.equals(this.page, r6.page) == false) goto L43;
        if (Internal.equals(this.lng, r6.lng) == false) goto L43;
        if (Internal.equals(this.lat, r6.lat) == false) goto L43;
        if (Internal.equals(this.isNewUser, r6.isNewUser) == false) goto L43;
        if (Internal.equals(this.city, r6.city) == false) goto L43;
        if (Internal.equals(this.pre_load, r6.pre_load) == false) goto L43;
        if (Internal.equals(this.deeplink, r6.deeplink) == false) goto L43;
        if (Internal.equals(this.isNewSquareUpper, r6.isNewSquareUpper) == false) goto L43;
        if (Internal.equals(this.sex, r6.sex) == false) goto L43;
        if (Internal.equals(this.from_type, r6.from_type) == false) goto L43;
        if (Internal.equals(this.my_sex, r6.my_sex) == false) goto L43;
        if (Internal.equals(this.bbs_show_tag, r6.bbs_show_tag) == false) goto L43;
        if (Internal.equals(this.age, r6.age) == false) goto L43;
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L43;
        if (Internal.equals(this.follow_tab_ab, r6.follow_tab_ab) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.markType;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Float r9 = this.lng;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Float r12 = this.lat;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.isNewUser;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.city;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.pre_load;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.deeplink;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.isNewSquareUpper;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.sex;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.from_type;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.my_sex;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.bbs_show_tag;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Integer r42 = this.age;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.post_id;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Integer r48 = this.follow_tab_ab;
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
        r0.markType = this.markType.intValue();
        r0.page = this.page;
        r0.lng = this.lng.floatValue();
        r0.lat = this.lat.floatValue();
        r0.isNewUser = this.isNewUser.booleanValue();
        r0.city = this.city;
        r0.pre_load = this.pre_load.booleanValue();
        r0.deeplink = this.deeplink;
        r0.isNewSquareUpper = this.isNewSquareUpper.booleanValue();
        r0.sex = this.sex.longValue();
        r0.from_type = this.from_type.longValue();
        r0.my_sex = this.my_sex.longValue();
        r0.bbs_show_tag = this.bbs_show_tag.intValue();
        r0.age = this.age.intValue();
        r0.post_id = this.post_id;
        r0.follow_tab_ab = this.follow_tab_ab.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
