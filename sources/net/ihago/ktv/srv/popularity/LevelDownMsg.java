package net.ihago.ktv.srv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LevelDownMsg extends AndroidMessage<LevelDownMsg, Builder> {
    public static final ProtoAdapter<LevelDownMsg> ADAPTER = null;
    public static final Parcelable.Creator<LevelDownMsg> CREATOR = null;
    public static final Long DEFAULT_STAGE_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.PopLevelInfo#ADAPTER", tag = 1)
    public final PopLevelInfo current_level;

    @WireField(adapter = "net.ihago.ktv.srv.popularity.PopLevelInfo#ADAPTER", tag = 2)
    public final PopLevelInfo last_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long stage_total;

    public static final class Builder extends Message.Builder<LevelDownMsg, Builder> {
        public PopLevelInfo current_level;
        public PopLevelInfo last_level;
        public long stage_total;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LevelDownMsg build() {
            return new LevelDownMsg(this.current_level, this.last_level, Long.valueOf(this.stage_total), super.buildUnknownFields());
        }

        public Builder current_level(PopLevelInfo r1) {
            this.current_level = r1;
            return this;
        }

        public Builder last_level(PopLevelInfo r1) {
            this.last_level = r1;
            return this;
        }

        public Builder stage_total(Long r3) {
            this.stage_total = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<LevelDownMsg> r0 = ProtoAdapter.newMessageAdapter(LevelDownMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STAGE_TOTAL = 0L;
    }

    public LevelDownMsg(PopLevelInfo r2, PopLevelInfo r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public LevelDownMsg(PopLevelInfo r2, PopLevelInfo r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.current_level = r2;
        this.last_level = r3;
        this.stage_total = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LevelDownMsg) == true) goto L8;
        return false;
    L8:
        LevelDownMsg r6 = (LevelDownMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.current_level, r6.current_level) == false) goto L17;
        if (Internal.equals(this.last_level, r6.last_level) == false) goto L17;
        if (Internal.equals(this.stage_total, r6.stage_total) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        PopLevelInfo r2 = this.current_level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PopLevelInfo r6 = this.last_level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.stage_total;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
        r0.current_level = this.current_level;
        r0.last_level = this.last_level;
        r0.stage_total = this.stage_total.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
