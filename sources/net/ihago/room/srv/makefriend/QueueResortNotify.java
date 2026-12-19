package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QueueResortNotify extends AndroidMessage<QueueResortNotify, Builder> {
    public static final ProtoAdapter<QueueResortNotify> ADAPTER = null;
    public static final Parcelable.Creator<QueueResortNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.makefriend.QueueGetRes#ADAPTER", tag = 1)
    public final QueueGetRes first_page;

    public static final class Builder extends Message.Builder<QueueResortNotify, Builder> {
        public QueueGetRes first_page;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QueueResortNotify build() {
            return new QueueResortNotify(this.first_page, super.buildUnknownFields());
        }

        public Builder first_page(QueueGetRes r1) {
            this.first_page = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<QueueResortNotify> r0 = ProtoAdapter.newMessageAdapter(QueueResortNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public QueueResortNotify(QueueGetRes r2) {
        this(r2, ByteString.EMPTY);
    }

    public QueueResortNotify(QueueGetRes r2, ByteString r3) {
        super(ADAPTER, r3);
        this.first_page = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QueueResortNotify) == true) goto L8;
        return false;
    L8:
        QueueResortNotify r6 = (QueueResortNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.first_page, r6.first_page) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        QueueGetRes r2 = this.first_page;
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
        r0.first_page = this.first_page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
