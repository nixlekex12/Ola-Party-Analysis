package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBannerInfoByActIdReq extends AndroidMessage<GetBannerInfoByActIdReq, Builder> {
    public static final ProtoAdapter<GetBannerInfoByActIdReq> ADAPTER = null;
    public static final Parcelable.Creator<GetBannerInfoByActIdReq> CREATOR = null;
    public static final Integer DEFAULT_ACT_ID = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer act_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GetBannerInfoByActIdReq, Builder> {
        public int act_id;
        public long sequence;

        public Builder() {
        }

        public Builder act_id(Integer r1) {
            this.act_id = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBannerInfoByActIdReq build() {
            return new GetBannerInfoByActIdReq(Long.valueOf(this.sequence), Integer.valueOf(this.act_id), super.buildUnknownFields());
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetBannerInfoByActIdReq> r0 = ProtoAdapter.newMessageAdapter(GetBannerInfoByActIdReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_ACT_ID = 0;
    }

    public GetBannerInfoByActIdReq(Long r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetBannerInfoByActIdReq(Long r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.sequence = r2;
        this.act_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBannerInfoByActIdReq) == true) goto L8;
        return false;
    L8:
        GetBannerInfoByActIdReq r6 = (GetBannerInfoByActIdReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L15;
        if (Internal.equals(this.act_id, r6.act_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.act_id;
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
        r0.sequence = this.sequence.longValue();
        r0.act_id = this.act_id.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
