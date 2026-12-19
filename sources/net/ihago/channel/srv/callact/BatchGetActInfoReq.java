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
public final class BatchGetActInfoReq extends AndroidMessage<BatchGetActInfoReq, Builder> {
    public static final ProtoAdapter<BatchGetActInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetActInfoReq> CREATOR = null;
    public static final Boolean DEFAULT_ONLY_ACT_INFO = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> act_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean only_act_info;

    public static final class Builder extends Message.Builder<BatchGetActInfoReq, Builder> {
        public List<String> act_ids;
        public boolean only_act_info;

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
        public BatchGetActInfoReq build() {
            return new BatchGetActInfoReq(this.act_ids, Boolean.valueOf(this.only_act_info), super.buildUnknownFields());
        }

        public Builder only_act_info(Boolean r1) {
            this.only_act_info = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetActInfoReq> r0 = ProtoAdapter.newMessageAdapter(BatchGetActInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLY_ACT_INFO = Boolean.FALSE;
    }

    public BatchGetActInfoReq(List<String> r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BatchGetActInfoReq(List<String> r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.act_ids = Internal.immutableCopyOf("act_ids", r2);
        this.only_act_info = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetActInfoReq) == true) goto L8;
        return false;
    L8:
        BatchGetActInfoReq r6 = (BatchGetActInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.act_ids.equals(r6.act_ids) == false) goto L15;
        if (Internal.equals(this.only_act_info, r6.only_act_info) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.act_ids.hashCode()) * 37;
        Boolean r2 = this.only_act_info;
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
        r0.act_ids = Internal.copyOf(this.act_ids);
        r0.only_act_info = this.only_act_info.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
