package net.ihago.money.api.gamecoin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetJoinCoinRes extends AndroidMessage<GetJoinCoinRes, Builder> {
    public static final ProtoAdapter<GetJoinCoinRes> ADAPTER = null;
    public static final Parcelable.Creator<GetJoinCoinRes> CREATOR = null;
    public static final Long DEFAULT_ADD_COIN = null;
    public static final Long DEFAULT_GAME_COIN = null;
    public static final Long DEFAULT_JOIN_ID = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long add_coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long game_coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long join_id;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GetJoinCoinRes, Builder> {
        public long add_coin;
        public long game_coin;
        public long join_id;
        public Result result;
        public long sequence;

        public Builder() {
        }

        public Builder add_coin(Long r3) {
            this.add_coin = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetJoinCoinRes build() {
            return new GetJoinCoinRes(this.result, Long.valueOf(this.sequence), Long.valueOf(this.game_coin), Long.valueOf(this.join_id), Long.valueOf(this.add_coin), super.buildUnknownFields());
        }

        public Builder game_coin(Long r3) {
            this.game_coin = r3.longValue();
            return this;
        }

        public Builder join_id(Long r3) {
            this.join_id = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetJoinCoinRes> r0 = ProtoAdapter.newMessageAdapter(GetJoinCoinRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_GAME_COIN = 0L;
        DEFAULT_JOIN_ID = 0L;
        DEFAULT_ADD_COIN = 0L;
    }

    public GetJoinCoinRes(Result r8, Long r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetJoinCoinRes(Result r2, Long r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.sequence = r3;
        this.game_coin = r4;
        this.join_id = r5;
        this.add_coin = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetJoinCoinRes) == true) goto L8;
        return false;
    L8:
        GetJoinCoinRes r6 = (GetJoinCoinRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L21;
        if (Internal.equals(this.game_coin, r6.game_coin) == false) goto L21;
        if (Internal.equals(this.join_id, r6.join_id) == false) goto L21;
        if (Internal.equals(this.add_coin, r6.add_coin) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.game_coin;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.join_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.add_coin;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.sequence = this.sequence.longValue();
        r0.game_coin = this.game_coin.longValue();
        r0.join_id = this.join_id.longValue();
        r0.add_coin = this.add_coin.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
