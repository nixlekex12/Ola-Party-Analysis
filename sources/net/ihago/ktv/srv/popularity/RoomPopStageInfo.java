package net.ihago.ktv.srv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomPopStageInfo extends AndroidMessage<RoomPopStageInfo, Builder> {
    public static final ProtoAdapter<RoomPopStageInfo> ADAPTER = null;
    public static final Parcelable.Creator<RoomPopStageInfo> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_IS_POP_STAGE_PREPARE_UP = null;
    public static final String DEFAULT_SONG_ID = "";
    public static final Integer DEFAULT_STAGE_LEVEL = null;
    public static final Long DEFAULT_STAGE_VALUE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_pop_stage_prepare_up;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String song_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer stage_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long stage_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<RoomPopStageInfo, Builder> {
        public String cid;
        public boolean is_pop_stage_prepare_up;
        public String song_id;
        public int stage_level;
        public long stage_value;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomPopStageInfo build() {
            return new RoomPopStageInfo(this.cid, Long.valueOf(this.uid), Integer.valueOf(this.stage_level), Long.valueOf(this.stage_value), Boolean.valueOf(this.is_pop_stage_prepare_up), this.song_id, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder is_pop_stage_prepare_up(Boolean r1) {
            this.is_pop_stage_prepare_up = r1.booleanValue();
            return this;
        }

        public Builder song_id(String r1) {
            this.song_id = r1;
            return this;
        }

        public Builder stage_level(Integer r1) {
            this.stage_level = r1.intValue();
            return this;
        }

        public Builder stage_value(Long r3) {
            this.stage_value = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomPopStageInfo> r0 = ProtoAdapter.newMessageAdapter(RoomPopStageInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_STAGE_LEVEL = 0;
        DEFAULT_STAGE_VALUE = 0L;
        DEFAULT_IS_POP_STAGE_PREPARE_UP = Boolean.FALSE;
    }

    public RoomPopStageInfo(String r9, Long r10, Integer r11, Long r12, Boolean r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public RoomPopStageInfo(String r2, Long r3, Integer r4, Long r5, Boolean r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.uid = r3;
        this.stage_level = r4;
        this.stage_value = r5;
        this.is_pop_stage_prepare_up = r6;
        this.song_id = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomPopStageInfo) == true) goto L8;
        return false;
    L8:
        RoomPopStageInfo r6 = (RoomPopStageInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.stage_level, r6.stage_level) == false) goto L23;
        if (Internal.equals(this.stage_value, r6.stage_value) == false) goto L23;
        if (Internal.equals(this.is_pop_stage_prepare_up, r6.is_pop_stage_prepare_up) == false) goto L23;
        if (Internal.equals(this.song_id, r6.song_id) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.stage_level;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.stage_value;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_pop_stage_prepare_up;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.song_id;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.uid = this.uid.longValue();
        r0.stage_level = this.stage_level.intValue();
        r0.stage_value = this.stage_value.longValue();
        r0.is_pop_stage_prepare_up = this.is_pop_stage_prepare_up.booleanValue();
        r0.song_id = this.song_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
