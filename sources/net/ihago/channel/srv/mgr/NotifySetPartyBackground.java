package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifySetPartyBackground extends AndroidMessage<NotifySetPartyBackground, Builder> {
    public static final ProtoAdapter<NotifySetPartyBackground> ADAPTER = null;
    public static final Parcelable.Creator<NotifySetPartyBackground> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.Background#ADAPTER", tag = 1)
    public final Background background;

    public static final class Builder extends Message.Builder<NotifySetPartyBackground, Builder> {
        public Background background;

        public Builder() {
        }

        public Builder background(Background r1) {
            this.background = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifySetPartyBackground build() {
            return new NotifySetPartyBackground(this.background, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<NotifySetPartyBackground> r0 = ProtoAdapter.newMessageAdapter(NotifySetPartyBackground.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NotifySetPartyBackground(Background r2) {
        this(r2, ByteString.EMPTY);
    }

    public NotifySetPartyBackground(Background r2, ByteString r3) {
        super(ADAPTER, r3);
        this.background = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifySetPartyBackground) == true) goto L8;
        return false;
    L8:
        NotifySetPartyBackground r6 = (NotifySetPartyBackground) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.background, r6.background) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Background r2 = this.background;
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
        r0.background = this.background;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
