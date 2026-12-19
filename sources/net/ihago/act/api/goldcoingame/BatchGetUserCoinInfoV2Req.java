package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BatchGetUserCoinInfoV2Req extends AndroidMessage<BatchGetUserCoinInfoV2Req, Builder> {
    public static final ProtoAdapter<BatchGetUserCoinInfoV2Req> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetUserCoinInfoV2Req> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_SIGN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String sign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<BatchGetUserCoinInfoV2Req, Builder> {
        public BaseReq base;
        public String game_id;
        public String sign;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetUserCoinInfoV2Req build() {
            return new BatchGetUserCoinInfoV2Req(this.base, this.uids, this.game_id, this.sign, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder sign(String r1) {
            this.sign = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetUserCoinInfoV2Req> r0 = ProtoAdapter.newMessageAdapter(BatchGetUserCoinInfoV2Req.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetUserCoinInfoV2Req(BaseReq r7, List<Long> r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BatchGetUserCoinInfoV2Req(BaseReq r2, List<Long> r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.base = r2;
        this.uids = Internal.immutableCopyOf("uids", r3);
        this.game_id = r4;
        this.sign = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetUserCoinInfoV2Req) == true) goto L8;
        return false;
    L8:
        BatchGetUserCoinInfoV2Req r6 = (BatchGetUserCoinInfoV2Req) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L19;
        if (this.uids.equals(r6.uids) == false) goto L19;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L19;
        if (Internal.equals(this.sign, r6.sign) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.uids.hashCode()) * 37;
        String r6 = this.game_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.sign;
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
        r0.base = this.base;
        r0.uids = Internal.copyOf(this.uids);
        r0.game_id = this.game_id;
        r0.sign = this.sign;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
