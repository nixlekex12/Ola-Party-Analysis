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
public final class NotifyPullMsg extends AndroidMessage<NotifyPullMsg, Builder> {
    public static final ProtoAdapter<NotifyPullMsg> ADAPTER = null;
    public static final Parcelable.Creator<NotifyPullMsg> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.msg.MsgItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MsgItem> msgs;

    public static final class Builder extends Message.Builder<NotifyPullMsg, Builder> {
        public List<MsgItem> msgs;

        public Builder() {
            this.msgs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyPullMsg build() {
            return new NotifyPullMsg(this.msgs, super.buildUnknownFields());
        }

        public Builder msgs(List<MsgItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.msgs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyPullMsg> r0 = ProtoAdapter.newMessageAdapter(NotifyPullMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NotifyPullMsg(List<MsgItem> r2) {
        this(r2, ByteString.EMPTY);
    }

    public NotifyPullMsg(List<MsgItem> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.msgs = Internal.immutableCopyOf("msgs", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyPullMsg) == true) goto L8;
        return false;
    L8:
        NotifyPullMsg r6 = (NotifyPullMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.msgs.equals(r6.msgs) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.msgs.hashCode();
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
        r0.msgs = Internal.copyOf(this.msgs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
