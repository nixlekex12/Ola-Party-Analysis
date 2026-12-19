package net.ihago.im.srv.emoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RemFavorsReq extends AndroidMessage<RemFavorsReq, Builder> {
    public static final ProtoAdapter<RemFavorsReq> ADAPTER = null;
    public static final Parcelable.Creator<RemFavorsReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> favorIDs;

    public static final class Builder extends Message.Builder<RemFavorsReq, Builder> {
        public List<String> favorIDs;

        public Builder() {
            this.favorIDs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RemFavorsReq build() {
            return new RemFavorsReq(this.favorIDs, super.buildUnknownFields());
        }

        public Builder favorIDs(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.favorIDs = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RemFavorsReq> r0 = ProtoAdapter.newMessageAdapter(RemFavorsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RemFavorsReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public RemFavorsReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.favorIDs = Internal.immutableCopyOf("favorIDs", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RemFavorsReq) == true) goto L8;
        return false;
    L8:
        RemFavorsReq r6 = (RemFavorsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.favorIDs.equals(r6.favorIDs) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.favorIDs.hashCode();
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
        r0.favorIDs = Internal.copyOf(this.favorIDs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
