package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameInfo extends AndroidMessage<GameInfo, Builder> {
    public static final ProtoAdapter<GameInfo> ADAPTER = null;
    public static final Parcelable.Creator<GameInfo> CREATOR = null;
    public static final String DEFAULT_GAMEID = "";
    public static final Integer DEFAULT_GAMEMODE = null;
    public static final String DEFAULT_GAMENAME = "";
    public static final String DEFAULT_ICON = "";
    public static final Boolean DEFAULT_ISRANDOM = null;
    public static final Boolean DEFAULT_MAINTAINED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gameID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer gameMode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gameName;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean isRandom;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean maintained;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.TemplateInfo#ADAPTER", tag = 7)
    public final TemplateInfo templateInfo;

    public static final class Builder extends Message.Builder<GameInfo, Builder> {
        public String gameID;
        public int gameMode;
        public String gameName;
        public String icon;
        public boolean isRandom;
        public boolean maintained;
        public TemplateInfo templateInfo;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameInfo build() {
            return new GameInfo(this.gameID, this.gameName, this.icon, Boolean.valueOf(this.maintained), Boolean.valueOf(this.isRandom), Integer.valueOf(this.gameMode), this.templateInfo, super.buildUnknownFields());
        }

        public Builder gameID(String r1) {
            this.gameID = r1;
            return this;
        }

        public Builder gameMode(Integer r1) {
            this.gameMode = r1.intValue();
            return this;
        }

        public Builder gameName(String r1) {
            this.gameName = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder isRandom(Boolean r1) {
            this.isRandom = r1.booleanValue();
            return this;
        }

        public Builder maintained(Boolean r1) {
            this.maintained = r1.booleanValue();
            return this;
        }

        public Builder templateInfo(TemplateInfo r1) {
            this.templateInfo = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameInfo> r0 = ProtoAdapter.newMessageAdapter(GameInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_MAINTAINED = r1;
        DEFAULT_ISRANDOM = r1;
        DEFAULT_GAMEMODE = 0;
    }

    public GameInfo(String r10, String r11, String r12, Boolean r13, Boolean r14, Integer r15, TemplateInfo r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GameInfo(String r2, String r3, String r4, Boolean r5, Boolean r6, Integer r7, TemplateInfo r8, ByteString r9) {
        super(ADAPTER, r9);
        this.gameID = r2;
        this.gameName = r3;
        this.icon = r4;
        this.maintained = r5;
        this.isRandom = r6;
        this.gameMode = r7;
        this.templateInfo = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameInfo) == true) goto L8;
        return false;
    L8:
        GameInfo r6 = (GameInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.gameID, r6.gameID) == false) goto L25;
        if (Internal.equals(this.gameName, r6.gameName) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        if (Internal.equals(this.maintained, r6.maintained) == false) goto L25;
        if (Internal.equals(this.isRandom, r6.isRandom) == false) goto L25;
        if (Internal.equals(this.gameMode, r6.gameMode) == false) goto L25;
        if (Internal.equals(this.templateInfo, r6.templateInfo) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gameID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.gameName;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.maintained;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.isRandom;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.gameMode;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        TemplateInfo r21 = this.templateInfo;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gameID = this.gameID;
        r0.gameName = this.gameName;
        r0.icon = this.icon;
        r0.maintained = this.maintained.booleanValue();
        r0.isRandom = this.isRandom.booleanValue();
        r0.gameMode = this.gameMode.intValue();
        r0.templateInfo = this.templateInfo;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
