package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameRankItem extends AndroidMessage<GameRankItem, Builder> {
    public static final ProtoAdapter<GameRankItem> ADAPTER = null;
    public static final Parcelable.Creator<GameRankItem> CREATOR = null;
    public static final Integer DEFAULT_CHANGEDRANK = null;
    public static final Long DEFAULT_FLAGS = null;
    public static final String DEFAULT_FLAGSURL = "";
    public static final Integer DEFAULT_RANKSTATUS = null;
    public static final String DEFAULT_UPDATEDAYSTR = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long Flags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String FlagsURL;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer changedRank;

    @WireField(adapter = "net.ihago.rec.srv.home.HomeEntranceStatic#ADAPTER", tag = 1)
    public final HomeEntranceStatic game;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer rankStatus;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String updateDayStr;

    public static final class Builder extends Message.Builder<GameRankItem, Builder> {
        public long Flags;
        public String FlagsURL;
        public int changedRank;
        public HomeEntranceStatic game;
        public int rankStatus;
        public String updateDayStr;

        public Builder() {
        }

        public Builder Flags(Long r3) {
            this.Flags = r3.longValue();
            return this;
        }

        public Builder FlagsURL(String r1) {
            this.FlagsURL = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameRankItem build() {
            return new GameRankItem(this.game, Integer.valueOf(this.changedRank), Integer.valueOf(this.rankStatus), this.updateDayStr, Long.valueOf(this.Flags), this.FlagsURL, super.buildUnknownFields());
        }

        public Builder changedRank(Integer r1) {
            this.changedRank = r1.intValue();
            return this;
        }

        public Builder game(HomeEntranceStatic r1) {
            this.game = r1;
            return this;
        }

        public Builder rankStatus(Integer r1) {
            this.rankStatus = r1.intValue();
            return this;
        }

        public Builder updateDayStr(String r1) {
            this.updateDayStr = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameRankItem> r0 = ProtoAdapter.newMessageAdapter(GameRankItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHANGEDRANK = 0;
        DEFAULT_RANKSTATUS = 0;
        DEFAULT_FLAGS = 0L;
    }

    public GameRankItem(HomeEntranceStatic r9, Integer r10, Integer r11, String r12, Long r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GameRankItem(HomeEntranceStatic r2, Integer r3, Integer r4, String r5, Long r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.game = r2;
        this.changedRank = r3;
        this.rankStatus = r4;
        this.updateDayStr = r5;
        this.Flags = r6;
        this.FlagsURL = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameRankItem) == true) goto L8;
        return false;
    L8:
        GameRankItem r6 = (GameRankItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.game, r6.game) == false) goto L23;
        if (Internal.equals(this.changedRank, r6.changedRank) == false) goto L23;
        if (Internal.equals(this.rankStatus, r6.rankStatus) == false) goto L23;
        if (Internal.equals(this.updateDayStr, r6.updateDayStr) == false) goto L23;
        if (Internal.equals(this.Flags, r6.Flags) == false) goto L23;
        if (Internal.equals(this.FlagsURL, r6.FlagsURL) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        HomeEntranceStatic r2 = this.game;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.changedRank;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.rankStatus;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.updateDayStr;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.Flags;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.FlagsURL;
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
        r0.game = this.game;
        r0.changedRank = this.changedRank.intValue();
        r0.rankStatus = this.rankStatus.intValue();
        r0.updateDayStr = this.updateDayStr;
        r0.Flags = this.Flags.longValue();
        r0.FlagsURL = this.FlagsURL;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
