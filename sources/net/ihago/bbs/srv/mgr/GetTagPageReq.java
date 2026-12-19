package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTagPageReq extends AndroidMessage<GetTagPageReq, Builder> {
    public static final ProtoAdapter<GetTagPageReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTagPageReq> CREATOR = null;
    public static final Integer DEFAULT_BBS_SHOW_TAG = null;
    public static final Boolean DEFAULT_ISNEWUSER = null;
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    public static final Integer DEFAULT_MY_AGE = null;
    public static final Integer DEFAULT_MY_GENDER = null;
    public static final String DEFAULT_NAMESPACE = "";
    public static final Integer DEFAULT_TAB_TYPE = null;
    public static final String DEFAULT_TID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 21)
    public final Integer bbs_show_tag;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostFilter#ADAPTER", tag = 20)
    public final PostFilter filter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean isNewUser;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 13)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 12)
    public final Float lng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 23)
    public final Integer my_age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Integer my_gender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String namespace;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", tag = 10)
    public final PostInfo selector;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer tab_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tid;

    public static final class Builder extends Message.Builder<GetTagPageReq, Builder> {
        public int bbs_show_tag;
        public PostFilter filter;
        public boolean isNewUser;
        public float lat;
        public float lng;
        public int my_age;
        public int my_gender;
        public String namespace;
        public Page page;
        public PostInfo selector;
        public int tab_type;
        public String tid;

        public Builder() {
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
        public GetTagPageReq build() {
            return new GetTagPageReq(this.tid, this.page, Integer.valueOf(this.tab_type), this.selector, this.namespace, Float.valueOf(this.lng), Float.valueOf(this.lat), Boolean.valueOf(this.isNewUser), this.filter, Integer.valueOf(this.bbs_show_tag), Integer.valueOf(this.my_gender), Integer.valueOf(this.my_age), super.buildUnknownFields());
        }

        public Builder filter(PostFilter r1) {
            this.filter = r1;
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

        public Builder my_age(Integer r1) {
            this.my_age = r1.intValue();
            return this;
        }

        public Builder my_gender(Integer r1) {
            this.my_gender = r1.intValue();
            return this;
        }

        public Builder namespace(String r1) {
            this.namespace = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder selector(PostInfo r1) {
            this.selector = r1;
            return this;
        }

        public Builder tab_type(Integer r1) {
            this.tab_type = r1.intValue();
            return this;
        }

        public Builder tid(String r1) {
            this.tid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTagPageReq> r0 = ProtoAdapter.newMessageAdapter(GetTagPageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_TYPE = 0;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
        DEFAULT_ISNEWUSER = Boolean.FALSE;
        DEFAULT_BBS_SHOW_TAG = 0;
        DEFAULT_MY_GENDER = 0;
        DEFAULT_MY_AGE = 0;
    }

    public GetTagPageReq(String r15, Page r16, Integer r17, PostInfo r18, String r19, Float r20, Float r21, Boolean r22, PostFilter r23, Integer r24, Integer r25, Integer r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public GetTagPageReq(String r2, Page r3, Integer r4, PostInfo r5, String r6, Float r7, Float r8, Boolean r9, PostFilter r10, Integer r11, Integer r12, Integer r13, ByteString r14) {
        super(ADAPTER, r14);
        this.tid = r2;
        this.page = r3;
        this.tab_type = r4;
        this.selector = r5;
        this.namespace = r6;
        this.lng = r7;
        this.lat = r8;
        this.isNewUser = r9;
        this.filter = r10;
        this.bbs_show_tag = r11;
        this.my_gender = r12;
        this.my_age = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTagPageReq) == true) goto L8;
        return false;
    L8:
        GetTagPageReq r6 = (GetTagPageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.tid, r6.tid) == false) goto L35;
        if (Internal.equals(this.page, r6.page) == false) goto L35;
        if (Internal.equals(this.tab_type, r6.tab_type) == false) goto L35;
        if (Internal.equals(this.selector, r6.selector) == false) goto L35;
        if (Internal.equals(this.namespace, r6.namespace) == false) goto L35;
        if (Internal.equals(this.lng, r6.lng) == false) goto L35;
        if (Internal.equals(this.lat, r6.lat) == false) goto L35;
        if (Internal.equals(this.isNewUser, r6.isNewUser) == false) goto L35;
        if (Internal.equals(this.filter, r6.filter) == false) goto L35;
        if (Internal.equals(this.bbs_show_tag, r6.bbs_show_tag) == false) goto L35;
        if (Internal.equals(this.my_gender, r6.my_gender) == false) goto L35;
        if (Internal.equals(this.my_age, r6.my_age) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tid;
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
        Integer r9 = this.tab_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        PostInfo r12 = this.selector;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.namespace;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Float r18 = this.lng;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Float r21 = this.lat;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.isNewUser;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        PostFilter r27 = this.filter;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.bbs_show_tag;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.my_gender;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.my_age;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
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
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tid = this.tid;
        r0.page = this.page;
        r0.tab_type = this.tab_type.intValue();
        r0.selector = this.selector;
        r0.namespace = this.namespace;
        r0.lng = this.lng.floatValue();
        r0.lat = this.lat.floatValue();
        r0.isNewUser = this.isNewUser.booleanValue();
        r0.filter = this.filter;
        r0.bbs_show_tag = this.bbs_show_tag.intValue();
        r0.my_gender = this.my_gender.intValue();
        r0.my_age = this.my_age.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
