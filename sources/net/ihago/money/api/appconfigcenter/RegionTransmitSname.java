package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RegionTransmitSname extends AndroidMessage<RegionTransmitSname, Builder> {
    public static final ProtoAdapter<RegionTransmitSname> ADAPTER = null;
    public static final Parcelable.Creator<RegionTransmitSname> CREATOR = null;
    public static final String DEFAULT_REGION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String region;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.TransmitSname#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<TransmitSname> transmit_snames;

    public static final class Builder extends Message.Builder<RegionTransmitSname, Builder> {
        public String region;
        public List<TransmitSname> transmit_snames;

        public Builder() {
            this.transmit_snames = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RegionTransmitSname build() {
            return new RegionTransmitSname(this.region, this.transmit_snames, super.buildUnknownFields());
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }

        public Builder transmit_snames(List<TransmitSname> r1) {
            Internal.checkElementsNotNull(r1);
            this.transmit_snames = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RegionTransmitSname> r0 = ProtoAdapter.newMessageAdapter(RegionTransmitSname.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RegionTransmitSname(String r2, List<TransmitSname> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RegionTransmitSname(String r2, List<TransmitSname> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.region = r2;
        this.transmit_snames = Internal.immutableCopyOf("transmit_snames", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RegionTransmitSname) == true) goto L8;
        return false;
    L8:
        RegionTransmitSname r6 = (RegionTransmitSname) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.region, r6.region) == false) goto L15;
        if (this.transmit_snames.equals(r6.transmit_snames) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.region;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.transmit_snames.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.region = this.region;
        r0.transmit_snames = Internal.copyOf(this.transmit_snames);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
