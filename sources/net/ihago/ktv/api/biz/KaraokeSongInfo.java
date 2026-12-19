package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KaraokeSongInfo extends AndroidMessage<KaraokeSongInfo, Builder> {
    public static final ProtoAdapter<KaraokeSongInfo> ADAPTER = null;
    public static final Parcelable.Creator<KaraokeSongInfo> CREATOR = null;
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_RESOURCE_ID = "";
    public static final SongStatus DEFAULT_STATUS = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _status_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Map<Integer, String> extend_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String resource_id;

    @WireField(adapter = "net.ihago.ktv.api.biz.KaraokeSongInfo$SongStatus#ADAPTER", tag = 4)
    public final SongStatus status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<KaraokeSongInfo, Builder> {
        private int _status_value;
        public Map<Integer, String> extend_info;
        public String id;
        public String resource_id;
        public SongStatus status;
        public long uid;

        public Builder() {
            this.extend_info = Internal.newMutableMap();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KaraokeSongInfo build() {
            return new KaraokeSongInfo(this.id, this.resource_id, Long.valueOf(this.uid), this.status, this._status_value, this.extend_info, super.buildUnknownFields());
        }

        public Builder extend_info(Map<Integer, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.extend_info = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder resource_id(String r1) {
            this.resource_id = r1;
            return this;
        }

        public Builder status(SongStatus r2) {
            this.status = r2;
            if (r2 == SongStatus.UNRECOGNIZED) goto L5;
            this._status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    public static final enum SongStatus extends Enum<SongStatus> implements WireEnum {
        private static final /* synthetic */ SongStatus[] $VALUES = null;
        public static final ProtoAdapter<SongStatus> ADAPTER = null;
        public static final SongStatus PAUSE = null;
        public static final SongStatus PREPARE = null;
        public static final SongStatus SINGING = null;
        public static final SongStatus UNRECOGNIZED = null;
        private final int value;

        static {
            SongStatus r0 = new SongStatus("PREPARE", 0, 0);
            PREPARE = r0;
            SongStatus r1 = new SongStatus("SINGING", 1, 1);
            SINGING = r1;
            SongStatus r3 = new SongStatus("PAUSE", 2, 2);
            PAUSE = r3;
            SongStatus r5 = new SongStatus("UNRECOGNIZED", 3, -1);
            UNRECOGNIZED = r5;
            $VALUES = new SongStatus[]{r0, r1, r3, r5};
            ADAPTER = ProtoAdapter.newEnumAdapter(SongStatus.class);
        }

        private SongStatus(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static SongStatus fromValue(int r1) {
            if (r1 == 0) goto L14;
            if (r1 == 1) goto L12;
            if (r1 == 2) goto L10;
            return UNRECOGNIZED;
        L10:
            return PAUSE;
        L12:
            return SINGING;
        L14:
            return PREPARE;
        }

        public static SongStatus valueOf(String r1) {
            return (SongStatus) Enum.valueOf(SongStatus.class, r1);
        }

        public static SongStatus[] values() {
            return (SongStatus[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<KaraokeSongInfo> r0 = ProtoAdapter.newMessageAdapter(KaraokeSongInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_STATUS = SongStatus.PREPARE;
    }

    public KaraokeSongInfo(String r9, String r10, Long r11, SongStatus r12, int r13, Map<Integer, String> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public KaraokeSongInfo(String r2, String r3, Long r4, SongStatus r5, int r6, Map<Integer, String> r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_STATUS.getValue();
        this.id = r2;
        this.resource_id = r3;
        this.uid = r4;
        this.status = r5;
        this._status_value = r6;
        this.extend_info = Internal.immutableCopyOf("extend_info", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KaraokeSongInfo) == true) goto L8;
        return false;
    L8:
        KaraokeSongInfo r6 = (KaraokeSongInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        if (Internal.equals(this.resource_id, r6.resource_id) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.status, r6.status) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._status_value), Integer.valueOf(r6._status_value)) == false) goto L23;
        if (this.extend_info.equals(r6.extend_info) == false) goto L23;
        return true;
    }

    public final int getStatusValue() {
        return this._status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.resource_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        SongStatus r12 = this.status;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((((r11 + r3) * 37) + this._status_value) * 37) + this.extend_info.hashCode();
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
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.resource_id = this.resource_id;
        r0.uid = this.uid.longValue();
        r0.status = this.status;
        Builder.access$002(r0, this._status_value);
        r0.extend_info = Internal.copyOf(this.extend_info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
