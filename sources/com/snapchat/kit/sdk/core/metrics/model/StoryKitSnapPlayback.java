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
public final class StoryKitSnapPlayback extends Message<StoryKitSnapPlayback, Builder> {
    public static final ProtoAdapter<StoryKitSnapPlayback> ADAPTER = null;
    public static final StoryKitEntryEvent DEFAULT_ENTRY_EVENT = null;
    public static final StoryKitExitEvent DEFAULT_EXIT_EVENT = null;
    public static final Long DEFAULT_INITIAL_STALL_MS = null;
    public static final Long DEFAULT_MEDIA_DURATION_UNCHECKED_MS = null;
    public static final StoryKitMediaType DEFAULT_MEDIA_TYPE = null;
    public static final Long DEFAULT_SNAP_VIEW_INDEX = null;
    public static final Long DEFAULT_VIEW_TIME_MS = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.StoryKitEntryEvent#ADAPTER", tag = 10)
    public final StoryKitEntryEvent entry_event;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.StoryKitExitEvent#ADAPTER", tag = 11)
    public final StoryKitExitEvent exit_event;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 7)
    public final Long initial_stall_ms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 6)
    public final Long media_duration_unchecked_ms;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.StoryKitMediaType#ADAPTER", tag = 5)
    public final StoryKitMediaType media_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String media_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String player_session_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String snap_id_unchecked;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 8)
    public final Long snap_view_index;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.StoryKitEventBase#ADAPTER", tag = 1)
    public final StoryKitEventBase story_kit_event_base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 9)
    public final Long view_time_ms;

    public static final class Builder extends Message.Builder<StoryKitSnapPlayback, Builder> {
        public StoryKitEntryEvent entry_event;
        public StoryKitExitEvent exit_event;
        public Long initial_stall_ms;
        public Long media_duration_unchecked_ms;
        public StoryKitMediaType media_type;
        public String media_url;
        public String player_session_id;
        public String snap_id_unchecked;
        public Long snap_view_index;
        public StoryKitEventBase story_kit_event_base;
        public Long view_time_ms;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public StoryKitSnapPlayback build() {
            return new StoryKitSnapPlayback(this.story_kit_event_base, this.player_session_id, this.media_url, this.snap_id_unchecked, this.media_type, this.media_duration_unchecked_ms, this.initial_stall_ms, this.snap_view_index, this.view_time_ms, this.entry_event, this.exit_event, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder entry_event(StoryKitEntryEvent r1) {
            this.entry_event = r1;
            return this;
        }

        public Builder exit_event(StoryKitExitEvent r1) {
            this.exit_event = r1;
            return this;
        }

        public Builder initial_stall_ms(Long r1) {
            this.initial_stall_ms = r1;
            return this;
        }

        public Builder media_duration_unchecked_ms(Long r1) {
            this.media_duration_unchecked_ms = r1;
            return this;
        }

        public Builder media_type(StoryKitMediaType r1) {
            this.media_type = r1;
            return this;
        }

        public Builder media_url(String r1) {
            this.media_url = r1;
            return this;
        }

        public Builder player_session_id(String r1) {
            this.player_session_id = r1;
            return this;
        }

        public Builder snap_id_unchecked(String r1) {
            this.snap_id_unchecked = r1;
            return this;
        }

        public Builder snap_view_index(Long r1) {
            this.snap_view_index = r1;
            return this;
        }

        public Builder story_kit_event_base(StoryKitEventBase r1) {
            this.story_kit_event_base = r1;
            return this;
        }

        public Builder view_time_ms(Long r1) {
            this.view_time_ms = r1;
            return this;
        }
    }

    private static final class ProtoAdapter_StoryKitSnapPlayback extends ProtoAdapter<StoryKitSnapPlayback> {
        public ProtoAdapter_StoryKitSnapPlayback() {
            super(FieldEncoding.LENGTH_DELIMITED, StoryKitSnapPlayback.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public StoryKitSnapPlayback decode(ProtoReader r9) throws IOException {
            Builder r0 = new Builder();
            long r1 = r9.beginMessage();
        L3:
            int r3 = r9.nextTag();
            if (r3 == (-1)) goto L22;
            switch(r3) {
                case 1: goto L21;
                case 2: goto L20;
                case 3: goto L19;
                case 4: goto L18;
                case 5: goto L14;
                case 6: goto L13;
                case 7: goto L12;
                case 8: goto L11;
                case 9: goto L10;
                case 10: goto L8;
                case 11: goto L24;
                default: goto L6;
            };
        L24:
            r0.exit_event(StoryKitExitEvent.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L16
        L16:
            e = move-exception;
            r0.addUnknownField(r3, FieldEncoding.VARINT, Long.valueOf(e.value));
            goto L3
        L8:
            r0.entry_event(StoryKitEntryEvent.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L16
            goto L3
        L10:
            r0.view_time_ms(ProtoAdapter.UINT64.decode(r9));
            goto L3
        L11:
            r0.snap_view_index(ProtoAdapter.UINT64.decode(r9));
            goto L3
        L12:
            r0.initial_stall_ms(ProtoAdapter.UINT64.decode(r9));
            goto L3
        L13:
            r0.media_duration_unchecked_ms(ProtoAdapter.UINT64.decode(r9));
            goto L3
        L14:
            r0.media_type(StoryKitMediaType.ADAPTER.decode(r9));     // Catch: ProtoAdapter.EnumConstantNotFoundException -> L16
            goto L3
        L18:
            r0.snap_id_unchecked(ProtoAdapter.STRING.decode(r9));
            goto L3
        L19:
            r0.media_url(ProtoAdapter.STRING.decode(r9));
            goto L3
        L20:
            r0.player_session_id(ProtoAdapter.STRING.decode(r9));
            goto L3
        L21:
            r0.story_kit_event_base(StoryKitEventBase.ADAPTER.decode(r9));
            goto L3
        L6:
            FieldEncoding r4 = r9.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r9));
            goto L3
        L22:
            r9.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ StoryKitSnapPlayback decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, StoryKitSnapPlayback r5) throws IOException {
            StoryKitEventBase.ADAPTER.encodeWithTag(r4, 1, r5.story_kit_event_base);
            ProtoAdapter<String> r0 = ProtoAdapter.STRING;
            r0.encodeWithTag(r4, 2, r5.player_session_id);
            r0.encodeWithTag(r4, 3, r5.media_url);
            r0.encodeWithTag(r4, 4, r5.snap_id_unchecked);
            StoryKitMediaType.ADAPTER.encodeWithTag(r4, 5, r5.media_type);
            ProtoAdapter<Long> r1 = ProtoAdapter.UINT64;
            r1.encodeWithTag(r4, 6, r5.media_duration_unchecked_ms);
            r1.encodeWithTag(r4, 7, r5.initial_stall_ms);
            r1.encodeWithTag(r4, 8, r5.snap_view_index);
            r1.encodeWithTag(r4, 9, r5.view_time_ms);
            StoryKitEntryEvent.ADAPTER.encodeWithTag(r4, 10, r5.entry_event);
            StoryKitExitEvent.ADAPTER.encodeWithTag(r4, 11, r5.exit_event);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, StoryKitSnapPlayback r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(StoryKitSnapPlayback r5) {
            int r0 = StoryKitEventBase.ADAPTER.encodedSizeWithTag(1, r5.story_kit_event_base);
            ProtoAdapter<String> r1 = ProtoAdapter.STRING;
            int r2 = (((r0 + r1.encodedSizeWithTag(2, r5.player_session_id)) + r1.encodedSizeWithTag(3, r5.media_url)) + r1.encodedSizeWithTag(4, r5.snap_id_unchecked)) + StoryKitMediaType.ADAPTER.encodedSizeWithTag(5, r5.media_type);
            ProtoAdapter<Long> r3 = ProtoAdapter.UINT64;
            return ((((((r2 + r3.encodedSizeWithTag(6, r5.media_duration_unchecked_ms)) + r3.encodedSizeWithTag(7, r5.initial_stall_ms)) + r3.encodedSizeWithTag(8, r5.snap_view_index)) + r3.encodedSizeWithTag(9, r5.view_time_ms)) + StoryKitEntryEvent.ADAPTER.encodedSizeWithTag(10, r5.entry_event)) + StoryKitExitEvent.ADAPTER.encodedSizeWithTag(11, r5.exit_event)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(StoryKitSnapPlayback r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public StoryKitSnapPlayback redact2(StoryKitSnapPlayback r3) {
            Builder r4 = r3.newBuilder();
            StoryKitEventBase r0 = r4.story_kit_event_base;
            if (r0 == null) goto L5;
            r4.story_kit_event_base = StoryKitEventBase.ADAPTER.redact(r0);
        L5:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ StoryKitSnapPlayback redact(StoryKitSnapPlayback r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_StoryKitSnapPlayback();
        DEFAULT_MEDIA_TYPE = StoryKitMediaType.STORY_KIT_MEDIA_TYPE_NONE;
        DEFAULT_MEDIA_DURATION_UNCHECKED_MS = 0L;
        DEFAULT_INITIAL_STALL_MS = 0L;
        DEFAULT_SNAP_VIEW_INDEX = 0L;
        DEFAULT_VIEW_TIME_MS = 0L;
        DEFAULT_ENTRY_EVENT = StoryKitEntryEvent.STORY_KIT_ENTRY_EVENT_PLAYER_NONE;
        DEFAULT_EXIT_EVENT = StoryKitExitEvent.STORY_KIT_EXIT_EVENT_PLAYER_NONE;
    }

    public StoryKitSnapPlayback(StoryKitEventBase r14, String r15, String r16, String r17, StoryKitMediaType r18, Long r19, Long r20, Long r21, Long r22, StoryKitEntryEvent r23, StoryKitExitEvent r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public StoryKitSnapPlayback(StoryKitEventBase r2, String r3, String r4, String r5, StoryKitMediaType r6, Long r7, Long r8, Long r9, Long r10, StoryKitEntryEvent r11, StoryKitExitEvent r12, ByteString r13) {
        super(ADAPTER, r13);
        this.story_kit_event_base = r2;
        this.player_session_id = r3;
        this.media_url = r4;
        this.snap_id_unchecked = r5;
        this.media_type = r6;
        this.media_duration_unchecked_ms = r7;
        this.initial_stall_ms = r8;
        this.snap_view_index = r9;
        this.view_time_ms = r10;
        this.entry_event = r11;
        this.exit_event = r12;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StoryKitSnapPlayback) == true) goto L8;
        return false;
    L8:
        StoryKitSnapPlayback r6 = (StoryKitSnapPlayback) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.story_kit_event_base, r6.story_kit_event_base) == false) goto L33;
        if (Internal.equals(this.player_session_id, r6.player_session_id) == false) goto L33;
        if (Internal.equals(this.media_url, r6.media_url) == false) goto L33;
        if (Internal.equals(this.snap_id_unchecked, r6.snap_id_unchecked) == false) goto L33;
        if (Internal.equals(this.media_type, r6.media_type) == false) goto L33;
        if (Internal.equals(this.media_duration_unchecked_ms, r6.media_duration_unchecked_ms) == false) goto L33;
        if (Internal.equals(this.initial_stall_ms, r6.initial_stall_ms) == false) goto L33;
        if (Internal.equals(this.snap_view_index, r6.snap_view_index) == false) goto L33;
        if (Internal.equals(this.view_time_ms, r6.view_time_ms) == false) goto L33;
        if (Internal.equals(this.entry_event, r6.entry_event) == false) goto L33;
        if (Internal.equals(this.exit_event, r6.exit_event) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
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
        String r9 = this.media_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.snap_id_unchecked;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        StoryKitMediaType r15 = this.media_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.media_duration_unchecked_ms;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.initial_stall_ms;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.snap_view_index;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.view_time_ms;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        StoryKitEntryEvent r30 = this.entry_event;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        StoryKitExitEvent r33 = this.exit_event;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.story_kit_event_base = this.story_kit_event_base;
        r0.player_session_id = this.player_session_id;
        r0.media_url = this.media_url;
        r0.snap_id_unchecked = this.snap_id_unchecked;
        r0.media_type = this.media_type;
        r0.media_duration_unchecked_ms = this.media_duration_unchecked_ms;
        r0.initial_stall_ms = this.initial_stall_ms;
        r0.snap_view_index = this.snap_view_index;
        r0.view_time_ms = this.view_time_ms;
        r0.entry_event = this.entry_event;
        r0.exit_event = this.exit_event;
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
        if (this.media_url == null) goto L12;
        r0.append(", media_url=");
        r0.append(this.media_url);
    L12:
        if (this.snap_id_unchecked == null) goto L15;
        r0.append(", snap_id_unchecked=");
        r0.append(this.snap_id_unchecked);
    L15:
        if (this.media_type == null) goto L18;
        r0.append(", media_type=");
        r0.append(this.media_type);
    L18:
        if (this.media_duration_unchecked_ms == null) goto L21;
        r0.append(", media_duration_unchecked_ms=");
        r0.append(this.media_duration_unchecked_ms);
    L21:
        if (this.initial_stall_ms == null) goto L24;
        r0.append(", initial_stall_ms=");
        r0.append(this.initial_stall_ms);
    L24:
        if (this.snap_view_index == null) goto L27;
        r0.append(", snap_view_index=");
        r0.append(this.snap_view_index);
    L27:
        if (this.view_time_ms == null) goto L30;
        r0.append(", view_time_ms=");
        r0.append(this.view_time_ms);
    L30:
        if (this.entry_event == null) goto L33;
        r0.append(", entry_event=");
        r0.append(this.entry_event);
    L33:
        if (this.exit_event == null) goto L35;
        r0.append(", exit_event=");
        r0.append(this.exit_event);
    L35:
        StringBuilder r1 = r0.replace(0, 2, "StoryKitSnapPlayback{");
        r1.append('}');
        return r1.toString();
    }
}
