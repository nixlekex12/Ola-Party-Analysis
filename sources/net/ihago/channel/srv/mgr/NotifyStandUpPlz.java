package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyStandUpPlz extends AndroidMessage<NotifyStandUpPlz, Builder> {
    public static final ProtoAdapter<NotifyStandUpPlz> ADAPTER = null;
    public static final Parcelable.Creator<NotifyStandUpPlz> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<NotifyStandUpPlz, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyStandUpPlz build() {
            return new NotifyStandUpPlz(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<NotifyStandUpPlz> r0 = ProtoAdapter.newMessageAdapter(NotifyStandUpPlz.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NotifyStandUpPlz() {
        this(ByteString.EMPTY);
    }

    public NotifyStandUpPlz(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof NotifyStandUpPlz) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((NotifyStandUpPlz) r2).unknownFields());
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
