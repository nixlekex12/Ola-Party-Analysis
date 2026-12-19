package com.snapchat.kit.sdk.core.metrics.model;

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
public final class KitEventBase extends Message<KitEventBase, Builder> {
    public static final ProtoAdapter<KitEventBase> ADAPTER = null;
    public static final Long DEFAULT_CLIENT_SEQUENCE_ID = null;
    public static final Boolean DEFAULT_IS_APP_PRERELEASE = null;
    public static final Long DEFAULT_KIT_CLIENT_TIMESTAMP_MILLIS = null;
    public static final KitType DEFAULT_KIT_VARIANT = null;
    public static final Long DEFAULT_MAX_CLIENT_SEQUENCE_ID_ON_INSTANCE = null;
    public static final Boolean DEFAULT_RUNNING_IN_SIMULATOR = null;
    public static final Boolean DEFAULT_RUNNING_IN_TESTS = null;
    public static final Boolean DEFAULT_RUNNING_WITH_DEBUGGER_ATTACHED = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 9)
    public final Long client_sequence_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String ip_address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean is_app_prerelease;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 8)
    public final Long kit_client_timestamp_millis;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String kit_user_agent;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.KitType#ADAPTER", tag = 6)
    public final KitType kit_variant;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String kit_variant_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String locale;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 10)
    public final Long max_client_sequence_id_on_instance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String oauth_client_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String os_minor_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean running_in_simulator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean running_in_tests;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean running_with_debugger_attached;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String target_architecture;

    public static final class Builder extends Message.Builder<KitEventBase, Builder> {
        public Long client_sequence_id;
        public String ip_address;
        public Boolean is_app_prerelease;
        public Long kit_client_timestamp_millis;
        public String kit_user_agent;
        public KitType kit_variant;
        public String kit_variant_version;
        public String locale;
        public Long max_client_sequence_id_on_instance;
        public String oauth_client_id;
        public String os_minor_version;
        public Boolean running_in_simulator;
        public Boolean running_in_tests;
        public Boolean running_with_debugger_attached;
        public String target_architecture;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public KitEventBase build() {
            return new KitEventBase(this.oauth_client_id, this.locale, this.kit_user_agent, this.ip_address, this.os_minor_version, this.kit_variant, this.kit_variant_version, this.kit_client_timestamp_millis, this.client_sequence_id, this.max_client_sequence_id_on_instance, this.target_architecture, this.running_with_debugger_attached, this.running_in_tests, this.running_in_simulator, this.is_app_prerelease, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder client_sequence_id(Long r1) {
            this.client_sequence_id = r1;
            return this;
        }

        public Builder ip_address(String r1) {
            this.ip_address = r1;
            return this;
        }

        public Builder is_app_prerelease(Boolean r1) {
            this.is_app_prerelease = r1;
            return this;
        }

        public Builder kit_client_timestamp_millis(Long r1) {
            this.kit_client_timestamp_millis = r1;
            return this;
        }

        public Builder kit_user_agent(String r1) {
            this.kit_user_agent = r1;
            return this;
        }

        public Builder kit_variant(KitType r1) {
            this.kit_variant = r1;
            return this;
        }

        public Builder kit_variant_version(String r1) {
            this.kit_variant_version = r1;
            return this;
        }

        public Builder locale(String r1) {
            this.locale = r1;
            return this;
        }

        public Builder max_client_sequence_id_on_instance(Long r1) {
            this.max_client_sequence_id_on_instance = r1;
            return this;
        }

        public Builder oauth_client_id(String r1) {
            this.oauth_client_id = r1;
            return this;
        }

        public Builder os_minor_version(String r1) {
            this.os_minor_version = r1;
            return this;
        }

        public Builder running_in_simulator(Boolean r1) {
            this.running_in_simulator = r1;
            return this;
        }

        public Builder running_in_tests(Boolean r1) {
            this.running_in_tests = r1;
            return this;
        }

        public Builder running_with_debugger_attached(Boolean r1) {
            this.running_with_debugger_attached = r1;
            return this;
        }

        public Builder target_architecture(String r1) {
            this.target_architecture = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_KitEventBase extends ProtoAdapter<KitEventBase> {
        public ProtoAdapter_KitEventBase() {
            super(FieldEncoding.LENGTH_DELIMITED, KitEventBase.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public KitEventBase decode(ProtoReader r9) throws IOException {
            Builder r0 = new Builder();
            long r1 = r9.beginMessage();
        L3:
            int r3 = r9.nextTag();
            if (r3 == (-1)) goto L25;
            switch(r3) {
                case 1: goto L24;
                case 2: goto L23;
                case 3: goto L22;
                case 4: goto L21;
                case 5: goto L20;
                case 6: goto L27;
                case 7: goto L15;
                case 8: goto L14;
                case 9: goto L13;
                case 10: goto L12;
                case 11: goto L11;
                case 12: goto L10;
                case 13: goto L9;
                case 14: goto L8;
                case 15: goto L7;
                default: goto L6;
            };
        L27:
            r0.kit_variant(KitType.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L18
        L18:
            e = move-exception;
            r0.addUnknownField(r3, FieldEncoding.VARINT, Long.valueOf(e.value));
            goto L3
        L7:
            r0.is_app_prerelease(ProtoAdapter.BOOL.decode(r9));
            goto L3
        L8:
            r0.running_in_simulator(ProtoAdapter.BOOL.decode(r9));
            goto L3
        L9:
            r0.running_in_tests(ProtoAdapter.BOOL.decode(r9));
            goto L3
        L10:
            r0.running_with_debugger_attached(ProtoAdapter.BOOL.decode(r9));
            goto L3
        L11:
            r0.target_architecture(ProtoAdapter.STRING.decode(r9));
            goto L3
        L12:
            r0.max_client_sequence_id_on_instance(ProtoAdapter.UINT64.decode(r9));
            goto L3
        L13:
            r0.client_sequence_id(ProtoAdapter.UINT64.decode(r9));
            goto L3
        L14:
            r0.kit_client_timestamp_millis(ProtoAdapter.UINT64.decode(r9));
            goto L3
        L15:
            r0.kit_variant_version(ProtoAdapter.STRING.decode(r9));
            goto L3
        L20:
            r0.os_minor_version(ProtoAdapter.STRING.decode(r9));
            goto L3
        L21:
            r0.ip_address(ProtoAdapter.STRING.decode(r9));
            goto L3
        L22:
            r0.kit_user_agent(ProtoAdapter.STRING.decode(r9));
            goto L3
        L23:
            r0.locale(ProtoAdapter.STRING.decode(r9));
            goto L3
        L24:
            r0.oauth_client_id(ProtoAdapter.STRING.decode(r9));
            goto L3
        L6:
            FieldEncoding r4 = r9.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r9));
            goto L3
        L25:
            r9.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ KitEventBase decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r5, KitEventBase r6) throws IOException {
            ProtoAdapter<String> r0 = ProtoAdapter.STRING;
            r0.encodeWithTag(r5, 1, r6.oauth_client_id);
            r0.encodeWithTag(r5, 2, r6.locale);
            r0.encodeWithTag(r5, 3, r6.kit_user_agent);
            r0.encodeWithTag(r5, 4, r6.ip_address);
            r0.encodeWithTag(r5, 5, r6.os_minor_version);
            KitType.ADAPTER.encodeWithTag(r5, 6, r6.kit_variant);
            r0.encodeWithTag(r5, 7, r6.kit_variant_version);
            ProtoAdapter<Long> r1 = ProtoAdapter.UINT64;
            r1.encodeWithTag(r5, 8, r6.kit_client_timestamp_millis);
            r1.encodeWithTag(r5, 9, r6.client_sequence_id);
            r1.encodeWithTag(r5, 10, r6.max_client_sequence_id_on_instance);
            r0.encodeWithTag(r5, 11, r6.target_architecture);
            ProtoAdapter<Boolean> r2 = ProtoAdapter.BOOL;
            r2.encodeWithTag(r5, 12, r6.running_with_debugger_attached);
            r2.encodeWithTag(r5, 13, r6.running_in_tests);
            r2.encodeWithTag(r5, 14, r6.running_in_simulator);
            r2.encodeWithTag(r5, 15, r6.is_app_prerelease);
            r5.writeBytes(r6.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, KitEventBase r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(KitEventBase r6) {
            ProtoAdapter<String> r0 = ProtoAdapter.STRING;
            int r1 = (((((r0.encodedSizeWithTag(1, r6.oauth_client_id) + r0.encodedSizeWithTag(2, r6.locale)) + r0.encodedSizeWithTag(3, r6.kit_user_agent)) + r0.encodedSizeWithTag(4, r6.ip_address)) + r0.encodedSizeWithTag(5, r6.os_minor_version)) + KitType.ADAPTER.encodedSizeWithTag(6, r6.kit_variant)) + r0.encodedSizeWithTag(7, r6.kit_variant_version);
            ProtoAdapter<Long> r2 = ProtoAdapter.UINT64;
            int r3 = (((r1 + r2.encodedSizeWithTag(8, r6.kit_client_timestamp_millis)) + r2.encodedSizeWithTag(9, r6.client_sequence_id)) + r2.encodedSizeWithTag(10, r6.max_client_sequence_id_on_instance)) + r0.encodedSizeWithTag(11, r6.target_architecture);
            ProtoAdapter<Boolean> r4 = ProtoAdapter.BOOL;
            return ((((r3 + r4.encodedSizeWithTag(12, r6.running_with_debugger_attached)) + r4.encodedSizeWithTag(13, r6.running_in_tests)) + r4.encodedSizeWithTag(14, r6.running_in_simulator)) + r4.encodedSizeWithTag(15, r6.is_app_prerelease)) + r6.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(KitEventBase r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public KitEventBase redact2(KitEventBase r1) {
            Builder r2 = r1.newBuilder();
            r2.clearUnknownFields();
            return r2.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ KitEventBase redact(KitEventBase r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_KitEventBase();
        DEFAULT_KIT_VARIANT = KitType.UNKNOWN_KIT_TYPE;
        DEFAULT_KIT_CLIENT_TIMESTAMP_MILLIS = 0L;
        DEFAULT_CLIENT_SEQUENCE_ID = 0L;
        DEFAULT_MAX_CLIENT_SEQUENCE_ID_ON_INSTANCE = 0L;
        Boolean r0 = Boolean.FALSE;
        DEFAULT_RUNNING_WITH_DEBUGGER_ATTACHED = r0;
        DEFAULT_RUNNING_IN_TESTS = r0;
        DEFAULT_RUNNING_IN_SIMULATOR = r0;
        DEFAULT_IS_APP_PRERELEASE = r0;
    }

    public KitEventBase(String r18, String r19, String r20, String r21, String r22, KitType r23, String r24, Long r25, Long r26, Long r27, String r28, Boolean r29, Boolean r30, Boolean r31, Boolean r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public KitEventBase(String r4, String r5, String r6, String r7, String r8, KitType r9, String r10, Long r11, Long r12, Long r13, String r14, Boolean r15, Boolean r16, Boolean r17, Boolean r18, ByteString r19) {
        super(ADAPTER, r19);
        this.oauth_client_id = r4;
        this.locale = r5;
        this.kit_user_agent = r6;
        this.ip_address = r7;
        this.os_minor_version = r8;
        this.kit_variant = r9;
        this.kit_variant_version = r10;
        this.kit_client_timestamp_millis = r11;
        this.client_sequence_id = r12;
        this.max_client_sequence_id_on_instance = r13;
        this.target_architecture = r14;
        this.running_with_debugger_attached = r15;
        this.running_in_tests = r16;
        this.running_in_simulator = r17;
        this.is_app_prerelease = r18;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KitEventBase) == true) goto L8;
        return false;
    L8:
        KitEventBase r6 = (KitEventBase) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.oauth_client_id, r6.oauth_client_id) == false) goto L41;
        if (Internal.equals(this.locale, r6.locale) == false) goto L41;
        if (Internal.equals(this.kit_user_agent, r6.kit_user_agent) == false) goto L41;
        if (Internal.equals(this.ip_address, r6.ip_address) == false) goto L41;
        if (Internal.equals(this.os_minor_version, r6.os_minor_version) == false) goto L41;
        if (Internal.equals(this.kit_variant, r6.kit_variant) == false) goto L41;
        if (Internal.equals(this.kit_variant_version, r6.kit_variant_version) == false) goto L41;
        if (Internal.equals(this.kit_client_timestamp_millis, r6.kit_client_timestamp_millis) == false) goto L41;
        if (Internal.equals(this.client_sequence_id, r6.client_sequence_id) == false) goto L41;
        if (Internal.equals(this.max_client_sequence_id_on_instance, r6.max_client_sequence_id_on_instance) == false) goto L41;
        if (Internal.equals(this.target_architecture, r6.target_architecture) == false) goto L41;
        if (Internal.equals(this.running_with_debugger_attached, r6.running_with_debugger_attached) == false) goto L41;
        if (Internal.equals(this.running_in_tests, r6.running_in_tests) == false) goto L41;
        if (Internal.equals(this.running_in_simulator, r6.running_in_simulator) == false) goto L41;
        if (Internal.equals(this.is_app_prerelease, r6.is_app_prerelease) == false) goto L41;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.oauth_client_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.locale;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.kit_user_agent;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.ip_address;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.os_minor_version;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        KitType r18 = this.kit_variant;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.kit_variant_version;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.kit_client_timestamp_millis;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.client_sequence_id;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.max_client_sequence_id_on_instance;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.target_architecture;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Boolean r36 = this.running_with_debugger_attached;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.running_in_tests;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Boolean r42 = this.running_in_simulator;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Boolean r45 = this.is_app_prerelease;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
        this.hashCode = r46;
        return r46;
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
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
    L65:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.oauth_client_id = this.oauth_client_id;
        r0.locale = this.locale;
        r0.kit_user_agent = this.kit_user_agent;
        r0.ip_address = this.ip_address;
        r0.os_minor_version = this.os_minor_version;
        r0.kit_variant = this.kit_variant;
        r0.kit_variant_version = this.kit_variant_version;
        r0.kit_client_timestamp_millis = this.kit_client_timestamp_millis;
        r0.client_sequence_id = this.client_sequence_id;
        r0.max_client_sequence_id_on_instance = this.max_client_sequence_id_on_instance;
        r0.target_architecture = this.target_architecture;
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
        if (this.oauth_client_id == null) goto L6;
        r0.append(", oauth_client_id=");
        r0.append(this.oauth_client_id);
    L6:
        if (this.locale == null) goto L9;
        r0.append(", locale=");
        r0.append(this.locale);
    L9:
        if (this.kit_user_agent == null) goto L12;
        r0.append(", kit_user_agent=");
        r0.append(this.kit_user_agent);
    L12:
        if (this.ip_address == null) goto L15;
        r0.append(", ip_address=");
        r0.append(this.ip_address);
    L15:
        if (this.os_minor_version == null) goto L18;
        r0.append(", os_minor_version=");
        r0.append(this.os_minor_version);
    L18:
        if (this.kit_variant == null) goto L21;
        r0.append(", kit_variant=");
        r0.append(this.kit_variant);
    L21:
        if (this.kit_variant_version == null) goto L24;
        r0.append(", kit_variant_version=");
        r0.append(this.kit_variant_version);
    L24:
        if (this.kit_client_timestamp_millis == null) goto L27;
        r0.append(", kit_client_timestamp_millis=");
        r0.append(this.kit_client_timestamp_millis);
    L27:
        if (this.client_sequence_id == null) goto L30;
        r0.append(", client_sequence_id=");
        r0.append(this.client_sequence_id);
    L30:
        if (this.max_client_sequence_id_on_instance == null) goto L33;
        r0.append(", max_client_sequence_id_on_instance=");
        r0.append(this.max_client_sequence_id_on_instance);
    L33:
        if (this.target_architecture == null) goto L36;
        r0.append(", target_architecture=");
        r0.append(this.target_architecture);
    L36:
        if (this.running_with_debugger_attached == null) goto L39;
        r0.append(", running_with_debugger_attached=");
        r0.append(this.running_with_debugger_attached);
    L39:
        if (this.running_in_tests == null) goto L42;
        r0.append(", running_in_tests=");
        r0.append(this.running_in_tests);
    L42:
        if (this.running_in_simulator == null) goto L45;
        r0.append(", running_in_simulator=");
        r0.append(this.running_in_simulator);
    L45:
        if (this.is_app_prerelease == null) goto L47;
        r0.append(", is_app_prerelease=");
        r0.append(this.is_app_prerelease);
    L47:
        StringBuilder r1 = r0.replace(0, 2, "KitEventBase{");
        r1.append('}');
        return r1.toString();
    }
}
