package net.ihago.omega.api.socialmedia;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MobileDeviceSpec extends AndroidMessage<MobileDeviceSpec, Builder> {
    public static final ProtoAdapter<MobileDeviceSpec> ADAPTER = null;
    public static final Parcelable.Creator<MobileDeviceSpec> CREATOR = null;
    public static final String DEFAULT_ANDROID_VERSION = "";
    public static final String DEFAULT_CPU = "";
    public static final String DEFAULT_GPU = "";
    public static final String DEFAULT_MODEL = "";
    public static final Integer DEFAULT_RAM_SIZE_MB = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String android_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cpu;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String gpu;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String model;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer ram_size_mb;

    public static final class Builder extends Message.Builder<MobileDeviceSpec, Builder> {
        public String android_version;
        public String cpu;
        public String gpu;
        public String model;
        public int ram_size_mb;

        public Builder() {
        }

        public Builder android_version(String r1) {
            this.android_version = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MobileDeviceSpec build() {
            return new MobileDeviceSpec(this.model, this.android_version, this.cpu, this.gpu, Integer.valueOf(this.ram_size_mb), super.buildUnknownFields());
        }

        public Builder cpu(String r1) {
            this.cpu = r1;
            return this;
        }

        public Builder gpu(String r1) {
            this.gpu = r1;
            return this;
        }

        public Builder model(String r1) {
            this.model = r1;
            return this;
        }

        public Builder ram_size_mb(Integer r1) {
            this.ram_size_mb = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MobileDeviceSpec> r0 = ProtoAdapter.newMessageAdapter(MobileDeviceSpec.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RAM_SIZE_MB = 0;
    }

    public MobileDeviceSpec(String r8, String r9, String r10, String r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public MobileDeviceSpec(String r2, String r3, String r4, String r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.model = r2;
        this.android_version = r3;
        this.cpu = r4;
        this.gpu = r5;
        this.ram_size_mb = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MobileDeviceSpec) == true) goto L8;
        return false;
    L8:
        MobileDeviceSpec r6 = (MobileDeviceSpec) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.model, r6.model) == false) goto L21;
        if (Internal.equals(this.android_version, r6.android_version) == false) goto L21;
        if (Internal.equals(this.cpu, r6.cpu) == false) goto L21;
        if (Internal.equals(this.gpu, r6.gpu) == false) goto L21;
        if (Internal.equals(this.ram_size_mb, r6.ram_size_mb) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.model;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.android_version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cpu;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.gpu;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.ram_size_mb;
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
        r0.model = this.model;
        r0.android_version = this.android_version;
        r0.cpu = this.cpu;
        r0.gpu = this.gpu;
        r0.ram_size_mb = this.ram_size_mb.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
