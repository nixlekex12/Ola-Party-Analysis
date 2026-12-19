package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CalculatorCharmRaiseMsg extends AndroidMessage<CalculatorCharmRaiseMsg, Builder> {
    public static final ProtoAdapter<CalculatorCharmRaiseMsg> ADAPTER = null;
    public static final Parcelable.Creator<CalculatorCharmRaiseMsg> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_EVENT_TS = null;
    public static final Integer DEFAULT_PLAY_TYPE = null;
    public static final String DEFAULT_SVR_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long event_ts;

    @WireField(adapter = "net.ihago.room.api.calculator.CharmRaiseInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<CharmRaiseInfo> info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer play_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String svr_name;

    public static final class Builder extends Message.Builder<CalculatorCharmRaiseMsg, Builder> {
        public String cid;
        public long event_ts;
        public List<CharmRaiseInfo> info;
        public int play_type;
        public String svr_name;

        public Builder() {
            this.info = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CalculatorCharmRaiseMsg build() {
            return new CalculatorCharmRaiseMsg(this.cid, Long.valueOf(this.event_ts), Integer.valueOf(this.play_type), this.svr_name, this.info, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder event_ts(Long r3) {
            this.event_ts = r3.longValue();
            return this;
        }

        public Builder info(List<CharmRaiseInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.info = r1;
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
    }

    static {
        ProtoAdapter<CalculatorCharmRaiseMsg> r0 = ProtoAdapter.newMessageAdapter(CalculatorCharmRaiseMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EVENT_TS = 0L;
        DEFAULT_PLAY_TYPE = 0;
    }

    public CalculatorCharmRaiseMsg(String r8, Long r9, Integer r10, String r11, List<CharmRaiseInfo> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CalculatorCharmRaiseMsg(String r2, Long r3, Integer r4, String r5, List<CharmRaiseInfo> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cid = r2;
        this.event_ts = r3;
        this.play_type = r4;
        this.svr_name = r5;
        this.info = Internal.immutableCopyOf("info", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CalculatorCharmRaiseMsg) == true) goto L8;
        return false;
    L8:
        CalculatorCharmRaiseMsg r6 = (CalculatorCharmRaiseMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.event_ts, r6.event_ts) == false) goto L21;
        if (Internal.equals(this.play_type, r6.play_type) == false) goto L21;
        if (Internal.equals(this.svr_name, r6.svr_name) == false) goto L21;
        if (this.info.equals(r6.info) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.event_ts;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.play_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.svr_name;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.info.hashCode();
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
        r0.cid = this.cid;
        r0.event_ts = this.event_ts.longValue();
        r0.play_type = this.play_type.intValue();
        r0.svr_name = this.svr_name;
        r0.info = Internal.copyOf(this.info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
