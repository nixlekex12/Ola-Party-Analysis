package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ConveneReq extends AndroidMessage<ConveneReq, Builder> {
    public static final ProtoAdapter<ConveneReq> ADAPTER = null;
    public static final Parcelable.Creator<ConveneReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_GID = "";
    public static final ConveneStatus DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _status_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameFieldValue#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<GameFieldValue> info;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.ConveneStatus#ADAPTER", tag = 3)
    public final ConveneStatus status;

    public static final class Builder extends Message.Builder<ConveneReq, Builder> {
        private int _status_value;
        public String cid;
        public String gid;
        public List<GameFieldValue> info;
        public ConveneStatus status;

        public Builder() {
            this.info = Internal.newMutableList();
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
        public ConveneReq build() {
            return new ConveneReq(this.gid, this.info, this.status, this._status_value, this.cid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder info(List<GameFieldValue> r1) {
            Internal.checkElementsNotNull(r1);
            this.info = r1;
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
        ProtoAdapter<ConveneReq> r0 = ProtoAdapter.newMessageAdapter(ConveneReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = ConveneStatus.ConveneStatusNone;
    }

    public ConveneReq(String r8, List<GameFieldValue> r9, ConveneStatus r10, int r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ConveneReq(String r2, List<GameFieldValue> r3, ConveneStatus r4, int r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this._status_value = DEFAULT_STATUS.getValue();
        this.gid = r2;
        this.info = Internal.immutableCopyOf("info", r3);
        this.status = r4;
        this._status_value = r5;
        this.cid = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ConveneReq) == true) goto L8;
        return false;
    L8:
        ConveneReq r6 = (ConveneReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L21;
        if (this.info.equals(r6.info) == false) goto L21;
        if (Internal.equals(this.status, r6.status) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._status_value), Integer.valueOf(r6._status_value)) == false) goto L21;
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        return true;
    }

    public final int getStatusValue() {
        return this._status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.info.hashCode()) * 37;
        ConveneStatus r6 = this.status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._status_value) * 37;
        String r9 = this.cid;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gid = this.gid;
        r0.info = Internal.copyOf(this.info);
        r0.status = this.status;
        Builder.access$002(r0, this._status_value);
        r0.cid = this.cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
