package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MultiVideoMatchReq extends AndroidMessage<MultiVideoMatchReq, Builder> {
    public static final ProtoAdapter<MultiVideoMatchReq> ADAPTER = null;
    public static final Parcelable.Creator<MultiVideoMatchReq> CREATOR = null;
    public static final Integer DEFAULT_MATCH_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer match_type;

    public static final class Builder extends Message.Builder<MultiVideoMatchReq, Builder> {
        public int match_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MultiVideoMatchReq build() {
            return new MultiVideoMatchReq(Integer.valueOf(this.match_type), super.buildUnknownFields());
        }

        public Builder match_type(Integer r1) {
            this.match_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MultiVideoMatchReq> r0 = ProtoAdapter.newMessageAdapter(MultiVideoMatchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MATCH_TYPE = 0;
    }

    public MultiVideoMatchReq(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public MultiVideoMatchReq(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.match_type = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MultiVideoMatchReq) == true) goto L8;
        return false;
    L8:
        MultiVideoMatchReq r6 = (MultiVideoMatchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.match_type, r6.match_type) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.match_type;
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
        r0.match_type = this.match_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
