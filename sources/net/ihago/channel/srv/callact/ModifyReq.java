package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ModifyReq extends AndroidMessage<ModifyReq, Builder> {
    public static final ProtoAdapter<ModifyReq> ADAPTER = null;
    public static final Parcelable.Creator<ModifyReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActInfo#ADAPTER", tag = 1)
    public final ActInfo act_info;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActInfo#ADAPTER", tag = 2)
    public final ActInfo set_fields;

    public static final class Builder extends Message.Builder<ModifyReq, Builder> {
        public ActInfo act_info;
        public ActInfo set_fields;

        public Builder() {
        }

        public Builder act_info(ActInfo r1) {
            this.act_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ModifyReq build() {
            return new ModifyReq(this.act_info, this.set_fields, super.buildUnknownFields());
        }

        public Builder set_fields(ActInfo r1) {
            this.set_fields = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ModifyReq> r0 = ProtoAdapter.newMessageAdapter(ModifyReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ModifyReq(ActInfo r2, ActInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ModifyReq(ActInfo r2, ActInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.act_info = r2;
        this.set_fields = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ModifyReq) == true) goto L8;
        return false;
    L8:
        ModifyReq r6 = (ModifyReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.act_info, r6.act_info) == false) goto L15;
        if (Internal.equals(this.set_fields, r6.set_fields) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        ActInfo r2 = this.act_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ActInfo r6 = this.set_fields;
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
        r0.act_info = this.act_info;
        r0.set_fields = this.set_fields;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
