package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ConveneStatusNotify extends AndroidMessage<ConveneStatusNotify, Builder> {
    public static final ProtoAdapter<ConveneStatusNotify> ADAPTER = null;
    public static final Parcelable.Creator<ConveneStatusNotify> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final ConveneStatus DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _status_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.ConveneStatus#ADAPTER", tag = 2)
    public final ConveneStatus status;

    public static final class Builder extends Message.Builder<ConveneStatusNotify, Builder> {
        private int _status_value;
        public String game_id;
        public ConveneStatus status;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ConveneStatusNotify build() {
            return new ConveneStatusNotify(this.game_id, this.status, this._status_value, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder status(ConveneStatus r2) {
            this.status = r2;
            if (r2 == ConveneStatus.UNRECOGNIZED) goto L5;
            this._status_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<ConveneStatusNotify> r0 = ProtoAdapter.newMessageAdapter(ConveneStatusNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = ConveneStatus.ConveneStatusNone;
    }

    public ConveneStatusNotify(String r2, ConveneStatus r3, int r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ConveneStatusNotify(String r2, ConveneStatus r3, int r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_STATUS.getValue();
        this.game_id = r2;
        this.status = r3;
        this._status_value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ConveneStatusNotify) == true) goto L8;
        return false;
    L8:
        ConveneStatusNotify r6 = (ConveneStatusNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L17;
        if (Internal.equals(this.status, r6.status) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._status_value), Integer.valueOf(r6._status_value)) == false) goto L17;
        return true;
    }

    public final int getStatusValue() {
        return this._status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.game_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ConveneStatus r6 = this.status;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this._status_value;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.game_id = this.game_id;
        r0.status = this.status;
        Builder.access$002(r0, this._status_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
