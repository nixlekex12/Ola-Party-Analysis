package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemGame extends AndroidMessage<ItemGame, Builder> {
    public static final ProtoAdapter<ItemGame> ADAPTER = null;
    public static final Parcelable.Creator<ItemGame> CREATOR = null;
    public static final Integer DEFAULT_CHANGEDRANK = null;
    public static final Long DEFAULT_ID = null;
    public static final Boolean DEFAULT_ISDEEPLINK = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 54)
    public final Integer ChangedRank;

    @WireField(adapter = "net.ihago.rec.srv.home.GameItemDynamic#ADAPTER", tag = 2)
    public final GameItemDynamic Dynamic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long ID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 53)
    public final Boolean IsDeepLink;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.GameEvaluateRec#ADAPTER", tag = 55)
    public final GameEvaluateRec gameEvaluateRec;

    public static final class Builder extends Message.Builder<ItemGame, Builder> {
        public int ChangedRank;
        public GameItemDynamic Dynamic;
        public long ID;
        public boolean IsDeepLink;
        public GameEvaluateRec gameEvaluateRec;

        public Builder() {
        }

        public Builder ChangedRank(Integer r1) {
            this.ChangedRank = r1.intValue();
            return this;
        }

        public Builder Dynamic(GameItemDynamic r1) {
            this.Dynamic = r1;
            return this;
        }

        public Builder ID(Long r3) {
            this.ID = r3.longValue();
            return this;
        }

        public Builder IsDeepLink(Boolean r1) {
            this.IsDeepLink = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemGame build() {
            return new ItemGame(Long.valueOf(this.ID), this.Dynamic, Boolean.valueOf(this.IsDeepLink), Integer.valueOf(this.ChangedRank), this.gameEvaluateRec, super.buildUnknownFields());
        }

        public Builder gameEvaluateRec(GameEvaluateRec r1) {
            this.gameEvaluateRec = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ItemGame> r0 = ProtoAdapter.newMessageAdapter(ItemGame.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_ISDEEPLINK = Boolean.FALSE;
        DEFAULT_CHANGEDRANK = 0;
    }

    public ItemGame(Long r8, GameItemDynamic r9, Boolean r10, Integer r11, GameEvaluateRec r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ItemGame(Long r2, GameItemDynamic r3, Boolean r4, Integer r5, GameEvaluateRec r6, ByteString r7) {
        super(ADAPTER, r7);
        this.ID = r2;
        this.Dynamic = r3;
        this.IsDeepLink = r4;
        this.ChangedRank = r5;
        this.gameEvaluateRec = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemGame) == true) goto L8;
        return false;
    L8:
        ItemGame r6 = (ItemGame) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.ID, r6.ID) == false) goto L21;
        if (Internal.equals(this.Dynamic, r6.Dynamic) == false) goto L21;
        if (Internal.equals(this.IsDeepLink, r6.IsDeepLink) == false) goto L21;
        if (Internal.equals(this.ChangedRank, r6.ChangedRank) == false) goto L21;
        if (Internal.equals(this.gameEvaluateRec, r6.gameEvaluateRec) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.ID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        GameItemDynamic r6 = this.Dynamic;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.IsDeepLink;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.ChangedRank;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GameEvaluateRec r15 = this.gameEvaluateRec;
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
        r0.ID = this.ID.longValue();
        r0.Dynamic = this.Dynamic;
        r0.IsDeepLink = this.IsDeepLink.booleanValue();
        r0.ChangedRank = this.ChangedRank.intValue();
        r0.gameEvaluateRec = this.gameEvaluateRec;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
