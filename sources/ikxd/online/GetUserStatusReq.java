package ikxd.online;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetUserStatusReq extends AndroidMessage<GetUserStatusReq, Builder> {
    public static final ProtoAdapter<GetUserStatusReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserStatusReq> CREATOR = null;
    public static final Long DEFAULT_FROM_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 2)
    public final Long from_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<GetUserStatusReq, Builder> {
        public long from_type;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserStatusReq build() {
            return new GetUserStatusReq(this.uids, Long.valueOf(this.from_type), super.buildUnknownFields());
        }

        public Builder from_type(Long r3) {
            this.from_type = r3.longValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserStatusReq> r0 = ProtoAdapter.newMessageAdapter(GetUserStatusReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FROM_TYPE = 0L;
    }

    public GetUserStatusReq(List<Long> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetUserStatusReq(List<Long> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.from_type = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserStatusReq) == true) goto L8;
        return false;
    L8:
        GetUserStatusReq r6 = (GetUserStatusReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L15;
        if (Internal.equals(this.from_type, r6.from_type) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37;
        Long r2 = this.from_type;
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
        r0.uids = Internal.copyOf(this.uids);
        r0.from_type = this.from_type.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
