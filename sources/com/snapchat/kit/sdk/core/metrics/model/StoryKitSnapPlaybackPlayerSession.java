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
public final class StoryKitSnapPlaybackPlayerSession extends Message<StoryKitSnapPlaybackPlayerSession, Builder> {
    public static final ProtoAdapter<StoryKitSnapPlaybackPlayerSession> ADAPTER = null;
    public static final StoryKitPlayerType DEFAULT_PLAYER_TYPE = null;
    public static final Long DEFAULT_SESSION_DURATION_MS = null;
    public static final Long DEFAULT_SNAP_COUNT = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String player_session_id;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.StoryKitPlayerType#ADAPTER", tag = 5)
    public final StoryKitPlayerType player_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 4)
    public final Long session_duration_ms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 3)
    public final Long snap_count;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.StoryKitEventBase#ADAPTER", tag = 1)
    public final StoryKitEventBase story_kit_event_base;

    public static final class Builder extends Message.Builder<StoryKitSnapPlaybackPlayerSession, Builder> {
        public String player_session_id;
        public StoryKitPlayerType player_type;
        public Long session_duration_ms;
        public Long snap_count;
        public StoryKitEventBase story_kit_event_base;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public StoryKitSnapPlaybackPlayerSession build() {
            return new StoryKitSnapPlaybackPlayerSession(this.story_kit_event_base, this.player_session_id, this.snap_count, this.session_duration_ms, this.player_type, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder player_session_id(String r1) {
            this.player_session_id = r1;
            return this;
        }

        public Builder player_type(StoryKitPlayerType r1) {
            this.player_type = r1;
            return this;
        }

        public Builder session_duration_ms(Long r1) {
            this.session_duration_ms = r1;
            return this;
        }

        public Builder snap_count(Long r1) {
            this.snap_count = r1;
            return this;
        }

        public Builder story_kit_event_base(StoryKitEventBase r1) {
            this.story_kit_event_base = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_StoryKitSnapPlaybackPlayerSession extends ProtoAdapter<StoryKitSnapPlaybackPlayerSession> {
        public ProtoAdapter_StoryKitSnapPlaybackPlayerSession() {
            super(FieldEncoding.LENGTH_DELIMITED, StoryKitSnapPlaybackPlayerSession.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public StoryKitSnapPlaybackPlayerSession decode(ProtoReader r9) throws IOException {
            Builder r0 = new Builder();
            long r1 = r9.beginMessage();
        L3:
            int r3 = r9.nextTag();
            if (r3 == (-1)) goto L24;
            if (r3 != 1) goto L8;
            r0.story_kit_event_base(StoryKitEventBase.ADAPTER.decode(r9));
            goto L3
        L8:
            if (r3 != 2) goto L10;
            r0.player_session_id(ProtoAdapter.STRING.decode(r9));
            goto L3
        L10:
            if (r3 != 3) goto L12;
            r0.snap_count(ProtoAdapter.UINT64.decode(r9));
            goto L3
        L12:
            if (r3 != 4) goto L14;
            r0.session_duration_ms(ProtoAdapter.UINT64.decode(r9));
            goto L3
        L14:
            if (r3 != 5) goto L15;
            r0.player_type(StoryKitPlayerType.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L18
        L18:
            e = move-exception;
            r0.addUnknownField(r3, FieldEncoding.VARINT, Long.valueOf(e.value));
            goto L3
        L15:
            FieldEncoding r4 = r9.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r9));
            goto L3
        L24:
            r9.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ StoryKitSnapPlaybackPlayerSession decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, StoryKitSnapPlaybackPlayerSession r5) throws IOException {
            StoryKitEventBase.ADAPTER.encodeWithTag(r4, 1, r5.story_kit_event_base);
            ProtoAdapter.STRING.encodeWithTag(r4, 2, r5.player_session_id);
            ProtoAdapter<Long> r0 = ProtoAdapter.UINT64;
            r0.encodeWithTag(r4, 3, r5.snap_count);
            r0.encodeWithTag(r4, 4, r5.session_duration_ms);
            StoryKitPlayerType.ADAPTER.encodeWithTag(r4, 5, r5.player_type);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, StoryKitSnapPlaybackPlayerSession r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(StoryKitSnapPlaybackPlayerSession r5) {
            int r0 = StoryKitEventBase.ADAPTER.encodedSizeWithTag(1, r5.story_kit_event_base) + ProtoAdapter.STRING.encodedSizeWithTag(2, r5.player_session_id);
            ProtoAdapter<Long> r1 = ProtoAdapter.UINT64;
            return (((r0 + r1.encodedSizeWithTag(3, r5.snap_count)) + r1.encodedSizeWithTag(4, r5.session_duration_ms)) + StoryKitPlayerType.ADAPTER.encodedSizeWithTag(5, r5.player_type)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(StoryKitSnapPlaybackPlayerSession r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public StoryKitSnapPlaybackPlayerSession redact2(StoryKitSnapPlaybackPlayerSession r3) {
            Builder r4 = r3.newBuilder();
            StoryKitEventBase r0 = r4.story_kit_event_base;
            if (r0 == null) goto L5;
            r4.story_kit_event_base = StoryKitEventBase.ADAPTER.redact(r0);
        L5:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ StoryKitSnapPlaybackPlayerSession redact(StoryKitSnapPlaybackPlayerSession r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_StoryKitSnapPlaybackPlayerSession();
        DEFAULT_SNAP_COUNT = 0L;
        DEFAULT_SESSION_DURATION_MS = 0L;
        DEFAULT_PLAYER_TYPE = StoryKitPlayerType.STORY_KIT_PLAYER_TYPE_NONE;
    }

    public StoryKitSnapPlaybackPlayerSession(StoryKitEventBase r8, String r9, Long r10, Long r11, StoryKitPlayerType r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public StoryKitSnapPlaybackPlayerSession(StoryKitEventBase r2, String r3, Long r4, Long r5, StoryKitPlayerType r6, ByteString r7) {
        super(ADAPTER, r7);
        this.story_kit_event_base = r2;
        this.player_session_id = r3;
        this.snap_count = r4;
        this.session_duration_ms = r5;
        this.player_type = r6;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StoryKitSnapPlaybackPlayerSession) == true) goto L8;
        return false;
    L8:
        StoryKitSnapPlaybackPlayerSession r6 = (StoryKitSnapPlaybackPlayerSession) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.story_kit_event_base, r6.story_kit_event_base) == false) goto L21;
        if (Internal.equals(this.player_session_id, r6.player_session_id) == false) goto L21;
        if (Internal.equals(this.snap_count, r6.snap_count) == false) goto L21;
        if (Internal.equals(this.session_duration_ms, r6.session_duration_ms) == false) goto L21;
        if (Internal.equals(this.player_type, r6.player_type) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        StoryKitEventBase r2 = this.story_kit_event_base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.player_session_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.snap_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.session_duration_ms;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        StoryKitPlayerType r15 = this.player_type;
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
        r0.story_kit_event_base = this.story_kit_event_base;
        r0.player_session_id = this.player_session_id;
        r0.snap_count = this.snap_count;
        r0.session_duration_ms = this.session_duration_ms;
        r0.player_type = this.player_type;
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
        if (this.story_kit_event_base == null) goto L6;
        r0.append(", story_kit_event_base=");
        r0.append(this.story_kit_event_base);
    L6:
        if (this.player_session_id == null) goto L9;
        r0.append(", player_session_id=");
        r0.append(this.player_session_id);
    L9:
        if (this.snap_count == null) goto L12;
        r0.append(", snap_count=");
        r0.append(this.snap_count);
    L12:
        if (this.session_duration_ms == null) goto L15;
        r0.append(", session_duration_ms=");
        r0.append(this.session_duration_ms);
    L15:
        if (this.player_type == null) goto L17;
        r0.append(", player_type=");
        r0.append(this.player_type);
    L17:
        StringBuilder r1 = r0.replace(0, 2, "StoryKitSnapPlaybackPlayerSession{");
        r1.append('}');
        return r1.toString();
    }
}
