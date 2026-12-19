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
public final class User2V2MatchNotify extends AndroidMessage<User2V2MatchNotify, Builder> {
    public static final ProtoAdapter<User2V2MatchNotify> ADAPTER = null;
    public static final Parcelable.Creator<User2V2MatchNotify> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_MATCHTIPS = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.pkgame.TeammateInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<TeammateInfo> blue;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String matchTips;

    @WireField(adapter = "ikxd.pkgame.TeammateInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<TeammateInfo> red;

    @WireField(adapter = "ikxd.pkgame.PPkGameGameResource#ADAPTER", tag = 5)
    public final PPkGameGameResource resource;

    public static final class Builder extends Message.Builder<User2V2MatchNotify, Builder> {
        public List<TeammateInfo> blue;
        public String game_id;
        public String matchTips;
        public List<TeammateInfo> red;
        public PPkGameGameResource resource;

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
        public User2V2MatchNotify build() {
            return new User2V2MatchNotify(this.game_id, this.matchTips, this.red, this.blue, this.resource, super.buildUnknownFields());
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
    }

    static {
        ProtoAdapter<User2V2MatchNotify> r0 = ProtoAdapter.newMessageAdapter(User2V2MatchNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public User2V2MatchNotify(String r8, String r9, List<TeammateInfo> r10, List<TeammateInfo> r11, PPkGameGameResource r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public User2V2MatchNotify(String r2, String r3, List<TeammateInfo> r4, List<TeammateInfo> r5, PPkGameGameResource r6, ByteString r7) {
        super(ADAPTER, r7);
        this.game_id = r2;
        this.matchTips = r3;
        this.red = Internal.immutableCopyOf("red", r4);
        this.blue = Internal.immutableCopyOf("blue", r5);
        this.resource = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof User2V2MatchNotify) == true) goto L8;
        return false;
    L8:
        User2V2MatchNotify r6 = (User2V2MatchNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L21;
        if (Internal.equals(this.matchTips, r6.matchTips) == false) goto L21;
        if (this.red.equals(r6.red) == false) goto L21;
        if (this.blue.equals(r6.blue) == false) goto L21;
        if (Internal.equals(this.resource, r6.resource) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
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
        r0.game_id = this.game_id;
        r0.matchTips = this.matchTips;
        r0.red = Internal.copyOf(this.red);
        r0.blue = Internal.copyOf(this.blue);
        r0.resource = this.resource;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
