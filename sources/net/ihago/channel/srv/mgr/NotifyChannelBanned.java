package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyChannelBanned extends AndroidMessage<NotifyChannelBanned, Builder> {
    public static final ProtoAdapter<NotifyChannelBanned> ADAPTER = null;
    public static final Parcelable.Creator<NotifyChannelBanned> CREATOR = null;
    public static final Long DEFAULT_REASON = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long reason;

    public static final class Builder extends Message.Builder<NotifyChannelBanned, Builder> {
        public long reason;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyChannelBanned build() {
            return new NotifyChannelBanned(Long.valueOf(this.reason), super.buildUnknownFields());
        }

        public Builder reason(Long r3) {
            this.reason = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyChannelBanned> r0 = ProtoAdapter.newMessageAdapter(NotifyChannelBanned.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REASON = 0L;
    }

    public NotifyChannelBanned(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public NotifyChannelBanned(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.reason = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyChannelBanned) == true) goto L8;
        return false;
    L8:
        NotifyChannelBanned r6 = (NotifyChannelBanned) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.reason, r6.reason) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.reason;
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
        r0.reason = this.reason.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
