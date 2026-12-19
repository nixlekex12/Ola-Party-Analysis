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
public final class SdkConfig extends AndroidMessage<SdkConfig, Builder> {
    public static final ProtoAdapter<SdkConfig> ADAPTER = null;
    public static final Parcelable.Creator<SdkConfig> CREATOR = null;
    public static final Boolean DEFAULT_ENABLE_FILTER_LOW_MACHINE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean enable_filter_low_machine;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> init_origins;

    public static final class Builder extends Message.Builder<SdkConfig, Builder> {
        public boolean enable_filter_low_machine;
        public List<Integer> init_origins;

        public Builder() {
            this.init_origins = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SdkConfig build() {
            return new SdkConfig(Boolean.valueOf(this.enable_filter_low_machine), this.init_origins, super.buildUnknownFields());
        }

        public Builder enable_filter_low_machine(Boolean r1) {
            this.enable_filter_low_machine = r1.booleanValue();
            return this;
        }

        public Builder init_origins(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.init_origins = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SdkConfig> r0 = ProtoAdapter.newMessageAdapter(SdkConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ENABLE_FILTER_LOW_MACHINE = Boolean.FALSE;
    }

    public SdkConfig(Boolean r2, List<Integer> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SdkConfig(Boolean r2, List<Integer> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.enable_filter_low_machine = r2;
        this.init_origins = Internal.immutableCopyOf("init_origins", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SdkConfig) == true) goto L8;
        return false;
    L8:
        SdkConfig r6 = (SdkConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.enable_filter_low_machine, r6.enable_filter_low_machine) == false) goto L15;
        if (this.init_origins.equals(r6.init_origins) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.enable_filter_low_machine;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.init_origins.hashCode();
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
        r0.enable_filter_low_machine = this.enable_filter_low_machine.booleanValue();
        r0.init_origins = Internal.copyOf(this.init_origins);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
