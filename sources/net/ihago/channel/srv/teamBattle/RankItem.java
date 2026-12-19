package net.ihago.channel.srv.teamBattle;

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
    public static final Long DEFAULT_RANK = null;
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long score;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.UserInfo#ADAPTER", tag = 2)
    public final UserInfo userinfo;

    public static final class Builder extends Message.Builder<RankItem, Builder> {
        public long rank;
        public long score;
        public UserInfo userinfo;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RankItem build() {
            return new RankItem(Long.valueOf(this.rank), this.userinfo, Long.valueOf(this.score), super.buildUnknownFields());
        }

        public Builder rank(Long r3) {
            this.rank = r3.longValue();
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder userinfo(UserInfo r1) {
            this.userinfo = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RankItem> r0 = ProtoAdapter.newMessageAdapter(RankItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK = 0L;
        DEFAULT_SCORE = 0L;
    }

    public RankItem(Long r2, UserInfo r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RankItem(Long r2, UserInfo r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.rank = r2;
        this.userinfo = r3;
        this.score = r4;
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
    L17:
        return false;
    L11:
        if (Internal.equals(this.rank, r6.rank) == false) goto L17;
        if (Internal.equals(this.userinfo, r6.userinfo) == false) goto L17;
        if (Internal.equals(this.score, r6.score) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.rank;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.userinfo;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.score;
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
        r0.rank = this.rank.longValue();
        r0.userinfo = this.userinfo;
        r0.score = this.score.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
