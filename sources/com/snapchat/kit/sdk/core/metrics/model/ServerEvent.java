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
public final class ServerEvent extends Message<ServerEvent, Builder> {
    public static final ProtoAdapter<ServerEvent> ADAPTER = null;
    public static final Long DEFAULT_SEQUENCE_ID = null;
    public static final Double DEFAULT_SERVER_TS = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String app_build;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String app_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String country;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.ServerEventData#ADAPTER", tag = 100)
    public final ServerEventData event_data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String event_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String event_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String instance_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String os_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String os_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String region;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String request_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 11)
    public final Long sequence_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 3)
    public final Double server_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String user_agent;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String user_id;

    public static final class Builder extends Message.Builder<ServerEvent, Builder> {
        public String app_build;
        public String app_version;
        public String city;
        public String country;
        public ServerEventData event_data;
        public String event_id;
        public String event_name;
        public String instance_id;
        public String os_type;
        public String os_version;
        public String region;
        public String request_id;
        public Long sequence_id;
        public Double server_ts;
        public String user_agent;
        public String user_id;

        public Builder() {
        }

        public Builder app_build(String r1) {
            this.app_build = r1;
            return this;
        }

        public Builder app_version(String r1) {
            this.app_version = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerEvent build() {
            return new ServerEvent(this.event_name, this.request_id, this.server_ts, this.user_id, this.user_agent, this.country, this.city, this.region, this.event_id, this.instance_id, this.sequence_id, this.os_type, this.os_version, this.app_version, this.app_build, this.event_data, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder event_data(ServerEventData r1) {
            this.event_data = r1;
            return this;
        }

        public Builder event_id(String r1) {
            this.event_id = r1;
            return this;
        }

        public Builder event_name(String r1) {
            this.event_name = r1;
            return this;
        }

        public Builder instance_id(String r1) {
            this.instance_id = r1;
            return this;
        }

        public Builder os_type(String r1) {
            this.os_type = r1;
            return this;
        }

        public Builder os_version(String r1) {
            this.os_version = r1;
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }

        public Builder request_id(String r1) {
            this.request_id = r1;
            return this;
        }

        public Builder sequence_id(Long r1) {
            this.sequence_id = r1;
            return this;
        }

        public Builder server_ts(Double r1) {
            this.server_ts = r1;
            return this;
        }

        public Builder user_agent(String r1) {
            this.user_agent = r1;
            return this;
        }

        public Builder user_id(String r1) {
            this.user_id = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_ServerEvent extends ProtoAdapter<ServerEvent> {
        public ProtoAdapter_ServerEvent() {
            super(FieldEncoding.LENGTH_DELIMITED, ServerEvent.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ServerEvent decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L25;
            if (r3 != 100) goto L7;
            r0.event_data(ServerEventData.ADAPTER.decode(r7));
            goto L3
        L7:
            switch(r3) {
                case 1: goto L23;
                case 2: goto L22;
                case 3: goto L21;
                case 4: goto L20;
                case 5: goto L19;
                case 6: goto L18;
                case 7: goto L17;
                case 8: goto L16;
                case 9: goto L15;
                case 10: goto L14;
                case 11: goto L13;
                case 12: goto L12;
                case 13: goto L11;
                case 14: goto L10;
                case 15: goto L9;
                default: goto L8;
            };
        L9:
            r0.app_build(ProtoAdapter.STRING.decode(r7));
            goto L3
        L10:
            r0.app_version(ProtoAdapter.STRING.decode(r7));
            goto L3
        L11:
            r0.os_version(ProtoAdapter.STRING.decode(r7));
            goto L3
        L12:
            r0.os_type(ProtoAdapter.STRING.decode(r7));
            goto L3
        L13:
            r0.sequence_id(ProtoAdapter.UINT64.decode(r7));
            goto L3
        L14:
            r0.instance_id(ProtoAdapter.STRING.decode(r7));
            goto L3
        L15:
            r0.event_id(ProtoAdapter.STRING.decode(r7));
            goto L3
        L16:
            r0.region(ProtoAdapter.STRING.decode(r7));
            goto L3
        L17:
            r0.city(ProtoAdapter.STRING.decode(r7));
            goto L3
        L18:
            r0.country(ProtoAdapter.STRING.decode(r7));
            goto L3
        L19:
            r0.user_agent(ProtoAdapter.STRING.decode(r7));
            goto L3
        L20:
            r0.user_id(ProtoAdapter.STRING.decode(r7));
            goto L3
        L21:
            r0.server_ts(ProtoAdapter.DOUBLE.decode(r7));
            goto L3
        L22:
            r0.request_id(ProtoAdapter.STRING.decode(r7));
            goto L3
        L23:
            r0.event_name(ProtoAdapter.STRING.decode(r7));
            goto L3
        L8:
            FieldEncoding r4 = r7.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r7));
            goto L3
        L25:
            r7.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ ServerEvent decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r5, ServerEvent r6) throws IOException {
            ProtoAdapter<String> r0 = ProtoAdapter.STRING;
            r0.encodeWithTag(r5, 1, r6.event_name);
            r0.encodeWithTag(r5, 2, r6.request_id);
            ProtoAdapter.DOUBLE.encodeWithTag(r5, 3, r6.server_ts);
            r0.encodeWithTag(r5, 4, r6.user_id);
            r0.encodeWithTag(r5, 5, r6.user_agent);
            r0.encodeWithTag(r5, 6, r6.country);
            r0.encodeWithTag(r5, 7, r6.city);
            r0.encodeWithTag(r5, 8, r6.region);
            r0.encodeWithTag(r5, 9, r6.event_id);
            r0.encodeWithTag(r5, 10, r6.instance_id);
            ProtoAdapter.UINT64.encodeWithTag(r5, 11, r6.sequence_id);
            r0.encodeWithTag(r5, 12, r6.os_type);
            r0.encodeWithTag(r5, 13, r6.os_version);
            r0.encodeWithTag(r5, 14, r6.app_version);
            r0.encodeWithTag(r5, 15, r6.app_build);
            ServerEventData.ADAPTER.encodeWithTag(r5, 100, r6.event_data);
            r5.writeBytes(r6.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, ServerEvent r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(ServerEvent r6) {
            ProtoAdapter<String> r0 = ProtoAdapter.STRING;
            return (((((((((((((((r0.encodedSizeWithTag(1, r6.event_name) + r0.encodedSizeWithTag(2, r6.request_id)) + ProtoAdapter.DOUBLE.encodedSizeWithTag(3, r6.server_ts)) + r0.encodedSizeWithTag(4, r6.user_id)) + r0.encodedSizeWithTag(5, r6.user_agent)) + r0.encodedSizeWithTag(6, r6.country)) + r0.encodedSizeWithTag(7, r6.city)) + r0.encodedSizeWithTag(8, r6.region)) + r0.encodedSizeWithTag(9, r6.event_id)) + r0.encodedSizeWithTag(10, r6.instance_id)) + ProtoAdapter.UINT64.encodedSizeWithTag(11, r6.sequence_id)) + r0.encodedSizeWithTag(12, r6.os_type)) + r0.encodedSizeWithTag(13, r6.os_version)) + r0.encodedSizeWithTag(14, r6.app_version)) + r0.encodedSizeWithTag(15, r6.app_build)) + ServerEventData.ADAPTER.encodedSizeWithTag(100, r6.event_data)) + r6.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(ServerEvent r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public ServerEvent redact2(ServerEvent r3) {
            Builder r4 = r3.newBuilder();
            ServerEventData r0 = r4.event_data;
            if (r0 == null) goto L5;
            r4.event_data = ServerEventData.ADAPTER.redact(r0);
        L5:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ ServerEvent redact(ServerEvent r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_ServerEvent();
        DEFAULT_SERVER_TS = Double.valueOf(0.0d);
        DEFAULT_SEQUENCE_ID = 0L;
    }

    public ServerEvent(String r19, String r20, Double r21, String r22, String r23, String r24, String r25, String r26, String r27, String r28, Long r29, String r30, String r31, String r32, String r33, ServerEventData r34) {
        this(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, ByteString.EMPTY);
    }

    public ServerEvent(String r4, String r5, Double r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13, Long r14, String r15, String r16, String r17, String r18, ServerEventData r19, ByteString r20) {
        super(ADAPTER, r20);
        this.event_name = r4;
        this.request_id = r5;
        this.server_ts = r6;
        this.user_id = r7;
        this.user_agent = r8;
        this.country = r9;
        this.city = r10;
        this.region = r11;
        this.event_id = r12;
        this.instance_id = r13;
        this.sequence_id = r14;
        this.os_type = r15;
        this.os_version = r16;
        this.app_version = r17;
        this.app_build = r18;
        this.event_data = r19;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerEvent) == true) goto L8;
        return false;
    L8:
        ServerEvent r6 = (ServerEvent) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.event_name, r6.event_name) == false) goto L43;
        if (Internal.equals(this.request_id, r6.request_id) == false) goto L43;
        if (Internal.equals(this.server_ts, r6.server_ts) == false) goto L43;
        if (Internal.equals(this.user_id, r6.user_id) == false) goto L43;
        if (Internal.equals(this.user_agent, r6.user_agent) == false) goto L43;
        if (Internal.equals(this.country, r6.country) == false) goto L43;
        if (Internal.equals(this.city, r6.city) == false) goto L43;
        if (Internal.equals(this.region, r6.region) == false) goto L43;
        if (Internal.equals(this.event_id, r6.event_id) == false) goto L43;
        if (Internal.equals(this.instance_id, r6.instance_id) == false) goto L43;
        if (Internal.equals(this.sequence_id, r6.sequence_id) == false) goto L43;
        if (Internal.equals(this.os_type, r6.os_type) == false) goto L43;
        if (Internal.equals(this.os_version, r6.os_version) == false) goto L43;
        if (Internal.equals(this.app_version, r6.app_version) == false) goto L43;
        if (Internal.equals(this.app_build, r6.app_build) == false) goto L43;
        if (Internal.equals(this.event_data, r6.event_data) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.event_name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.request_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Double r9 = this.server_ts;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.user_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.user_agent;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.country;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.city;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.region;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.event_id;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.instance_id;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.sequence_id;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.os_type;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.os_version;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.app_version;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.app_build;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        ServerEventData r48 = this.event_data;
        if (r48 == null) goto L67;
        r3 = r48.hashCode();
    L67:
        int r49 = r47 + r3;
        this.hashCode = r49;
        return r49;
    L63:
        r46 = 0;
        goto L64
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
    L69:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.event_name = this.event_name;
        r0.request_id = this.request_id;
        r0.server_ts = this.server_ts;
        r0.user_id = this.user_id;
        r0.user_agent = this.user_agent;
        r0.country = this.country;
        r0.city = this.city;
        r0.region = this.region;
        r0.event_id = this.event_id;
        r0.instance_id = this.instance_id;
        r0.sequence_id = this.sequence_id;
        r0.os_type = this.os_type;
        r0.os_version = this.os_version;
        r0.app_version = this.app_version;
        r0.app_build = this.app_build;
        r0.event_data = this.event_data;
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
        if (this.event_name == null) goto L6;
        r0.append(", event_name=");
        r0.append(this.event_name);
    L6:
        if (this.request_id == null) goto L9;
        r0.append(", request_id=");
        r0.append(this.request_id);
    L9:
        if (this.server_ts == null) goto L12;
        r0.append(", server_ts=");
        r0.append(this.server_ts);
    L12:
        if (this.user_id == null) goto L15;
        r0.append(", user_id=");
        r0.append(this.user_id);
    L15:
        if (this.user_agent == null) goto L18;
        r0.append(", user_agent=");
        r0.append(this.user_agent);
    L18:
        if (this.country == null) goto L21;
        r0.append(", country=");
        r0.append(this.country);
    L21:
        if (this.city == null) goto L24;
        r0.append(", city=");
        r0.append(this.city);
    L24:
        if (this.region == null) goto L27;
        r0.append(", region=");
        r0.append(this.region);
    L27:
        if (this.event_id == null) goto L30;
        r0.append(", event_id=");
        r0.append(this.event_id);
    L30:
        if (this.instance_id == null) goto L33;
        r0.append(", instance_id=");
        r0.append(this.instance_id);
    L33:
        if (this.sequence_id == null) goto L36;
        r0.append(", sequence_id=");
        r0.append(this.sequence_id);
    L36:
        if (this.os_type == null) goto L39;
        r0.append(", os_type=");
        r0.append(this.os_type);
    L39:
        if (this.os_version == null) goto L42;
        r0.append(", os_version=");
        r0.append(this.os_version);
    L42:
        if (this.app_version == null) goto L45;
        r0.append(", app_version=");
        r0.append(this.app_version);
    L45:
        if (this.app_build == null) goto L48;
        r0.append(", app_build=");
        r0.append(this.app_build);
    L48:
        if (this.event_data == null) goto L50;
        r0.append(", event_data=");
        r0.append(this.event_data);
    L50:
        StringBuilder r1 = r0.replace(0, 2, "ServerEvent{");
        r1.append('}');
        return r1.toString();
    }
}
