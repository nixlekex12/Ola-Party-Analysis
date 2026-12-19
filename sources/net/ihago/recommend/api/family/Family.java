package net.ihago.recommend.api.family;

import android.os.Parcelable;
import biz.CInfo;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Family extends AndroidMessage<Family, Builder> {
    public static final ProtoAdapter<Family> ADAPTER = null;
    public static final Parcelable.Creator<Family> CREATOR = null;
    public static final String DEFAULT_FID = "";
    public static final Long DEFAULT_HOT_SCORE = null;
    public static final String DEFAULT_JUMPURL = "";
    public static final Integer DEFAULT_LEVEL = null;
    public static final String DEFAULT_LITTLEMEDAL = "";
    public static final Integer DEFAULT_MEMBER_COUNT = null;
    public static final Integer DEFAULT_REASON = null;
    public static final String DEFAULT_REC_CONTENT = "";
    public static final Integer DEFAULT_REC_LABEL = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String JumpURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String LittleMedal;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.recommend.api.family.Family#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<Family> carousel;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 2)
    public final CInfo cinfo;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<UserInfo> family_members;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String fid;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 10)
    public final UserInfo following_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long hot_score;

    @WireField(adapter = "net.ihago.recommend.api.family.Label#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<Label> labels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer member_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String rec_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer rec_label;

    public static final class Builder extends Message.Builder<Family, Builder> {
        public String JumpURL;
        public String LittleMedal;
        public List<Family> carousel;
        public CInfo cinfo;
        public List<UserInfo> family_members;
        public String fid;
        public UserInfo following_user;
        public long hot_score;
        public List<Label> labels;
        public int level;
        public int member_count;
        public int reason;
        public String rec_content;
        public int rec_label;

        public Builder() {
            this.carousel = Internal.newMutableList();
            this.labels = Internal.newMutableList();
            this.family_members = Internal.newMutableList();
        }

        public Builder JumpURL(String r1) {
            this.JumpURL = r1;
            return this;
        }

        public Builder LittleMedal(String r1) {
            this.LittleMedal = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Family build() {
            return new Family(this.fid, this.cinfo, Integer.valueOf(this.member_count), Integer.valueOf(this.rec_label), Long.valueOf(this.hot_score), this.carousel, this.labels, Integer.valueOf(this.level), Integer.valueOf(this.reason), this.following_user, this.rec_content, this.family_members, this.LittleMedal, this.JumpURL, super.buildUnknownFields());
        }

        public Builder carousel(List<Family> r1) {
            Internal.checkElementsNotNull(r1);
            this.carousel = r1;
            return this;
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder family_members(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.family_members = r1;
            return this;
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder following_user(UserInfo r1) {
            this.following_user = r1;
            return this;
        }

        public Builder hot_score(Long r3) {
            this.hot_score = r3.longValue();
            return this;
        }

        public Builder labels(List<Label> r1) {
            Internal.checkElementsNotNull(r1);
            this.labels = r1;
            return this;
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }

        public Builder member_count(Integer r1) {
            this.member_count = r1.intValue();
            return this;
        }

        public Builder reason(Integer r1) {
            this.reason = r1.intValue();
            return this;
        }

        public Builder rec_content(String r1) {
            this.rec_content = r1;
            return this;
        }

        public Builder rec_label(Integer r1) {
            this.rec_label = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Family> r0 = ProtoAdapter.newMessageAdapter(Family.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MEMBER_COUNT = 0;
        DEFAULT_REC_LABEL = 0;
        DEFAULT_HOT_SCORE = 0L;
        DEFAULT_LEVEL = 0;
        DEFAULT_REASON = 0;
    }

    public Family(String r17, CInfo r18, Integer r19, Integer r20, Long r21, List<Family> r22, List<Label> r23, Integer r24, Integer r25, UserInfo r26, String r27, List<UserInfo> r28, String r29, String r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public Family(String r4, CInfo r5, Integer r6, Integer r7, Long r8, List<Family> r9, List<Label> r10, Integer r11, Integer r12, UserInfo r13, String r14, List<UserInfo> r15, String r16, String r17, ByteString r18) {
        super(ADAPTER, r18);
        this.fid = r4;
        this.cinfo = r5;
        this.member_count = r6;
        this.rec_label = r7;
        this.hot_score = r8;
        this.carousel = Internal.immutableCopyOf("carousel", r9);
        this.labels = Internal.immutableCopyOf("labels", r10);
        this.level = r11;
        this.reason = r12;
        this.following_user = r13;
        this.rec_content = r14;
        this.family_members = Internal.immutableCopyOf("family_members", r15);
        this.LittleMedal = r16;
        this.JumpURL = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Family) == true) goto L8;
        return false;
    L8:
        Family r6 = (Family) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.fid, r6.fid) == false) goto L39;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L39;
        if (Internal.equals(this.member_count, r6.member_count) == false) goto L39;
        if (Internal.equals(this.rec_label, r6.rec_label) == false) goto L39;
        if (Internal.equals(this.hot_score, r6.hot_score) == false) goto L39;
        if (this.carousel.equals(r6.carousel) == false) goto L39;
        if (this.labels.equals(r6.labels) == false) goto L39;
        if (Internal.equals(this.level, r6.level) == false) goto L39;
        if (Internal.equals(this.reason, r6.reason) == false) goto L39;
        if (Internal.equals(this.following_user, r6.following_user) == false) goto L39;
        if (Internal.equals(this.rec_content, r6.rec_content) == false) goto L39;
        if (this.family_members.equals(r6.family_members) == false) goto L39;
        if (Internal.equals(this.LittleMedal, r6.LittleMedal) == false) goto L39;
        if (Internal.equals(this.JumpURL, r6.JumpURL) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.fid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CInfo r6 = this.cinfo;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.member_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.rec_label;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.hot_score;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((((r14 + r16) * 37) + this.carousel.hashCode()) * 37) + this.labels.hashCode()) * 37;
        Integer r18 = this.level;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.reason;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        UserInfo r24 = this.following_user;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.rec_content;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this.family_members.hashCode()) * 37;
        String r30 = this.LittleMedal;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.JumpURL;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.fid = this.fid;
        r0.cinfo = this.cinfo;
        r0.member_count = this.member_count.intValue();
        r0.rec_label = this.rec_label.intValue();
        r0.hot_score = this.hot_score.longValue();
        r0.carousel = Internal.copyOf(this.carousel);
        r0.labels = Internal.copyOf(this.labels);
        r0.level = this.level.intValue();
        r0.reason = this.reason.intValue();
        r0.following_user = this.following_user;
        r0.rec_content = this.rec_content;
        r0.family_members = Internal.copyOf(this.family_members);
        r0.LittleMedal = this.LittleMedal;
        r0.JumpURL = this.JumpURL;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
