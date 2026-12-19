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
public final class RecommendRoomInfo extends AndroidMessage<RecommendRoomInfo, Builder> {
    public static final ProtoAdapter<RecommendRoomInfo> ADAPTER = null;
    public static final Parcelable.Creator<RecommendRoomInfo> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Integer DEFAULT_FREE_SEATS = null;
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_OWNER = null;
    public static final String DEFAULT_OWNER_AVATAR = "";
    public static final Integer DEFAULT_OWNER_RANK = null;
    public static final String DEFAULT_ROOM_NAME = "";
    public static final Integer DEFAULT_SEX = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String cid;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameInfo#ADAPTER", tag = 9)
    public final GameInfo convent_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer free_seats;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String owner_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer owner_rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String room_name;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.RecommendRoomInfo$SeatInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<SeatInfo> seats;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer sex;

    public static final class Builder extends Message.Builder<RecommendRoomInfo, Builder> {
        public String cid;
        public GameInfo convent_info;
        public int free_seats;
        public String gid;
        public long owner;
        public String owner_avatar;
        public int owner_rank;
        public String room_name;
        public List<SeatInfo> seats;
        public int sex;

        public Builder() {
            this.seats = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RecommendRoomInfo build() {
            return new RecommendRoomInfo(Long.valueOf(this.owner), this.owner_avatar, Integer.valueOf(this.sex), Integer.valueOf(this.free_seats), this.room_name, this.seats, this.cid, this.gid, this.convent_info, Integer.valueOf(this.owner_rank), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder convent_info(GameInfo r1) {
            this.convent_info = r1;
            return this;
        }

        public Builder free_seats(Integer r1) {
            this.free_seats = r1.intValue();
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder owner_avatar(String r1) {
            this.owner_avatar = r1;
            return this;
        }

        public Builder owner_rank(Integer r1) {
            this.owner_rank = r1.intValue();
            return this;
        }

        public Builder room_name(String r1) {
            this.room_name = r1;
            return this;
        }

        public Builder seats(List<SeatInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.seats = r1;
            return this;
        }

        public Builder sex(Integer r1) {
            this.sex = r1.intValue();
            return this;
        }
    }

    public static final class SeatInfo extends AndroidMessage<SeatInfo, Builder> {
        public static final ProtoAdapter<SeatInfo> ADAPTER = null;
        public static final Parcelable.Creator<SeatInfo> CREATOR = null;
        public static final String DEFAULT_AVATAR = "";
        public static final Integer DEFAULT_RANK = null;
        public static final Integer DEFAULT_SEX = null;
        public static final Long DEFAULT_UID = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String avatar;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
        public final Integer rank;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
        public final Integer sex;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
        public final Long uid;

        public static final class Builder extends Message.Builder<SeatInfo, Builder> {
            public String avatar;
            public int rank;
            public int sex;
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
            public SeatInfo build() {
                return new SeatInfo(Long.valueOf(this.uid), this.avatar, Integer.valueOf(this.sex), Integer.valueOf(this.rank), super.buildUnknownFields());
            }

            public Builder rank(Integer r1) {
                this.rank = r1.intValue();
                return this;
            }

            public Builder sex(Integer r1) {
                this.sex = r1.intValue();
                return this;
            }

            public Builder uid(Long r3) {
                this.uid = r3.longValue();
                return this;
            }
        }

        static {
            ProtoAdapter<SeatInfo> r0 = ProtoAdapter.newMessageAdapter(SeatInfo.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_UID = 0L;
            DEFAULT_SEX = 0;
            DEFAULT_RANK = 0;
        }

        public SeatInfo(Long r7, String r8, Integer r9, Integer r10) {
            this(r7, r8, r9, r10, ByteString.EMPTY);
        }

        public SeatInfo(Long r2, String r3, Integer r4, Integer r5, ByteString r6) {
            super(ADAPTER, r6);
            this.uid = r2;
            this.avatar = r3;
            this.sex = r4;
            this.rank = r5;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof SeatInfo) == true) goto L8;
            return false;
        L8:
            SeatInfo r6 = (SeatInfo) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L19:
            return false;
        L11:
            if (Internal.equals(this.uid, r6.uid) == false) goto L19;
            if (Internal.equals(this.avatar, r6.avatar) == false) goto L19;
            if (Internal.equals(this.sex, r6.sex) == false) goto L19;
            if (Internal.equals(this.rank, r6.rank) == false) goto L19;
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
            String r6 = this.avatar;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Integer r9 = this.sex;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            Integer r12 = this.rank;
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
            r0.avatar = this.avatar;
            r0.sex = this.sex.intValue();
            r0.rank = this.rank.intValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<RecommendRoomInfo> r0 = ProtoAdapter.newMessageAdapter(RecommendRoomInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OWNER = 0L;
        DEFAULT_SEX = 0;
        DEFAULT_FREE_SEATS = 0;
        DEFAULT_OWNER_RANK = 0;
    }

    public RecommendRoomInfo(Long r13, String r14, Integer r15, Integer r16, String r17, List<SeatInfo> r18, String r19, String r20, GameInfo r21, Integer r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public RecommendRoomInfo(Long r2, String r3, Integer r4, Integer r5, String r6, List<SeatInfo> r7, String r8, String r9, GameInfo r10, Integer r11, ByteString r12) {
        super(ADAPTER, r12);
        this.owner = r2;
        this.owner_avatar = r3;
        this.sex = r4;
        this.free_seats = r5;
        this.room_name = r6;
        this.seats = Internal.immutableCopyOf("seats", r7);
        this.cid = r8;
        this.gid = r9;
        this.convent_info = r10;
        this.owner_rank = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecommendRoomInfo) == true) goto L8;
        return false;
    L8:
        RecommendRoomInfo r6 = (RecommendRoomInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.owner, r6.owner) == false) goto L31;
        if (Internal.equals(this.owner_avatar, r6.owner_avatar) == false) goto L31;
        if (Internal.equals(this.sex, r6.sex) == false) goto L31;
        if (Internal.equals(this.free_seats, r6.free_seats) == false) goto L31;
        if (Internal.equals(this.room_name, r6.room_name) == false) goto L31;
        if (this.seats.equals(r6.seats) == false) goto L31;
        if (Internal.equals(this.cid, r6.cid) == false) goto L31;
        if (Internal.equals(this.gid, r6.gid) == false) goto L31;
        if (Internal.equals(this.convent_info, r6.convent_info) == false) goto L31;
        if (Internal.equals(this.owner_rank, r6.owner_rank) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.owner;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.owner_avatar;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.sex;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.free_seats;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.room_name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.seats.hashCode()) * 37;
        String r18 = this.cid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.gid;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        GameInfo r24 = this.convent_info;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.owner_rank;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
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
        r0.owner = this.owner.longValue();
        r0.owner_avatar = this.owner_avatar;
        r0.sex = this.sex.intValue();
        r0.free_seats = this.free_seats.intValue();
        r0.room_name = this.room_name;
        r0.seats = Internal.copyOf(this.seats);
        r0.cid = this.cid;
        r0.gid = this.gid;
        r0.convent_info = this.convent_info;
        r0.owner_rank = this.owner_rank.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
