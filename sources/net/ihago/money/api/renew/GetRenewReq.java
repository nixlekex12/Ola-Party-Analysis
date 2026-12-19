package net.ihago.money.api.renew;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRenewReq extends AndroidMessage<GetRenewReq, Builder> {
    public static final ProtoAdapter<GetRenewReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRenewReq> CREATOR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> reward_types;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetRenewReq, Builder> {
        public List<Long> reward_types;
        public long uid;

        public Builder() {
            this.reward_types = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRenewReq build() {
            return new GetRenewReq(Long.valueOf(this.uid), this.reward_types, super.buildUnknownFields());
        }

        public Builder reward_types(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.reward_types = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRenewReq> r0 = ProtoAdapter.newMessageAdapter(GetRenewReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public GetRenewReq(Long r2, List<Long> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetRenewReq(Long r2, List<Long> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = r2;
        this.reward_types = Internal.immutableCopyOf("reward_types", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRenewReq) == true) goto L8;
        return false;
    L8:
        GetRenewReq r6 = (GetRenewReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L15;
        if (this.reward_types.equals(r6.reward_types) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.reward_types.hashCode();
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
        r0.uid = this.uid.longValue();
        r0.reward_types = Internal.copyOf(this.reward_types);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
