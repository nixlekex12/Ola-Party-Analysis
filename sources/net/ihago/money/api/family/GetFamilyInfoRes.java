package net.ihago.money.api.family;

import android.os.Parcelable;
import biz.CInfo;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyInfoRes extends AndroidMessage<GetFamilyInfoRes, Builder> {
    public static final ProtoAdapter<GetFamilyInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_EXIST_FAMILY = null;
    public static final String DEFAULT_FAMILY_BIG_MEDAL = "";
    public static final String DEFAULT_FAMILY_LITTLE_MEDAL = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_LV = null;
    public static final String DEFAULT_LV_NAME = "";
    public static final Long DEFAULT_MEMBER_COUNT = null;
    public static final Integer DEFAULT_MEMBER_ROLE = null;
    public static final Boolean DEFAULT_NEW_VERSION = null;
    public static final Long DEFAULT_NEXT_SCORE = null;
    public static final Long DEFAULT_RANK = null;
    public static final String DEFAULT_RANK_JUMP_URL = "";
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 10)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean exist_family;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String family_big_medal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String family_little_medal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String lv_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long member_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer member_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean new_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Long next_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String rank_jump_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long score;

    public static final class Builder extends Message.Builder<GetFamilyInfoRes, Builder> {
        public CInfo cinfo;
        public boolean exist_family;
        public String family_big_medal;
        public String family_little_medal;
        public String jump_url;
        public long lv;
        public String lv_name;
        public long member_count;
        public int member_role;
        public boolean new_version;
        public long next_score;
        public long rank;
        public String rank_jump_url;
        public Result result;
        public long score;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyInfoRes build() {
            return new GetFamilyInfoRes(this.result, Boolean.valueOf(this.exist_family), Boolean.valueOf(this.new_version), this.cinfo, Long.valueOf(this.member_count), Integer.valueOf(this.member_role), Long.valueOf(this.rank), Long.valueOf(this.lv), this.lv_name, Long.valueOf(this.score), Long.valueOf(this.next_score), this.rank_jump_url, this.family_big_medal, this.family_little_medal, this.jump_url, super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder exist_family(Boolean r1) {
            this.exist_family = r1.booleanValue();
            return this;
        }

        public Builder family_big_medal(String r1) {
            this.family_big_medal = r1;
            return this;
        }

        public Builder family_little_medal(String r1) {
            this.family_little_medal = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder lv(Long r3) {
            this.lv = r3.longValue();
            return this;
        }

        public Builder lv_name(String r1) {
            this.lv_name = r1;
            return this;
        }

        public Builder member_count(Long r3) {
            this.member_count = r3.longValue();
            return this;
        }

        public Builder member_role(Integer r1) {
            this.member_role = r1.intValue();
            return this;
        }

        public Builder new_version(Boolean r1) {
            this.new_version = r1.booleanValue();
            return this;
        }

        public Builder next_score(Long r3) {
            this.next_score = r3.longValue();
            return this;
        }

        public Builder rank(Long r3) {
            this.rank = r3.longValue();
            return this;
        }

        public Builder rank_jump_url(String r1) {
            this.rank_jump_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetFamilyInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_EXIST_FAMILY = r1;
        DEFAULT_NEW_VERSION = r1;
        DEFAULT_MEMBER_COUNT = 0L;
        DEFAULT_MEMBER_ROLE = 0;
        DEFAULT_RANK = 0L;
        DEFAULT_LV = 0L;
        DEFAULT_SCORE = 0L;
        DEFAULT_NEXT_SCORE = 0L;
    }

    public GetFamilyInfoRes(Result r18, Boolean r19, Boolean r20, CInfo r21, Long r22, Integer r23, Long r24, Long r25, String r26, Long r27, Long r28, String r29, String r30, String r31, String r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public GetFamilyInfoRes(Result r4, Boolean r5, Boolean r6, CInfo r7, Long r8, Integer r9, Long r10, Long r11, String r12, Long r13, Long r14, String r15, String r16, String r17, String r18, ByteString r19) {
        super(ADAPTER, r19);
        this.result = r4;
        this.exist_family = r5;
        this.new_version = r6;
        this.cinfo = r7;
        this.member_count = r8;
        this.member_role = r9;
        this.rank = r10;
        this.lv = r11;
        this.lv_name = r12;
        this.score = r13;
        this.next_score = r14;
        this.rank_jump_url = r15;
        this.family_big_medal = r16;
        this.family_little_medal = r17;
        this.jump_url = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyInfoRes) == true) goto L8;
        return false;
    L8:
        GetFamilyInfoRes r6 = (GetFamilyInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L41;
        if (Internal.equals(this.exist_family, r6.exist_family) == false) goto L41;
        if (Internal.equals(this.new_version, r6.new_version) == false) goto L41;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L41;
        if (Internal.equals(this.member_count, r6.member_count) == false) goto L41;
        if (Internal.equals(this.member_role, r6.member_role) == false) goto L41;
        if (Internal.equals(this.rank, r6.rank) == false) goto L41;
        if (Internal.equals(this.lv, r6.lv) == false) goto L41;
        if (Internal.equals(this.lv_name, r6.lv_name) == false) goto L41;
        if (Internal.equals(this.score, r6.score) == false) goto L41;
        if (Internal.equals(this.next_score, r6.next_score) == false) goto L41;
        if (Internal.equals(this.rank_jump_url, r6.rank_jump_url) == false) goto L41;
        if (Internal.equals(this.family_big_medal, r6.family_big_medal) == false) goto L41;
        if (Internal.equals(this.family_little_medal, r6.family_little_medal) == false) goto L41;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L41;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.exist_family;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.new_version;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        CInfo r12 = this.cinfo;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.member_count;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.member_role;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.rank;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.lv;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.lv_name;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.score;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.next_score;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.rank_jump_url;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.family_big_medal;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.family_little_medal;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.jump_url;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
        this.hashCode = r46;
        return r46;
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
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
    L65:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.exist_family = this.exist_family.booleanValue();
        r0.new_version = this.new_version.booleanValue();
        r0.cinfo = this.cinfo;
        r0.member_count = this.member_count.longValue();
        r0.member_role = this.member_role.intValue();
        r0.rank = this.rank.longValue();
        r0.lv = this.lv.longValue();
        r0.lv_name = this.lv_name;
        r0.score = this.score.longValue();
        r0.next_score = this.next_score.longValue();
        r0.rank_jump_url = this.rank_jump_url;
        r0.family_big_medal = this.family_big_medal;
        r0.family_little_medal = this.family_little_medal;
        r0.jump_url = this.jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
