package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBoardReq extends AndroidMessage<GetBoardReq, Builder> {
    public static final ProtoAdapter<GetBoardReq> ADAPTER = null;
    public static final Parcelable.Creator<GetBoardReq> CREATOR = null;
    public static final BoardType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "net.ihago.room.srv.micup.ExtendKey#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ExtendKey> keys;

    @WireField(adapter = "net.ihago.room.srv.micup.BoardType#ADAPTER", tag = 1)
    public final BoardType type;

    public static final class Builder extends Message.Builder<GetBoardReq, Builder> {
        private int _type_value;
        public List<ExtendKey> keys;
        public BoardType type;

        public Builder() {
            this.keys = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBoardReq build() {
            return new GetBoardReq(this.type, this._type_value, this.keys, super.buildUnknownFields());
        }

        public Builder keys(List<ExtendKey> r1) {
            Internal.checkElementsNotNull(r1);
            this.keys = r1;
            return this;
        }

        public Builder type(BoardType r2) {
            this.type = r2;
            if (r2 == BoardType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GetBoardReq> r0 = ProtoAdapter.newMessageAdapter(GetBoardReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = BoardType.DayBoard;
    }

    public GetBoardReq(BoardType r2, int r3, List<ExtendKey> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetBoardReq(BoardType r2, int r3, List<ExtendKey> r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
        this.keys = Internal.immutableCopyOf("keys", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBoardReq) == true) goto L8;
        return false;
    L8:
        GetBoardReq r6 = (GetBoardReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L17;
        if (this.keys.equals(r6.keys) == false) goto L17;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        BoardType r2 = this.type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this._type_value) * 37) + this.keys.hashCode();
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
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.keys = Internal.copyOf(this.keys);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
