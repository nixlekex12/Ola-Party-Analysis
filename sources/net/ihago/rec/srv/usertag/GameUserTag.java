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
public final class GameUserTag extends AndroidMessage<GameUserTag, Builder> {
    public static final ProtoAdapter<GameUserTag> ADAPTER = null;
    public static final Parcelable.Creator<GameUserTag> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> ext_game_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> game_tags;

    public static final class Builder extends Message.Builder<GameUserTag, Builder> {
        public List<String> ext_game_ids;
        public List<Long> game_tags;

        public Builder() {
            this.game_tags = Internal.newMutableList();
            this.ext_game_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameUserTag build() {
            return new GameUserTag(this.game_tags, this.ext_game_ids, super.buildUnknownFields());
        }

        public Builder ext_game_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.ext_game_ids = r1;
            return this;
        }

        public Builder game_tags(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_tags = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameUserTag> r0 = ProtoAdapter.newMessageAdapter(GameUserTag.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameUserTag(List<Long> r2, List<String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GameUserTag(List<Long> r2, List<String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.game_tags = Internal.immutableCopyOf("game_tags", r2);
        this.ext_game_ids = Internal.immutableCopyOf("ext_game_ids", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameUserTag) == true) goto L8;
        return false;
    L8:
        GameUserTag r6 = (GameUserTag) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.game_tags.equals(r6.game_tags) == false) goto L15;
        if (this.ext_game_ids.equals(r6.ext_game_ids) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (((unknownFields().hashCode() * 37) + this.game_tags.hashCode()) * 37) + this.ext_game_ids.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.game_tags = Internal.copyOf(this.game_tags);
        r0.ext_game_ids = Internal.copyOf(this.ext_game_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
