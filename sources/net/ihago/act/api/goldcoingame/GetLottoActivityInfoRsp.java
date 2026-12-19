package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetLottoActivityInfoRsp extends AndroidMessage<GetLottoActivityInfoRsp, Builder> {
    public static final ProtoAdapter<GetLottoActivityInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetLottoActivityInfoRsp> CREATOR = null;
    public static final Long DEFAULT_ACTIVITY_ID = null;
    public static final Long DEFAULT_CURRENT_TIME = null;
    public static final Long DEFAULT_EXPIRE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long activity_id;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.AwardConfig#ADAPTER", tag = 7)
    public final AwardConfig award_config;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long current_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 6)
    public final List<Integer> last_nums;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 8)
    public final UserInfo max_award_uinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 5)
    public final List<Integer> nums;

    public static final class Builder extends Message.Builder<GetLottoActivityInfoRsp, Builder> {
        public long activity_id;
        public AwardConfig award_config;
        public BaseRsp base;
        public long current_time;
        public long expire_time;
        public List<Integer> last_nums;
        public UserInfo max_award_uinfo;
        public List<Integer> nums;

        public Builder() {
            this.nums = Internal.newMutableList();
            this.last_nums = Internal.newMutableList();
        }

        public Builder activity_id(Long r3) {
            this.activity_id = r3.longValue();
            return this;
        }

        public Builder award_config(AwardConfig r1) {
            this.award_config = r1;
            return this;
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLottoActivityInfoRsp build() {
            return new GetLottoActivityInfoRsp(this.base, Long.valueOf(this.activity_id), Long.valueOf(this.current_time), Long.valueOf(this.expire_time), this.nums, this.last_nums, this.award_config, this.max_award_uinfo, super.buildUnknownFields());
        }

        public Builder current_time(Long r3) {
            this.current_time = r3.longValue();
            return this;
        }

        public Builder expire_time(Long r3) {
            this.expire_time = r3.longValue();
            return this;
        }

        public Builder last_nums(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.last_nums = r1;
            return this;
        }

        public Builder max_award_uinfo(UserInfo r1) {
            this.max_award_uinfo = r1;
            return this;
        }

        public Builder nums(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.nums = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetLottoActivityInfoRsp> r0 = ProtoAdapter.newMessageAdapter(GetLottoActivityInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACTIVITY_ID = 0L;
        DEFAULT_CURRENT_TIME = 0L;
        DEFAULT_EXPIRE_TIME = 0L;
    }

    public GetLottoActivityInfoRsp(BaseRsp r11, Long r12, Long r13, Long r14, List<Integer> r15, List<Integer> r16, AwardConfig r17, UserInfo r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetLottoActivityInfoRsp(BaseRsp r2, Long r3, Long r4, Long r5, List<Integer> r6, List<Integer> r7, AwardConfig r8, UserInfo r9, ByteString r10) {
        super(ADAPTER, r10);
        this.base = r2;
        this.activity_id = r3;
        this.current_time = r4;
        this.expire_time = r5;
        this.nums = Internal.immutableCopyOf("nums", r6);
        this.last_nums = Internal.immutableCopyOf("last_nums", r7);
        this.award_config = r8;
        this.max_award_uinfo = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLottoActivityInfoRsp) == true) goto L8;
        return false;
    L8:
        GetLottoActivityInfoRsp r6 = (GetLottoActivityInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L27;
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L27;
        if (Internal.equals(this.current_time, r6.current_time) == false) goto L27;
        if (Internal.equals(this.expire_time, r6.expire_time) == false) goto L27;
        if (this.nums.equals(r6.nums) == false) goto L27;
        if (this.last_nums.equals(r6.last_nums) == false) goto L27;
        if (Internal.equals(this.award_config, r6.award_config) == false) goto L27;
        if (Internal.equals(this.max_award_uinfo, r6.max_award_uinfo) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.activity_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.current_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.expire_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((((r11 + r13) * 37) + this.nums.hashCode()) * 37) + this.last_nums.hashCode()) * 37;
        AwardConfig r15 = this.award_config;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        UserInfo r18 = this.max_award_uinfo;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.base = this.base;
        r0.activity_id = this.activity_id.longValue();
        r0.current_time = this.current_time.longValue();
        r0.expire_time = this.expire_time.longValue();
        r0.nums = Internal.copyOf(this.nums);
        r0.last_nums = Internal.copyOf(this.last_nums);
        r0.award_config = this.award_config;
        r0.max_award_uinfo = this.max_award_uinfo;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
