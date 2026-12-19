package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class JoinTeamReq extends AndroidMessage<JoinTeamReq, Builder> {
    public static final ProtoAdapter<JoinTeamReq> ADAPTER = null;
    public static final Parcelable.Creator<JoinTeamReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_GAMEVERSION = null;
    public static final String DEFAULT_TEAMID = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long gameVersion;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String teamID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<JoinTeamReq, Builder> {
        public String cid;
        public long gameVersion;
        public String teamID;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public JoinTeamReq build() {
            return new JoinTeamReq(Long.valueOf(this.uid), this.teamID, this.cid, Long.valueOf(this.gameVersion), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder gameVersion(Long r3) {
            this.gameVersion = r3.longValue();
            return this;
        }

        public Builder teamID(String r1) {
            this.teamID = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<JoinTeamReq> r0 = ProtoAdapter.newMessageAdapter(JoinTeamReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_GAMEVERSION = 0L;
    }

    public JoinTeamReq(Long r7, String r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public JoinTeamReq(Long r2, String r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.teamID = r3;
        this.cid = r4;
        this.gameVersion = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof JoinTeamReq) == true) goto L8;
        return false;
    L8:
        JoinTeamReq r6 = (JoinTeamReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.teamID, r6.teamID) == false) goto L19;
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.gameVersion, r6.gameVersion) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.teamID;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.gameVersion;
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
        r0.uid = this.uid.longValue();
        r0.teamID = this.teamID;
        r0.cid = this.cid;
        r0.gameVersion = this.gameVersion.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
