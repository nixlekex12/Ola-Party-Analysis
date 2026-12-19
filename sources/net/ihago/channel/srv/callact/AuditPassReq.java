package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AuditPassReq extends AndroidMessage<AuditPassReq, Builder> {
    public static final ProtoAdapter<AuditPassReq> ADAPTER = null;
    public static final Parcelable.Creator<AuditPassReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> act_ids;

    public static final class Builder extends Message.Builder<AuditPassReq, Builder> {
        public List<String> act_ids;

        public Builder() {
            this.act_ids = Internal.newMutableList();
        }

        public Builder act_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.act_ids = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AuditPassReq build() {
            return new AuditPassReq(this.act_ids, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<AuditPassReq> r0 = ProtoAdapter.newMessageAdapter(AuditPassReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AuditPassReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public AuditPassReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.act_ids = Internal.immutableCopyOf("act_ids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AuditPassReq) == true) goto L8;
        return false;
    L8:
        AuditPassReq r6 = (AuditPassReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.act_ids.equals(r6.act_ids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.act_ids.hashCode();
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
        r0.act_ids = Internal.copyOf(this.act_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
