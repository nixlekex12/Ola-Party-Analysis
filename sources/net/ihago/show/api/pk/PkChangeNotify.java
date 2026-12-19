package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PkChangeNotify extends AndroidMessage<PkChangeNotify, Builder> {
    public static final ProtoAdapter<PkChangeNotify> ADAPTER = null;
    public static final Parcelable.Creator<PkChangeNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.show.api.pk.ConnectInfo#ADAPTER", tag = 2)
    public final ConnectInfo connect_info;

    @WireField(adapter = "net.ihago.show.api.pk.PkPhaseInfo#ADAPTER", tag = 1)
    public final PkPhaseInfo pk_phase_info;

    public static final class Builder extends Message.Builder<PkChangeNotify, Builder> {
        public ConnectInfo connect_info;
        public PkPhaseInfo pk_phase_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PkChangeNotify build() {
            return new PkChangeNotify(this.pk_phase_info, this.connect_info, super.buildUnknownFields());
        }

        public Builder connect_info(ConnectInfo r1) {
            this.connect_info = r1;
            return this;
        }

        public Builder pk_phase_info(PkPhaseInfo r1) {
            this.pk_phase_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PkChangeNotify> r0 = ProtoAdapter.newMessageAdapter(PkChangeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public PkChangeNotify(PkPhaseInfo r2, ConnectInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PkChangeNotify(PkPhaseInfo r2, ConnectInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.pk_phase_info = r2;
        this.connect_info = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PkChangeNotify) == true) goto L8;
        return false;
    L8:
        PkChangeNotify r6 = (PkChangeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.pk_phase_info, r6.pk_phase_info) == false) goto L15;
        if (Internal.equals(this.connect_info, r6.connect_info) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        PkPhaseInfo r2 = this.pk_phase_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ConnectInfo r6 = this.connect_info;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.pk_phase_info = this.pk_phase_info;
        r0.connect_info = this.connect_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
