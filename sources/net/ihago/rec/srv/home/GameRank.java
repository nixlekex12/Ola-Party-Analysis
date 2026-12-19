package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameRank extends AndroidMessage<GameRank, Builder> {
    public static final ProtoAdapter<GameRank> ADAPTER = null;
    public static final Parcelable.Creator<GameRank> CREATOR = null;
    public static final Long DEFAULT_GRANKTS = null;
    public static final String DEFAULT_RANKNAME = "";
    public static final String DEFAULT_RANKTIPS = "";
    public static final Integer DEFAULT_RANKTYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long gRankTs;

    @WireField(adapter = "net.ihago.rec.srv.home.GameRankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<GameRankItem> gameRankItems;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String rankName;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String rankTips;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer rankType;

    public static final class Builder extends Message.Builder<GameRank, Builder> {
        public long gRankTs;
        public List<GameRankItem> gameRankItems;
        public String rankName;
        public String rankTips;
        public int rankType;

        public Builder() {
            this.gameRankItems = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameRank build() {
            return new GameRank(this.rankName, this.gameRankItems, Integer.valueOf(this.rankType), Long.valueOf(this.gRankTs), this.rankTips, super.buildUnknownFields());
        }

        public Builder gRankTs(Long r3) {
            this.gRankTs = r3.longValue();
            return this;
        }

        public Builder gameRankItems(List<GameRankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.gameRankItems = r1;
            return this;
        }

        public Builder rankName(String r1) {
            this.rankName = r1;
            return this;
        }

        public Builder rankTips(String r1) {
            this.rankTips = r1;
            return this;
        }

        public Builder rankType(Integer r1) {
            this.rankType = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GameRank> r0 = ProtoAdapter.newMessageAdapter(GameRank.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANKTYPE = 0;
        DEFAULT_GRANKTS = 0L;
    }

    public GameRank(String r8, List<GameRankItem> r9, Integer r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GameRank(String r2, List<GameRankItem> r3, Integer r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.rankName = r2;
        this.gameRankItems = Internal.immutableCopyOf("gameRankItems", r3);
        this.rankType = r4;
        this.gRankTs = r5;
        this.rankTips = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameRank) == true) goto L8;
        return false;
    L8:
        GameRank r6 = (GameRank) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.rankName, r6.rankName) == false) goto L21;
        if (this.gameRankItems.equals(r6.gameRankItems) == false) goto L21;
        if (Internal.equals(this.rankType, r6.rankType) == false) goto L21;
        if (Internal.equals(this.gRankTs, r6.gRankTs) == false) goto L21;
        if (Internal.equals(this.rankTips, r6.rankTips) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.rankName;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.gameRankItems.hashCode()) * 37;
        Integer r6 = this.rankType;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.gRankTs;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.rankTips;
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
        r0.rankName = this.rankName;
        r0.gameRankItems = Internal.copyOf(this.gameRankItems);
        r0.rankType = this.rankType.intValue();
        r0.gRankTs = this.gRankTs.longValue();
        r0.rankTips = this.rankTips;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
