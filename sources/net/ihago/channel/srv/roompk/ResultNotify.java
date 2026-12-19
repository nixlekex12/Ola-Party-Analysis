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
public final class ResultNotify extends AndroidMessage<ResultNotify, Builder> {
    public static final ProtoAdapter<ResultNotify> ADAPTER = null;
    public static final Parcelable.Creator<ResultNotify> CREATOR = null;
    public static final Long DEFAULT_SECONDS = null;
    public static final Long DEFAULT_WINNING_STREAK = null;
    public static final String DEFAULT_WIN_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.roompk.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<RankItem> contri_ranks;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String win_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long winning_streak;

    public static final class Builder extends Message.Builder<ResultNotify, Builder> {
        public List<RankItem> contri_ranks;
        public long seconds;
        public String win_cid;
        public long winning_streak;

        public Builder() {
            this.contri_ranks = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ResultNotify build() {
            return new ResultNotify(this.win_cid, this.contri_ranks, Long.valueOf(this.seconds), Long.valueOf(this.winning_streak), super.buildUnknownFields());
        }

        public Builder contri_ranks(List<RankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.contri_ranks = r1;
            return this;
        }

        public Builder seconds(Long r3) {
            this.seconds = r3.longValue();
            return this;
        }

        public Builder win_cid(String r1) {
            this.win_cid = r1;
            return this;
        }

        public Builder winning_streak(Long r3) {
            this.winning_streak = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ResultNotify> r0 = ProtoAdapter.newMessageAdapter(ResultNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SECONDS = 0L;
        DEFAULT_WINNING_STREAK = 0L;
    }

    public ResultNotify(String r7, List<RankItem> r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ResultNotify(String r2, List<RankItem> r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.win_cid = r2;
        this.contri_ranks = Internal.immutableCopyOf("contri_ranks", r3);
        this.seconds = r4;
        this.winning_streak = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ResultNotify) == true) goto L8;
        return false;
    L8:
        ResultNotify r6 = (ResultNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.win_cid, r6.win_cid) == false) goto L19;
        if (this.contri_ranks.equals(r6.contri_ranks) == false) goto L19;
        if (Internal.equals(this.seconds, r6.seconds) == false) goto L19;
        if (Internal.equals(this.winning_streak, r6.winning_streak) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.win_cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.contri_ranks.hashCode()) * 37;
        Long r6 = this.seconds;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.winning_streak;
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
        r0.win_cid = this.win_cid;
        r0.contri_ranks = Internal.copyOf(this.contri_ranks);
        r0.seconds = this.seconds.longValue();
        r0.winning_streak = this.winning_streak.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
