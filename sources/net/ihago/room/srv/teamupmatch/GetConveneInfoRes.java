package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConveneInfoRes extends AndroidMessage<GetConveneInfoRes, Builder> {
    public static final ProtoAdapter<GetConveneInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConveneInfoRes> CREATOR = null;
    public static final ConveneStatus DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _status_value;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameInfo#ADAPTER", tag = 10)
    public final GameInfo info;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameInfo#ADAPTER", tag = 12)
    public final GameInfo latest_convene;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.ConveneStatus#ADAPTER", tag = 11)
    public final ConveneStatus status;

    public static final class Builder extends Message.Builder<GetConveneInfoRes, Builder> {
        private int _status_value;
        public GameInfo info;
        public GameInfo latest_convene;
        public Result result;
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
        public GetConveneInfoRes build() {
            return new GetConveneInfoRes(this.result, this.info, this.status, this._status_value, this.latest_convene, super.buildUnknownFields());
        }

        public Builder info(GameInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder latest_convene(GameInfo r1) {
            this.latest_convene = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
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
        ProtoAdapter<GetConveneInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetConveneInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = ConveneStatus.ConveneStatusNone;
    }

    public GetConveneInfoRes(Result r8, GameInfo r9, ConveneStatus r10, int r11, GameInfo r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetConveneInfoRes(Result r2, GameInfo r3, ConveneStatus r4, int r5, GameInfo r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_STATUS.getValue();
        this.result = r2;
        this.info = r3;
        this.status = r4;
        this._status_value = r5;
        this.latest_convene = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConveneInfoRes) == true) goto L8;
        return false;
    L8:
        GetConveneInfoRes r6 = (GetConveneInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.info, r6.info) == false) goto L21;
        if (Internal.equals(this.status, r6.status) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._status_value), Integer.valueOf(r6._status_value)) == false) goto L21;
        if (Internal.equals(this.latest_convene, r6.latest_convene) == false) goto L21;
        return true;
    }

    public final int getStatusValue() {
        return this._status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        GameInfo r6 = this.info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ConveneStatus r9 = this.status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._status_value) * 37;
        GameInfo r12 = this.latest_convene;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.info = this.info;
        r0.status = this.status;
        Builder.access$002(r0, this._status_value);
        r0.latest_convene = this.latest_convene;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
