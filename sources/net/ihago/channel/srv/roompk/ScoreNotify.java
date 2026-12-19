package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ScoreNotify extends AndroidMessage<ScoreNotify, Builder> {
    public static final ProtoAdapter<ScoreNotify> ADAPTER = null;
    public static final Parcelable.Creator<ScoreNotify> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_DANGER_SEAT = null;
    public static final Long DEFAULT_MEMBERS = null;
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long danger_seat;

    @WireField(adapter = "net.ihago.channel.srv.roompk.GiftInfo#ADAPTER", tag = 14)
    public final GiftInfo gift_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long members;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long score;

    @WireField(adapter = "net.ihago.channel.srv.roompk.SeatScore#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<SeatScore> seat_score;

    public static final class Builder extends Message.Builder<ScoreNotify, Builder> {
        public String cid;
        public long danger_seat;
        public GiftInfo gift_info;
        public long members;
        public long score;
        public List<SeatScore> seat_score;

        public Builder() {
            this.seat_score = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ScoreNotify build() {
            return new ScoreNotify(this.cid, Long.valueOf(this.score), Long.valueOf(this.members), this.seat_score, this.gift_info, Long.valueOf(this.danger_seat), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder danger_seat(Long r3) {
            this.danger_seat = r3.longValue();
            return this;
        }

        public Builder gift_info(GiftInfo r1) {
            this.gift_info = r1;
            return this;
        }

        public Builder members(Long r3) {
            this.members = r3.longValue();
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder seat_score(List<SeatScore> r1) {
            Internal.checkElementsNotNull(r1);
            this.seat_score = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ScoreNotify> r0 = ProtoAdapter.newMessageAdapter(ScoreNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SCORE = 0L;
        DEFAULT_MEMBERS = 0L;
        DEFAULT_DANGER_SEAT = 0L;
    }

    public ScoreNotify(String r9, Long r10, Long r11, List<SeatScore> r12, GiftInfo r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ScoreNotify(String r2, Long r3, Long r4, List<SeatScore> r5, GiftInfo r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.score = r3;
        this.members = r4;
        this.seat_score = Internal.immutableCopyOf("seat_score", r5);
        this.gift_info = r6;
        this.danger_seat = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ScoreNotify) == true) goto L8;
        return false;
    L8:
        ScoreNotify r6 = (ScoreNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.score, r6.score) == false) goto L23;
        if (Internal.equals(this.members, r6.members) == false) goto L23;
        if (this.seat_score.equals(r6.seat_score) == false) goto L23;
        if (Internal.equals(this.gift_info, r6.gift_info) == false) goto L23;
        if (Internal.equals(this.danger_seat, r6.danger_seat) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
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
        Long r9 = this.members;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.seat_score.hashCode()) * 37;
        GiftInfo r12 = this.gift_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.danger_seat;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.score = this.score.longValue();
        r0.members = this.members.longValue();
        r0.seat_score = Internal.copyOf(this.seat_score);
        r0.gift_info = this.gift_info;
        r0.danger_seat = this.danger_seat.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
