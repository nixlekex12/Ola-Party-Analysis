package net.ihago.recommend.api.discovery;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RankUser extends AndroidMessage<RankUser, Builder> {
    public static final ProtoAdapter<RankUser> ADAPTER = null;
    public static final Parcelable.Creator<RankUser> CREATOR = null;
    public static final String DEFAULT_CURRENT_CID = "";
    public static final String DEFAULT_HIGH_ICON = "";
    public static final Long DEFAULT_INC_EXP = null;
    public static final String DEFAULT_MEDAL_ICON = "";
    public static final Boolean DEFAULT_ON_TOP_RANK = null;
    public static final Integer DEFAULT_RANK = null;
    public static final Long DEFAULT_TOTAL_USERS = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String current_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String high_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long inc_exp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String medal_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean on_top_rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long total_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 4)
    public final UserInfo user_info;

    public static final class Builder extends Message.Builder<RankUser, Builder> {
        public String current_cid;
        public String high_icon;
        public long inc_exp;
        public String medal_icon;
        public boolean on_top_rank;
        public int rank;
        public long total_users;
        public long uid;
        public UserInfo user_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RankUser build() {
            return new RankUser(Long.valueOf(this.uid), Integer.valueOf(this.rank), Long.valueOf(this.inc_exp), this.user_info, this.medal_icon, this.current_cid, Long.valueOf(this.total_users), this.high_icon, Boolean.valueOf(this.on_top_rank), super.buildUnknownFields());
        }

        public Builder current_cid(String r1) {
            this.current_cid = r1;
            return this;
        }

        public Builder high_icon(String r1) {
            this.high_icon = r1;
            return this;
        }

        public Builder inc_exp(Long r3) {
            this.inc_exp = r3.longValue();
            return this;
        }

        public Builder medal_icon(String r1) {
            this.medal_icon = r1;
            return this;
        }

        public Builder on_top_rank(Boolean r1) {
            this.on_top_rank = r1.booleanValue();
            return this;
        }

        public Builder rank(Integer r1) {
            this.rank = r1.intValue();
            return this;
        }

        public Builder total_users(Long r3) {
            this.total_users = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder user_info(UserInfo r1) {
            this.user_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RankUser> r0 = ProtoAdapter.newMessageAdapter(RankUser.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_RANK = 0;
        DEFAULT_INC_EXP = 0L;
        DEFAULT_TOTAL_USERS = 0L;
        DEFAULT_ON_TOP_RANK = Boolean.FALSE;
    }

    public RankUser(Long r12, Integer r13, Long r14, UserInfo r15, String r16, String r17, Long r18, String r19, Boolean r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public RankUser(Long r2, Integer r3, Long r4, UserInfo r5, String r6, String r7, Long r8, String r9, Boolean r10, ByteString r11) {
        super(ADAPTER, r11);
        this.uid = r2;
        this.rank = r3;
        this.inc_exp = r4;
        this.user_info = r5;
        this.medal_icon = r6;
        this.current_cid = r7;
        this.total_users = r8;
        this.high_icon = r9;
        this.on_top_rank = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RankUser) == true) goto L8;
        return false;
    L8:
        RankUser r6 = (RankUser) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L29;
        if (Internal.equals(this.rank, r6.rank) == false) goto L29;
        if (Internal.equals(this.inc_exp, r6.inc_exp) == false) goto L29;
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L29;
        if (Internal.equals(this.medal_icon, r6.medal_icon) == false) goto L29;
        if (Internal.equals(this.current_cid, r6.current_cid) == false) goto L29;
        if (Internal.equals(this.total_users, r6.total_users) == false) goto L29;
        if (Internal.equals(this.high_icon, r6.high_icon) == false) goto L29;
        if (Internal.equals(this.on_top_rank, r6.on_top_rank) == false) goto L29;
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
        Integer r6 = this.rank;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.inc_exp;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        UserInfo r12 = this.user_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.medal_icon;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.current_cid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.total_users;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.high_icon;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.on_top_rank;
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
        r0.rank = this.rank.intValue();
        r0.inc_exp = this.inc_exp.longValue();
        r0.user_info = this.user_info;
        r0.medal_icon = this.medal_icon;
        r0.current_cid = this.current_cid;
        r0.total_users = this.total_users.longValue();
        r0.high_icon = this.high_icon;
        r0.on_top_rank = this.on_top_rank.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
