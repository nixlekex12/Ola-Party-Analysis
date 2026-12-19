package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DeliverChannelsRes extends AndroidMessage<DeliverChannelsRes, Builder> {
    public static final ProtoAdapter<DeliverChannelsRes> ADAPTER = null;
    public static final Parcelable.Creator<DeliverChannelsRes> CREATOR = null;
    public static final Integer DEFAULT_FAIL_COUNT = null;
    public static final Integer DEFAULT_SUCCESS_COUNT = null;
    public static final Integer DEFAULT_TOTAL_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer fail_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> fail_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final Map<String, String> fail_msg;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer success_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public final List<String> success_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer total_count;

    public static final class Builder extends Message.Builder<DeliverChannelsRes, Builder> {
        public int fail_count;
        public List<String> fail_ids;
        public Map<String, String> fail_msg;
        public Result result;
        public int success_count;
        public List<String> success_ids;
        public int total_count;

        public Builder() {
            this.success_ids = Internal.newMutableList();
            this.fail_ids = Internal.newMutableList();
            this.fail_msg = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DeliverChannelsRes build() {
            return new DeliverChannelsRes(this.result, this.success_ids, this.fail_ids, Integer.valueOf(this.success_count), Integer.valueOf(this.fail_count), Integer.valueOf(this.total_count), this.fail_msg, super.buildUnknownFields());
        }

        public Builder fail_count(Integer r1) {
            this.fail_count = r1.intValue();
            return this;
        }

        public Builder fail_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.fail_ids = r1;
            return this;
        }

        public Builder fail_msg(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.fail_msg = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder success_count(Integer r1) {
            this.success_count = r1.intValue();
            return this;
        }

        public Builder success_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.success_ids = r1;
            return this;
        }

        public Builder total_count(Integer r1) {
            this.total_count = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DeliverChannelsRes> r0 = ProtoAdapter.newMessageAdapter(DeliverChannelsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SUCCESS_COUNT = 0;
        DEFAULT_FAIL_COUNT = 0;
        DEFAULT_TOTAL_COUNT = 0;
    }

    public DeliverChannelsRes(Result r10, List<String> r11, List<String> r12, Integer r13, Integer r14, Integer r15, Map<String, String> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public DeliverChannelsRes(Result r2, List<String> r3, List<String> r4, Integer r5, Integer r6, Integer r7, Map<String, String> r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.success_ids = Internal.immutableCopyOf("success_ids", r3);
        this.fail_ids = Internal.immutableCopyOf("fail_ids", r4);
        this.success_count = r5;
        this.fail_count = r6;
        this.total_count = r7;
        this.fail_msg = Internal.immutableCopyOf("fail_msg", r8);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeliverChannelsRes) == true) goto L8;
        return false;
    L8:
        DeliverChannelsRes r6 = (DeliverChannelsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (this.success_ids.equals(r6.success_ids) == false) goto L25;
        if (this.fail_ids.equals(r6.fail_ids) == false) goto L25;
        if (Internal.equals(this.success_count, r6.success_count) == false) goto L25;
        if (Internal.equals(this.fail_count, r6.fail_count) == false) goto L25;
        if (Internal.equals(this.total_count, r6.total_count) == false) goto L25;
        if (this.fail_msg.equals(r6.fail_msg) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.success_ids.hashCode()) * 37) + this.fail_ids.hashCode()) * 37;
        Integer r6 = this.success_count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.fail_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.total_count;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.fail_msg.hashCode();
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
        r0.result = this.result;
        r0.success_ids = Internal.copyOf(this.success_ids);
        r0.fail_ids = Internal.copyOf(this.fail_ids);
        r0.success_count = this.success_count.intValue();
        r0.fail_count = this.fail_count.intValue();
        r0.total_count = this.total_count.intValue();
        r0.fail_msg = Internal.copyOf(this.fail_msg);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
