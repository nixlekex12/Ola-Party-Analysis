package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListSpinGameReq extends AndroidMessage<ListSpinGameReq, Builder> {
    public static final ProtoAdapter<ListSpinGameReq> ADAPTER = null;
    public static final Parcelable.Creator<ListSpinGameReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<ListSpinGameReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListSpinGameReq build() {
            return new ListSpinGameReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ListSpinGameReq> r0 = ProtoAdapter.newMessageAdapter(ListSpinGameReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ListSpinGameReq() {
        this(ByteString.EMPTY);
    }

    public ListSpinGameReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof ListSpinGameReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((ListSpinGameReq) r2).unknownFields());
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
