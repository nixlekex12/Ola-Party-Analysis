package net.ihago.channel.srv.carousel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetScheduleReq extends AndroidMessage<GetScheduleReq, Builder> {
    public static final ProtoAdapter<GetScheduleReq> ADAPTER = null;
    public static final Parcelable.Creator<GetScheduleReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final String DEFAULT_OPERATION_AREA = "";
    public static final String DEFAULT_REGION = "";
    public static final Long DEFAULT_START_BEGIN = null;
    public static final Long DEFAULT_START_END = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String operation_area;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String region;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long start_begin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long start_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetScheduleReq, Builder> {
        public String cid;
        public String country;
        public String operation_area;
        public Page page;
        public String region;
        public long start_begin;
        public long start_end;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetScheduleReq build() {
            return new GetScheduleReq(this.page, this.region, this.country, this.cid, Long.valueOf(this.uid), Long.valueOf(this.start_begin), Long.valueOf(this.start_end), this.operation_area, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder operation_area(String r1) {
            this.operation_area = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }

        public Builder start_begin(Long r3) {
            this.start_begin = r3.longValue();
            return this;
        }

        public Builder start_end(Long r3) {
            this.start_end = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetScheduleReq> r0 = ProtoAdapter.newMessageAdapter(GetScheduleReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_START_BEGIN = 0L;
        DEFAULT_START_END = 0L;
    }

    public GetScheduleReq(Page r11, String r12, String r13, String r14, Long r15, Long r16, Long r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetScheduleReq(Page r2, String r3, String r4, String r5, Long r6, Long r7, Long r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.page = r2;
        this.region = r3;
        this.country = r4;
        this.cid = r5;
        this.uid = r6;
        this.start_begin = r7;
        this.start_end = r8;
        this.operation_area = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetScheduleReq) == true) goto L8;
        return false;
    L8:
        GetScheduleReq r6 = (GetScheduleReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L27;
        if (Internal.equals(this.region, r6.region) == false) goto L27;
        if (Internal.equals(this.country, r6.country) == false) goto L27;
        if (Internal.equals(this.cid, r6.cid) == false) goto L27;
        if (Internal.equals(this.uid, r6.uid) == false) goto L27;
        if (Internal.equals(this.start_begin, r6.start_begin) == false) goto L27;
        if (Internal.equals(this.start_end, r6.start_end) == false) goto L27;
        if (Internal.equals(this.operation_area, r6.operation_area) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.region;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.country;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.start_begin;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.start_end;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.operation_area;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.page = this.page;
        r0.region = this.region;
        r0.country = this.country;
        r0.cid = this.cid;
        r0.uid = this.uid.longValue();
        r0.start_begin = this.start_begin.longValue();
        r0.start_end = this.start_end.longValue();
        r0.operation_area = this.operation_area;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
