package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyGameFinish extends AndroidMessage<NotifyGameFinish, Builder> {
    public static final ProtoAdapter<NotifyGameFinish> ADAPTER = null;
    public static final Parcelable.Creator<NotifyGameFinish> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<NotifyGameFinish, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyGameFinish build() {
            return new NotifyGameFinish(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<NotifyGameFinish> r0 = ProtoAdapter.newMessageAdapter(NotifyGameFinish.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NotifyGameFinish() {
        this(ByteString.EMPTY);
    }

    public NotifyGameFinish(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof NotifyGameFinish) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((NotifyGameFinish) r2).unknownFields());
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
