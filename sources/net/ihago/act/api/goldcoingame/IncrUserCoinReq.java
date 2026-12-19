package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class IncrUserCoinReq extends AndroidMessage<IncrUserCoinReq, Builder> {
    public static final ProtoAdapter<IncrUserCoinReq> ADAPTER = null;
    public static final Parcelable.Creator<IncrUserCoinReq> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_ITEM_ID = "";
    public static final String DEFAULT_SEQ_ID = "";
    public static final String DEFAULT_SIGN = "";
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String sign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<IncrUserCoinReq, Builder> {
        public long amount;
        public String game_id;
        public String item_id;
        public String seq_id;
        public String sign;
        public int type;
        public long uid;

        public Builder() {
        }

        public Builder amount(Long r3) {
            this.amount = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IncrUserCoinReq build() {
            return new IncrUserCoinReq(Long.valueOf(this.uid), Long.valueOf(this.amount), this.game_id, this.item_id, this.seq_id, Integer.valueOf(this.type), this.sign, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder item_id(String r1) {
            this.item_id = r1;
            return this;
        }

        public Builder seq_id(String r1) {
            this.seq_id = r1;
            return this;
        }

        public Builder sign(String r1) {
            this.sign = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<IncrUserCoinReq> r0 = ProtoAdapter.newMessageAdapter(IncrUserCoinReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_AMOUNT = 0L;
        DEFAULT_TYPE = 0;
    }

    public IncrUserCoinReq(Long r10, Long r11, String r12, String r13, String r14, Integer r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public IncrUserCoinReq(Long r2, Long r3, String r4, String r5, String r6, Integer r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.uid = r2;
        this.amount = r3;
        this.game_id = r4;
        this.item_id = r5;
        this.seq_id = r6;
        this.type = r7;
        this.sign = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IncrUserCoinReq) == true) goto L8;
        return false;
    L8:
        IncrUserCoinReq r6 = (IncrUserCoinReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.amount, r6.amount) == false) goto L25;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L25;
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L25;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L25;
        if (Internal.equals(this.type, r6.type) == false) goto L25;
        if (Internal.equals(this.sign, r6.sign) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.amount;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.game_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.item_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.seq_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.sign;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.amount = this.amount.longValue();
        r0.game_id = this.game_id;
        r0.item_id = this.item_id;
        r0.seq_id = this.seq_id;
        r0.type = this.type.intValue();
        r0.sign = this.sign;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
