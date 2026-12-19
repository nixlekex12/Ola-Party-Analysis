package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CreateTeamReq extends AndroidMessage<CreateTeamReq, Builder> {
    public static final ProtoAdapter<CreateTeamReq> ADAPTER = null;
    public static final Parcelable.Creator<CreateTeamReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_GAMEID = "";
    public static final String DEFAULT_GAMENAME = "";
    public static final Long DEFAULT_GAMEVERSION = null;
    public static final String DEFAULT_ICON = "";
    public static final Integer DEFAULT_TEMPLATE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gameID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String gameName;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long gameVersion;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer template;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<CreateTeamReq, Builder> {
        public String cid;
        public String gameID;
        public String gameName;
        public long gameVersion;
        public String icon;
        public int template;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateTeamReq build() {
            return new CreateTeamReq(Long.valueOf(this.uid), this.gameID, this.gameName, this.icon, this.cid, Integer.valueOf(this.template), Long.valueOf(this.gameVersion), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder gameID(String r1) {
            this.gameID = r1;
            return this;
        }

        public Builder gameName(String r1) {
            this.gameName = r1;
            return this;
        }

        public Builder gameVersion(Long r3) {
            this.gameVersion = r3.longValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder template(Integer r1) {
            this.template = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CreateTeamReq> r0 = ProtoAdapter.newMessageAdapter(CreateTeamReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TEMPLATE = 0;
        DEFAULT_GAMEVERSION = 0L;
    }

    public CreateTeamReq(Long r10, String r11, String r12, String r13, String r14, Integer r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public CreateTeamReq(Long r2, String r3, String r4, String r5, String r6, Integer r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.uid = r2;
        this.gameID = r3;
        this.gameName = r4;
        this.icon = r5;
        this.cid = r6;
        this.template = r7;
        this.gameVersion = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateTeamReq) == true) goto L8;
        return false;
    L8:
        CreateTeamReq r6 = (CreateTeamReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.gameID, r6.gameID) == false) goto L25;
        if (Internal.equals(this.gameName, r6.gameName) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        if (Internal.equals(this.cid, r6.cid) == false) goto L25;
        if (Internal.equals(this.template, r6.template) == false) goto L25;
        if (Internal.equals(this.gameVersion, r6.gameVersion) == false) goto L25;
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
        String r6 = this.gameID;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.gameName;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.cid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.template;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.gameVersion;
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
        r0.gameID = this.gameID;
        r0.gameName = this.gameName;
        r0.icon = this.icon;
        r0.cid = this.cid;
        r0.template = this.template.intValue();
        r0.gameVersion = this.gameVersion.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
