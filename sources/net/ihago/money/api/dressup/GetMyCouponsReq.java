package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMyCouponsReq extends AndroidMessage<GetMyCouponsReq, Builder> {
    public static final ProtoAdapter<GetMyCouponsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetMyCouponsReq> CREATOR = null;
    public static final Long DEFAULT_CHECK_CURSOR = null;
    public static final Boolean DEFAULT_EXPIRED = null;
    public static final Boolean DEFAULT_USED = null;
    public static final Boolean DEFAULT_VALID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long check_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean expired;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean used;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean valid;

    public static final class Builder extends Message.Builder<GetMyCouponsReq, Builder> {
        public long check_cursor;
        public boolean expired;
        public Page page;
        public boolean used;
        public boolean valid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMyCouponsReq build() {
            return new GetMyCouponsReq(Boolean.valueOf(this.valid), Boolean.valueOf(this.used), Boolean.valueOf(this.expired), this.page, Long.valueOf(this.check_cursor), super.buildUnknownFields());
        }

        public Builder check_cursor(Long r3) {
            this.check_cursor = r3.longValue();
            return this;
        }

        public Builder expired(Boolean r1) {
            this.expired = r1.booleanValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder used(Boolean r1) {
            this.used = r1.booleanValue();
            return this;
        }

        public Builder valid(Boolean r1) {
            this.valid = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetMyCouponsReq> r0 = ProtoAdapter.newMessageAdapter(GetMyCouponsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_VALID = r1;
        DEFAULT_USED = r1;
        DEFAULT_EXPIRED = r1;
        DEFAULT_CHECK_CURSOR = 0L;
    }

    public GetMyCouponsReq(Boolean r8, Boolean r9, Boolean r10, Page r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetMyCouponsReq(Boolean r2, Boolean r3, Boolean r4, Page r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.valid = r2;
        this.used = r3;
        this.expired = r4;
        this.page = r5;
        this.check_cursor = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMyCouponsReq) == true) goto L8;
        return false;
    L8:
        GetMyCouponsReq r6 = (GetMyCouponsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.valid, r6.valid) == false) goto L21;
        if (Internal.equals(this.used, r6.used) == false) goto L21;
        if (Internal.equals(this.expired, r6.expired) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (Internal.equals(this.check_cursor, r6.check_cursor) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.valid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.used;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.expired;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Page r12 = this.page;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.check_cursor;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.valid = this.valid.booleanValue();
        r0.used = this.used.booleanValue();
        r0.expired = this.expired.booleanValue();
        r0.page = this.page;
        r0.check_cursor = this.check_cursor.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
