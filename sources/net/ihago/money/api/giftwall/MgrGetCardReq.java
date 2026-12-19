package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MgrGetCardReq extends AndroidMessage<MgrGetCardReq, Builder> {
    public static final ProtoAdapter<MgrGetCardReq> ADAPTER = null;
    public static final Parcelable.Creator<MgrGetCardReq> CREATOR = null;
    public static final Long DEFAULT_CARD_ID = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_PROP_ID = null;
    public static final String DEFAULT_REGION = "";
    public static final Long DEFAULT_START_TIME = null;
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long card_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long prop_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String region;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer status;

    public static final class Builder extends Message.Builder<MgrGetCardReq, Builder> {
        public long card_id;
        public String name;
        public Page page;
        public long prop_id;
        public String region;
        public long start_time;
        public int status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MgrGetCardReq build() {
            return new MgrGetCardReq(Long.valueOf(this.card_id), this.name, this.region, Integer.valueOf(this.status), Long.valueOf(this.start_time), Long.valueOf(this.prop_id), this.page, super.buildUnknownFields());
        }

        public Builder card_id(Long r3) {
            this.card_id = r3.longValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder prop_id(Long r3) {
            this.prop_id = r3.longValue();
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MgrGetCardReq> r0 = ProtoAdapter.newMessageAdapter(MgrGetCardReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CARD_ID = 0L;
        DEFAULT_STATUS = 0;
        DEFAULT_START_TIME = 0L;
        DEFAULT_PROP_ID = 0L;
    }

    public MgrGetCardReq(Long r10, String r11, String r12, Integer r13, Long r14, Long r15, Page r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public MgrGetCardReq(Long r2, String r3, String r4, Integer r5, Long r6, Long r7, Page r8, ByteString r9) {
        super(ADAPTER, r9);
        this.card_id = r2;
        this.name = r3;
        this.region = r4;
        this.status = r5;
        this.start_time = r6;
        this.prop_id = r7;
        this.page = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MgrGetCardReq) == true) goto L8;
        return false;
    L8:
        MgrGetCardReq r6 = (MgrGetCardReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.card_id, r6.card_id) == false) goto L25;
        if (Internal.equals(this.name, r6.name) == false) goto L25;
        if (Internal.equals(this.region, r6.region) == false) goto L25;
        if (Internal.equals(this.status, r6.status) == false) goto L25;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L25;
        if (Internal.equals(this.prop_id, r6.prop_id) == false) goto L25;
        if (Internal.equals(this.page, r6.page) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.card_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.region;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.status;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.start_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.prop_id;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Page r21 = this.page;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.card_id = this.card_id.longValue();
        r0.name = this.name;
        r0.region = this.region;
        r0.status = this.status.intValue();
        r0.start_time = this.start_time.longValue();
        r0.prop_id = this.prop_id.longValue();
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
