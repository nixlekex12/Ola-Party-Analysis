package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class DoPushNoBehaviorUserReq extends AndroidMessage<DoPushNoBehaviorUserReq, Builder> {
    public static final ProtoAdapter<DoPushNoBehaviorUserReq> ADAPTER = null;
    public static final Parcelable.Creator<DoPushNoBehaviorUserReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<DoPushNoBehaviorUserReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DoPushNoBehaviorUserReq build() {
            return new DoPushNoBehaviorUserReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<DoPushNoBehaviorUserReq> r0 = ProtoAdapter.newMessageAdapter(DoPushNoBehaviorUserReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public DoPushNoBehaviorUserReq() {
        this(ByteString.EMPTY);
    }

    public DoPushNoBehaviorUserReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof DoPushNoBehaviorUserReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((DoPushNoBehaviorUserReq) r2).unknownFields());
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
