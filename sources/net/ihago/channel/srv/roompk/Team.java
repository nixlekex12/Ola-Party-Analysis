package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import biz.CInfo;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class Team extends AndroidMessage<Team, Builder> {
    public static final ProtoAdapter<Team> ADAPTER = null;
    public static final Parcelable.Creator<Team> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_LABEL_ICON = "";
    public static final String DEFAULT_LABEL_JUMP = "";
    public static final Long DEFAULT_MEMBERS = null;
    public static final Long DEFAULT_SCORE = null;
    public static final Integer DEFAULT_THEME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 4)
    public final CInfo cinfo;

    @WireField(adapter = "net.ihago.channel.srv.roompk.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 51)
    public final List<RankItem> contri_ranks;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 52)
    public final List<biz.UserInfo> joins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String label_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = TJ.FLAG_FORCESSE2)
    public final String label_jump;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long members;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 3)
    public final biz.UserInfo owner;

    @WireField(adapter = "net.ihago.channel.srv.roompk.PropAction#ADAPTER", tag = 30)
    public final PropAction prop_action;

    @WireField(adapter = "net.ihago.channel.srv.roompk.PropAction#ADAPTER", label = WireField.Label.REPEATED, tag = 33)
    public final List<PropAction> prop_action_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer theme;

    @WireField(adapter = "net.ihago.channel.srv.roompk.Seat#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Seat> users;

    public static final class Builder extends Message.Builder<Team, Builder> {
        public String cid;
        public CInfo cinfo;
        public List<RankItem> contri_ranks;
        public List<biz.UserInfo> joins;
        public String label_icon;
        public String label_jump;
        public long members;
        public biz.UserInfo owner;
        public PropAction prop_action;
        public List<PropAction> prop_action_v2;
        public long score;
        public int theme;
        public List<Seat> users;

        public Builder() {
            this.users = Internal.newMutableList();
            this.prop_action_v2 = Internal.newMutableList();
            this.contri_ranks = Internal.newMutableList();
            this.joins = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Team build() {
            return new Team(this.cid, this.users, this.owner, this.cinfo, Integer.valueOf(this.theme), Long.valueOf(this.score), Long.valueOf(this.members), this.prop_action, this.label_icon, this.label_jump, this.prop_action_v2, this.contri_ranks, this.joins, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder contri_ranks(List<RankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.contri_ranks = r1;
            return this;
        }

        public Builder joins(List<biz.UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.joins = r1;
            return this;
        }

        public Builder label_icon(String r1) {
            this.label_icon = r1;
            return this;
        }

        public Builder label_jump(String r1) {
            this.label_jump = r1;
            return this;
        }

        public Builder members(Long r3) {
            this.members = r3.longValue();
            return this;
        }

        public Builder owner(biz.UserInfo r1) {
            this.owner = r1;
            return this;
        }

        public Builder prop_action(PropAction r1) {
            this.prop_action = r1;
            return this;
        }

        public Builder prop_action_v2(List<PropAction> r1) {
            Internal.checkElementsNotNull(r1);
            this.prop_action_v2 = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder theme(Integer r1) {
            this.theme = r1.intValue();
            return this;
        }

        public Builder users(List<Seat> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Team> r0 = ProtoAdapter.newMessageAdapter(Team.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME = 0;
        DEFAULT_SCORE = 0L;
        DEFAULT_MEMBERS = 0L;
    }

    public Team(String r16, List<Seat> r17, biz.UserInfo r18, CInfo r19, Integer r20, Long r21, Long r22, PropAction r23, String r24, String r25, List<PropAction> r26, List<RankItem> r27, List<biz.UserInfo> r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public Team(String r2, List<Seat> r3, biz.UserInfo r4, CInfo r5, Integer r6, Long r7, Long r8, PropAction r9, String r10, String r11, List<PropAction> r12, List<RankItem> r13, List<biz.UserInfo> r14, ByteString r15) {
        super(ADAPTER, r15);
        this.cid = r2;
        this.users = Internal.immutableCopyOf("users", r3);
        this.owner = r4;
        this.cinfo = r5;
        this.theme = r6;
        this.score = r7;
        this.members = r8;
        this.prop_action = r9;
        this.label_icon = r10;
        this.label_jump = r11;
        this.prop_action_v2 = Internal.immutableCopyOf("prop_action_v2", r12);
        this.contri_ranks = Internal.immutableCopyOf("contri_ranks", r13);
        this.joins = Internal.immutableCopyOf("joins", r14);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Team) == true) goto L8;
        return false;
    L8:
        Team r6 = (Team) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L37;
        if (this.users.equals(r6.users) == false) goto L37;
        if (Internal.equals(this.owner, r6.owner) == false) goto L37;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L37;
        if (Internal.equals(this.theme, r6.theme) == false) goto L37;
        if (Internal.equals(this.score, r6.score) == false) goto L37;
        if (Internal.equals(this.members, r6.members) == false) goto L37;
        if (Internal.equals(this.prop_action, r6.prop_action) == false) goto L37;
        if (Internal.equals(this.label_icon, r6.label_icon) == false) goto L37;
        if (Internal.equals(this.label_jump, r6.label_jump) == false) goto L37;
        if (this.prop_action_v2.equals(r6.prop_action_v2) == false) goto L37;
        if (this.contri_ranks.equals(r6.contri_ranks) == false) goto L37;
        if (this.joins.equals(r6.joins) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.users.hashCode()) * 37;
        biz.UserInfo r6 = this.owner;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CInfo r9 = this.cinfo;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.theme;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.score;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.members;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        PropAction r21 = this.prop_action;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.label_icon;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.label_jump;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = ((((((r26 + r3) * 37) + this.prop_action_v2.hashCode()) * 37) + this.contri_ranks.hashCode()) * 37) + this.joins.hashCode();
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.users = Internal.copyOf(this.users);
        r0.owner = this.owner;
        r0.cinfo = this.cinfo;
        r0.theme = this.theme.intValue();
        r0.score = this.score.longValue();
        r0.members = this.members.longValue();
        r0.prop_action = this.prop_action;
        r0.label_icon = this.label_icon;
        r0.label_jump = this.label_jump;
        r0.prop_action_v2 = Internal.copyOf(this.prop_action_v2);
        r0.contri_ranks = Internal.copyOf(this.contri_ranks);
        r0.joins = Internal.copyOf(this.joins);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
