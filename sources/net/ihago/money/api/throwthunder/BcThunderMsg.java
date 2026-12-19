package net.ihago.money.api.throwthunder;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BcThunderMsg extends AndroidMessage<BcThunderMsg, Builder> {
    public static final ProtoAdapter<BcThunderMsg> ADAPTER = null;
    public static final Parcelable.Creator<BcThunderMsg> CREATOR = null;
    public static final Integer DEFAULT_FORCE_CLOSE_REASON = null;
    public static final Integer DEFAULT_GAME_OVER_REASON = null;
    public static final Long DEFAULT_INTERVAL = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer force_close_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer game_over_reason;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long interval;

    @WireField(adapter = "net.ihago.money.api.throwthunder.MicThunderMsg#ADAPTER", tag = 11)
    public final MicThunderMsg mic_thunder;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer status;

    @WireField(adapter = "net.ihago.money.api.throwthunder.ThunderResMsg#ADAPTER", tag = 12)
    public final ThunderResMsg thunder_res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<BcThunderMsg, Builder> {
        public int force_close_reason;
        public int game_over_reason;
        public Header header;
        public long interval;
        public MicThunderMsg mic_thunder;
        public int status;
        public ThunderResMsg thunder_res;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BcThunderMsg build() {
            return new BcThunderMsg(this.header, Integer.valueOf(this.uri), Integer.valueOf(this.status), this.mic_thunder, this.thunder_res, Long.valueOf(this.interval), Integer.valueOf(this.force_close_reason), Integer.valueOf(this.game_over_reason), super.buildUnknownFields());
        }

        public Builder force_close_reason(Integer r1) {
            this.force_close_reason = r1.intValue();
            return this;
        }

        public Builder game_over_reason(Integer r1) {
            this.game_over_reason = r1.intValue();
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder interval(Long r3) {
            this.interval = r3.longValue();
            return this;
        }

        public Builder mic_thunder(MicThunderMsg r1) {
            this.mic_thunder = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder thunder_res(ThunderResMsg r1) {
            this.thunder_res = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BcThunderMsg> r0 = ProtoAdapter.newMessageAdapter(BcThunderMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
        DEFAULT_STATUS = 0;
        DEFAULT_INTERVAL = 0L;
        DEFAULT_FORCE_CLOSE_REASON = 0;
        DEFAULT_GAME_OVER_REASON = 0;
    }

    public BcThunderMsg(Header r11, Integer r12, Integer r13, MicThunderMsg r14, ThunderResMsg r15, Long r16, Integer r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public BcThunderMsg(Header r2, Integer r3, Integer r4, MicThunderMsg r5, ThunderResMsg r6, Long r7, Integer r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this.header = r2;
        this.uri = r3;
        this.status = r4;
        this.mic_thunder = r5;
        this.thunder_res = r6;
        this.interval = r7;
        this.force_close_reason = r8;
        this.game_over_reason = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BcThunderMsg) == true) goto L8;
        return false;
    L8:
        BcThunderMsg r6 = (BcThunderMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L27;
        if (Internal.equals(this.uri, r6.uri) == false) goto L27;
        if (Internal.equals(this.status, r6.status) == false) goto L27;
        if (Internal.equals(this.mic_thunder, r6.mic_thunder) == false) goto L27;
        if (Internal.equals(this.thunder_res, r6.thunder_res) == false) goto L27;
        if (Internal.equals(this.interval, r6.interval) == false) goto L27;
        if (Internal.equals(this.force_close_reason, r6.force_close_reason) == false) goto L27;
        if (Internal.equals(this.game_over_reason, r6.game_over_reason) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        MicThunderMsg r12 = this.mic_thunder;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ThunderResMsg r15 = this.thunder_res;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.interval;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.force_close_reason;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.game_over_reason;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.status = this.status.intValue();
        r0.mic_thunder = this.mic_thunder;
        r0.thunder_res = this.thunder_res;
        r0.interval = this.interval.longValue();
        r0.force_close_reason = this.force_close_reason.intValue();
        r0.game_over_reason = this.game_over_reason.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
