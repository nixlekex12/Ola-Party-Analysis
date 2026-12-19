package ikxd.cproxy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AddFakeReliableMsgsReq extends AndroidMessage<AddFakeReliableMsgsReq, Builder> {
    public static final ProtoAdapter<AddFakeReliableMsgsReq> ADAPTER = null;
    public static final Parcelable.Creator<AddFakeReliableMsgsReq> CREATOR = null;
    public static final Long DEFAULT_SEQID = null;
    public static final Long DEFAULT_UID = null;
    public static final Integer DEFAULT_USE_V3 = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long seqid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer use_v3;

    public static final class Builder extends Message.Builder<AddFakeReliableMsgsReq, Builder> {
        public long seqid;
        public long uid;
        public int use_v3;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddFakeReliableMsgsReq build() {
            return new AddFakeReliableMsgsReq(Long.valueOf(this.seqid), Long.valueOf(this.uid), Integer.valueOf(this.use_v3), super.buildUnknownFields());
        }

        public Builder seqid(Long r3) {
            this.seqid = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder use_v3(Integer r1) {
            this.use_v3 = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AddFakeReliableMsgsReq> r0 = ProtoAdapter.newMessageAdapter(AddFakeReliableMsgsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQID = 0L;
        DEFAULT_UID = 0L;
        DEFAULT_USE_V3 = 0;
    }

    public AddFakeReliableMsgsReq(Long r2, Long r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AddFakeReliableMsgsReq(Long r2, Long r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.seqid = r2;
        this.uid = r3;
        this.use_v3 = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddFakeReliableMsgsReq) == true) goto L8;
        return false;
    L8:
        AddFakeReliableMsgsReq r6 = (AddFakeReliableMsgsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.seqid, r6.seqid) == false) goto L17;
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.use_v3, r6.use_v3) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.seqid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.use_v3;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.seqid = this.seqid.longValue();
        r0.uid = this.uid.longValue();
        r0.use_v3 = this.use_v3.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
