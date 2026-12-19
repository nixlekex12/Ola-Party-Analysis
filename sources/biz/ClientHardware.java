package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class ClientHardware extends AndroidMessage<ClientHardware, Builder> {
    public static final ProtoAdapter<ClientHardware> ADAPTER = null;
    public static final Parcelable.Creator<ClientHardware> CREATOR = null;
    public static final String DEFAULT_DEV_CARRIER = "";
    public static final String DEFAULT_DEV_MODEL = "";
    public static final Integer DEFAULT_RAM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.ClientHardware$CpuInfo#ADAPTER", tag = 1)
    public final CpuInfo cpu;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String dev_carrier;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String dev_model;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer ram;

    public static final class Builder extends Message.Builder<ClientHardware, Builder> {
        public CpuInfo cpu;
        public String dev_carrier;
        public String dev_model;
        public int ram;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public ClientHardware build() {
            return new ClientHardware(this.cpu, Integer.valueOf(this.ram), this.dev_model, this.dev_carrier, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder cpu(CpuInfo r1) {
            this.cpu = r1;
            return this;
        }

        public Builder dev_carrier(String r1) {
            this.dev_carrier = r1;
            return this;
        }

        public Builder dev_model(String r1) {
            this.dev_model = r1;
            return this;
        }

        public Builder ram(Integer r1) {
            this.ram = r1.intValue();
            return this;
        }
    }

    public static final class CpuInfo extends AndroidMessage<CpuInfo, Builder> {
        public static final ProtoAdapter<CpuInfo> ADAPTER = null;
        public static final Parcelable.Creator<CpuInfo> CREATOR = null;
        public static final String DEFAULT_ARCH = "";
        public static final Integer DEFAULT_CORE = null;
        public static final Long DEFAULT_MAX_FREQ = null;
        public static final Long DEFAULT_MIN_FREQ = null;
        public static final String DEFAULT_MODEL = "";
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
        public final String arch;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
        public final Integer core;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
        public final Long max_freq;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
        public final Long min_freq;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String model;

        public static final class Builder extends Message.Builder<CpuInfo, Builder> {
            public String arch;
            public int core;
            public long max_freq;
            public long min_freq;
            public String model;

            public Builder() {
            }

            public Builder arch(String r1) {
                this.arch = r1;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public CpuInfo build() {
                return new CpuInfo(this.model, Integer.valueOf(this.core), this.arch, Long.valueOf(this.min_freq), Long.valueOf(this.max_freq), super.buildUnknownFields());
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            public Builder core(Integer r1) {
                this.core = r1.intValue();
                return this;
            }

            public Builder max_freq(Long r3) {
                this.max_freq = r3.longValue();
                return this;
            }

            public Builder min_freq(Long r3) {
                this.min_freq = r3.longValue();
                return this;
            }

            public Builder model(String r1) {
                this.model = r1;
                return this;
            }
        }

        static {
            ProtoAdapter<CpuInfo> r0 = ProtoAdapter.newMessageAdapter(CpuInfo.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_CORE = 0;
            DEFAULT_MIN_FREQ = 0L;
            DEFAULT_MAX_FREQ = 0L;
        }

        public CpuInfo(String r8, Integer r9, String r10, Long r11, Long r12) {
            this(r8, r9, r10, r11, r12, ByteString.EMPTY);
        }

        public CpuInfo(String r2, Integer r3, String r4, Long r5, Long r6, ByteString r7) {
            super(ADAPTER, r7);
            this.model = r2;
            this.core = r3;
            this.arch = r4;
            this.min_freq = r5;
            this.max_freq = r6;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof CpuInfo) == true) goto L8;
            return false;
        L8:
            CpuInfo r6 = (CpuInfo) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L21:
            return false;
        L11:
            if (Internal.equals(this.model, r6.model) == false) goto L21;
            if (Internal.equals(this.core, r6.core) == false) goto L21;
            if (Internal.equals(this.arch, r6.arch) == false) goto L21;
            if (Internal.equals(this.min_freq, r6.min_freq) == false) goto L21;
            if (Internal.equals(this.max_freq, r6.max_freq) == false) goto L21;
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
            Integer r6 = this.core;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            String r9 = this.arch;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            Long r12 = this.min_freq;
            if (r12 == null) goto L19;
            int r13 = r12.hashCode();
        L20:
            int r14 = (r11 + r13) * 37;
            Long r15 = this.max_freq;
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
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.model = this.model;
            r0.core = this.core.intValue();
            r0.arch = this.arch;
            r0.min_freq = this.min_freq.longValue();
            r0.max_freq = this.max_freq.longValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }
    }

    static {
        ProtoAdapter<ClientHardware> r0 = ProtoAdapter.newMessageAdapter(ClientHardware.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RAM = 0;
    }

    public ClientHardware(CpuInfo r7, Integer r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ClientHardware(CpuInfo r2, Integer r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cpu = r2;
        this.ram = r3;
        this.dev_model = r4;
        this.dev_carrier = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ClientHardware) == true) goto L8;
        return false;
    L8:
        ClientHardware r6 = (ClientHardware) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cpu, r6.cpu) == false) goto L19;
        if (Internal.equals(this.ram, r6.ram) == false) goto L19;
        if (Internal.equals(this.dev_model, r6.dev_model) == false) goto L19;
        if (Internal.equals(this.dev_carrier, r6.dev_carrier) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        CpuInfo r2 = this.cpu;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.ram;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.dev_model;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.dev_carrier;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cpu = this.cpu;
        r0.ram = this.ram.intValue();
        r0.dev_model = this.dev_model;
        r0.dev_carrier = this.dev_carrier;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
