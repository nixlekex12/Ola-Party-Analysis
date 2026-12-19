package net.ihago.money.api.adsleaderboard;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ExchangePrivilegeReq extends AndroidMessage<ExchangePrivilegeReq, Builder> {
    public static final ProtoAdapter<ExchangePrivilegeReq> ADAPTER = null;
    public static final Parcelable.Creator<ExchangePrivilegeReq> CREATOR = null;
    public static final Long DEFAULT_EXCHANGE_TIME = null;
    public static final Long DEFAULT_PRIVILEGE_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long exchange_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long privilege_id;

    public static final class Builder extends Message.Builder<ExchangePrivilegeReq, Builder> {
        public long exchange_time;
        public long privilege_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ExchangePrivilegeReq build() {
            return new ExchangePrivilegeReq(Long.valueOf(this.privilege_id), Long.valueOf(this.exchange_time), super.buildUnknownFields());
        }

        public Builder exchange_time(Long r3) {
            this.exchange_time = r3.longValue();
            return this;
        }

        public Builder privilege_id(Long r3) {
            this.privilege_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ExchangePrivilegeReq> r0 = ProtoAdapter.newMessageAdapter(ExchangePrivilegeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PRIVILEGE_ID = 0L;
        DEFAULT_EXCHANGE_TIME = 0L;
    }

    public ExchangePrivilegeReq(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ExchangePrivilegeReq(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.privilege_id = r2;
        this.exchange_time = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ExchangePrivilegeReq) == true) goto L8;
        return false;
    L8:
        ExchangePrivilegeReq r6 = (ExchangePrivilegeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.privilege_id, r6.privilege_id) == false) goto L15;
        if (Internal.equals(this.exchange_time, r6.exchange_time) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.privilege_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.exchange_time;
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
        r0.privilege_id = this.privilege_id.longValue();
        r0.exchange_time = this.exchange_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
