package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CatchUpFailNotify extends AndroidMessage<CatchUpFailNotify, Builder> {
    public static final ProtoAdapter<CatchUpFailNotify> ADAPTER = null;
    public static final Parcelable.Creator<CatchUpFailNotify> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_SEAT_INDEX = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long seat_index;

    public static final class Builder extends Message.Builder<CatchUpFailNotify, Builder> {
        public String cid;
        public long seat_index;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CatchUpFailNotify build() {
            return new CatchUpFailNotify(Long.valueOf(this.seat_index), this.cid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder seat_index(Long r3) {
            this.seat_index = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CatchUpFailNotify> r0 = ProtoAdapter.newMessageAdapter(CatchUpFailNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT_INDEX = 0L;
    }

    public CatchUpFailNotify(Long r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CatchUpFailNotify(Long r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.seat_index = r2;
        this.cid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CatchUpFailNotify) == true) goto L8;
        return false;
    L8:
        CatchUpFailNotify r6 = (CatchUpFailNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.seat_index, r6.seat_index) == false) goto L15;
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.seat_index;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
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
        r0.seat_index = this.seat_index.longValue();
        r0.cid = this.cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
