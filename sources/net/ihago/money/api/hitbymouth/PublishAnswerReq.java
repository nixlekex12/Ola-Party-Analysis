package net.ihago.money.api.hitbymouth;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PublishAnswerReq extends AndroidMessage<PublishAnswerReq, Builder> {
    public static final ProtoAdapter<PublishAnswerReq> ADAPTER = null;
    public static final Parcelable.Creator<PublishAnswerReq> CREATOR = null;
    public static final Long DEFAULT_SEAT = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<PublishAnswerReq, Builder> {
        public long seat;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PublishAnswerReq build() {
            return new PublishAnswerReq(Long.valueOf(this.seat), Long.valueOf(this.uid), super.buildUnknownFields());
        }

        public Builder seat(Long r3) {
            this.seat = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PublishAnswerReq> r0 = ProtoAdapter.newMessageAdapter(PublishAnswerReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT = 0L;
        DEFAULT_UID = 0L;
    }

    public PublishAnswerReq(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PublishAnswerReq(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.seat = r2;
        this.uid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PublishAnswerReq) == true) goto L8;
        return false;
    L8:
        PublishAnswerReq r6 = (PublishAnswerReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.seat, r6.seat) == false) goto L15;
        if (Internal.equals(this.uid, r6.uid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.seat;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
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
        r0.seat = this.seat.longValue();
        r0.uid = this.uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
