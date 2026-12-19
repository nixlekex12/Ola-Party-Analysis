package net.ihago.money.api.renew;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MgrRenew extends AndroidMessage<MgrRenew, Builder> {
    public static final ProtoAdapter<MgrRenew> ADAPTER = null;
    public static final Parcelable.Creator<MgrRenew> CREATOR = null;
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String name;

    @WireField(adapter = "net.ihago.money.api.renew.MgrRenewInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<MgrRenewInfo> renew_infos;

    public static final class Builder extends Message.Builder<MgrRenew, Builder> {
        public String name;
        public List<MgrRenewInfo> renew_infos;

        public Builder() {
            this.renew_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MgrRenew build() {
            return new MgrRenew(this.name, this.renew_infos, super.buildUnknownFields());
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder renew_infos(List<MgrRenewInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.renew_infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MgrRenew> r0 = ProtoAdapter.newMessageAdapter(MgrRenew.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public MgrRenew(String r2, List<MgrRenewInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MgrRenew(String r2, List<MgrRenewInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.name = r2;
        this.renew_infos = Internal.immutableCopyOf("renew_infos", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MgrRenew) == true) goto L8;
        return false;
    L8:
        MgrRenew r6 = (MgrRenew) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.name, r6.name) == false) goto L15;
        if (this.renew_infos.equals(r6.renew_infos) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.name;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.renew_infos.hashCode();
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
        r0.name = this.name;
        r0.renew_infos = Internal.copyOf(this.renew_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
