package net.ihago.msg.api.msg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchSetDisturbSwitchReq extends AndroidMessage<BatchSetDisturbSwitchReq, Builder> {
    public static final ProtoAdapter<BatchSetDisturbSwitchReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchSetDisturbSwitchReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.msg.api.msg.SwitchStatus#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Map<Integer, SwitchStatus> status;

    public static final class Builder extends Message.Builder<BatchSetDisturbSwitchReq, Builder> {
        public Map<Integer, SwitchStatus> status;

        public Builder() {
            this.status = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchSetDisturbSwitchReq build() {
            return new BatchSetDisturbSwitchReq(this.status, super.buildUnknownFields());
        }

        public Builder status(Map<Integer, SwitchStatus> r1) {
            Internal.checkElementsNotNull(r1);
            this.status = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchSetDisturbSwitchReq> r0 = ProtoAdapter.newMessageAdapter(BatchSetDisturbSwitchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchSetDisturbSwitchReq(Map<Integer, SwitchStatus> r2) {
        this(r2, ByteString.EMPTY);
    }

    public BatchSetDisturbSwitchReq(Map<Integer, SwitchStatus> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.status = Internal.immutableCopyOf("status", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchSetDisturbSwitchReq) == true) goto L8;
        return false;
    L8:
        BatchSetDisturbSwitchReq r6 = (BatchSetDisturbSwitchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.status.equals(r6.status) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.status.hashCode();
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
        r0.status = Internal.copyOf(this.status);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
