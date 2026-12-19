package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Team extends AndroidMessage<Team, Builder> {
    public static final ProtoAdapter<Team> ADAPTER = null;
    public static final Parcelable.Creator<Team> CREATOR = null;
    public static final String DEFAULT_FROM_CID = "";
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_ID = "";
    public static final Long DEFAULT_LEADER = null;
    public static final Integer DEFAULT_SEAT_NUM = null;
    public static final Long DEFAULT_START = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameInfo#ADAPTER", tag = 7)
    public final GameInfo convene_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String from_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long leader;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer seat_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> seat_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String title;

    public static final class Builder extends Message.Builder<Team, Builder> {
        public GameInfo convene_info;
        public String from_cid;
        public String gid;
        public String id;
        public long leader;
        public int seat_num;
        public List<Long> seat_users;
        public long start;
        public String title;

        public Builder() {
            this.seat_users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Team build() {
            return new Team(this.id, Long.valueOf(this.leader), this.seat_users, Long.valueOf(this.start), this.gid, this.convene_info, Integer.valueOf(this.seat_num), this.from_cid, this.title, super.buildUnknownFields());
        }

        public Builder convene_info(GameInfo r1) {
            this.convene_info = r1;
            return this;
        }

        public Builder from_cid(String r1) {
            this.from_cid = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder leader(Long r3) {
            this.leader = r3.longValue();
            return this;
        }

        public Builder seat_num(Integer r1) {
            this.seat_num = r1.intValue();
            return this;
        }

        public Builder seat_users(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.seat_users = r1;
            return this;
        }

        public Builder start(Long r3) {
            this.start = r3.longValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Team> r0 = ProtoAdapter.newMessageAdapter(Team.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEADER = 0L;
        DEFAULT_START = 0L;
        DEFAULT_SEAT_NUM = 0;
    }

    public Team(String r12, Long r13, List<Long> r14, Long r15, String r16, GameInfo r17, Integer r18, String r19, String r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public Team(String r2, Long r3, List<Long> r4, Long r5, String r6, GameInfo r7, Integer r8, String r9, String r10, ByteString r11) {
        super(ADAPTER, r11);
        this.id = r2;
        this.leader = r3;
        this.seat_users = Internal.immutableCopyOf("seat_users", r4);
        this.start = r5;
        this.gid = r6;
        this.convene_info = r7;
        this.seat_num = r8;
        this.from_cid = r9;
        this.title = r10;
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
    L29:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L29;
        if (Internal.equals(this.leader, r6.leader) == false) goto L29;
        if (this.seat_users.equals(r6.seat_users) == false) goto L29;
        if (Internal.equals(this.start, r6.start) == false) goto L29;
        if (Internal.equals(this.gid, r6.gid) == false) goto L29;
        if (Internal.equals(this.convene_info, r6.convene_info) == false) goto L29;
        if (Internal.equals(this.seat_num, r6.seat_num) == false) goto L29;
        if (Internal.equals(this.from_cid, r6.from_cid) == false) goto L29;
        if (Internal.equals(this.title, r6.title) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.leader;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.seat_users.hashCode()) * 37;
        Long r9 = this.start;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.gid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GameInfo r15 = this.convene_info;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.seat_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.from_cid;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.title;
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
        r0.id = this.id;
        r0.leader = this.leader.longValue();
        r0.seat_users = Internal.copyOf(this.seat_users);
        r0.start = this.start.longValue();
        r0.gid = this.gid;
        r0.convene_info = this.convene_info;
        r0.seat_num = this.seat_num.intValue();
        r0.from_cid = this.from_cid;
        r0.title = this.title;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
