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
public final class AckMsgRes extends AndroidMessage<AckMsgRes, Builder> {
    public static final ProtoAdapter<AckMsgRes> ADAPTER = null;
    public static final Parcelable.Creator<AckMsgRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> seqs;

    public static final class Builder extends Message.Builder<AckMsgRes, Builder> {
        public List<String> seqs;

        public Builder() {
            this.seqs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AckMsgRes build() {
            return new AckMsgRes(this.seqs, super.buildUnknownFields());
        }

        public Builder seqs(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.seqs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AckMsgRes> r0 = ProtoAdapter.newMessageAdapter(AckMsgRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AckMsgRes(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public AckMsgRes(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.seqs = Internal.immutableCopyOf("seqs", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AckMsgRes) == true) goto L8;
        return false;
    L8:
        AckMsgRes r6 = (AckMsgRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.seqs.equals(r6.seqs) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.seqs.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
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
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
