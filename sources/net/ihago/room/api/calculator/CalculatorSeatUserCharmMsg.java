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
public final class CalculatorSeatUserCharmMsg extends AndroidMessage<CalculatorSeatUserCharmMsg, Builder> {
    public static final ProtoAdapter<CalculatorSeatUserCharmMsg> ADAPTER = null;
    public static final Parcelable.Creator<CalculatorSeatUserCharmMsg> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_EVENT_TS = null;
    public static final Integer DEFAULT_PLAY_TYPE = null;
    public static final String DEFAULT_SVR_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long event_ts;

    @WireField(adapter = "net.ihago.room.api.calculator.SeatUserCharmData#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<SeatUserCharmData> info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer play_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String svr_name;

    public static final class Builder extends Message.Builder<CalculatorSeatUserCharmMsg, Builder> {
        public String cid;
        public long event_ts;
        public List<SeatUserCharmData> info;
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
        public CalculatorSeatUserCharmMsg build() {
            return new CalculatorSeatUserCharmMsg(this.info, this.cid, Long.valueOf(this.event_ts), Integer.valueOf(this.play_type), this.svr_name, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder event_ts(Long r3) {
            this.event_ts = r3.longValue();
            return this;
        }

        public Builder info(List<SeatUserCharmData> r1) {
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
        ProtoAdapter<CalculatorSeatUserCharmMsg> r0 = ProtoAdapter.newMessageAdapter(CalculatorSeatUserCharmMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EVENT_TS = 0L;
        DEFAULT_PLAY_TYPE = 0;
    }

    public CalculatorSeatUserCharmMsg(List<SeatUserCharmData> r8, String r9, Long r10, Integer r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CalculatorSeatUserCharmMsg(List<SeatUserCharmData> r2, String r3, Long r4, Integer r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.info = Internal.immutableCopyOf("info", r2);
        this.cid = r3;
        this.event_ts = r4;
        this.play_type = r5;
        this.svr_name = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CalculatorSeatUserCharmMsg) == true) goto L8;
        return false;
    L8:
        CalculatorSeatUserCharmMsg r6 = (CalculatorSeatUserCharmMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (this.info.equals(r6.info) == false) goto L21;
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.event_ts, r6.event_ts) == false) goto L21;
        if (Internal.equals(this.play_type, r6.play_type) == false) goto L21;
        if (Internal.equals(this.svr_name, r6.svr_name) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = ((unknownFields().hashCode() * 37) + this.info.hashCode()) * 37;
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
        r0.info = Internal.copyOf(this.info);
        r0.cid = this.cid;
        r0.event_ts = this.event_ts.longValue();
        r0.play_type = this.play_type.intValue();
        r0.svr_name = this.svr_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
