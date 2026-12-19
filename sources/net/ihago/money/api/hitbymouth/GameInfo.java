package net.ihago.money.api.hitbymouth;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameInfo extends AndroidMessage<GameInfo, Builder> {
    public static final ProtoAdapter<GameInfo> ADAPTER = null;
    public static final Parcelable.Creator<GameInfo> CREATOR = null;
    public static final Long DEFAULT_FIRST_SEAT = null;
    public static final String DEFAULT_GROUP_TEXT = "";
    public static final Long DEFAULT_HIT_SEAT = null;
    public static final Long DEFAULT_NUMBER = null;
    public static final Long DEFAULT_NUMBER_MAX = null;
    public static final Long DEFAULT_NUMBER_MIN = null;
    public static final Long DEFAULT_OWNER = null;
    public static final String DEFAULT_PUNISHMENT = "";
    public static final String DEFAULT_RANK_KEY = "";
    public static final Integer DEFAULT_STATUS = null;
    public static final Integer DEFAULT_TYPE = null;
    public static final String DEFAULT_WORD = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long first_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String group_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long hit_seat;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 10)
    public final UserInfo hit_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long number_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long number_min;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String punishment;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String rank_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> seats;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final String word;

    public static final class Builder extends Message.Builder<GameInfo, Builder> {
        public long first_seat;
        public String group_text;
        public long hit_seat;
        public UserInfo hit_user;
        public long number;
        public long number_max;
        public long number_min;
        public long owner;
        public String punishment;
        public String rank_key;
        public List<Long> seats;
        public int status;
        public int type;
        public String word;

        public Builder() {
            this.seats = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameInfo build() {
            return new GameInfo(Integer.valueOf(this.type), this.seats, Long.valueOf(this.owner), Integer.valueOf(this.status), this.rank_key, Long.valueOf(this.first_seat), this.hit_user, Long.valueOf(this.hit_seat), this.punishment, Long.valueOf(this.number_min), Long.valueOf(this.number_max), Long.valueOf(this.number), this.group_text, this.word, super.buildUnknownFields());
        }

        public Builder first_seat(Long r3) {
            this.first_seat = r3.longValue();
            return this;
        }

        public Builder group_text(String r1) {
            this.group_text = r1;
            return this;
        }

        public Builder hit_seat(Long r3) {
            this.hit_seat = r3.longValue();
            return this;
        }

        public Builder hit_user(UserInfo r1) {
            this.hit_user = r1;
            return this;
        }

        public Builder number(Long r3) {
            this.number = r3.longValue();
            return this;
        }

        public Builder number_max(Long r3) {
            this.number_max = r3.longValue();
            return this;
        }

        public Builder number_min(Long r3) {
            this.number_min = r3.longValue();
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder punishment(String r1) {
            this.punishment = r1;
            return this;
        }

        public Builder rank_key(String r1) {
            this.rank_key = r1;
            return this;
        }

        public Builder seats(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.seats = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder word(String r1) {
            this.word = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameInfo> r0 = ProtoAdapter.newMessageAdapter(GameInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_OWNER = 0L;
        DEFAULT_STATUS = 0;
        DEFAULT_FIRST_SEAT = 0L;
        DEFAULT_HIT_SEAT = 0L;
        DEFAULT_NUMBER_MIN = 0L;
        DEFAULT_NUMBER_MAX = 0L;
        DEFAULT_NUMBER = 0L;
    }

    public GameInfo(Integer r17, List<Long> r18, Long r19, Integer r20, String r21, Long r22, UserInfo r23, Long r24, String r25, Long r26, Long r27, Long r28, String r29, String r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public GameInfo(Integer r4, List<Long> r5, Long r6, Integer r7, String r8, Long r9, UserInfo r10, Long r11, String r12, Long r13, Long r14, Long r15, String r16, String r17, ByteString r18) {
        super(ADAPTER, r18);
        this.type = r4;
        this.seats = Internal.immutableCopyOf("seats", r5);
        this.owner = r6;
        this.status = r7;
        this.rank_key = r8;
        this.first_seat = r9;
        this.hit_user = r10;
        this.hit_seat = r11;
        this.punishment = r12;
        this.number_min = r13;
        this.number_max = r14;
        this.number = r15;
        this.group_text = r16;
        this.word = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameInfo) == true) goto L8;
        return false;
    L8:
        GameInfo r6 = (GameInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L39;
        if (this.seats.equals(r6.seats) == false) goto L39;
        if (Internal.equals(this.owner, r6.owner) == false) goto L39;
        if (Internal.equals(this.status, r6.status) == false) goto L39;
        if (Internal.equals(this.rank_key, r6.rank_key) == false) goto L39;
        if (Internal.equals(this.first_seat, r6.first_seat) == false) goto L39;
        if (Internal.equals(this.hit_user, r6.hit_user) == false) goto L39;
        if (Internal.equals(this.hit_seat, r6.hit_seat) == false) goto L39;
        if (Internal.equals(this.punishment, r6.punishment) == false) goto L39;
        if (Internal.equals(this.number_min, r6.number_min) == false) goto L39;
        if (Internal.equals(this.number_max, r6.number_max) == false) goto L39;
        if (Internal.equals(this.number, r6.number) == false) goto L39;
        if (Internal.equals(this.group_text, r6.group_text) == false) goto L39;
        if (Internal.equals(this.word, r6.word) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.seats.hashCode()) * 37;
        Long r6 = this.owner;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.rank_key;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.first_seat;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        UserInfo r18 = this.hit_user;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.hit_seat;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.punishment;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.number_min;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.number_max;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.number;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.group_text;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.word;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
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
    L57:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type.intValue();
        r0.seats = Internal.copyOf(this.seats);
        r0.owner = this.owner.longValue();
        r0.status = this.status.intValue();
        r0.rank_key = this.rank_key;
        r0.first_seat = this.first_seat.longValue();
        r0.hit_user = this.hit_user;
        r0.hit_seat = this.hit_seat.longValue();
        r0.punishment = this.punishment;
        r0.number_min = this.number_min.longValue();
        r0.number_max = this.number_max.longValue();
        r0.number = this.number.longValue();
        r0.group_text = this.group_text;
        r0.word = this.word;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
