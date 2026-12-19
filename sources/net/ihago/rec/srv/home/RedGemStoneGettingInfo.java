package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RedGemStoneGettingInfo extends AndroidMessage<RedGemStoneGettingInfo, Builder> {
    public static final ProtoAdapter<RedGemStoneGettingInfo> ADAPTER = null;
    public static final Parcelable.Creator<RedGemStoneGettingInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_GAMEID = "";
    public static final String DEFAULT_GAMENAME = "";
    public static final Long DEFAULT_GETTINGAMOUNT = null;
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_TIME = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String gameId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String gameName;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long gettingAmount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<RedGemStoneGettingInfo, Builder> {
        public String avatar;
        public String gameId;
        public String gameName;
        public long gettingAmount;
        public String nick;
        public long time;
        public long uid;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RedGemStoneGettingInfo build() {
            return new RedGemStoneGettingInfo(Long.valueOf(this.uid), this.nick, this.avatar, Long.valueOf(this.gettingAmount), this.gameId, Long.valueOf(this.time), this.gameName, super.buildUnknownFields());
        }

        public Builder gameId(String r1) {
            this.gameId = r1;
            return this;
        }

        public Builder gameName(String r1) {
            this.gameName = r1;
            return this;
        }

        public Builder gettingAmount(Long r3) {
            this.gettingAmount = r3.longValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder time(Long r3) {
            this.time = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RedGemStoneGettingInfo> r0 = ProtoAdapter.newMessageAdapter(RedGemStoneGettingInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_GETTINGAMOUNT = 0L;
        DEFAULT_TIME = 0L;
    }

    public RedGemStoneGettingInfo(Long r10, String r11, String r12, Long r13, String r14, Long r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public RedGemStoneGettingInfo(Long r2, String r3, String r4, Long r5, String r6, Long r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.uid = r2;
        this.nick = r3;
        this.avatar = r4;
        this.gettingAmount = r5;
        this.gameId = r6;
        this.time = r7;
        this.gameName = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RedGemStoneGettingInfo) == true) goto L8;
        return false;
    L8:
        RedGemStoneGettingInfo r6 = (RedGemStoneGettingInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.nick, r6.nick) == false) goto L25;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L25;
        if (Internal.equals(this.gettingAmount, r6.gettingAmount) == false) goto L25;
        if (Internal.equals(this.gameId, r6.gameId) == false) goto L25;
        if (Internal.equals(this.time, r6.time) == false) goto L25;
        if (Internal.equals(this.gameName, r6.gameName) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.gettingAmount;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.gameId;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.gameName;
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
        r0.uid = this.uid.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.gettingAmount = this.gettingAmount.longValue();
        r0.gameId = this.gameId;
        r0.time = this.time.longValue();
        r0.gameName = this.gameName;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
