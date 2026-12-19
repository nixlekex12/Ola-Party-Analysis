package net.ihago.medal.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchGetMedalRes extends AndroidMessage<BatchGetMedalRes, Builder> {
    public static final ProtoAdapter<BatchGetMedalRes> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetMedalRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.medal.srv.mgr.UserMedalInfos#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<UserMedalInfos> user_medal_infos_list;

    public static final class Builder extends Message.Builder<BatchGetMedalRes, Builder> {
        public Result result;
        public List<UserMedalInfos> user_medal_infos_list;

        public Builder() {
            this.user_medal_infos_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetMedalRes build() {
            return new BatchGetMedalRes(this.result, this.user_medal_infos_list, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder user_medal_infos_list(List<UserMedalInfos> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_medal_infos_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetMedalRes> r0 = ProtoAdapter.newMessageAdapter(BatchGetMedalRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetMedalRes(Result r2, List<UserMedalInfos> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BatchGetMedalRes(Result r2, List<UserMedalInfos> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.user_medal_infos_list = Internal.immutableCopyOf("user_medal_infos_list", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetMedalRes) == true) goto L8;
        return false;
    L8:
        BatchGetMedalRes r6 = (BatchGetMedalRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.user_medal_infos_list.equals(r6.user_medal_infos_list) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.user_medal_infos_list.hashCode();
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
        r0.user_medal_infos_list = Internal.copyOf(this.user_medal_infos_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
