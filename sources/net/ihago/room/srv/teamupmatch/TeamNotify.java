package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TeamNotify extends AndroidMessage<TeamNotify, Builder> {
    public static final ProtoAdapter<TeamNotify> ADAPTER = null;
    public static final Parcelable.Creator<TeamNotify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.DismissNotify#ADAPTER", tag = 11)
    public final DismissNotify dismiss_notify;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.FinishNotify#ADAPTER", tag = 14)
    public final FinishNotify finish_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.JoinNotify#ADAPTER", tag = 12)
    public final JoinNotify join_notify;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.LeaveNotify#ADAPTER", tag = 13)
    public final LeaveNotify leave_notify;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.SummonNotify#ADAPTER", tag = 10)
    public final SummonNotify summon_notify;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.UpdateTeamNotify#ADAPTER", tag = 15)
    public final UpdateTeamNotify update_team_notify;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<TeamNotify, Builder> {
        public DismissNotify dismiss_notify;
        public FinishNotify finish_notify;
        public Header header;
        public JoinNotify join_notify;
        public LeaveNotify leave_notify;
        public SummonNotify summon_notify;
        public UpdateTeamNotify update_team_notify;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamNotify build() {
            return new TeamNotify(this.header, Integer.valueOf(this.uri), this.summon_notify, this.dismiss_notify, this.join_notify, this.leave_notify, this.finish_notify, this.update_team_notify, super.buildUnknownFields());
        }

        public Builder dismiss_notify(DismissNotify r1) {
            this.dismiss_notify = r1;
            return this;
        }

        public Builder finish_notify(FinishNotify r1) {
            this.finish_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder join_notify(JoinNotify r1) {
            this.join_notify = r1;
            return this;
        }

        public Builder leave_notify(LeaveNotify r1) {
            this.leave_notify = r1;
            return this;
        }

        public Builder summon_notify(SummonNotify r1) {
            this.summon_notify = r1;
            return this;
        }

        public Builder update_team_notify(UpdateTeamNotify r1) {
            this.update_team_notify = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TeamNotify> r0 = ProtoAdapter.newMessageAdapter(TeamNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public TeamNotify(Header r11, Integer r12, SummonNotify r13, DismissNotify r14, JoinNotify r15, LeaveNotify r16, FinishNotify r17, UpdateTeamNotify r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public TeamNotify(Header r2, Integer r3, SummonNotify r4, DismissNotify r5, JoinNotify r6, LeaveNotify r7, FinishNotify r8, UpdateTeamNotify r9, ByteString r10) {
        super(ADAPTER, r10);
        this.header = r2;
        this.uri = r3;
        this.summon_notify = r4;
        this.dismiss_notify = r5;
        this.join_notify = r6;
        this.leave_notify = r7;
        this.finish_notify = r8;
        this.update_team_notify = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamNotify) == true) goto L8;
        return false;
    L8:
        TeamNotify r6 = (TeamNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L27;
        if (Internal.equals(this.uri, r6.uri) == false) goto L27;
        if (Internal.equals(this.summon_notify, r6.summon_notify) == false) goto L27;
        if (Internal.equals(this.dismiss_notify, r6.dismiss_notify) == false) goto L27;
        if (Internal.equals(this.join_notify, r6.join_notify) == false) goto L27;
        if (Internal.equals(this.leave_notify, r6.leave_notify) == false) goto L27;
        if (Internal.equals(this.finish_notify, r6.finish_notify) == false) goto L27;
        if (Internal.equals(this.update_team_notify, r6.update_team_notify) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        SummonNotify r9 = this.summon_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        DismissNotify r12 = this.dismiss_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        JoinNotify r15 = this.join_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        LeaveNotify r18 = this.leave_notify;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        FinishNotify r21 = this.finish_notify;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        UpdateTeamNotify r24 = this.update_team_notify;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.summon_notify = this.summon_notify;
        r0.dismiss_notify = this.dismiss_notify;
        r0.join_notify = this.join_notify;
        r0.leave_notify = this.leave_notify;
        r0.finish_notify = this.finish_notify;
        r0.update_team_notify = this.update_team_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
