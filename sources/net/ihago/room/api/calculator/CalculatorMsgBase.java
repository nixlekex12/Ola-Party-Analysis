package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CalculatorMsgBase extends AndroidMessage<CalculatorMsgBase, Builder> {
    public static final ProtoAdapter<CalculatorMsgBase> ADAPTER = null;
    public static final Parcelable.Creator<CalculatorMsgBase> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_EVENT_TS = null;
    public static final Boolean DEFAULT_FORCE_FROM_SVR = null;
    public static final Integer DEFAULT_PLAY_TYPE = null;
    public static final String DEFAULT_SVR_NAME = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long event_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean force_from_svr;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer play_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String svr_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<CalculatorMsgBase, Builder> {
        public String cid;
        public long event_ts;
        public boolean force_from_svr;
        public int play_type;
        public String svr_name;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CalculatorMsgBase build() {
            return new CalculatorMsgBase(this.cid, Long.valueOf(this.uid), Long.valueOf(this.event_ts), Integer.valueOf(this.play_type), Boolean.valueOf(this.force_from_svr), this.svr_name, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder event_ts(Long r3) {
            this.event_ts = r3.longValue();
            return this;
        }

        public Builder force_from_svr(Boolean r1) {
            this.force_from_svr = r1.booleanValue();
            return this;
        }

        public Builder play_type(Integer r1) {
            this.play_type = r1.intValue();
            return this;
        }

        public Builder svr_name(String r1) {
            this.svr_name = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CalculatorMsgBase> r0 = ProtoAdapter.newMessageAdapter(CalculatorMsgBase.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_EVENT_TS = 0L;
        DEFAULT_PLAY_TYPE = 0;
        DEFAULT_FORCE_FROM_SVR = Boolean.FALSE;
    }

    public CalculatorMsgBase(String r9, Long r10, Long r11, Integer r12, Boolean r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public CalculatorMsgBase(String r2, Long r3, Long r4, Integer r5, Boolean r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.uid = r3;
        this.event_ts = r4;
        this.play_type = r5;
        this.force_from_svr = r6;
        this.svr_name = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CalculatorMsgBase) == true) goto L8;
        return false;
    L8:
        CalculatorMsgBase r6 = (CalculatorMsgBase) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.event_ts, r6.event_ts) == false) goto L23;
        if (Internal.equals(this.play_type, r6.play_type) == false) goto L23;
        if (Internal.equals(this.force_from_svr, r6.force_from_svr) == false) goto L23;
        if (Internal.equals(this.svr_name, r6.svr_name) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.event_ts;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.play_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.force_from_svr;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.svr_name;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.uid = this.uid.longValue();
        r0.event_ts = this.event_ts.longValue();
        r0.play_type = this.play_type.intValue();
        r0.force_from_svr = this.force_from_svr.booleanValue();
        r0.svr_name = this.svr_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
