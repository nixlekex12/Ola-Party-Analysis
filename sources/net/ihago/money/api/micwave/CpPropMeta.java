package net.ihago.money.api.micwave;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CpPropMeta extends AndroidMessage<CpPropMeta, Builder> {
    public static final ProtoAdapter<CpPropMeta> ADAPTER = null;
    public static final Parcelable.Creator<CpPropMeta> CREATOR = null;
    public static final String DEFAULT_RESOURCE_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 1)
    public final Reward gift;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String resource_url;

    public static final class Builder extends Message.Builder<CpPropMeta, Builder> {
        public Reward gift;
        public String resource_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CpPropMeta build() {
            return new CpPropMeta(this.gift, this.resource_url, super.buildUnknownFields());
        }

        public Builder gift(Reward r1) {
            this.gift = r1;
            return this;
        }

        public Builder resource_url(String r1) {
            this.resource_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CpPropMeta> r0 = ProtoAdapter.newMessageAdapter(CpPropMeta.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CpPropMeta(Reward r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CpPropMeta(Reward r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.gift = r2;
        this.resource_url = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CpPropMeta) == true) goto L8;
        return false;
    L8:
        CpPropMeta r6 = (CpPropMeta) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.gift, r6.gift) == false) goto L15;
        if (Internal.equals(this.resource_url, r6.resource_url) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Reward r2 = this.gift;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.resource_url;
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
        r0.gift = this.gift;
        r0.resource_url = this.resource_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
