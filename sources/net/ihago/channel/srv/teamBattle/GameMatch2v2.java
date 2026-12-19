package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameMatch2v2 extends AndroidMessage<GameMatch2v2, Builder> {
    public static final ProtoAdapter<GameMatch2v2> ADAPTER = null;
    public static final Parcelable.Creator<GameMatch2v2> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_MATCHTIPS = "";
    public static final String DEFAULT_TEAM_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.TeammateInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<TeammateInfo> blue;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String matchTips;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.TeammateInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<TeammateInfo> red;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.PPkGameGameResource#ADAPTER", tag = 5)
    public final PPkGameGameResource resource;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String team_id;

    public static final class Builder extends Message.Builder<GameMatch2v2, Builder> {
        public List<TeammateInfo> blue;
        public String game_id;
        public String matchTips;
        public List<TeammateInfo> red;
        public PPkGameGameResource resource;
        public String team_id;

        public Builder() {
            this.red = Internal.newMutableList();
            this.blue = Internal.newMutableList();
        }

        public Builder blue(List<TeammateInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.blue = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameMatch2v2 build() {
            return new GameMatch2v2(this.game_id, this.matchTips, this.red, this.blue, this.resource, this.team_id, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder matchTips(String r1) {
            this.matchTips = r1;
            return this;
        }

        public Builder red(List<TeammateInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.red = r1;
            return this;
        }

        public Builder resource(PPkGameGameResource r1) {
            this.resource = r1;
            return this;
        }

        public Builder team_id(String r1) {
            this.team_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameMatch2v2> r0 = ProtoAdapter.newMessageAdapter(GameMatch2v2.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GameMatch2v2(String r9, String r10, List<TeammateInfo> r11, List<TeammateInfo> r12, PPkGameGameResource r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GameMatch2v2(String r2, String r3, List<TeammateInfo> r4, List<TeammateInfo> r5, PPkGameGameResource r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.game_id = r2;
        this.matchTips = r3;
        this.red = Internal.immutableCopyOf("red", r4);
        this.blue = Internal.immutableCopyOf("blue", r5);
        this.resource = r6;
        this.team_id = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameMatch2v2) == true) goto L8;
        return false;
    L8:
        GameMatch2v2 r6 = (GameMatch2v2) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L23;
        if (Internal.equals(this.matchTips, r6.matchTips) == false) goto L23;
        if (this.red.equals(r6.red) == false) goto L23;
        if (this.blue.equals(r6.blue) == false) goto L23;
        if (Internal.equals(this.resource, r6.resource) == false) goto L23;
        if (Internal.equals(this.team_id, r6.team_id) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.game_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.matchTips;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.red.hashCode()) * 37) + this.blue.hashCode()) * 37;
        PPkGameGameResource r9 = this.resource;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.team_id;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.game_id = this.game_id;
        r0.matchTips = this.matchTips;
        r0.red = Internal.copyOf(this.red);
        r0.blue = Internal.copyOf(this.blue);
        r0.resource = this.resource;
        r0.team_id = this.team_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
