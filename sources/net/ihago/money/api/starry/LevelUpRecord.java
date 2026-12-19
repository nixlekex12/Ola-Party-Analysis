package net.ihago.money.api.starry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LevelUpRecord extends AndroidMessage<LevelUpRecord, Builder> {
    public static final ProtoAdapter<LevelUpRecord> ADAPTER = null;
    public static final Parcelable.Creator<LevelUpRecord> CREATOR = null;
    public static final Long DEFAULT_LEVEL = null;
    public static final Long DEFAULT_PASS_RATIO = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long pass_ratio;

    public static final class Builder extends Message.Builder<LevelUpRecord, Builder> {
        public long level;
        public long pass_ratio;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LevelUpRecord build() {
            return new LevelUpRecord(Long.valueOf(this.level), Long.valueOf(this.pass_ratio), super.buildUnknownFields());
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
            return this;
        }

        public Builder pass_ratio(Long r3) {
            this.pass_ratio = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<LevelUpRecord> r0 = ProtoAdapter.newMessageAdapter(LevelUpRecord.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0L;
        DEFAULT_PASS_RATIO = 0L;
    }

    public LevelUpRecord(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public LevelUpRecord(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.level = r2;
        this.pass_ratio = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LevelUpRecord) == true) goto L8;
        return false;
    L8:
        LevelUpRecord r6 = (LevelUpRecord) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L15;
        if (Internal.equals(this.pass_ratio, r6.pass_ratio) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.pass_ratio;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.level = this.level.longValue();
        r0.pass_ratio = this.pass_ratio.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
