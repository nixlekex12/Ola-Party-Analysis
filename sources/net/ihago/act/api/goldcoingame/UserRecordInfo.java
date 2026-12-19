package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UserRecordInfo extends AndroidMessage<UserRecordInfo, Builder> {
    public static final ProtoAdapter<UserRecordInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserRecordInfo> CREATOR = null;
    public static final Long DEFAULT_ACTIVITY_ID = null;
    public static final Long DEFAULT_ACTIVITY_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long activity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long activity_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> nums;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.LottoResult#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<LottoResult> result;

    public static final class Builder extends Message.Builder<UserRecordInfo, Builder> {
        public long activity_id;
        public long activity_time;
        public List<Integer> nums;
        public List<LottoResult> result;

        public Builder() {
            this.nums = Internal.newMutableList();
            this.result = Internal.newMutableList();
        }

        public Builder activity_id(Long r3) {
            this.activity_id = r3.longValue();
            return this;
        }

        public Builder activity_time(Long r3) {
            this.activity_time = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserRecordInfo build() {
            return new UserRecordInfo(Long.valueOf(this.activity_id), Long.valueOf(this.activity_time), this.nums, this.result, super.buildUnknownFields());
        }

        public Builder nums(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.nums = r1;
            return this;
        }

        public Builder result(List<LottoResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UserRecordInfo> r0 = ProtoAdapter.newMessageAdapter(UserRecordInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACTIVITY_ID = 0L;
        DEFAULT_ACTIVITY_TIME = 0L;
    }

    public UserRecordInfo(Long r7, Long r8, List<Integer> r9, List<LottoResult> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UserRecordInfo(Long r2, Long r3, List<Integer> r4, List<LottoResult> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.activity_id = r2;
        this.activity_time = r3;
        this.nums = Internal.immutableCopyOf("nums", r4);
        this.result = Internal.immutableCopyOf("result", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserRecordInfo) == true) goto L8;
        return false;
    L8:
        UserRecordInfo r6 = (UserRecordInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L19;
        if (Internal.equals(this.activity_time, r6.activity_time) == false) goto L19;
        if (this.nums.equals(r6.nums) == false) goto L19;
        if (this.result.equals(r6.result) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.activity_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.activity_time;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.nums.hashCode()) * 37) + this.result.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.activity_id = this.activity_id.longValue();
        r0.activity_time = this.activity_time.longValue();
        r0.nums = Internal.copyOf(this.nums);
        r0.result = Internal.copyOf(this.result);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
