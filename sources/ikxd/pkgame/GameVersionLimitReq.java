package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GameVersionLimitReq extends AndroidMessage<GameVersionLimitReq, Builder> {
    public static final ProtoAdapter<GameVersionLimitReq> ADAPTER = null;
    public static final Parcelable.Creator<GameVersionLimitReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> game_ids;

    public static final class Builder extends Message.Builder<GameVersionLimitReq, Builder> {
        public List<String> game_ids;

        public Builder() {
            this.game_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameVersionLimitReq build() {
            return new GameVersionLimitReq(this.game_ids, super.buildUnknownFields());
        }

        public Builder game_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameVersionLimitReq> r0 = ProtoAdapter.newMessageAdapter(GameVersionLimitReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameVersionLimitReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GameVersionLimitReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.game_ids = Internal.immutableCopyOf("game_ids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameVersionLimitReq) == true) goto L8;
        return false;
    L8:
        GameVersionLimitReq r6 = (GameVersionLimitReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.game_ids.equals(r6.game_ids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.game_ids.hashCode();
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
        r0.game_ids = Internal.copyOf(this.game_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
