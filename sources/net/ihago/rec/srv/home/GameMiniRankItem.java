package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameMiniRankItem extends AndroidMessage<GameMiniRankItem, Builder> {
    public static final ProtoAdapter<GameMiniRankItem> ADAPTER = null;
    public static final Parcelable.Creator<GameMiniRankItem> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_SCORE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String score;

    public static final class Builder extends Message.Builder<GameMiniRankItem, Builder> {
        public String gid;
        public long id;
        public String score;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameMiniRankItem build() {
            return new GameMiniRankItem(this.gid, this.score, Long.valueOf(this.id), super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder score(String r1) {
            this.score = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameMiniRankItem> r0 = ProtoAdapter.newMessageAdapter(GameMiniRankItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
    }

    public GameMiniRankItem(String r2, String r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GameMiniRankItem(String r2, String r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.gid = r2;
        this.score = r3;
        this.id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameMiniRankItem) == true) goto L8;
        return false;
    L8:
        GameMiniRankItem r6 = (GameMiniRankItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L17;
        if (Internal.equals(this.score, r6.score) == false) goto L17;
        if (Internal.equals(this.id, r6.id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.id;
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
        r0.gid = this.gid;
        r0.score = this.score;
        r0.id = this.id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
