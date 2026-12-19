package net.ihago.base.api.accessrecords;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetUserHomePageAccessRecordsReq extends AndroidMessage<GetUserHomePageAccessRecordsReq, Builder> {
    public static final ProtoAdapter<GetUserHomePageAccessRecordsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserHomePageAccessRecordsReq> CREATOR = null;
    public static final Long DEFAULT_START_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long start_time;

    public static final class Builder extends Message.Builder<GetUserHomePageAccessRecordsReq, Builder> {
        public Page page;
        public long start_time;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserHomePageAccessRecordsReq build() {
            return new GetUserHomePageAccessRecordsReq(this.page, Long.valueOf(this.start_time), super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserHomePageAccessRecordsReq> r0 = ProtoAdapter.newMessageAdapter(GetUserHomePageAccessRecordsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START_TIME = 0L;
    }

    public GetUserHomePageAccessRecordsReq(Page r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetUserHomePageAccessRecordsReq(Page r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.page = r2;
        this.start_time = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserHomePageAccessRecordsReq) == true) goto L8;
        return false;
    L8:
        GetUserHomePageAccessRecordsReq r6 = (GetUserHomePageAccessRecordsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L15;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.start_time;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.start_time = this.start_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
