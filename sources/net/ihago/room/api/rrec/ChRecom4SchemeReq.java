package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChRecom4SchemeReq extends AndroidMessage<ChRecom4SchemeReq, Builder> {
    public static final ProtoAdapter<ChRecom4SchemeReq> ADAPTER = null;
    public static final Parcelable.Creator<ChRecom4SchemeReq> CREATOR = null;
    public static final Integer DEFAULT_CAT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer cat_id;

    public static final class Builder extends Message.Builder<ChRecom4SchemeReq, Builder> {
        public int cat_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChRecom4SchemeReq build() {
            return new ChRecom4SchemeReq(Integer.valueOf(this.cat_id), super.buildUnknownFields());
        }

        public Builder cat_id(Integer r1) {
            this.cat_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChRecom4SchemeReq> r0 = ProtoAdapter.newMessageAdapter(ChRecom4SchemeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CAT_ID = 0;
    }

    public ChRecom4SchemeReq(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public ChRecom4SchemeReq(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.cat_id = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChRecom4SchemeReq) == true) goto L8;
        return false;
    L8:
        ChRecom4SchemeReq r6 = (ChRecom4SchemeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.cat_id, r6.cat_id) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.cat_id;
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
        r0.cat_id = this.cat_id.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
