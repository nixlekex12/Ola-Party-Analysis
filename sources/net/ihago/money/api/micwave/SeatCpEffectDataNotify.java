package net.ihago.money.api.micwave;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SeatCpEffectDataNotify extends AndroidMessage<SeatCpEffectDataNotify, Builder> {
    public static final ProtoAdapter<SeatCpEffectDataNotify> ADAPTER = null;
    public static final Parcelable.Creator<SeatCpEffectDataNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.micwave.CpEffect#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<CpEffect> info;

    public static final class Builder extends Message.Builder<SeatCpEffectDataNotify, Builder> {
        public List<CpEffect> info;

        public Builder() {
            this.info = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SeatCpEffectDataNotify build() {
            return new SeatCpEffectDataNotify(this.info, super.buildUnknownFields());
        }

        public Builder info(List<CpEffect> r1) {
            Internal.checkElementsNotNull(r1);
            this.info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SeatCpEffectDataNotify> r0 = ProtoAdapter.newMessageAdapter(SeatCpEffectDataNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SeatCpEffectDataNotify(List<CpEffect> r2) {
        this(r2, ByteString.EMPTY);
    }

    public SeatCpEffectDataNotify(List<CpEffect> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.info = Internal.immutableCopyOf("info", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SeatCpEffectDataNotify) == true) goto L8;
        return false;
    L8:
        SeatCpEffectDataNotify r6 = (SeatCpEffectDataNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.info.equals(r6.info) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.info.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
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
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
