package net.ihago.omega.api.stickies;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RemoveStickyReq extends AndroidMessage<RemoveStickyReq, Builder> {
    public static final ProtoAdapter<RemoveStickyReq> ADAPTER = null;
    public static final Parcelable.Creator<RemoveStickyReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> seq_id;

    public static final class Builder extends Message.Builder<RemoveStickyReq, Builder> {
        public List<Long> seq_id;

        public Builder() {
            this.seq_id = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RemoveStickyReq build() {
            return new RemoveStickyReq(this.seq_id, super.buildUnknownFields());
        }

        public Builder seq_id(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.seq_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RemoveStickyReq> r0 = ProtoAdapter.newMessageAdapter(RemoveStickyReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RemoveStickyReq(List<Long> r2) {
        this(r2, ByteString.EMPTY);
    }

    public RemoveStickyReq(List<Long> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.seq_id = Internal.immutableCopyOf("seq_id", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RemoveStickyReq) == true) goto L8;
        return false;
    L8:
        RemoveStickyReq r6 = (RemoveStickyReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.seq_id.equals(r6.seq_id) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.seq_id.hashCode();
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
        r0.seq_id = Internal.copyOf(this.seq_id);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
