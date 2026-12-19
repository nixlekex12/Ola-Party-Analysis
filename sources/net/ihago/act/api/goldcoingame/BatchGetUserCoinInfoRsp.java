package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BatchGetUserCoinInfoRsp extends AndroidMessage<BatchGetUserCoinInfoRsp, Builder> {
    public static final ProtoAdapter<BatchGetUserCoinInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetUserCoinInfoRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.UserCoinInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Map<Long, UserCoinInfo> infos;

    public static final class Builder extends Message.Builder<BatchGetUserCoinInfoRsp, Builder> {
        public BaseRsp base;
        public Map<Long, UserCoinInfo> infos;

        public Builder() {
            this.infos = Internal.newMutableMap();
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetUserCoinInfoRsp build() {
            return new BatchGetUserCoinInfoRsp(this.base, this.infos, super.buildUnknownFields());
        }

        public Builder infos(Map<Long, UserCoinInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetUserCoinInfoRsp> r0 = ProtoAdapter.newMessageAdapter(BatchGetUserCoinInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetUserCoinInfoRsp(BaseRsp r2, Map<Long, UserCoinInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BatchGetUserCoinInfoRsp(BaseRsp r2, Map<Long, UserCoinInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.base = r2;
        this.infos = Internal.immutableCopyOf("infos", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetUserCoinInfoRsp) == true) goto L8;
        return false;
    L8:
        BatchGetUserCoinInfoRsp r6 = (BatchGetUserCoinInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L15;
        if (this.infos.equals(r6.infos) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.infos.hashCode();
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
        r0.base = this.base;
        r0.infos = Internal.copyOf(this.infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
