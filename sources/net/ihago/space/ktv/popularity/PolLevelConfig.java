package net.ihago.space.ktv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PolLevelConfig extends AndroidMessage<PolLevelConfig, Builder> {
    public static final ProtoAdapter<PolLevelConfig> ADAPTER = null;
    public static final Parcelable.Creator<PolLevelConfig> CREATOR = null;
    public static final Long DEFAULT_BEGIN = null;
    public static final Long DEFAULT_END = null;
    public static final Boolean DEFAULT_IS_HIGHEST_LEVEL = null;
    public static final Integer DEFAULT_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long begin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean is_highest_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer level;

    public static final class Builder extends Message.Builder<PolLevelConfig, Builder> {
        public long begin;
        public long end;
        public boolean is_highest_level;
        public int level;

        public Builder() {
        }

        public Builder begin(Long r3) {
            this.begin = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PolLevelConfig build() {
            return new PolLevelConfig(Integer.valueOf(this.level), Long.valueOf(this.begin), Long.valueOf(this.end), Boolean.valueOf(this.is_highest_level), super.buildUnknownFields());
        }

        public Builder end(Long r3) {
            this.end = r3.longValue();
            return this;
        }

        public Builder is_highest_level(Boolean r1) {
            this.is_highest_level = r1.booleanValue();
            return this;
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PolLevelConfig> r0 = ProtoAdapter.newMessageAdapter(PolLevelConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0;
        DEFAULT_BEGIN = 0L;
        DEFAULT_END = 0L;
        DEFAULT_IS_HIGHEST_LEVEL = Boolean.FALSE;
    }

    public PolLevelConfig(Integer r7, Long r8, Long r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PolLevelConfig(Integer r2, Long r3, Long r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.level = r2;
        this.begin = r3;
        this.end = r4;
        this.is_highest_level = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PolLevelConfig) == true) goto L8;
        return false;
    L8:
        PolLevelConfig r6 = (PolLevelConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L19;
        if (Internal.equals(this.begin, r6.begin) == false) goto L19;
        if (Internal.equals(this.end, r6.end) == false) goto L19;
        if (Internal.equals(this.is_highest_level, r6.is_highest_level) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.begin;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.end;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_highest_level;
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
        r0.level = this.level.intValue();
        r0.begin = this.begin.longValue();
        r0.end = this.end.longValue();
        r0.is_highest_level = this.is_highest_level.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
