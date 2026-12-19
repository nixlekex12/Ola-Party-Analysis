package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameInfos extends AndroidMessage<GameInfos, Builder> {
    public static final ProtoAdapter<GameInfos> ADAPTER = null;
    public static final Parcelable.Creator<GameInfos> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<GameInfo> infos;

    public static final class Builder extends Message.Builder<GameInfos, Builder> {
        public List<GameInfo> infos;

        public Builder() {
            this.infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameInfos build() {
            return new GameInfos(this.infos, super.buildUnknownFields());
        }

        public Builder infos(List<GameInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameInfos> r0 = ProtoAdapter.newMessageAdapter(GameInfos.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameInfos(List<GameInfo> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GameInfos(List<GameInfo> r2, ByteString r3) {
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
        if ((r5 instanceof GameInfos) == true) goto L8;
        return false;
    L8:
        GameInfos r6 = (GameInfos) r5;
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
