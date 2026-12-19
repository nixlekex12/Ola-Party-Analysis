package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetNTYouMightLikeRoomsReq extends AndroidMessage<GetNTYouMightLikeRoomsReq, Builder> {
    public static final ProtoAdapter<GetNTYouMightLikeRoomsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetNTYouMightLikeRoomsReq> CREATOR = null;
    public static final Long DEFAULT_FETCH_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long fetch_num;

    public static final class Builder extends Message.Builder<GetNTYouMightLikeRoomsReq, Builder> {
        public long fetch_num;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetNTYouMightLikeRoomsReq build() {
            return new GetNTYouMightLikeRoomsReq(Long.valueOf(this.fetch_num), super.buildUnknownFields());
        }

        public Builder fetch_num(Long r3) {
            this.fetch_num = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetNTYouMightLikeRoomsReq> r0 = ProtoAdapter.newMessageAdapter(GetNTYouMightLikeRoomsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FETCH_NUM = 0L;
    }

    public GetNTYouMightLikeRoomsReq(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetNTYouMightLikeRoomsReq(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.fetch_num = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetNTYouMightLikeRoomsReq) == true) goto L8;
        return false;
    L8:
        GetNTYouMightLikeRoomsReq r6 = (GetNTYouMightLikeRoomsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.fetch_num, r6.fetch_num) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.fetch_num;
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
        r0.fetch_num = this.fetch_num.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
