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
public final class DelDeliveredChannelsRes extends AndroidMessage<DelDeliveredChannelsRes, Builder> {
    public static final ProtoAdapter<DelDeliveredChannelsRes> ADAPTER = null;
    public static final Parcelable.Creator<DelDeliveredChannelsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> del_fail_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public final List<String> del_success_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final Map<String, String> fail_msg;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<DelDeliveredChannelsRes, Builder> {
        public List<String> del_fail_ids;
        public List<String> del_success_ids;
        public Map<String, String> fail_msg;
        public Result result;

        public Builder() {
            this.del_success_ids = Internal.newMutableList();
            this.del_fail_ids = Internal.newMutableList();
            this.fail_msg = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DelDeliveredChannelsRes build() {
            return new DelDeliveredChannelsRes(this.result, this.del_success_ids, this.del_fail_ids, this.fail_msg, super.buildUnknownFields());
        }

        public Builder del_fail_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.del_fail_ids = r1;
            return this;
        }

        public Builder del_success_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.del_success_ids = r1;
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
    }

    static {
        ProtoAdapter<DelDeliveredChannelsRes> r0 = ProtoAdapter.newMessageAdapter(DelDeliveredChannelsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public DelDeliveredChannelsRes(Result r7, List<String> r8, List<String> r9, Map<String, String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public DelDeliveredChannelsRes(Result r2, List<String> r3, List<String> r4, Map<String, String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.del_success_ids = Internal.immutableCopyOf("del_success_ids", r3);
        this.del_fail_ids = Internal.immutableCopyOf("del_fail_ids", r4);
        this.fail_msg = Internal.immutableCopyOf("fail_msg", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DelDeliveredChannelsRes) == true) goto L8;
        return false;
    L8:
        DelDeliveredChannelsRes r6 = (DelDeliveredChannelsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.del_success_ids.equals(r6.del_success_ids) == false) goto L19;
        if (this.del_fail_ids.equals(r6.del_fail_ids) == false) goto L19;
        if (this.fail_msg.equals(r6.fail_msg) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((((r1 + r3) * 37) + this.del_success_ids.hashCode()) * 37) + this.del_fail_ids.hashCode()) * 37) + this.fail_msg.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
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
        r0.del_success_ids = Internal.copyOf(this.del_success_ids);
        r0.del_fail_ids = Internal.copyOf(this.del_fail_ids);
        r0.fail_msg = Internal.copyOf(this.fail_msg);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
