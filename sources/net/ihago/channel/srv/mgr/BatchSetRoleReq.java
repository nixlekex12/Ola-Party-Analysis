package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchSetRoleReq extends AndroidMessage<BatchSetRoleReq, Builder> {
    public static final ProtoAdapter<BatchSetRoleReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchSetRoleReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.SetRoleReq#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<SetRoleReq> set_role_reqs;

    public static final class Builder extends Message.Builder<BatchSetRoleReq, Builder> {
        public List<SetRoleReq> set_role_reqs;

        public Builder() {
            this.set_role_reqs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchSetRoleReq build() {
            return new BatchSetRoleReq(this.set_role_reqs, super.buildUnknownFields());
        }

        public Builder set_role_reqs(List<SetRoleReq> r1) {
            Internal.checkElementsNotNull(r1);
            this.set_role_reqs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchSetRoleReq> r0 = ProtoAdapter.newMessageAdapter(BatchSetRoleReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchSetRoleReq(List<SetRoleReq> r2) {
        this(r2, ByteString.EMPTY);
    }

    public BatchSetRoleReq(List<SetRoleReq> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.set_role_reqs = Internal.immutableCopyOf("set_role_reqs", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchSetRoleReq) == true) goto L8;
        return false;
    L8:
        BatchSetRoleReq r6 = (BatchSetRoleReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.set_role_reqs.equals(r6.set_role_reqs) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.set_role_reqs.hashCode();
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
        r0.set_role_reqs = Internal.copyOf(this.set_role_reqs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
