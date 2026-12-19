package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyBaseInfoRes extends AndroidMessage<GetFamilyBaseInfoRes, Builder> {
    public static final ProtoAdapter<GetFamilyBaseInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyBaseInfoRes> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_FID = "";
    public static final Integer DEFAULT_LV = null;
    public static final Integer DEFAULT_MEMBER_COUNT = null;
    public static final Integer DEFAULT_MEMBER_LIMIT = null;
    public static final Integer DEFAULT_MEMBER_LV = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_SCORE = null;
    public static final Integer DEFAULT_SUB_LV = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer member_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Map<Long, String> member_label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer member_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer member_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer sub_lv;

    public static final class Builder extends Message.Builder<GetFamilyBaseInfoRes, Builder> {
        public String avatar;
        public String fid;
        public int lv;
        public int member_count;
        public Map<Long, String> member_label;
        public int member_limit;
        public int member_lv;
        public String name;
        public Result result;
        public long score;
        public int sub_lv;

        public Builder() {
            this.member_label = Internal.newMutableMap();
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
        public GetFamilyBaseInfoRes build() {
            return new GetFamilyBaseInfoRes(this.result, this.fid, this.name, this.avatar, Integer.valueOf(this.lv), Integer.valueOf(this.member_lv), Long.valueOf(this.score), Integer.valueOf(this.member_count), Integer.valueOf(this.member_limit), Integer.valueOf(this.sub_lv), this.member_label, super.buildUnknownFields());
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder member_count(Integer r1) {
            this.member_count = r1.intValue();
            return this;
        }

        public Builder member_label(Map<Long, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.member_label = r1;
            return this;
        }

        public Builder member_limit(Integer r1) {
            this.member_limit = r1.intValue();
            return this;
        }

        public Builder member_lv(Integer r1) {
            this.member_lv = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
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

        public Builder sub_lv(Integer r1) {
            this.sub_lv = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyBaseInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetFamilyBaseInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0;
        DEFAULT_MEMBER_LV = 0;
        DEFAULT_SCORE = 0L;
        DEFAULT_MEMBER_COUNT = 0;
        DEFAULT_MEMBER_LIMIT = 0;
        DEFAULT_SUB_LV = 0;
    }

    public GetFamilyBaseInfoRes(Result r14, String r15, String r16, String r17, Integer r18, Integer r19, Long r20, Integer r21, Integer r22, Integer r23, Map<Long, String> r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public GetFamilyBaseInfoRes(Result r2, String r3, String r4, String r5, Integer r6, Integer r7, Long r8, Integer r9, Integer r10, Integer r11, Map<Long, String> r12, ByteString r13) {
        super(ADAPTER, r13);
        this.result = r2;
        this.fid = r3;
        this.name = r4;
        this.avatar = r5;
        this.lv = r6;
        this.member_lv = r7;
        this.score = r8;
        this.member_count = r9;
        this.member_limit = r10;
        this.sub_lv = r11;
        this.member_label = Internal.immutableCopyOf("member_label", r12);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyBaseInfoRes) == true) goto L8;
        return false;
    L8:
        GetFamilyBaseInfoRes r6 = (GetFamilyBaseInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L33;
        if (Internal.equals(this.fid, r6.fid) == false) goto L33;
        if (Internal.equals(this.name, r6.name) == false) goto L33;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L33;
        if (Internal.equals(this.lv, r6.lv) == false) goto L33;
        if (Internal.equals(this.member_lv, r6.member_lv) == false) goto L33;
        if (Internal.equals(this.score, r6.score) == false) goto L33;
        if (Internal.equals(this.member_count, r6.member_count) == false) goto L33;
        if (Internal.equals(this.member_limit, r6.member_limit) == false) goto L33;
        if (Internal.equals(this.sub_lv, r6.sub_lv) == false) goto L33;
        if (this.member_label.equals(r6.member_label) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.fid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.avatar;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.lv;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.member_lv;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.score;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.member_count;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.member_limit;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.sub_lv;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = ((r29 + r3) * 37) + this.member_label.hashCode();
        this.hashCode = r31;
        return r31;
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
    L45:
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
        r0.fid = this.fid;
        r0.name = this.name;
        r0.avatar = this.avatar;
        r0.lv = this.lv.intValue();
        r0.member_lv = this.member_lv.intValue();
        r0.score = this.score.longValue();
        r0.member_count = this.member_count.intValue();
        r0.member_limit = this.member_limit.intValue();
        r0.sub_lv = this.sub_lv.intValue();
        r0.member_label = Internal.copyOf(this.member_label);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
