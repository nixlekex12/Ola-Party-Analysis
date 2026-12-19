package net.ihago.ymicro.srv.gamemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameSkin extends AndroidMessage<GameSkin, Builder> {
    public static final ProtoAdapter<GameSkin> ADAPTER = null;
    public static final Parcelable.Creator<GameSkin> CREATOR = null;
    public static final Boolean DEFAULT_ALL_SKIN_ATTAINED = null;
    public static final String DEFAULT_GID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean all_skin_attained;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "net.ihago.ymicro.srv.gamemall.SkinInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<SkinInfo> skins;

    public static final class Builder extends Message.Builder<GameSkin, Builder> {
        public boolean all_skin_attained;
        public String gid;
        public List<SkinInfo> skins;

        public Builder() {
            this.skins = Internal.newMutableList();
        }

        public Builder all_skin_attained(Boolean r1) {
            this.all_skin_attained = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameSkin build() {
            return new GameSkin(this.gid, this.skins, Boolean.valueOf(this.all_skin_attained), super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder skins(List<SkinInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.skins = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameSkin> r0 = ProtoAdapter.newMessageAdapter(GameSkin.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ALL_SKIN_ATTAINED = Boolean.FALSE;
    }

    public GameSkin(String r2, List<SkinInfo> r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GameSkin(String r2, List<SkinInfo> r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.gid = r2;
        this.skins = Internal.immutableCopyOf("skins", r3);
        this.all_skin_attained = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameSkin) == true) goto L8;
        return false;
    L8:
        GameSkin r6 = (GameSkin) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L17;
        if (this.skins.equals(r6.skins) == false) goto L17;
        if (Internal.equals(this.all_skin_attained, r6.all_skin_attained) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.skins.hashCode()) * 37;
        Boolean r6 = this.all_skin_attained;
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
        r0.gid = this.gid;
        r0.skins = Internal.copyOf(this.skins);
        r0.all_skin_attained = this.all_skin_attained.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
