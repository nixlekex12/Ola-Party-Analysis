package net.ihago.recommend.api.discovery;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPartyMastersReq extends AndroidMessage<GetPartyMastersReq, Builder> {
    public static final ProtoAdapter<GetPartyMastersReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPartyMastersReq> CREATOR = null;
    public static final String DEFAULT_COUNTRY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String country;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    public static final class Builder extends Message.Builder<GetPartyMastersReq, Builder> {
        public String country;
        public Page page;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPartyMastersReq build() {
            return new GetPartyMastersReq(this.country, this.page, super.buildUnknownFields());
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPartyMastersReq> r0 = ProtoAdapter.newMessageAdapter(GetPartyMastersReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPartyMastersReq(String r2, Page r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetPartyMastersReq(String r2, Page r3, ByteString r4) {
        super(ADAPTER, r4);
        this.country = r2;
        this.page = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPartyMastersReq) == true) goto L8;
        return false;
    L8:
        GetPartyMastersReq r6 = (GetPartyMastersReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.country, r6.country) == false) goto L15;
        if (Internal.equals(this.page, r6.page) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.country;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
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
        r0.country = this.country;
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
