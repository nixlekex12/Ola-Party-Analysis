package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PlayerInfo extends AndroidMessage<PlayerInfo, Builder> {
    public static final ProtoAdapter<PlayerInfo> ADAPTER = null;
    public static final Parcelable.Creator<PlayerInfo> CREATOR = null;
    public static final Integer DEFAULT_LASTRANK = null;
    public static final Integer DEFAULT_LIFE = null;
    public static final Integer DEFAULT_SCORE = null;
    public static final Integer DEFAULT_SEAT = null;
    public static final Integer DEFAULT_SUCCESS = null;
    public static final Integer DEFAULT_TOTAL = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.micup.ExtendInfo#ADAPTER", tag = 7)
    public final ExtendInfo extra;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer lastRank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer life;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer success;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PlayerInfo, Builder> {
        public ExtendInfo extra;
        public int lastRank;
        public int life;
        public int score;
        public int seat;
        public int success;
        public int total;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PlayerInfo build() {
            return new PlayerInfo(Long.valueOf(this.uid), Integer.valueOf(this.score), Integer.valueOf(this.life), Integer.valueOf(this.total), Integer.valueOf(this.success), Integer.valueOf(this.seat), this.extra, Integer.valueOf(this.lastRank), super.buildUnknownFields());
        }

        public Builder extra(ExtendInfo r1) {
            this.extra = r1;
            return this;
        }

        public Builder lastRank(Integer r1) {
            this.lastRank = r1.intValue();
            return this;
        }

        public Builder life(Integer r1) {
            this.life = r1.intValue();
            return this;
        }

        public Builder score(Integer r1) {
            this.score = r1.intValue();
            return this;
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }

        public Builder success(Integer r1) {
            this.success = r1.intValue();
            return this;
        }

        public Builder total(Integer r1) {
            this.total = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PlayerInfo> r0 = ProtoAdapter.newMessageAdapter(PlayerInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SCORE = 0;
        DEFAULT_LIFE = 0;
        DEFAULT_TOTAL = 0;
        DEFAULT_SUCCESS = 0;
        DEFAULT_SEAT = 0;
        DEFAULT_LASTRANK = 0;
    }

    public PlayerInfo(Long r11, Integer r12, Integer r13, Integer r14, Integer r15, Integer r16, ExtendInfo r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public PlayerInfo(Long r2, Integer r3, Integer r4, Integer r5, Integer r6, Integer r7, ExtendInfo r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this.uid = r2;
        this.score = r3;
        this.life = r4;
        this.total = r5;
        this.success = r6;
        this.seat = r7;
        this.extra = r8;
        this.lastRank = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PlayerInfo) == true) goto L8;
        return false;
    L8:
        PlayerInfo r6 = (PlayerInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L27;
        if (Internal.equals(this.score, r6.score) == false) goto L27;
        if (Internal.equals(this.life, r6.life) == false) goto L27;
        if (Internal.equals(this.total, r6.total) == false) goto L27;
        if (Internal.equals(this.success, r6.success) == false) goto L27;
        if (Internal.equals(this.seat, r6.seat) == false) goto L27;
        if (Internal.equals(this.extra, r6.extra) == false) goto L27;
        if (Internal.equals(this.lastRank, r6.lastRank) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.life;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.total;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.success;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.seat;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        ExtendInfo r21 = this.extra;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.lastRank;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.score = this.score.intValue();
        r0.life = this.life.intValue();
        r0.total = this.total.intValue();
        r0.success = this.success.intValue();
        r0.seat = this.seat.intValue();
        r0.extra = this.extra;
        r0.lastRank = this.lastRank.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
