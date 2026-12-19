package net.ihago.rec.srv.usertag;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameTagContent extends AndroidMessage<GameTagContent, Builder> {
    public static final ProtoAdapter<GameTagContent> ADAPTER = null;
    public static final Parcelable.Creator<GameTagContent> CREATOR = null;
    public static final String DEFAULT_TAG_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> game_tagids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> gameids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tag_id;

    public static final class Builder extends Message.Builder<GameTagContent, Builder> {
        public List<Long> game_tagids;
        public List<String> gameids;
        public String tag_id;

        public Builder() {
            this.game_tagids = Internal.newMutableList();
            this.gameids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameTagContent build() {
            return new GameTagContent(this.tag_id, this.game_tagids, this.gameids, super.buildUnknownFields());
        }

        public Builder game_tagids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_tagids = r1;
            return this;
        }

        public Builder gameids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gameids = r1;
            return this;
        }

        public Builder tag_id(String r1) {
            this.tag_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameTagContent> r0 = ProtoAdapter.newMessageAdapter(GameTagContent.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameTagContent(String r2, List<Long> r3, List<String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GameTagContent(String r2, List<Long> r3, List<String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.tag_id = r2;
        this.game_tagids = Internal.immutableCopyOf("game_tagids", r3);
        this.gameids = Internal.immutableCopyOf("gameids", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameTagContent) == true) goto L8;
        return false;
    L8:
        GameTagContent r6 = (GameTagContent) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.tag_id, r6.tag_id) == false) goto L17;
        if (this.game_tagids.equals(r6.game_tagids) == false) goto L17;
        if (this.gameids.equals(r6.gameids) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tag_id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.game_tagids.hashCode()) * 37) + this.gameids.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tag_id = this.tag_id;
        r0.game_tagids = Internal.copyOf(this.game_tagids);
        r0.gameids = Internal.copyOf(this.gameids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
