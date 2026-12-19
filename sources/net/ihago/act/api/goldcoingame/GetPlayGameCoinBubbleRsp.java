package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetPlayGameCoinBubbleRsp extends AndroidMessage<GetPlayGameCoinBubbleRsp, Builder> {
    public static final ProtoAdapter<GetPlayGameCoinBubbleRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetPlayGameCoinBubbleRsp> CREATOR = null;
    public static final String DEFAULT_BUBBLE = "";
    public static final Long DEFAULT_TREASURE_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String bubble;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long treasure_times;

    public static final class Builder extends Message.Builder<GetPlayGameCoinBubbleRsp, Builder> {
        public BaseRsp base;
        public String bubble;
        public long treasure_times;

        public Builder() {
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        public Builder bubble(String r1) {
            this.bubble = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPlayGameCoinBubbleRsp build() {
            return new GetPlayGameCoinBubbleRsp(this.base, this.bubble, Long.valueOf(this.treasure_times), super.buildUnknownFields());
        }

        public Builder treasure_times(Long r3) {
            this.treasure_times = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetPlayGameCoinBubbleRsp> r0 = ProtoAdapter.newMessageAdapter(GetPlayGameCoinBubbleRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TREASURE_TIMES = 0L;
    }

    public GetPlayGameCoinBubbleRsp(BaseRsp r2, String r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetPlayGameCoinBubbleRsp(BaseRsp r2, String r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.base = r2;
        this.bubble = r3;
        this.treasure_times = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPlayGameCoinBubbleRsp) == true) goto L8;
        return false;
    L8:
        GetPlayGameCoinBubbleRsp r6 = (GetPlayGameCoinBubbleRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L17;
        if (Internal.equals(this.bubble, r6.bubble) == false) goto L17;
        if (Internal.equals(this.treasure_times, r6.treasure_times) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.bubble;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.treasure_times;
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
        r0.bubble = this.bubble;
        r0.treasure_times = this.treasure_times.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
