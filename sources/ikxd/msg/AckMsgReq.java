package ikxd.msg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AckMsgReq extends AndroidMessage<AckMsgReq, Builder> {
    public static final ProtoAdapter<AckMsgReq> ADAPTER = null;
    public static final Parcelable.Creator<AckMsgReq> CREATOR = null;
    public static final Boolean DEFAULT_FRONT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean front;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> seqs;

    public static final class Builder extends Message.Builder<AckMsgReq, Builder> {
        public boolean front;
        public List<String> seqs;

        public Builder() {
            this.seqs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AckMsgReq build() {
            return new AckMsgReq(this.seqs, Boolean.valueOf(this.front), super.buildUnknownFields());
        }

        public Builder front(Boolean r1) {
            this.front = r1.booleanValue();
            return this;
        }

        public Builder seqs(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.seqs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AckMsgReq> r0 = ProtoAdapter.newMessageAdapter(AckMsgReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FRONT = Boolean.FALSE;
    }

    public AckMsgReq(List<String> r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public AckMsgReq(List<String> r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.seqs = Internal.immutableCopyOf("seqs", r2);
        this.front = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AckMsgReq) == true) goto L8;
        return false;
    L8:
        AckMsgReq r6 = (AckMsgReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.seqs.equals(r6.seqs) == false) goto L15;
        if (Internal.equals(this.front, r6.front) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.seqs.hashCode()) * 37;
        Boolean r2 = this.front;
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
        r0.seqs = Internal.copyOf(this.seqs);
        r0.front = this.front.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
