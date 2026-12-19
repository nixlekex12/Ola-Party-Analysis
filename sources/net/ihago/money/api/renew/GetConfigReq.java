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
public final class GetConfigReq extends AndroidMessage<GetConfigReq, Builder> {
    public static final ProtoAdapter<GetConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> renew_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> reward_types;

    public static final class Builder extends Message.Builder<GetConfigReq, Builder> {
        public List<Long> renew_ids;
        public List<Long> reward_types;

        public Builder() {
            this.renew_ids = Internal.newMutableList();
            this.reward_types = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigReq build() {
            return new GetConfigReq(this.renew_ids, this.reward_types, super.buildUnknownFields());
        }

        public Builder renew_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.renew_ids = r1;
            return this;
        }

        public Builder reward_types(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.reward_types = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetConfigReq(List<Long> r2, List<Long> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetConfigReq(List<Long> r2, List<Long> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.renew_ids = Internal.immutableCopyOf("renew_ids", r2);
        this.reward_types = Internal.immutableCopyOf("reward_types", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigReq) == true) goto L8;
        return false;
    L8:
        GetConfigReq r6 = (GetConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.renew_ids.equals(r6.renew_ids) == false) goto L15;
        if (this.reward_types.equals(r6.reward_types) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (((unknownFields().hashCode() * 37) + this.renew_ids.hashCode()) * 37) + this.reward_types.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.renew_ids = Internal.copyOf(this.renew_ids);
        r0.reward_types = Internal.copyOf(this.reward_types);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
