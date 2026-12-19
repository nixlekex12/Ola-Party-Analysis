package net.ihago.space.ktv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RankItem extends AndroidMessage<RankItem, Builder> {
    public static final ProtoAdapter<RankItem> ADAPTER = null;
    public static final Parcelable.Creator<RankItem> CREATOR = null;
    public static final String DEFAULT_IMAGE = "";
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_RANK_NUM = null;
    public static final Long DEFAULT_RANK_SCORE = null;
    public static final Long DEFAULT_SUB_RANK_NUMS = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long rank_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long rank_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long sub_rank_nums;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<RankItem, Builder> {
        public String image;
        public String nick;
        public long rank_num;
        public long rank_score;
        public long sub_rank_nums;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RankItem build() {
            return new RankItem(Long.valueOf(this.uid), this.image, this.nick, Long.valueOf(this.sub_rank_nums), Long.valueOf(this.rank_score), Long.valueOf(this.rank_num), super.buildUnknownFields());
        }

        public Builder image(String r1) {
            this.image = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder rank_num(Long r3) {
            this.rank_num = r3.longValue();
            return this;
        }

        public Builder rank_score(Long r3) {
            this.rank_score = r3.longValue();
            return this;
        }

        public Builder sub_rank_nums(Long r3) {
            this.sub_rank_nums = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RankItem> r0 = ProtoAdapter.newMessageAdapter(RankItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SUB_RANK_NUMS = 0L;
        DEFAULT_RANK_SCORE = 0L;
        DEFAULT_RANK_NUM = 0L;
    }

    public RankItem(Long r9, String r10, String r11, Long r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public RankItem(Long r2, String r3, String r4, Long r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uid = r2;
        this.image = r3;
        this.nick = r4;
        this.sub_rank_nums = r5;
        this.rank_score = r6;
        this.rank_num = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RankItem) == true) goto L8;
        return false;
    L8:
        RankItem r6 = (RankItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.image, r6.image) == false) goto L23;
        if (Internal.equals(this.nick, r6.nick) == false) goto L23;
        if (Internal.equals(this.sub_rank_nums, r6.sub_rank_nums) == false) goto L23;
        if (Internal.equals(this.rank_score, r6.rank_score) == false) goto L23;
        if (Internal.equals(this.rank_num, r6.rank_num) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.image;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.nick;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.sub_rank_nums;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.rank_score;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.rank_num;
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
        r0.uid = this.uid.longValue();
        r0.image = this.image;
        r0.nick = this.nick;
        r0.sub_rank_nums = this.sub_rank_nums.longValue();
        r0.rank_score = this.rank_score.longValue();
        r0.rank_num = this.rank_num.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
