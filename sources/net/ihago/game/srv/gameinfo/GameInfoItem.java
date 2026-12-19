package net.ihago.game.srv.gameinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameInfoItem extends AndroidMessage<GameInfoItem, Builder> {
    public static final ProtoAdapter<GameInfoItem> ADAPTER = null;
    public static final Parcelable.Creator<GameInfoItem> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_G_NAME = "";
    public static final String DEFAULT_SQUARE_ICON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String g_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String square_icon;

    public static final class Builder extends Message.Builder<GameInfoItem, Builder> {
        public String g_name;
        public String gid;
        public String square_icon;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameInfoItem build() {
            return new GameInfoItem(this.gid, this.square_icon, this.g_name, super.buildUnknownFields());
        }

        public Builder g_name(String r1) {
            this.g_name = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder square_icon(String r1) {
            this.square_icon = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameInfoItem> r0 = ProtoAdapter.newMessageAdapter(GameInfoItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameInfoItem(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GameInfoItem(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.gid = r2;
        this.square_icon = r3;
        this.g_name = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameInfoItem) == true) goto L8;
        return false;
    L8:
        GameInfoItem r6 = (GameInfoItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L17;
        if (Internal.equals(this.square_icon, r6.square_icon) == false) goto L17;
        if (Internal.equals(this.g_name, r6.g_name) == false) goto L17;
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
        String r6 = this.square_icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.g_name;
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
        r0.square_icon = this.square_icon;
        r0.g_name = this.g_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
