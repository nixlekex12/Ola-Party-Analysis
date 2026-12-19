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
public final class GetGameExtIconReq extends AndroidMessage<GetGameExtIconReq, Builder> {
    public static final ProtoAdapter<GetGameExtIconReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGameExtIconReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.GameExtIcons#ADAPTER", tag = 2)
    public final GameExtIcons gameExtIcons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> gids;

    public static final class Builder extends Message.Builder<GetGameExtIconReq, Builder> {
        public GameExtIcons gameExtIcons;
        public List<String> gids;

        public Builder() {
            this.gids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameExtIconReq build() {
            return new GetGameExtIconReq(this.gids, this.gameExtIcons, super.buildUnknownFields());
        }

        public Builder gameExtIcons(GameExtIcons r1) {
            this.gameExtIcons = r1;
            return this;
        }

        public Builder gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameExtIconReq> r0 = ProtoAdapter.newMessageAdapter(GetGameExtIconReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGameExtIconReq(List<String> r2, GameExtIcons r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetGameExtIconReq(List<String> r2, GameExtIcons r3, ByteString r4) {
        super(ADAPTER, r4);
        this.gids = Internal.immutableCopyOf("gids", r2);
        this.gameExtIcons = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameExtIconReq) == true) goto L8;
        return false;
    L8:
        GetGameExtIconReq r6 = (GetGameExtIconReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.gids.equals(r6.gids) == false) goto L15;
        if (Internal.equals(this.gameExtIcons, r6.gameExtIcons) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.gids.hashCode()) * 37;
        GameExtIcons r2 = this.gameExtIcons;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.gids = Internal.copyOf(this.gids);
        r0.gameExtIcons = this.gameExtIcons;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
