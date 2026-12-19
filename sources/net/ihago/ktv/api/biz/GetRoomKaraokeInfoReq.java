package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomKaraokeInfoReq extends AndroidMessage<GetRoomKaraokeInfoReq, Builder> {
    public static final ProtoAdapter<GetRoomKaraokeInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomKaraokeInfoReq> CREATOR = null;
    public static final Integer DEFAULT_OFFSET = null;
    public static final Integer DEFAULT_QUERY_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ktv.api.biz.ExtendKey#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<ExtendKey> keys;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer query_count;

    public static final class Builder extends Message.Builder<GetRoomKaraokeInfoReq, Builder> {
        public List<ExtendKey> keys;
        public int offset;
        public int query_count;

        public Builder() {
            this.keys = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomKaraokeInfoReq build() {
            return new GetRoomKaraokeInfoReq(Integer.valueOf(this.offset), Integer.valueOf(this.query_count), this.keys, super.buildUnknownFields());
        }

        public Builder keys(List<ExtendKey> r1) {
            Internal.checkElementsNotNull(r1);
            this.keys = r1;
            return this;
        }

        public Builder offset(Integer r1) {
            this.offset = r1.intValue();
            return this;
        }

        public Builder query_count(Integer r1) {
            this.query_count = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomKaraokeInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetRoomKaraokeInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OFFSET = 0;
        DEFAULT_QUERY_COUNT = 0;
    }

    public GetRoomKaraokeInfoReq(Integer r2, Integer r3, List<ExtendKey> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetRoomKaraokeInfoReq(Integer r2, Integer r3, List<ExtendKey> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.offset = r2;
        this.query_count = r3;
        this.keys = Internal.immutableCopyOf("keys", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomKaraokeInfoReq) == true) goto L8;
        return false;
    L8:
        GetRoomKaraokeInfoReq r6 = (GetRoomKaraokeInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.offset, r6.offset) == false) goto L17;
        if (Internal.equals(this.query_count, r6.query_count) == false) goto L17;
        if (this.keys.equals(r6.keys) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.offset;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.query_count;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.keys.hashCode();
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
        r0.offset = this.offset.intValue();
        r0.query_count = this.query_count.intValue();
        r0.keys = Internal.copyOf(this.keys);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
