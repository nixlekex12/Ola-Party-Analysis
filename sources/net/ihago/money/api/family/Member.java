package net.ihago.money.api.family;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Member extends AndroidMessage<Member, Builder> {
    public static final ProtoAdapter<Member> ADAPTER = null;
    public static final Parcelable.Creator<Member> CREATOR = null;
    public static final Long DEFAULT_ACTIVE_TIME = null;
    public static final Integer DEFAULT_MEMBER_ROLE = null;
    public static final Long DEFAULT_NEXT_SCORE = null;
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long active_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> label_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer member_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long next_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long score;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo uinfo;

    public static final class Builder extends Message.Builder<Member, Builder> {
        public long active_time;
        public List<Long> label_ids;
        public int member_role;
        public long next_score;
        public long score;
        public UserInfo uinfo;

        public Builder() {
            this.label_ids = Internal.newMutableList();
        }

        public Builder active_time(Long r3) {
            this.active_time = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Member build() {
            return new Member(this.uinfo, Long.valueOf(this.score), Long.valueOf(this.next_score), this.label_ids, Long.valueOf(this.active_time), Integer.valueOf(this.member_role), super.buildUnknownFields());
        }

        public Builder label_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.label_ids = r1;
            return this;
        }

        public Builder member_role(Integer r1) {
            this.member_role = r1.intValue();
            return this;
        }

        public Builder next_score(Long r3) {
            this.next_score = r3.longValue();
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder uinfo(UserInfo r1) {
            this.uinfo = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Member> r0 = ProtoAdapter.newMessageAdapter(Member.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SCORE = 0L;
        DEFAULT_NEXT_SCORE = 0L;
        DEFAULT_ACTIVE_TIME = 0L;
        DEFAULT_MEMBER_ROLE = 0;
    }

    public Member(UserInfo r9, Long r10, Long r11, List<Long> r12, Long r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Member(UserInfo r2, Long r3, Long r4, List<Long> r5, Long r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uinfo = r2;
        this.score = r3;
        this.next_score = r4;
        this.label_ids = Internal.immutableCopyOf("label_ids", r5);
        this.active_time = r6;
        this.member_role = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Member) == true) goto L8;
        return false;
    L8:
        Member r6 = (Member) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uinfo, r6.uinfo) == false) goto L23;
        if (Internal.equals(this.score, r6.score) == false) goto L23;
        if (Internal.equals(this.next_score, r6.next_score) == false) goto L23;
        if (this.label_ids.equals(r6.label_ids) == false) goto L23;
        if (Internal.equals(this.active_time, r6.active_time) == false) goto L23;
        if (Internal.equals(this.member_role, r6.member_role) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.uinfo;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.next_score;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.label_ids.hashCode()) * 37;
        Long r12 = this.active_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.member_role;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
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
        r0.uinfo = this.uinfo;
        r0.score = this.score.longValue();
        r0.next_score = this.next_score.longValue();
        r0.label_ids = Internal.copyOf(this.label_ids);
        r0.active_time = this.active_time.longValue();
        r0.member_role = this.member_role.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
