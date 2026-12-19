package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameGoldConfig extends AndroidMessage<GameGoldConfig, Builder> {
    public static final ProtoAdapter<GameGoldConfig> ADAPTER = null;
    public static final Parcelable.Creator<GameGoldConfig> CREATOR = null;
    public static final Boolean DEFAULT_GOLDCOINENABLE = null;
    public static final Integer DEFAULT_GOLDDAYENDTIME = null;
    public static final Integer DEFAULT_GOLDDAYSTARTTIME = null;
    public static final Long DEFAULT_GOLDENDTIME = null;
    public static final Long DEFAULT_GOLDGRAYCOUNT = null;
    public static final Long DEFAULT_GOLDGRAYMINUID = null;
    public static final Long DEFAULT_GOLDSTARTTIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean goldCoinEnable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer goldDayEndTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer goldDayStartTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long goldEndTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long goldGrayCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long goldGrayMinUid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long goldStartTime;

    public static final class Builder extends Message.Builder<GameGoldConfig, Builder> {
        public boolean goldCoinEnable;
        public int goldDayEndTime;
        public int goldDayStartTime;
        public long goldEndTime;
        public long goldGrayCount;
        public long goldGrayMinUid;
        public long goldStartTime;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameGoldConfig build() {
            return new GameGoldConfig(Boolean.valueOf(this.goldCoinEnable), Integer.valueOf(this.goldDayStartTime), Integer.valueOf(this.goldDayEndTime), Long.valueOf(this.goldStartTime), Long.valueOf(this.goldEndTime), Long.valueOf(this.goldGrayMinUid), Long.valueOf(this.goldGrayCount), super.buildUnknownFields());
        }

        public Builder goldCoinEnable(Boolean r1) {
            this.goldCoinEnable = r1.booleanValue();
            return this;
        }

        public Builder goldDayEndTime(Integer r1) {
            this.goldDayEndTime = r1.intValue();
            return this;
        }

        public Builder goldDayStartTime(Integer r1) {
            this.goldDayStartTime = r1.intValue();
            return this;
        }

        public Builder goldEndTime(Long r3) {
            this.goldEndTime = r3.longValue();
            return this;
        }

        public Builder goldGrayCount(Long r3) {
            this.goldGrayCount = r3.longValue();
            return this;
        }

        public Builder goldGrayMinUid(Long r3) {
            this.goldGrayMinUid = r3.longValue();
            return this;
        }

        public Builder goldStartTime(Long r3) {
            this.goldStartTime = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GameGoldConfig> r0 = ProtoAdapter.newMessageAdapter(GameGoldConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GOLDCOINENABLE = Boolean.FALSE;
        DEFAULT_GOLDDAYSTARTTIME = 0;
        DEFAULT_GOLDDAYENDTIME = 0;
        DEFAULT_GOLDSTARTTIME = 0L;
        DEFAULT_GOLDENDTIME = 0L;
        DEFAULT_GOLDGRAYMINUID = 0L;
        DEFAULT_GOLDGRAYCOUNT = 0L;
    }

    public GameGoldConfig(Boolean r10, Integer r11, Integer r12, Long r13, Long r14, Long r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GameGoldConfig(Boolean r2, Integer r3, Integer r4, Long r5, Long r6, Long r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.goldCoinEnable = r2;
        this.goldDayStartTime = r3;
        this.goldDayEndTime = r4;
        this.goldStartTime = r5;
        this.goldEndTime = r6;
        this.goldGrayMinUid = r7;
        this.goldGrayCount = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameGoldConfig) == true) goto L8;
        return false;
    L8:
        GameGoldConfig r6 = (GameGoldConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.goldCoinEnable, r6.goldCoinEnable) == false) goto L25;
        if (Internal.equals(this.goldDayStartTime, r6.goldDayStartTime) == false) goto L25;
        if (Internal.equals(this.goldDayEndTime, r6.goldDayEndTime) == false) goto L25;
        if (Internal.equals(this.goldStartTime, r6.goldStartTime) == false) goto L25;
        if (Internal.equals(this.goldEndTime, r6.goldEndTime) == false) goto L25;
        if (Internal.equals(this.goldGrayMinUid, r6.goldGrayMinUid) == false) goto L25;
        if (Internal.equals(this.goldGrayCount, r6.goldGrayCount) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.goldCoinEnable;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.goldDayStartTime;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.goldDayEndTime;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.goldStartTime;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.goldEndTime;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.goldGrayMinUid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.goldGrayCount;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.goldCoinEnable = this.goldCoinEnable.booleanValue();
        r0.goldDayStartTime = this.goldDayStartTime.intValue();
        r0.goldDayEndTime = this.goldDayEndTime.intValue();
        r0.goldStartTime = this.goldStartTime.longValue();
        r0.goldEndTime = this.goldEndTime.longValue();
        r0.goldGrayMinUid = this.goldGrayMinUid.longValue();
        r0.goldGrayCount = this.goldGrayCount.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
