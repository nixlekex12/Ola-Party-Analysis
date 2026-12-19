package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetWheatCfgRes extends AndroidMessage<GetWheatCfgRes, Builder> {
    public static final ProtoAdapter<GetWheatCfgRes> ADAPTER = null;
    public static final Parcelable.Creator<GetWheatCfgRes> CREATOR = null;
    public static final Boolean DEFAULT_VER_SAME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.privilege.WheatCfg#ADAPTER", tag = 11)
    public final WheatCfg cfg;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean ver_same;

    public static final class Builder extends Message.Builder<GetWheatCfgRes, Builder> {
        public WheatCfg cfg;
        public Result result;
        public boolean ver_same;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetWheatCfgRes build() {
            return new GetWheatCfgRes(this.result, Boolean.valueOf(this.ver_same), this.cfg, super.buildUnknownFields());
        }

        public Builder cfg(WheatCfg r1) {
            this.cfg = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder ver_same(Boolean r1) {
            this.ver_same = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetWheatCfgRes> r0 = ProtoAdapter.newMessageAdapter(GetWheatCfgRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VER_SAME = Boolean.FALSE;
    }

    public GetWheatCfgRes(Result r2, Boolean r3, WheatCfg r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetWheatCfgRes(Result r2, Boolean r3, WheatCfg r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.ver_same = r3;
        this.cfg = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetWheatCfgRes) == true) goto L8;
        return false;
    L8:
        GetWheatCfgRes r6 = (GetWheatCfgRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.ver_same, r6.ver_same) == false) goto L17;
        if (Internal.equals(this.cfg, r6.cfg) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.ver_same;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        WheatCfg r9 = this.cfg;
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
        r0.result = this.result;
        r0.ver_same = this.ver_same.booleanValue();
        r0.cfg = this.cfg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
