package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameSinglePlayerGameReq extends AndroidMessage<PPkGameSinglePlayerGameReq, Builder> {
    public static final ProtoAdapter<PPkGameSinglePlayerGameReq> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameSinglePlayerGameReq> CREATOR = null;
    public static final String DEFAULT_AVATAR_URL = "";
    public static final Boolean DEFAULT_CREATE_NX = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_NICK = "";
    public static final String DEFAULT_ROOM_ID = "";
    public static final Long DEFAULT_SEX = null;
    public static final String DEFAULT_SOURCE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean create_nx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String source;

    public static final class Builder extends Message.Builder<PPkGameSinglePlayerGameReq, Builder> {
        public String avatar_url;
        public boolean create_nx;
        public String game_id;
        public String nick;
        public String room_id;
        public long sex;
        public String source;

        public Builder() {
        }

        public Builder avatar_url(String r1) {
            this.avatar_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPkGameSinglePlayerGameReq build() {
            return new PPkGameSinglePlayerGameReq(this.nick, this.avatar_url, Long.valueOf(this.sex), this.game_id, this.room_id, this.source, Boolean.valueOf(this.create_nx), super.buildUnknownFields());
        }

        public Builder create_nx(Boolean r1) {
            this.create_nx = r1.booleanValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameSinglePlayerGameReq> r0 = ProtoAdapter.newMessageAdapter(PPkGameSinglePlayerGameReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEX = 0L;
        DEFAULT_CREATE_NX = Boolean.FALSE;
    }

    public PPkGameSinglePlayerGameReq(String r10, String r11, Long r12, String r13, String r14, String r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public PPkGameSinglePlayerGameReq(String r2, String r3, Long r4, String r5, String r6, String r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.nick = r2;
        this.avatar_url = r3;
        this.sex = r4;
        this.game_id = r5;
        this.room_id = r6;
        this.source = r7;
        this.create_nx = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameSinglePlayerGameReq) == true) goto L8;
        return false;
    L8:
        PPkGameSinglePlayerGameReq r6 = (PPkGameSinglePlayerGameReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.nick, r6.nick) == false) goto L25;
        if (Internal.equals(this.avatar_url, r6.avatar_url) == false) goto L25;
        if (Internal.equals(this.sex, r6.sex) == false) goto L25;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L25;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L25;
        if (Internal.equals(this.source, r6.source) == false) goto L25;
        if (Internal.equals(this.create_nx, r6.create_nx) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.nick;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.avatar_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.sex;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.game_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.room_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.source;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.create_nx;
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
        r0.nick = this.nick;
        r0.avatar_url = this.avatar_url;
        r0.sex = this.sex.longValue();
        r0.game_id = this.game_id;
        r0.room_id = this.room_id;
        r0.source = this.source;
        r0.create_nx = this.create_nx.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
