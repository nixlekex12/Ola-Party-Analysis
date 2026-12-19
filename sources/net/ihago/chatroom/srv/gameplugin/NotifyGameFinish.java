package net.ihago.chatroom.srv.gameplugin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyGameFinish extends AndroidMessage<NotifyGameFinish, Builder> {
    public static final ProtoAdapter<NotifyGameFinish> ADAPTER = null;
    public static final Parcelable.Creator<NotifyGameFinish> CREATOR = null;
    public static final String DEFAULT_GAMEID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gameid;

    public static final class Builder extends Message.Builder<NotifyGameFinish, Builder> {
        public String gameid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyGameFinish build() {
            return new NotifyGameFinish(this.gameid, super.buildUnknownFields());
        }

        public Builder gameid(String r1) {
            this.gameid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyGameFinish> r0 = ProtoAdapter.newMessageAdapter(NotifyGameFinish.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NotifyGameFinish(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public NotifyGameFinish(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.gameid = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyGameFinish) == true) goto L8;
        return false;
    L8:
        NotifyGameFinish r6 = (NotifyGameFinish) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.gameid, r6.gameid) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gameid;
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
        r0.gameid = this.gameid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
