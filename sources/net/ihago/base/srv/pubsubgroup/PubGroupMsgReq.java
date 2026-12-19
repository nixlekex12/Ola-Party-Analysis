package net.ihago.base.srv.pubsubgroup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.ymicro.srv.ypush.PayloadType;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PubGroupMsgReq extends AndroidMessage<PubGroupMsgReq, Builder> {
    public static final ProtoAdapter<PubGroupMsgReq> ADAPTER = null;
    public static final Parcelable.Creator<PubGroupMsgReq> CREATOR = null;
    public static final String DEFAULT_GROUP = "";
    public static final ByteString DEFAULT_PAYLOAD = null;
    public static final PayloadType DEFAULT_PAYLOADTYPE = null;
    public static final Long DEFAULT_SEQID = null;
    public static final String DEFAULT_SNAME = "";
    public static final Long DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _payloadtype_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String group;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 6)
    public final ByteString payload;

    @WireField(adapter = "net.ihago.ymicro.srv.ypush.PayloadType#ADAPTER", tag = 5)
    public final PayloadType payloadtype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long seqid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String sname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long uri;

    public static final class Builder extends Message.Builder<PubGroupMsgReq, Builder> {
        private int _payloadtype_value;
        public String group;
        public ByteString payload;
        public PayloadType payloadtype;
        public long seqid;
        public String sname;
        public long uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._payloadtype_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PubGroupMsgReq build() {
            return new PubGroupMsgReq(Long.valueOf(this.seqid), this.group, this.sname, Long.valueOf(this.uri), this.payloadtype, this._payloadtype_value, this.payload, super.buildUnknownFields());
        }

        public Builder group(String r1) {
            this.group = r1;
            return this;
        }

        public Builder payload(ByteString r1) {
            this.payload = r1;
            return this;
        }

        public Builder payloadtype(PayloadType r2) {
            this.payloadtype = r2;
            if (r2 == PayloadType.UNRECOGNIZED) goto L5;
            this._payloadtype_value = r2.getValue();
        L5:
            return this;
        }

        public Builder seqid(Long r3) {
            this.seqid = r3.longValue();
            return this;
        }

        public Builder sname(String r1) {
            this.sname = r1;
            return this;
        }

        public Builder uri(Long r3) {
            this.uri = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PubGroupMsgReq> r0 = ProtoAdapter.newMessageAdapter(PubGroupMsgReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQID = 0L;
        DEFAULT_URI = 0L;
        DEFAULT_PAYLOADTYPE = PayloadType.PAYLOAD_TYPE_PB;
        DEFAULT_PAYLOAD = ByteString.EMPTY;
    }

    public PubGroupMsgReq(Long r10, String r11, String r12, Long r13, PayloadType r14, int r15, ByteString r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public PubGroupMsgReq(Long r2, String r3, String r4, Long r5, PayloadType r6, int r7, ByteString r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_PAYLOADTYPE.getValue();
        this.seqid = r2;
        this.group = r3;
        this.sname = r4;
        this.uri = r5;
        this.payloadtype = r6;
        this._payloadtype_value = r7;
        this.payload = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PubGroupMsgReq) == true) goto L8;
        return false;
    L8:
        PubGroupMsgReq r6 = (PubGroupMsgReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.seqid, r6.seqid) == false) goto L25;
        if (Internal.equals(this.group, r6.group) == false) goto L25;
        if (Internal.equals(this.sname, r6.sname) == false) goto L25;
        if (Internal.equals(this.uri, r6.uri) == false) goto L25;
        if (Internal.equals(this.payloadtype, r6.payloadtype) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._payloadtype_value), Integer.valueOf(r6._payloadtype_value)) == false) goto L25;
        if (Internal.equals(this.payload, r6.payload) == false) goto L25;
        return true;
    }

    public final int getPayloadtypeValue() {
        return this._payloadtype_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.seqid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.group;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.sname;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.uri;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PayloadType r15 = this.payloadtype;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this._payloadtype_value) * 37;
        ByteString r18 = this.payload;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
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
        r0.group = this.group;
        r0.sname = this.sname;
        r0.uri = this.uri.longValue();
        r0.payloadtype = this.payloadtype;
        Builder.access$002(r0, this._payloadtype_value);
        r0.payload = this.payload;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
