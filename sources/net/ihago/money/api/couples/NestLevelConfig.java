package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NestLevelConfig extends AndroidMessage<NestLevelConfig, Builder> {
    public static final ProtoAdapter<NestLevelConfig> ADAPTER = null;
    public static final Parcelable.Creator<NestLevelConfig> CREATOR = null;
    public static final Long DEFAULT_CP_LEVEL_END = null;
    public static final Long DEFAULT_CP_LEVEL_START = null;
    public static final Long DEFAULT_NEST_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long cp_level_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cp_level_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> fur_levels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long nest_level;

    public static final class Builder extends Message.Builder<NestLevelConfig, Builder> {
        public long cp_level_end;
        public long cp_level_start;
        public List<Long> fur_levels;
        public long nest_level;

        public Builder() {
            this.fur_levels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NestLevelConfig build() {
            return new NestLevelConfig(Long.valueOf(this.nest_level), Long.valueOf(this.cp_level_start), Long.valueOf(this.cp_level_end), this.fur_levels, super.buildUnknownFields());
        }

        public Builder cp_level_end(Long r3) {
            this.cp_level_end = r3.longValue();
            return this;
        }

        public Builder cp_level_start(Long r3) {
            this.cp_level_start = r3.longValue();
            return this;
        }

        public Builder fur_levels(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.fur_levels = r1;
            return this;
        }

        public Builder nest_level(Long r3) {
            this.nest_level = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NestLevelConfig> r0 = ProtoAdapter.newMessageAdapter(NestLevelConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEST_LEVEL = 0L;
        DEFAULT_CP_LEVEL_START = 0L;
        DEFAULT_CP_LEVEL_END = 0L;
    }

    public NestLevelConfig(Long r7, Long r8, Long r9, List<Long> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public NestLevelConfig(Long r2, Long r3, Long r4, List<Long> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.nest_level = r2;
        this.cp_level_start = r3;
        this.cp_level_end = r4;
        this.fur_levels = Internal.immutableCopyOf("fur_levels", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NestLevelConfig) == true) goto L8;
        return false;
    L8:
        NestLevelConfig r6 = (NestLevelConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.nest_level, r6.nest_level) == false) goto L19;
        if (Internal.equals(this.cp_level_start, r6.cp_level_start) == false) goto L19;
        if (Internal.equals(this.cp_level_end, r6.cp_level_end) == false) goto L19;
        if (this.fur_levels.equals(r6.fur_levels) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.nest_level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.cp_level_start;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.cp_level_end;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.fur_levels.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.nest_level = this.nest_level.longValue();
        r0.cp_level_start = this.cp_level_start.longValue();
        r0.cp_level_end = this.cp_level_end.longValue();
        r0.fur_levels = Internal.copyOf(this.fur_levels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
