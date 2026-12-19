package com.snap.kit.common.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class DeviceEnvironmentInfo extends Message<DeviceEnvironmentInfo, Builder> {
    public static final ProtoAdapter<DeviceEnvironmentInfo> ADAPTER = null;
    public static final Types.Trilean DEFAULT_IS_APP_PRERELEASE = null;
    public static final OsType.Enum DEFAULT_OS_TYPE = null;
    public static final Types.Trilean DEFAULT_RUNNING_IN_SIMULATOR = null;
    public static final Types.Trilean DEFAULT_RUNNING_IN_TESTS = null;
    public static final Types.Trilean DEFAULT_RUNNING_WITH_DEBUGGER_ATTACHED = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snap.kit.common.model.Types$Trilean#ADAPTER", tag = 9)
    public final Types.Trilean is_app_prerelease;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String locale;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String model;

    @WireField(adapter = "com.snap.kit.common.model.OsType$Enum#ADAPTER", tag = 1)
    public final OsType.Enum os_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String os_version;

    @WireField(adapter = "com.snap.kit.common.model.Types$Trilean#ADAPTER", tag = 8)
    public final Types.Trilean running_in_simulator;

    @WireField(adapter = "com.snap.kit.common.model.Types$Trilean#ADAPTER", tag = 7)
    public final Types.Trilean running_in_tests;

    @WireField(adapter = "com.snap.kit.common.model.Types$Trilean#ADAPTER", tag = 6)
    public final Types.Trilean running_with_debugger_attached;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String target_architecture;

    public static final class Builder extends Message.Builder<DeviceEnvironmentInfo, Builder> {
        public Types.Trilean is_app_prerelease;
        public String locale;
        public String model;
        public OsType.Enum os_type;
        public String os_version;
        public Types.Trilean running_in_simulator;
        public Types.Trilean running_in_tests;
        public Types.Trilean running_with_debugger_attached;
        public String target_architecture;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public DeviceEnvironmentInfo build() {
            return new DeviceEnvironmentInfo(this.os_type, this.os_version, this.model, this.target_architecture, this.locale, this.running_with_debugger_attached, this.running_in_tests, this.running_in_simulator, this.is_app_prerelease, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder is_app_prerelease(Types.Trilean r1) {
            this.is_app_prerelease = r1;
            return this;
        }

        public Builder locale(String r1) {
            this.locale = r1;
            return this;
        }

        public Builder model(String r1) {
            this.model = r1;
            return this;
        }

        public Builder os_type(OsType.Enum r1) {
            this.os_type = r1;
            return this;
        }

        public Builder os_version(String r1) {
            this.os_version = r1;
            return this;
        }

        public Builder running_in_simulator(Types.Trilean r1) {
            this.running_in_simulator = r1;
            return this;
        }

        public Builder running_in_tests(Types.Trilean r1) {
            this.running_in_tests = r1;
            return this;
        }

        public Builder running_with_debugger_attached(Types.Trilean r1) {
            this.running_with_debugger_attached = r1;
            return this;
        }

        public Builder target_architecture(String r1) {
            this.target_architecture = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_DeviceEnvironmentInfo extends ProtoAdapter<DeviceEnvironmentInfo> {
        public ProtoAdapter_DeviceEnvironmentInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, DeviceEnvironmentInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DeviceEnvironmentInfo decode(ProtoReader r9) throws IOException {
            Builder r0 = new Builder();
            long r1 = r9.beginMessage();
        L3:
            int r3 = r9.nextTag();
            if (r3 == (-1)) goto L20;
            switch(r3) {
                case 1: goto L16;
                case 2: goto L15;
                case 3: goto L14;
                case 4: goto L13;
                case 5: goto L12;
                case 6: goto L10;
                case 7: goto L9;
                case 8: goto L8;
                case 9: goto L22;
                default: goto L6;
            };
        L22:
            r0.is_app_prerelease(Types.Trilean.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L18
        L18:
            e = move-exception;
            r0.addUnknownField(r3, FieldEncoding.VARINT, Long.valueOf(e.value));
            goto L3
        L8:
            r0.running_in_simulator(Types.Trilean.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L18
            goto L3
        L9:
            r0.running_in_tests(Types.Trilean.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L18
            goto L3
        L10:
            r0.running_with_debugger_attached(Types.Trilean.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L18
            goto L3
        L12:
            r0.locale(ProtoAdapter.STRING.decode(r9));
            goto L3
        L13:
            r0.target_architecture(ProtoAdapter.STRING.decode(r9));
            goto L3
        L14:
            r0.model(ProtoAdapter.STRING.decode(r9));
            goto L3
        L15:
            r0.os_version(ProtoAdapter.STRING.decode(r9));
            goto L3
        L16:
            r0.os_type(OsType.Enum.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L18
            goto L3
        L6:
            FieldEncoding r4 = r9.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r9));
            goto L3
        L20:
            r9.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ DeviceEnvironmentInfo decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, DeviceEnvironmentInfo r5) throws IOException {
            OsType.Enum.ADAPTER.encodeWithTag(r4, 1, r5.os_type);
            ProtoAdapter<String> r0 = ProtoAdapter.STRING;
            r0.encodeWithTag(r4, 2, r5.os_version);
            r0.encodeWithTag(r4, 3, r5.model);
            r0.encodeWithTag(r4, 4, r5.target_architecture);
            r0.encodeWithTag(r4, 5, r5.locale);
            ProtoAdapter<Types.Trilean> r1 = Types.Trilean.ADAPTER;
            r1.encodeWithTag(r4, 6, r5.running_with_debugger_attached);
            r1.encodeWithTag(r4, 7, r5.running_in_tests);
            r1.encodeWithTag(r4, 8, r5.running_in_simulator);
            r1.encodeWithTag(r4, 9, r5.is_app_prerelease);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, DeviceEnvironmentInfo r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(DeviceEnvironmentInfo r5) {
            int r0 = OsType.Enum.ADAPTER.encodedSizeWithTag(1, r5.os_type);
            ProtoAdapter<String> r1 = ProtoAdapter.STRING;
            int r2 = (((r0 + r1.encodedSizeWithTag(2, r5.os_version)) + r1.encodedSizeWithTag(3, r5.model)) + r1.encodedSizeWithTag(4, r5.target_architecture)) + r1.encodedSizeWithTag(5, r5.locale);
            ProtoAdapter<Types.Trilean> r3 = Types.Trilean.ADAPTER;
            return ((((r2 + r3.encodedSizeWithTag(6, r5.running_with_debugger_attached)) + r3.encodedSizeWithTag(7, r5.running_in_tests)) + r3.encodedSizeWithTag(8, r5.running_in_simulator)) + r3.encodedSizeWithTag(9, r5.is_app_prerelease)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(DeviceEnvironmentInfo r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public DeviceEnvironmentInfo redact2(DeviceEnvironmentInfo r1) {
            Builder r2 = r1.newBuilder();
            r2.clearUnknownFields();
            return r2.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ DeviceEnvironmentInfo redact(DeviceEnvironmentInfo r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_DeviceEnvironmentInfo();
        DEFAULT_OS_TYPE = OsType.Enum.NONE;
        Types.Trilean r0 = Types.Trilean.NONE;
        DEFAULT_RUNNING_WITH_DEBUGGER_ATTACHED = r0;
        DEFAULT_RUNNING_IN_TESTS = r0;
        DEFAULT_RUNNING_IN_SIMULATOR = r0;
        DEFAULT_IS_APP_PRERELEASE = r0;
    }

    public DeviceEnvironmentInfo(OsType.Enum r12, String r13, String r14, String r15, String r16, Types.Trilean r17, Types.Trilean r18, Types.Trilean r19, Types.Trilean r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public DeviceEnvironmentInfo(OsType.Enum r2, String r3, String r4, String r5, String r6, Types.Trilean r7, Types.Trilean r8, Types.Trilean r9, Types.Trilean r10, ByteString r11) {
        super(ADAPTER, r11);
        this.os_type = r2;
        this.os_version = r3;
        this.model = r4;
        this.target_architecture = r5;
        this.locale = r6;
        this.running_with_debugger_attached = r7;
        this.running_in_tests = r8;
        this.running_in_simulator = r9;
        this.is_app_prerelease = r10;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeviceEnvironmentInfo) == true) goto L8;
        return false;
    L8:
        DeviceEnvironmentInfo r6 = (DeviceEnvironmentInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.os_type, r6.os_type) == false) goto L29;
        if (Internal.equals(this.os_version, r6.os_version) == false) goto L29;
        if (Internal.equals(this.model, r6.model) == false) goto L29;
        if (Internal.equals(this.target_architecture, r6.target_architecture) == false) goto L29;
        if (Internal.equals(this.locale, r6.locale) == false) goto L29;
        if (Internal.equals(this.running_with_debugger_attached, r6.running_with_debugger_attached) == false) goto L29;
        if (Internal.equals(this.running_in_tests, r6.running_in_tests) == false) goto L29;
        if (Internal.equals(this.running_in_simulator, r6.running_in_simulator) == false) goto L29;
        if (Internal.equals(this.is_app_prerelease, r6.is_app_prerelease) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        OsType.Enum r2 = this.os_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.os_version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.model;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.target_architecture;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.locale;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Types.Trilean r18 = this.running_with_debugger_attached;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Types.Trilean r21 = this.running_in_tests;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Types.Trilean r24 = this.running_in_simulator;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Types.Trilean r27 = this.is_app_prerelease;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.os_type = this.os_type;
        r0.os_version = this.os_version;
        r0.model = this.model;
        r0.target_architecture = this.target_architecture;
        r0.locale = this.locale;
        r0.running_with_debugger_attached = this.running_with_debugger_attached;
        r0.running_in_tests = this.running_in_tests;
        r0.running_in_simulator = this.running_in_simulator;
        r0.is_app_prerelease = this.is_app_prerelease;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        if (this.os_type == null) goto L6;
        r0.append(", os_type=");
        r0.append(this.os_type);
    L6:
        if (this.os_version == null) goto L9;
        r0.append(", os_version=");
        r0.append(this.os_version);
    L9:
        if (this.model == null) goto L12;
        r0.append(", model=");
        r0.append(this.model);
    L12:
        if (this.target_architecture == null) goto L15;
        r0.append(", target_architecture=");
        r0.append(this.target_architecture);
    L15:
        if (this.locale == null) goto L18;
        r0.append(", locale=");
        r0.append(this.locale);
    L18:
        if (this.running_with_debugger_attached == null) goto L21;
        r0.append(", running_with_debugger_attached=");
        r0.append(this.running_with_debugger_attached);
    L21:
        if (this.running_in_tests == null) goto L24;
        r0.append(", running_in_tests=");
        r0.append(this.running_in_tests);
    L24:
        if (this.running_in_simulator == null) goto L27;
        r0.append(", running_in_simulator=");
        r0.append(this.running_in_simulator);
    L27:
        if (this.is_app_prerelease == null) goto L29;
        r0.append(", is_app_prerelease=");
        r0.append(this.is_app_prerelease);
    L29:
        StringBuilder r1 = r0.replace(0, 2, "DeviceEnvironmentInfo{");
        r1.append('}');
        return r1.toString();
    }
}
