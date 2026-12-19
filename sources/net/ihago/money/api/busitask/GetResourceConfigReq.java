package net.ihago.money.api.busitask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetResourceConfigReq extends AndroidMessage<GetResourceConfigReq, Builder> {
    public static final ProtoAdapter<GetResourceConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetResourceConfigReq> CREATOR = null;
    public static final String DEFAULT_VER = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String ver;

    public static final class Builder extends Message.Builder<GetResourceConfigReq, Builder> {
        public String ver;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetResourceConfigReq build() {
            return new GetResourceConfigReq(this.ver, super.buildUnknownFields());
        }

        public Builder ver(String r1) {
            this.ver = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetResourceConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetResourceConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetResourceConfigReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetResourceConfigReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.ver = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetResourceConfigReq) == true) goto L8;
        return false;
    L8:
        GetResourceConfigReq r6 = (GetResourceConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.ver, r6.ver) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.ver;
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
        r0.ver = this.ver;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
