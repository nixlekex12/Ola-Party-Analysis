package net.ihago.money.api.firstrechargeac;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGiftInfosReq extends AndroidMessage<GetGiftInfosReq, Builder> {
    public static final ProtoAdapter<GetGiftInfosReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGiftInfosReq> CREATOR = null;
    public static final String DEFAULT_FROM_SERVICE = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String from_service;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> gift_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetGiftInfosReq, Builder> {
        public String from_service;
        public List<Long> gift_ids;
        public long uid;

        public Builder() {
            this.gift_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGiftInfosReq build() {
            return new GetGiftInfosReq(Long.valueOf(this.uid), this.gift_ids, this.from_service, super.buildUnknownFields());
        }

        public Builder from_service(String r1) {
            this.from_service = r1;
            return this;
        }

        public Builder gift_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.gift_ids = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGiftInfosReq> r0 = ProtoAdapter.newMessageAdapter(GetGiftInfosReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public GetGiftInfosReq(Long r2, List<Long> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGiftInfosReq(Long r2, List<Long> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.gift_ids = Internal.immutableCopyOf("gift_ids", r3);
        this.from_service = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGiftInfosReq) == true) goto L8;
        return false;
    L8:
        GetGiftInfosReq r6 = (GetGiftInfosReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (this.gift_ids.equals(r6.gift_ids) == false) goto L17;
        if (Internal.equals(this.from_service, r6.from_service) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.gift_ids.hashCode()) * 37;
        String r6 = this.from_service;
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
        r0.uid = this.uid.longValue();
        r0.gift_ids = Internal.copyOf(this.gift_ids);
        r0.from_service = this.from_service;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
