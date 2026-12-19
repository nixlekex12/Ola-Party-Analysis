package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRecommendedDressupReq extends AndroidMessage<GetRecommendedDressupReq, Builder> {
    public static final ProtoAdapter<GetRecommendedDressupReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRecommendedDressupReq> CREATOR = null;
    public static final Integer DEFAULT_GENDER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer gender;

    public static final class Builder extends Message.Builder<GetRecommendedDressupReq, Builder> {
        public int gender;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRecommendedDressupReq build() {
            return new GetRecommendedDressupReq(Integer.valueOf(this.gender), super.buildUnknownFields());
        }

        public Builder gender(Integer r1) {
            this.gender = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRecommendedDressupReq> r0 = ProtoAdapter.newMessageAdapter(GetRecommendedDressupReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GENDER = 0;
    }

    public GetRecommendedDressupReq(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetRecommendedDressupReq(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.gender = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRecommendedDressupReq) == true) goto L8;
        return false;
    L8:
        GetRecommendedDressupReq r6 = (GetRecommendedDressupReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.gender, r6.gender) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.gender;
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
        r0.gender = this.gender.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
