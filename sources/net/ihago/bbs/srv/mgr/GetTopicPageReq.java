package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTopicPageReq extends AndroidMessage<GetTopicPageReq, Builder> {
    public static final ProtoAdapter<GetTopicPageReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTopicPageReq> CREATOR = null;
    public static final String DEFAULT_CITY = "";
    public static final Boolean DEFAULT_ISNEWUSER = null;
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    public static final String DEFAULT_NAMESPACE = "";
    public static final Boolean DEFAULT_PRE_LOAD = null;
    public static final Integer DEFAULT_SORT_TYPE = null;
    public static final String DEFAULT_TID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean isNewUser;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 6)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float lng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String namespace;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean pre_load;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer sort_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tid;

    public static final class Builder extends Message.Builder<GetTopicPageReq, Builder> {
        public String city;
        public boolean isNewUser;
        public float lat;
        public float lng;
        public String namespace;
        public Page page;
        public boolean pre_load;
        public int sort_type;
        public String tid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTopicPageReq build() {
            return new GetTopicPageReq(this.tid, this.page, Integer.valueOf(this.sort_type), this.namespace, Float.valueOf(this.lng), Float.valueOf(this.lat), Boolean.valueOf(this.isNewUser), this.city, Boolean.valueOf(this.pre_load), super.buildUnknownFields());
        }

        public Builder city(String r1) {
            this.city = r1;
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

        public Builder namespace(String r1) {
            this.namespace = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder pre_load(Boolean r1) {
            this.pre_load = r1.booleanValue();
            return this;
        }

        public Builder sort_type(Integer r1) {
            this.sort_type = r1.intValue();
            return this;
        }

        public Builder tid(String r1) {
            this.tid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTopicPageReq> r0 = ProtoAdapter.newMessageAdapter(GetTopicPageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SORT_TYPE = 0;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_ISNEWUSER = r2;
        DEFAULT_PRE_LOAD = r2;
    }

    public GetTopicPageReq(String r12, Page r13, Integer r14, String r15, Float r16, Float r17, Boolean r18, String r19, Boolean r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GetTopicPageReq(String r2, Page r3, Integer r4, String r5, Float r6, Float r7, Boolean r8, String r9, Boolean r10, ByteString r11) {
        super(ADAPTER, r11);
        this.tid = r2;
        this.page = r3;
        this.sort_type = r4;
        this.namespace = r5;
        this.lng = r6;
        this.lat = r7;
        this.isNewUser = r8;
        this.city = r9;
        this.pre_load = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTopicPageReq) == true) goto L8;
        return false;
    L8:
        GetTopicPageReq r6 = (GetTopicPageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.tid, r6.tid) == false) goto L29;
        if (Internal.equals(this.page, r6.page) == false) goto L29;
        if (Internal.equals(this.sort_type, r6.sort_type) == false) goto L29;
        if (Internal.equals(this.namespace, r6.namespace) == false) goto L29;
        if (Internal.equals(this.lng, r6.lng) == false) goto L29;
        if (Internal.equals(this.lat, r6.lat) == false) goto L29;
        if (Internal.equals(this.isNewUser, r6.isNewUser) == false) goto L29;
        if (Internal.equals(this.city, r6.city) == false) goto L29;
        if (Internal.equals(this.pre_load, r6.pre_load) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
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
        Integer r9 = this.sort_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.namespace;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Float r15 = this.lng;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Float r18 = this.lat;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.isNewUser;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.city;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.pre_load;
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
        r0.tid = this.tid;
        r0.page = this.page;
        r0.sort_type = this.sort_type.intValue();
        r0.namespace = this.namespace;
        r0.lng = this.lng.floatValue();
        r0.lat = this.lat.floatValue();
        r0.isNewUser = this.isNewUser.booleanValue();
        r0.city = this.city;
        r0.pre_load = this.pre_load.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
