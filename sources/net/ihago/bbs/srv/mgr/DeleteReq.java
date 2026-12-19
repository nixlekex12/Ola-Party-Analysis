package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class DeleteReq extends AndroidMessage<DeleteReq, Builder> {
    public static final ProtoAdapter<DeleteReq> ADAPTER = null;
    public static final Parcelable.Creator<DeleteReq> CREATOR = null;
    public static final Integer DEFAULT_OP_TYPE = null;
    public static final String DEFAULT_POST_ID = "";
    public static final String DEFAULT_POST_PG_SOURCE = "";
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer op_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String post_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String post_pg_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String token;

    public static final class Builder extends Message.Builder<DeleteReq, Builder> {
        public int op_type;
        public String post_id;
        public String post_pg_source;
        public String token;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DeleteReq build() {
            return new DeleteReq(this.post_id, this.token, this.post_pg_source, Integer.valueOf(this.op_type), super.buildUnknownFields());
        }

        public Builder op_type(Integer r1) {
            this.op_type = r1.intValue();
            return this;
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }

        public Builder post_pg_source(String r1) {
            this.post_pg_source = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DeleteReq> r0 = ProtoAdapter.newMessageAdapter(DeleteReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OP_TYPE = 0;
    }

    public DeleteReq(String r7, String r8, String r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public DeleteReq(String r2, String r3, String r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.post_id = r2;
        this.token = r3;
        this.post_pg_source = r4;
        this.op_type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeleteReq) == true) goto L8;
        return false;
    L8:
        DeleteReq r6 = (DeleteReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L19;
        if (Internal.equals(this.token, r6.token) == false) goto L19;
        if (Internal.equals(this.post_pg_source, r6.post_pg_source) == false) goto L19;
        if (Internal.equals(this.op_type, r6.op_type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.post_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.token;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.post_pg_source;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.op_type;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.post_id = this.post_id;
        r0.token = this.token;
        r0.post_pg_source = this.post_pg_source;
        r0.op_type = this.op_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
