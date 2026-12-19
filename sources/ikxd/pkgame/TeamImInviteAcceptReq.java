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
public final class TeamImInviteAcceptReq extends AndroidMessage<TeamImInviteAcceptReq, Builder> {
    public static final ProtoAdapter<TeamImInviteAcceptReq> ADAPTER = null;
    public static final Parcelable.Creator<TeamImInviteAcceptReq> CREATOR = null;
    public static final Boolean DEFAULT_ACCEPT = null;
    public static final Long DEFAULT_GAME_VER = null;
    public static final Long DEFAULT_INVITE_UID = null;
    public static final String DEFAULT_TEAM_ID = "";
    public static final Integer DEFAULT_TEAM_TEMPLATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean accept;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long game_ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long invite_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 6)
    public final List<Integer> supported_tpls;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String team_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer team_template;

    public static final class Builder extends Message.Builder<TeamImInviteAcceptReq, Builder> {
        public boolean accept;
        public long game_ver;
        public long invite_uid;
        public List<Integer> supported_tpls;
        public String team_id;
        public int team_template;

        public Builder() {
            this.supported_tpls = Internal.newMutableList();
        }

        public Builder accept(Boolean r1) {
            this.accept = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamImInviteAcceptReq build() {
            return new TeamImInviteAcceptReq(this.team_id, Boolean.valueOf(this.accept), Long.valueOf(this.invite_uid), Long.valueOf(this.game_ver), Integer.valueOf(this.team_template), this.supported_tpls, super.buildUnknownFields());
        }

        public Builder game_ver(Long r3) {
            this.game_ver = r3.longValue();
            return this;
        }

        public Builder invite_uid(Long r3) {
            this.invite_uid = r3.longValue();
            return this;
        }

        public Builder supported_tpls(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.supported_tpls = r1;
            return this;
        }

        public Builder team_id(String r1) {
            this.team_id = r1;
            return this;
        }

        public Builder team_template(Integer r1) {
            this.team_template = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TeamImInviteAcceptReq> r0 = ProtoAdapter.newMessageAdapter(TeamImInviteAcceptReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACCEPT = Boolean.FALSE;
        DEFAULT_INVITE_UID = 0L;
        DEFAULT_GAME_VER = 0L;
        DEFAULT_TEAM_TEMPLATE = 0;
    }

    public TeamImInviteAcceptReq(String r9, Boolean r10, Long r11, Long r12, Integer r13, List<Integer> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public TeamImInviteAcceptReq(String r2, Boolean r3, Long r4, Long r5, Integer r6, List<Integer> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.team_id = r2;
        this.accept = r3;
        this.invite_uid = r4;
        this.game_ver = r5;
        this.team_template = r6;
        this.supported_tpls = Internal.immutableCopyOf("supported_tpls", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamImInviteAcceptReq) == true) goto L8;
        return false;
    L8:
        TeamImInviteAcceptReq r6 = (TeamImInviteAcceptReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.team_id, r6.team_id) == false) goto L23;
        if (Internal.equals(this.accept, r6.accept) == false) goto L23;
        if (Internal.equals(this.invite_uid, r6.invite_uid) == false) goto L23;
        if (Internal.equals(this.game_ver, r6.game_ver) == false) goto L23;
        if (Internal.equals(this.team_template, r6.team_template) == false) goto L23;
        if (this.supported_tpls.equals(r6.supported_tpls) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.team_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.accept;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.invite_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.game_ver;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.team_template;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.supported_tpls.hashCode();
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.team_id = this.team_id;
        r0.accept = this.accept.booleanValue();
        r0.invite_uid = this.invite_uid.longValue();
        r0.game_ver = this.game_ver.longValue();
        r0.team_template = this.team_template.intValue();
        r0.supported_tpls = Internal.copyOf(this.supported_tpls);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
