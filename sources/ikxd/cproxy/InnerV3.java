package ikxd.cproxy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class InnerV3 extends AndroidMessage<InnerV3, Builder> {
    public static final ProtoAdapter<InnerV3> ADAPTER = null;
    public static final Parcelable.Creator<InnerV3> CREATOR = null;
    public static final Long DEFAULT_MAGIC = null;
    public static final Integer DEFAULT_MSGTYPE = null;
    public static final ByteString DEFAULT_PAYLOAD = null;
    public static final Long DEFAULT_SEQID = null;
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long magic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer msgtype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 10)
    public final ByteString payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long seqid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer version;

    public static final class Builder extends Message.Builder<InnerV3, Builder> {
        public long magic;
        public int msgtype;
        public ByteString payload;
        public long seqid;
        public int version;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InnerV3 build() {
            return new InnerV3(Long.valueOf(this.seqid), Integer.valueOf(this.msgtype), Integer.valueOf(this.version), Long.valueOf(this.magic), this.payload, super.buildUnknownFields());
        }

        public Builder magic(Long r3) {
            this.magic = r3.longValue();
            return this;
        }

        public Builder msgtype(Integer r1) {
            this.msgtype = r1.intValue();
            return this;
        }

        public Builder payload(ByteString r1) {
            this.payload = r1;
            return this;
        }

        public Builder seqid(Long r3) {
            this.seqid = r3.longValue();
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InnerV3> r0 = ProtoAdapter.newMessageAdapter(InnerV3.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQID = 0L;
        DEFAULT_MSGTYPE = 0;
        DEFAULT_VERSION = 0;
        DEFAULT_MAGIC = 0L;
        DEFAULT_PAYLOAD = ByteString.EMPTY;
    }

    public InnerV3(Long r8, Integer r9, Integer r10, Long r11, ByteString r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public InnerV3(Long r2, Integer r3, Integer r4, Long r5, ByteString r6, ByteString r7) {
        super(ADAPTER, r7);
        this.seqid = r2;
        this.msgtype = r3;
        this.version = r4;
        this.magic = r5;
        this.payload = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InnerV3) == true) goto L8;
        return false;
    L8:
        InnerV3 r6 = (InnerV3) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.seqid, r6.seqid) == false) goto L21;
        if (Internal.equals(this.msgtype, r6.msgtype) == false) goto L21;
        if (Internal.equals(this.version, r6.version) == false) goto L21;
        if (Internal.equals(this.magic, r6.magic) == false) goto L21;
        if (Internal.equals(this.payload, r6.payload) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.seqid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.msgtype;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.version;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.magic;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ByteString r15 = this.payload;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.msgtype = this.msgtype.intValue();
        r0.version = this.version.intValue();
        r0.magic = this.magic.longValue();
        r0.payload = this.payload;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
