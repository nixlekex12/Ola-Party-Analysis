package net.ihago.base.api.entry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetH5ListReq extends AndroidMessage<GetH5ListReq, Builder> {
    public static final ProtoAdapter<GetH5ListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetH5ListReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 1)
    public final List<Integer> t;

    public static final class Builder extends Message.Builder<GetH5ListReq, Builder> {
        public List<Integer> t;

        public Builder() {
            this.t = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetH5ListReq build() {
            return new GetH5ListReq(this.t, super.buildUnknownFields());
        }

        public Builder t(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.t = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetH5ListReq> r0 = ProtoAdapter.newMessageAdapter(GetH5ListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetH5ListReq(List<Integer> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetH5ListReq(List<Integer> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.t = Internal.immutableCopyOf("t", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetH5ListReq) == true) goto L8;
        return false;
    L8:
        GetH5ListReq r6 = (GetH5ListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.t.equals(r6.t) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.t.hashCode();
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
        r0.t = Internal.copyOf(this.t);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
