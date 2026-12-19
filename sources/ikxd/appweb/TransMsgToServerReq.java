package ikxd.appweb;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TransMsgToServerReq extends AndroidMessage<TransMsgToServerReq, Builder> {
    public static final ProtoAdapter<TransMsgToServerReq> ADAPTER = null;
    public static final Parcelable.Creator<TransMsgToServerReq> CREATOR = null;
    public static final String DEFAULT_CONTEXT = "";
    public static final String DEFAULT_TYPE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String type;

    public static final class Builder extends Message.Builder<TransMsgToServerReq, Builder> {
        public String context;
        public String type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TransMsgToServerReq build() {
            return new TransMsgToServerReq(this.type, this.context, super.buildUnknownFields());
        }

        public Builder context(String r1) {
            this.context = r1;
            return this;
        }

        public Builder type(String r1) {
            this.type = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TransMsgToServerReq> r0 = ProtoAdapter.newMessageAdapter(TransMsgToServerReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public TransMsgToServerReq(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public TransMsgToServerReq(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.type = r2;
        this.context = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TransMsgToServerReq) == true) goto L8;
        return false;
    L8:
        TransMsgToServerReq r6 = (TransMsgToServerReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L15;
        if (Internal.equals(this.context, r6.context) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.context;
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
        r0.type = this.type;
        r0.context = this.context;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
