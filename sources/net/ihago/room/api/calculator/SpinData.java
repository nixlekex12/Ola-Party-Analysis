package net.ihago.room.api.calculator;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SpinData extends AndroidMessage<SpinData, Builder> {
    public static final ProtoAdapter<SpinData> ADAPTER = null;
    public static final Parcelable.Creator<SpinData> CREATOR = null;
    public static final Long DEFAULT_FIX_DATE = null;
    public static final Long DEFAULT_GAME_TIMES = null;
    public static final Long DEFAULT_GAME_WIN_TIMES = null;
    public static final Long DEFAULT_RANK = null;
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 5)
    public final UserInfo anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long fix_date;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long game_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long game_win_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long score;

    public static final class Builder extends Message.Builder<SpinData, Builder> {
        public UserInfo anchor;
        public long fix_date;
        public long game_times;
        public long game_win_times;
        public long rank;
        public long score;

        public Builder() {
        }

        public Builder anchor(UserInfo r1) {
            this.anchor = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SpinData build() {
            return new SpinData(Long.valueOf(this.rank), Long.valueOf(this.score), Long.valueOf(this.fix_date), Long.valueOf(this.game_times), this.anchor, Long.valueOf(this.game_win_times), super.buildUnknownFields());
        }

        public Builder fix_date(Long r3) {
            this.fix_date = r3.longValue();
            return this;
        }

        public Builder game_times(Long r3) {
            this.game_times = r3.longValue();
            return this;
        }

        public Builder game_win_times(Long r3) {
            this.game_win_times = r3.longValue();
            return this;
        }

        public Builder rank(Long r3) {
            this.rank = r3.longValue();
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SpinData> r0 = ProtoAdapter.newMessageAdapter(SpinData.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK = 0L;
        DEFAULT_SCORE = 0L;
        DEFAULT_FIX_DATE = 0L;
        DEFAULT_GAME_TIMES = 0L;
        DEFAULT_GAME_WIN_TIMES = 0L;
    }

    public SpinData(Long r9, Long r10, Long r11, Long r12, UserInfo r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public SpinData(Long r2, Long r3, Long r4, Long r5, UserInfo r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.rank = r2;
        this.score = r3;
        this.fix_date = r4;
        this.game_times = r5;
        this.anchor = r6;
        this.game_win_times = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SpinData) == true) goto L8;
        return false;
    L8:
        SpinData r6 = (SpinData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.rank, r6.rank) == false) goto L23;
        if (Internal.equals(this.score, r6.score) == false) goto L23;
        if (Internal.equals(this.fix_date, r6.fix_date) == false) goto L23;
        if (Internal.equals(this.game_times, r6.game_times) == false) goto L23;
        if (Internal.equals(this.anchor, r6.anchor) == false) goto L23;
        if (Internal.equals(this.game_win_times, r6.game_win_times) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.rank;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.fix_date;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.game_times;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        UserInfo r15 = this.anchor;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.game_win_times;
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
        r0.rank = this.rank.longValue();
        r0.score = this.score.longValue();
        r0.fix_date = this.fix_date.longValue();
        r0.game_times = this.game_times.longValue();
        r0.anchor = this.anchor;
        r0.game_win_times = this.game_win_times.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
