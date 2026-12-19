package net.ihago.uinfo.api.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetLabelReq extends AndroidMessage<SetLabelReq, Builder> {
    public static final ProtoAdapter<SetLabelReq> ADAPTER = null;
    public static final Parcelable.Creator<SetLabelReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> label_ids;

    public static final class Builder extends Message.Builder<SetLabelReq, Builder> {
        public List<Integer> label_ids;

        public Builder() {
            this.label_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetLabelReq build() {
            return new SetLabelReq(this.label_ids, super.buildUnknownFields());
        }

        public Builder label_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.label_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetLabelReq> r0 = ProtoAdapter.newMessageAdapter(SetLabelReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SetLabelReq(List<Integer> r2) {
        this(r2, ByteString.EMPTY);
    }

    public SetLabelReq(List<Integer> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.label_ids = Internal.immutableCopyOf("label_ids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetLabelReq) == true) goto L8;
        return false;
    L8:
        SetLabelReq r6 = (SetLabelReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.label_ids.equals(r6.label_ids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.label_ids.hashCode();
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
        r0.label_ids = Internal.copyOf(this.label_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
