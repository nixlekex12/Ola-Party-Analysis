package net.ihago.money.api.micwave;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MicwaveBcInfo extends AndroidMessage<MicwaveBcInfo, Builder> {
    public static final ProtoAdapter<MicwaveBcInfo> ADAPTER = null;
    public static final Parcelable.Creator<MicwaveBcInfo> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.micwave.SeatCpEffectDataNotify#ADAPTER", tag = 20)
    public final SeatCpEffectDataNotify cp_effect;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.micwave.TakeOffMicwaveNotify#ADAPTER", tag = 11)
    public final TakeOffMicwaveNotify take_off_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    @WireField(adapter = "net.ihago.money.api.micwave.WearMicwaveNotify#ADAPTER", tag = 10)
    public final WearMicwaveNotify wear_info;

    public static final class Builder extends Message.Builder<MicwaveBcInfo, Builder> {
        public SeatCpEffectDataNotify cp_effect;
        public Header header;
        public TakeOffMicwaveNotify take_off_info;
        public int uri;
        public WearMicwaveNotify wear_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MicwaveBcInfo build() {
            return new MicwaveBcInfo(this.header, Integer.valueOf(this.uri), this.wear_info, this.take_off_info, this.cp_effect, super.buildUnknownFields());
        }

        public Builder cp_effect(SeatCpEffectDataNotify r1) {
            this.cp_effect = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder take_off_info(TakeOffMicwaveNotify r1) {
            this.take_off_info = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }

        public Builder wear_info(WearMicwaveNotify r1) {
            this.wear_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MicwaveBcInfo> r0 = ProtoAdapter.newMessageAdapter(MicwaveBcInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public MicwaveBcInfo(Header r8, Integer r9, WearMicwaveNotify r10, TakeOffMicwaveNotify r11, SeatCpEffectDataNotify r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public MicwaveBcInfo(Header r2, Integer r3, WearMicwaveNotify r4, TakeOffMicwaveNotify r5, SeatCpEffectDataNotify r6, ByteString r7) {
        super(ADAPTER, r7);
        this.header = r2;
        this.uri = r3;
        this.wear_info = r4;
        this.take_off_info = r5;
        this.cp_effect = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MicwaveBcInfo) == true) goto L8;
        return false;
    L8:
        MicwaveBcInfo r6 = (MicwaveBcInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L21;
        if (Internal.equals(this.uri, r6.uri) == false) goto L21;
        if (Internal.equals(this.wear_info, r6.wear_info) == false) goto L21;
        if (Internal.equals(this.take_off_info, r6.take_off_info) == false) goto L21;
        if (Internal.equals(this.cp_effect, r6.cp_effect) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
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
        WearMicwaveNotify r9 = this.wear_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        TakeOffMicwaveNotify r12 = this.take_off_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        SeatCpEffectDataNotify r15 = this.cp_effect;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.wear_info = this.wear_info;
        r0.take_off_info = this.take_off_info;
        r0.cp_effect = this.cp_effect;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
