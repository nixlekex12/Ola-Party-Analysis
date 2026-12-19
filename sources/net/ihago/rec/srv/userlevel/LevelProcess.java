package net.ihago.rec.srv.userlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LevelProcess extends AndroidMessage<LevelProcess, Builder> {
    public static final ProtoAdapter<LevelProcess> ADAPTER = null;
    public static final Parcelable.Creator<LevelProcess> CREATOR = null;
    public static final Long DEFAULT_GOAL_SCORE = null;
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long goal_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long score;

    public static final class Builder extends Message.Builder<LevelProcess, Builder> {
        public long goal_score;
        public long score;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LevelProcess build() {
            return new LevelProcess(Long.valueOf(this.score), Long.valueOf(this.goal_score), super.buildUnknownFields());
        }

        public Builder goal_score(Long r3) {
            this.goal_score = r3.longValue();
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<LevelProcess> r0 = ProtoAdapter.newMessageAdapter(LevelProcess.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SCORE = 0L;
        DEFAULT_GOAL_SCORE = 0L;
    }

    public LevelProcess(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public LevelProcess(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.score = r2;
        this.goal_score = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LevelProcess) == true) goto L8;
        return false;
    L8:
        LevelProcess r6 = (LevelProcess) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.score, r6.score) == false) goto L15;
        if (Internal.equals(this.goal_score, r6.goal_score) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.score;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.goal_score;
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
        r0.score = this.score.longValue();
        r0.goal_score = this.goal_score.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
