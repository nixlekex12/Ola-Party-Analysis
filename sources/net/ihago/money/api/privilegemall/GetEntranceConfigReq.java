package net.ihago.money.api.privilegemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntranceConfigReq extends AndroidMessage<GetEntranceConfigReq, Builder> {
    public static final ProtoAdapter<GetEntranceConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetEntranceConfigReq> CREATOR = null;
    public static final Long DEFAULT_LAST_CLICK_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long last_click_ts;

    public static final class Builder extends Message.Builder<GetEntranceConfigReq, Builder> {
        public long last_click_ts;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntranceConfigReq build() {
            return new GetEntranceConfigReq(Long.valueOf(this.last_click_ts), super.buildUnknownFields());
        }

        public Builder last_click_ts(Long r3) {
            this.last_click_ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntranceConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetEntranceConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LAST_CLICK_TS = 0L;
    }

    public GetEntranceConfigReq(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetEntranceConfigReq(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.last_click_ts = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntranceConfigReq) == true) goto L8;
        return false;
    L8:
        GetEntranceConfigReq r6 = (GetEntranceConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.last_click_ts, r6.last_click_ts) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.last_click_ts;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.last_click_ts = this.last_click_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
