package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WheatCfg extends AndroidMessage<WheatCfg, Builder> {
    public static final ProtoAdapter<WheatCfg> ADAPTER = null;
    public static final Parcelable.Creator<WheatCfg> CREATOR = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.privilege.WheatInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Map<Long, WheatInfo> infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String version;

    public static final class Builder extends Message.Builder<WheatCfg, Builder> {
        public Map<Long, WheatInfo> infos;
        public String version;

        public Builder() {
            this.infos = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WheatCfg build() {
            return new WheatCfg(this.version, this.infos, super.buildUnknownFields());
        }

        public Builder infos(Map<Long, WheatInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<WheatCfg> r0 = ProtoAdapter.newMessageAdapter(WheatCfg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public WheatCfg(String r2, Map<Long, WheatInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public WheatCfg(String r2, Map<Long, WheatInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.version = r2;
        this.infos = Internal.immutableCopyOf("infos", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WheatCfg) == true) goto L8;
        return false;
    L8:
        WheatCfg r6 = (WheatCfg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.version, r6.version) == false) goto L15;
        if (this.infos.equals(r6.infos) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.version;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.infos.hashCode();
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
        r0.version = this.version;
        r0.infos = Internal.copyOf(this.infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
