package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RankMember extends AndroidMessage<RankMember, Builder> {
    public static final ProtoAdapter<RankMember> ADAPTER = null;
    public static final Parcelable.Creator<RankMember> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CHANNEL_ID = "";
    public static final Boolean DEFAULT_LIVE = null;
    public static final String DEFAULT_NICK = "";
    public static final Integer DEFAULT_RANK = null;
    public static final Long DEFAULT_SCORE = null;
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_VID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String channel_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean live;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 8)
    public final List<Integer> medal_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long score;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.RankUserInfo#ADAPTER", tag = 10)
    public final RankUserInfo top_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long vid;

    public static final class Builder extends Message.Builder<RankMember, Builder> {
        public String avatar;
        public String channel_id;
        public boolean live;
        public List<Integer> medal_ids;
        public String nick;
        public int rank;
        public long score;
        public RankUserInfo top_info;
        public long uid;
        public long vid;

        public Builder() {
            this.medal_ids = Internal.newMutableList();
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
        public RankMember build() {
            return new RankMember(Long.valueOf(this.uid), Long.valueOf(this.vid), this.nick, this.avatar, Long.valueOf(this.score), Integer.valueOf(this.rank), Boolean.valueOf(this.live), this.medal_ids, this.channel_id, this.top_info, super.buildUnknownFields());
        }

        public Builder channel_id(String r1) {
            this.channel_id = r1;
            return this;
        }

        public Builder live(Boolean r1) {
            this.live = r1.booleanValue();
            return this;
        }

        public Builder medal_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.medal_ids = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder rank(Integer r1) {
            this.rank = r1.intValue();
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder top_info(RankUserInfo r1) {
            this.top_info = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder vid(Long r3) {
            this.vid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RankMember> r0 = ProtoAdapter.newMessageAdapter(RankMember.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_VID = 0L;
        DEFAULT_SCORE = 0L;
        DEFAULT_RANK = 0;
        DEFAULT_LIVE = Boolean.FALSE;
    }

    public RankMember(Long r13, Long r14, String r15, String r16, Long r17, Integer r18, Boolean r19, List<Integer> r20, String r21, RankUserInfo r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public RankMember(Long r2, Long r3, String r4, String r5, Long r6, Integer r7, Boolean r8, List<Integer> r9, String r10, RankUserInfo r11, ByteString r12) {
        super(ADAPTER, r12);
        this.uid = r2;
        this.vid = r3;
        this.nick = r4;
        this.avatar = r5;
        this.score = r6;
        this.rank = r7;
        this.live = r8;
        this.medal_ids = Internal.immutableCopyOf("medal_ids", r9);
        this.channel_id = r10;
        this.top_info = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RankMember) == true) goto L8;
        return false;
    L8:
        RankMember r6 = (RankMember) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L31;
        if (Internal.equals(this.vid, r6.vid) == false) goto L31;
        if (Internal.equals(this.nick, r6.nick) == false) goto L31;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L31;
        if (Internal.equals(this.score, r6.score) == false) goto L31;
        if (Internal.equals(this.rank, r6.rank) == false) goto L31;
        if (Internal.equals(this.live, r6.live) == false) goto L31;
        if (this.medal_ids.equals(r6.medal_ids) == false) goto L31;
        if (Internal.equals(this.channel_id, r6.channel_id) == false) goto L31;
        if (Internal.equals(this.top_info, r6.top_info) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.vid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.nick;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.avatar;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.score;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.rank;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.live;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.medal_ids.hashCode()) * 37;
        String r24 = this.channel_id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        RankUserInfo r27 = this.top_info;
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
        r0.uid = this.uid.longValue();
        r0.vid = this.vid.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.score = this.score.longValue();
        r0.rank = this.rank.intValue();
        r0.live = this.live.booleanValue();
        r0.medal_ids = Internal.copyOf(this.medal_ids);
        r0.channel_id = this.channel_id;
        r0.top_info = this.top_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
