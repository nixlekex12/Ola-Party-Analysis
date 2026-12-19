package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameUserMatchRes extends AndroidMessage<PPkGameUserMatchRes, Builder> {
    public static final ProtoAdapter<PPkGameUserMatchRes> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameUserMatchRes> CREATOR = null;
    public static final Long DEFAULT_HEARTBEAT_INTERVAL_SECONDS = null;
    public static final Boolean DEFAULT_IS_GOLD = null;
    public static final Integer DEFAULT_PLATFORM_SEGMENT = null;
    public static final Long DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long heartbeat_interval_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_gold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer platform_segment;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long type;

    public static final class Builder extends Message.Builder<PPkGameUserMatchRes, Builder> {
        public long heartbeat_interval_seconds;
        public boolean is_gold;
        public int platform_segment;
        public long type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPkGameUserMatchRes build() {
            return new PPkGameUserMatchRes(Long.valueOf(this.heartbeat_interval_seconds), Long.valueOf(this.type), Boolean.valueOf(this.is_gold), Integer.valueOf(this.platform_segment), super.buildUnknownFields());
        }

        public Builder heartbeat_interval_seconds(Long r3) {
            this.heartbeat_interval_seconds = r3.longValue();
            return this;
        }

        public Builder is_gold(Boolean r1) {
            this.is_gold = r1.booleanValue();
            return this;
        }

        public Builder platform_segment(Integer r1) {
            this.platform_segment = r1.intValue();
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameUserMatchRes> r0 = ProtoAdapter.newMessageAdapter(PPkGameUserMatchRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HEARTBEAT_INTERVAL_SECONDS = 0L;
        DEFAULT_TYPE = 0L;
        DEFAULT_IS_GOLD = Boolean.FALSE;
        DEFAULT_PLATFORM_SEGMENT = 0;
    }

    public PPkGameUserMatchRes(Long r7, Long r8, Boolean r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PPkGameUserMatchRes(Long r2, Long r3, Boolean r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.heartbeat_interval_seconds = r2;
        this.type = r3;
        this.is_gold = r4;
        this.platform_segment = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameUserMatchRes) == true) goto L8;
        return false;
    L8:
        PPkGameUserMatchRes r6 = (PPkGameUserMatchRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.heartbeat_interval_seconds, r6.heartbeat_interval_seconds) == false) goto L19;
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        if (Internal.equals(this.is_gold, r6.is_gold) == false) goto L19;
        if (Internal.equals(this.platform_segment, r6.platform_segment) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.heartbeat_interval_seconds;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_gold;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.platform_segment;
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
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.heartbeat_interval_seconds = this.heartbeat_interval_seconds.longValue();
        r0.type = this.type.longValue();
        r0.is_gold = this.is_gold.booleanValue();
        r0.platform_segment = this.platform_segment.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
