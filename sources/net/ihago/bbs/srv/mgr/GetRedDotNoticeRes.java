package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetRedDotNoticeRes extends AndroidMessage<GetRedDotNoticeRes, Builder> {
    public static final ProtoAdapter<GetRedDotNoticeRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRedDotNoticeRes> CREATOR = null;
    public static final Long DEFAULT_COUNT = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long count;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer type;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<GetRedDotNoticeRes, Builder> {
        public long count;
        public Result result;
        public int type;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRedDotNoticeRes build() {
            return new GetRedDotNoticeRes(this.result, Long.valueOf(this.count), this.users, Integer.valueOf(this.type), super.buildUnknownFields());
        }

        public Builder count(Long r3) {
            this.count = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRedDotNoticeRes> r0 = ProtoAdapter.newMessageAdapter(GetRedDotNoticeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COUNT = 0L;
        DEFAULT_TYPE = 0;
    }

    public GetRedDotNoticeRes(Result r7, Long r8, List<UserInfo> r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetRedDotNoticeRes(Result r2, Long r3, List<UserInfo> r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.count = r3;
        this.users = Internal.immutableCopyOf("users", r4);
        this.type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRedDotNoticeRes) == true) goto L8;
        return false;
    L8:
        GetRedDotNoticeRes r6 = (GetRedDotNoticeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.count, r6.count) == false) goto L19;
        if (this.users.equals(r6.users) == false) goto L19;
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.users.hashCode()) * 37;
        Integer r9 = this.type;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.count = this.count.longValue();
        r0.users = Internal.copyOf(this.users);
        r0.type = this.type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
