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
public final class GameVersionLimitRes extends AndroidMessage<GameVersionLimitRes, Builder> {
    public static final ProtoAdapter<GameVersionLimitRes> ADAPTER = null;
    public static final Parcelable.Creator<GameVersionLimitRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.pkgame.GameVersionInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<GameVersionInfo> infos;

    public static final class Builder extends Message.Builder<GameVersionLimitRes, Builder> {
        public List<GameVersionInfo> infos;

        public Builder() {
            this.infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameVersionLimitRes build() {
            return new GameVersionLimitRes(this.infos, super.buildUnknownFields());
        }

        public Builder infos(List<GameVersionInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameVersionLimitRes> r0 = ProtoAdapter.newMessageAdapter(GameVersionLimitRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameVersionLimitRes(List<GameVersionInfo> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GameVersionLimitRes(List<GameVersionInfo> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.infos = Internal.immutableCopyOf("infos", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameVersionLimitRes) == true) goto L8;
        return false;
    L8:
        GameVersionLimitRes r6 = (GameVersionLimitRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.infos.equals(r6.infos) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.infos.hashCode();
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
        r0.infos = Internal.copyOf(this.infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
