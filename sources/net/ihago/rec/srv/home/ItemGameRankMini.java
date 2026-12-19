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
public final class ItemGameRankMini extends AndroidMessage<ItemGameRankMini, Builder> {
    public static final ProtoAdapter<ItemGameRankMini> ADAPTER = null;
    public static final Parcelable.Creator<ItemGameRankMini> CREATOR = null;
    public static final String DEFAULT_RANK_BG_IMG = "";
    public static final String DEFAULT_RANK_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.GameMiniRankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<GameMiniRankItem> game_rank_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String rank_bg_img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String rank_name;

    public static final class Builder extends Message.Builder<ItemGameRankMini, Builder> {
        public List<GameMiniRankItem> game_rank_items;
        public String rank_bg_img;
        public String rank_name;

        public Builder() {
            this.game_rank_items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemGameRankMini build() {
            return new ItemGameRankMini(this.rank_name, this.game_rank_items, this.rank_bg_img, super.buildUnknownFields());
        }

        public Builder game_rank_items(List<GameMiniRankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_rank_items = r1;
            return this;
        }

        public Builder rank_bg_img(String r1) {
            this.rank_bg_img = r1;
            return this;
        }

        public Builder rank_name(String r1) {
            this.rank_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ItemGameRankMini> r0 = ProtoAdapter.newMessageAdapter(ItemGameRankMini.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ItemGameRankMini(String r2, List<GameMiniRankItem> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ItemGameRankMini(String r2, List<GameMiniRankItem> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.rank_name = r2;
        this.game_rank_items = Internal.immutableCopyOf("game_rank_items", r3);
        this.rank_bg_img = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemGameRankMini) == true) goto L8;
        return false;
    L8:
        ItemGameRankMini r6 = (ItemGameRankMini) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.rank_name, r6.rank_name) == false) goto L17;
        if (this.game_rank_items.equals(r6.game_rank_items) == false) goto L17;
        if (Internal.equals(this.rank_bg_img, r6.rank_bg_img) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.rank_name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.game_rank_items.hashCode()) * 37;
        String r6 = this.rank_bg_img;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.rank_name = this.rank_name;
        r0.game_rank_items = Internal.copyOf(this.game_rank_items);
        r0.rank_bg_img = this.rank_bg_img;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
