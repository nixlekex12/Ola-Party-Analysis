package net.ihago.rec.srv.usertag;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AdminGetEnumReq extends AndroidMessage<AdminGetEnumReq, Builder> {
    public static final ProtoAdapter<AdminGetEnumReq> ADAPTER = null;
    public static final Parcelable.Creator<AdminGetEnumReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<AdminGetEnumReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AdminGetEnumReq build() {
            return new AdminGetEnumReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<AdminGetEnumReq> r0 = ProtoAdapter.newMessageAdapter(AdminGetEnumReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AdminGetEnumReq() {
        this(ByteString.EMPTY);
    }

    public AdminGetEnumReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof AdminGetEnumReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((AdminGetEnumReq) r2).unknownFields());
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
