package net.ihago.channel.srv.innerpk;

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
    public static final String DEFAULT_PK_ID = "";
    public static final Long DEFAULT_SCORE = null;
    public static final Integer DEFAULT_TEAM_FLAG = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.GiftInfo#ADAPTER", tag = 5)
    public final GiftInfo gift_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long score;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.SeatScore#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<SeatScore> seat_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer team_flag;

    public static final class Builder extends Message.Builder<ScoreNotify, Builder> {
        public GiftInfo gift_info;
        public String pk_id;
        public long score;
        public List<SeatScore> seat_score;
        public int team_flag;

        public Builder() {
            this.seat_score = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ScoreNotify build() {
            return new ScoreNotify(this.pk_id, Integer.valueOf(this.team_flag), Long.valueOf(this.score), this.seat_score, this.gift_info, super.buildUnknownFields());
        }

        public Builder gift_info(GiftInfo r1) {
            this.gift_info = r1;
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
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

        public Builder team_flag(Integer r1) {
            this.team_flag = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ScoreNotify> r0 = ProtoAdapter.newMessageAdapter(ScoreNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEAM_FLAG = 0;
        DEFAULT_SCORE = 0L;
    }

    public ScoreNotify(String r8, Integer r9, Long r10, List<SeatScore> r11, GiftInfo r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ScoreNotify(String r2, Integer r3, Long r4, List<SeatScore> r5, GiftInfo r6, ByteString r7) {
        super(ADAPTER, r7);
        this.pk_id = r2;
        this.team_flag = r3;
        this.score = r4;
        this.seat_score = Internal.immutableCopyOf("seat_score", r5);
        this.gift_info = r6;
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
    L21:
        return false;
    L11:
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L21;
        if (Internal.equals(this.team_flag, r6.team_flag) == false) goto L21;
        if (Internal.equals(this.score, r6.score) == false) goto L21;
        if (this.seat_score.equals(r6.seat_score) == false) goto L21;
        if (Internal.equals(this.gift_info, r6.gift_info) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pk_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.team_flag;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.score;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.seat_score.hashCode()) * 37;
        GiftInfo r12 = this.gift_info;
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
        r0.pk_id = this.pk_id;
        r0.team_flag = this.team_flag.intValue();
        r0.score = this.score.longValue();
        r0.seat_score = Internal.copyOf(this.seat_score);
        r0.gift_info = this.gift_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
